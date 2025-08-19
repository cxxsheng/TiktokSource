package com.bytedance.android.live.liveinteract.interact.audience.dialog;

import X.C05F3;
import X.C0CB7;
import X.C294890BaO;
import X.C306940Btp;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.room.api.report.IMiddlewareReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class InteractAudienceAnchorKickOutDialog extends CommonBottomDialog {
    public final long expectLeaveTime;
    public final boolean isAnchor;
    public IBaseUser user;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39b7;
    }

    public final IBaseUser getUser() {
        return this.user;
    }

    public final boolean isAnchor() {
        return this.isAnchor;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
    }

    public final void showReport() {
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        IMiddlewareReportService iMiddlewareReportService = (IMiddlewareReportService) ServiceManager.LJIIJ(IMiddlewareReportService.class);
        ReportConstant$BusinessSource reportConstant$BusinessSource = ReportConstant$BusinessSource.NewProfile;
        IBaseUser iBaseUser = this.user;
        UserProfileEvent userProfileEvent = new UserProfileEvent(iBaseUser);
        userProfileEvent.setClickUserPosition("pk_linked_audience");
        userProfileEvent.setReportSource("audience_audio");
        userProfileEvent.setReportType("data_card_linked_audience");
        iMiddlewareReportService.reportWithUserProfileEvent(reportConstant$BusinessSource, iBaseUser, value, userProfileEvent);
    }

    public final void setUser(IBaseUser iBaseUser) {
        Intrinsics.checkNotNullParameter(iBaseUser, "<set-?>");
        this.user = iBaseUser;
    }

    public final void showAdminExceptionToast(TalkRoomOperate talkRoomOperate) {
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
            ToastUtil.centerToast(R.string.__res_0x7f118dff);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f1199f6);
        }
        C0CB7.LJLLLL(talkRoomOperate);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.uva), new ACListenerS41S0100000_3(this, 60));
        if (C294890BaO.LJIIIIZZ() && this.isAnchor && this.expectLeaveTime > 0) {
            findViewById(R.id._5e_res_0x7f0a053d).setVisibility(0);
            C306940Btp.LIZIZ(this.user.getIdString());
        } else {
            findViewById(R.id._5e_res_0x7f0a053d).setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._5e_res_0x7f0a053d), C05F3.LIZ(500L, new ALambdaS887S0100000_3(this, 84)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.f7l), new ACListenerS41S0100000_3(this, 61));
        View viewFindViewById = findViewById(R.id.v2z);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 372));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 373));
        if (this.user.isAnonymous()) {
            View viewFindViewById2 = findViewById(R.id.uva);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
            }
            View viewFindViewById3 = findViewById(R.id.v2z);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setVisibility(0);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractAudienceAnchorKickOutDialog(Context context, boolean z, IBaseUser user, long j) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        this.isAnchor = z;
        this.user = user;
        this.expectLeaveTime = j;
    }
}
