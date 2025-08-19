package com.bytedance.android.live.liveinteract.revenue.fight.dialog;

import X.C05F3;
import X.C0C62;
import X.C0CCE;
import X.C297630Beo;
import X.C306630BtK;
import X.C308500BwL;
import X.C308510BwM;
import X.C309360Bxj;
import X.C313120C9b;
import X.C313420CAf;
import X.C313810CBs;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC297550Beg;
import X.InterfaceC309910Byc;
import X.InterfaceC312270C5u;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.LinkCommonBottomDialog;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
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
public final class TeamFightInviteDialog extends LinkCommonBottomDialog {
    public TextView blueTeamBtn;
    public final CompositeDisposable compositeDisposable;
    public final C313120C9b inviteParams;
    public TextView redTeamBtn;
    public final IRoom room;
    public final IBaseUser user;
    public HSImageView userAvatar;
    public TextView userName;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        if (C308510BwM.LJ()) {
            return R.layout.__res_0x7f0d39ca;
        }
        return R.layout.__res_0x7f0d39cb;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.compositeDisposable.dispose();
    }

    public final void inviteUser(int i) {
        String idString = this.user.getIdString();
        String buttonType = C308500BwL.LIZLLL(i);
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        HashMap map = new HashMap();
        map.put("to_user_id", String.valueOf(idString));
        map.put("button_type", buttonType);
        C308500BwL.LJIIJ(map);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIIIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_grouppk_invite_page_click", map, IRoom.class);
        if (this.room.isLiveTypeAudio()) {
            IVoiceChatAdminService.Companion.getClass();
            IVoiceChatAdminService iVoiceChatAdminServiceLIZ = C313810CBs.LIZ();
            if (iVoiceChatAdminServiceLIZ != null) {
                C313120C9b c313120C9b = this.inviteParams;
                c313120C9b.LJ = i;
                iVoiceChatAdminServiceLIZ.invite(c313120C9b);
                return;
            }
            return;
        }
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null) {
            C313120C9b c313120C9b2 = this.inviteParams;
            c313120C9b2.LJ = i;
            interfaceC309910BycLIZ.invite(c313120C9b2);
            return;
        }
        InterfaceC297550Beg.U3.getClass();
        InterfaceC297550Beg interfaceC297550BegLIZ = C297630Beo.LIZ();
        if (interfaceC297550BegLIZ == null) {
            return;
        }
        C313120C9b c313120C9b3 = this.inviteParams;
        c313120C9b3.LJ = i;
        interfaceC297550BegLIZ.invite(c313120C9b3);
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
        this.userAvatar = (HSImageView) findViewById(R.id.avatar_iv);
        this.userName = (TextView) findViewById(R.id._32p_res_0x7f0ac2e2);
        this.redTeamBtn = (TextView) findViewById(R.id.vtn);
        this.blueTeamBtn = (TextView) findViewById(R.id.b1o);
        ImageUtil.LJIIL(this.userAvatar, this.user.getAvatarMedium());
        TextView textView = this.userName;
        if (textView != null) {
            textView.setText(this.user.getNickName());
        }
        TextView textView2 = this.redTeamBtn;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 322)));
        }
        TextView textView3 = this.blueTeamBtn;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 323)));
        }
        if (this.room.isLiveTypeAudio()) {
            C0C62 c0c62LJIIIIZZ = C309360Bxj.LJIIIIZZ(Long.valueOf(this.room.getId()), null);
            if (c0c62LJIIIIZZ != null && (interfaceC1702406epLJJ = c0c62LJIIIIZZ.LJJ()) != null && (value2 = interfaceC1702406epLJJ.getValue()) != null && (behaviorSubjectLJJIIJ2 = value2.LJJIIJ()) != null && (disposableSubscribe3 = behaviorSubjectLJJIIJ2.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 324), 155))) != null) {
                this.compositeDisposable.add(disposableSubscribe3);
            }
        } else {
            C0C62 c0c62LJIIIIZZ2 = C309360Bxj.LJIIIIZZ(Long.valueOf(this.room.getId()), null);
            if (c0c62LJIIIIZZ2 != null && (interfaceC1702406epLLIIZ = c0c62LJIIIIZZ2.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (behaviorSubjectLJJIIJ = value.LJJIIJ()) != null && (disposableSubscribe = behaviorSubjectLJJIIJ.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 325), 155))) != null) {
                this.compositeDisposable.add(disposableSubscribe);
            }
        }
        TeamFightContext.j.getClass();
        TeamFightContext teamFightContextLIZJ = C306630BtK.LIZJ();
        if (teamFightContextLIZJ != null && (interfaceC1162204ZtAl1 = teamFightContextLIZJ.al1()) != null && (observableOnValueChanged = interfaceC1162204ZtAl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 326), 155))) != null) {
            this.compositeDisposable.add(disposableSubscribe2);
        }
        String idString = this.user.getIdString();
        HashMap map = new HashMap();
        map.put("to_user_id", String.valueOf(idString));
        C308500BwL.LJIIJ(map);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIIIZ(map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_grouppk_invite_page_show", map, IRoom.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeamFightInviteDialog show ");
        sb.append(this.inviteParams);
        ALogger.w("TeamFight", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamFightInviteDialog(Context context, C313120C9b inviteParams) {
        super(context, R.style.__res_0x7f120b78);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inviteParams, "inviteParams");
        this.inviteParams = inviteParams;
        IRoom iRoom = inviteParams.LIZ;
        Intrinsics.checkNotNullExpressionValue(iRoom, "getRoom(...)");
        this.room = iRoom;
        IBaseUser iBaseUser = inviteParams.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(iBaseUser, "getUser(...)");
        this.user = iBaseUser;
        this.compositeDisposable = new CompositeDisposable();
    }
}
