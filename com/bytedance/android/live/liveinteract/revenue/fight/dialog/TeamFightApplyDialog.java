package com.bytedance.android.live.liveinteract.revenue.fight.dialog;

import X.C05F3;
import X.C0C62;
import X.C0CCE;
import X.C274780Aj3;
import X.C306630BtK;
import X.C308500BwL;
import X.C308510BwM;
import X.C309360Bxj;
import X.C312800C7v;
import X.C313820CBt;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC309940Byf;
import X.InterfaceC312270C5u;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkCommonBottomDialog;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TeamFightApplyDialog extends LinkCommonBottomDialog {
    public View applyBlueTeamBtn;
    public View applyRedTeamBtn;
    public final String applySource;
    public final LinkApplyType applyType;
    public final CompositeDisposable compositeDisposable;
    public final DataCenter dataCenter;
    public final int position;
    public final IRoom room;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        if (C308510BwM.LJ()) {
            return R.layout.__res_0x7f0d39c9;
        }
        return R.layout.__res_0x7f0d39c8;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
    }

    public final void applyTeam(int i) {
        int i2;
        int i3 = this.position;
        if (1 > i3 || i3 >= 9) {
            i3 = -1;
        }
        if (this.room.isLiveTypeAudio()) {
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ != null) {
                String str = this.applySource;
                if (str == null) {
                    str = "team_fight";
                }
                int value = this.applyType.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("teamId=");
                sb.append(i);
                sb.append(",pos=");
                sb.append(i3);
                iVoiceChatGuestServiceLIZ.teamFightApply(i, i3, str, value, StringBuilderCache.release(sb));
            }
        } else {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null) {
                String str2 = this.applySource;
                if (str2 != null) {
                    i2 = Integer.parseInt(str2);
                } else {
                    i2 = 100;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("teamId=");
                sb2.append(i);
                sb2.append(",pos=");
                sb2.append(i3);
                interfaceC309940ByfLIZ.Ma(i3, i2, StringBuilderCache.release(sb2), "", Integer.valueOf(i), this.applyType, null);
            }
        }
        String buttonType = C308500BwL.LIZLLL(i);
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        HashMap map = new HashMap();
        map.put("button_type", buttonType);
        C308500BwL.LJIIJ(map);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_grouppk_user_apply_page_click", map, IRoom.class, C274780Aj3.class);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        BehaviorSubject behaviorSubjectLJJIIJ;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtAl1;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe2;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value2;
        BehaviorSubject behaviorSubjectLJJIIJ2;
        Disposable disposableSubscribe3;
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        setCancelable(true);
        this.applyRedTeamBtn = findViewById(R.id.vtl);
        this.applyBlueTeamBtn = findViewById(R.id.b1m);
        View view = this.applyRedTeamBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 317)));
        }
        View view2 = this.applyBlueTeamBtn;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 318)));
        }
        if (this.room.isLiveTypeAudio()) {
            C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(Long.valueOf(this.room.getId()), null);
            if (c0c62LJIIIIZZ != null && (interfaceC1702406epLJJ = c0c62LJIIIIZZ.LJJ()) != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value2.LJJIIJ()) != null && (disposableSubscribe3 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 319), 154))) != null) {
                this.compositeDisposable.add(disposableSubscribe3);
            }
        } else {
            C0C62 c0c62LJIIIIZZ2 = C309360Bxj.LJIIIIZZ(Long.valueOf(this.room.getId()), null);
            if (c0c62LJIIIIZZ2 != null && (interfaceC1702406epLLIIZ = c0c62LJIIIIZZ2.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 320), 154))) != null) {
                this.compositeDisposable.add(disposableSubscribe);
            }
        }
        TeamFightContext.j.getClass();
        TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1162204ZtAl1 = teamFightContextLIZJ.al1()) != null && (observableOnValueChanged = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 321), 154))) != null) {
            this.compositeDisposable.add(disposableSubscribe2);
        }
        HashMap map = new HashMap();
        C308500BwL.LJIIJ(map);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_grouppk_user_apply_page_show", map, IRoom.class, C274780Aj3.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeamFightApplyDialog show pos=");
        sb.append(this.position);
        sb.append(" source=");
        sb.append(this.applySource);
        ALogger.w("TeamFight", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamFightApplyDialog(Context context, DataCenter dataCenter, int i, String str, LinkApplyType applyType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(applyType, "applyType");
        this.dataCenter = dataCenter;
        this.position = i;
        this.applySource = str;
        this.applyType = applyType;
        this.room = DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
        this.compositeDisposable = new CompositeDisposable();
    }
}
