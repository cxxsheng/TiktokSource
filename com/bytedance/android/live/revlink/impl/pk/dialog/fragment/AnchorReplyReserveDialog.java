package com.bytedance.android.live.revlink.impl.pk.dialog.fragment;

import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419670mwE;
import X.C1486800ogV;
import X.C15979067i;
import X.C171A;
import X.C178T;
import X.C20936016pX;
import X.C20954316sU;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC20981816wv;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnchorReplyReserveDialog extends CommonBottomDialog {
    public static final C178T Companion = new Object() { // from class: X.178T
    };
    public final CompositeDisposable cd;
    public final Function1<Integer, Unit> notifyReplyReserveInfo;
    public final C171A replayParams;
    public final Function1<Boolean, Unit> updateDefaultBackGroundVisible;
    public String userName;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3bc7;
    }

    public final Function1<Integer, Unit> getNotifyReplyReserveInfo() {
        return this.notifyReplyReserveInfo;
    }

    public final C171A getReplayParams() {
        return this.replayParams;
    }

    public final Function1<Boolean, Unit> getUpdateDefaultBackGroundVisible() {
        return this.updateDefaultBackGroundVisible;
    }

    public final String getUserName() {
        return this.userName;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        this.cd.dispose();
        super.dismiss();
    }

    public static final Unit replyOtherUserReserve$lambda$6(Throwable th) {
        return Unit.INSTANCE;
    }

    public final void setUserName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userName = str;
    }

    private final void sendClickParams(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("selection", str);
        sendLogWithParams("livesdk_pk_invited_popup_click", linkedHashMap);
        dismiss();
    }

    private final void replyOtherUserReserve(int i) {
        Disposable disposableSubscribe;
        InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
        C171A c171a = this.replayParams;
        Observable observableLJJJJIZL = interfaceC20981816wvLIZ.LJJJJIZL(i, c171a.LIZIZ, c171a.LIZLLL, c171a.LJFF, c171a.LIZ, c171a.LIZJ, c171a.LJI);
        if (observableLJJJJIZL != null && (disposableSubscribe = observableLJJJJIZL.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 197), 400), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(101), 402))) != null) {
            this.cd.add(disposableSubscribe);
        }
        Function1<Boolean, Unit> function1 = this.updateDefaultBackGroundVisible;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            if (this.userName.length() > 6) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = this.userName.substring(0, 6);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                this.userName = StringBuilderCache.release(sb);
            }
            textView.setText(C1419670mwE.LIZIZ(R.string.__res_0x7f11aaed, this.userName));
        }
        View viewFindViewById = findViewById(R.id._1li_res_0x7f0ab38f);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS80S0100000_43(this, 79));
        }
        View viewFindViewById2 = findViewById(R.id._25d_res_0x7f0abcfe);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS80S0100000_43(this, 81));
        }
        View viewFindViewById3 = findViewById(R.id.tv_cancel);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS80S0100000_43(this, 82));
        }
        sendLogWithParams("livesdk_pk_invited_popup_show", new LinkedHashMap());
    }

    public static final Unit replyOtherUserReserve$lambda$4(AnchorReplyReserveDialog anchorReplyReserveDialog, ExtraResponse extraResponse) {
        anchorReplyReserveDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final void onCreate$lambda$3(AnchorReplyReserveDialog anchorReplyReserveDialog, View view) {
        Function1<Boolean, Unit> function1 = anchorReplyReserveDialog.updateDefaultBackGroundVisible;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        anchorReplyReserveDialog.sendClickParams("cancel");
    }

    public static final void onCreate$lambda$1(AnchorReplyReserveDialog anchorReplyReserveDialog, View view) {
        Function1<Integer, Unit> function1 = anchorReplyReserveDialog.notifyReplyReserveInfo;
        if (function1 != null) {
            function1.invoke(0);
        }
        anchorReplyReserveDialog.replyOtherUserReserve(1);
        anchorReplyReserveDialog.sendClickParams("accept");
    }

    public static final void onCreate$lambda$2(AnchorReplyReserveDialog anchorReplyReserveDialog, View view) {
        Function1<Integer, Unit> function1 = anchorReplyReserveDialog.notifyReplyReserveInfo;
        if (function1 != null) {
            function1.invoke(1);
        }
        anchorReplyReserveDialog.replyOtherUserReserve(2);
        anchorReplyReserveDialog.sendClickParams("reject");
    }

    private final void sendLogWithParams(String str, Map<String, String> map) {
        String anchorId;
        String string;
        IRoom room;
        IRoom room2;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room2 = interfaceC1642330sjM.k6()) == null || (anchorId = room2.getAnchorId()) == null) {
            anchorId = "";
        }
        map.put("anchor_id", anchorId);
        InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM2 == null || (room = interfaceC1642330sjM2.k6()) == null || (string = Long.valueOf(room.getId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        map.put("anchor_connect_status", "0");
        map.put("request_id", "");
        map.put("channel_id", "");
        map.put("pk_id", "0");
        map.put("source", "pk_invite_record");
        map.put("inviter_room_status", "2");
        String str2 = this.replayParams.LIZIZ;
        str2.toString();
        map.put("inviter_id", str2);
        map.put("inviter_room_id", String.valueOf(this.replayParams.LIZJ));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AnchorReplyReserveDialog(Context context, C171A replayParams, String userName, Function1<? super Boolean, Unit> function1, Function1<? super Integer, Unit> function12) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(replayParams, "replayParams");
        Intrinsics.checkNotNullParameter(userName, "userName");
        this.replayParams = replayParams;
        this.userName = userName;
        this.updateDefaultBackGroundVisible = function1;
        this.notifyReplyReserveInfo = function12;
        this.cd = new CompositeDisposable();
    }
}
