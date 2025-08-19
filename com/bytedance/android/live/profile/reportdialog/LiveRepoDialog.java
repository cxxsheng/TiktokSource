package com.bytedance.android.live.profile.reportdialog;

import X.C076L;
import X.C0C7G;
import X.C0XNL;
import X.C1588110rJu;
import X.C1621630sBy;
import X.C1957407er;
import X.C1957607et;
import X.C21248617yr;
import X.C274780Aj3;
import X.InterfaceC1957507es;
import Y.AConsumerS269S0200000_3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.commonui.LIVE_PRIVACY_ROOM_UID_LOG_PREFIX;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profile.monitor.EndType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.monitor.TimeType;
import com.bytedance.android.live.room.api.report.IMiddlewareReportService;
import com.bytedance.android.live.room.api.userinfo.event.ReportConstant$BusinessSource;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.ReportPkParamLog;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class LiveRepoDialog extends LiveDialogFragment implements InterfaceC1957507es, View.OnClickListener {
    public static final String TAG = "LiveRepoDialog";
    public C076L commentReportModel;
    public UserProfileEvent event;
    public Activity mActivity;
    public boolean mIsFetchingReasons;
    public boolean mIsVertical;
    public boolean mIsViewValid;
    public C1957407er mPresenter;
    public String mReportSource;
    public String mReportType;
    public IRoom mRoom;
    public boolean mTargetIsAnchor;
    public String mTargetSecUid;
    public String mTargetUnionId;
    public String mTvTitle;
    public IBaseUser mUser;
    public String mUserId;
    public final String privacyUidReportKey;
    public String mFromSource = "";
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public ProfileMonitor profileMonitor = null;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_live_profile_reportdialog_LiveRepoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // X.InterfaceC1957507es
    public void onUserQueryFailed(Throwable th) {
    }

    public void hide() {
        dismiss();
    }

    public LiveRepoDialog() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIVE_PRIVACY_ROOM_UID_LOG_PREFIX.INSTANCE.getValue());
        sb.append("to_user_id");
        this.privacyUidReportKey = StringBuilderCache.release(sb);
        setNoTitleAndCancelOutside(true);
    }

    private void logForReportDialogShow() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_report_dialog_show", IRoom.class, new C274780Aj3(), LiveAdLog.inst(), ReportPkParamLog.generateFrom(C1588110rJu.LIZ()));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C1957407er c1957407er = this.mPresenter;
        if (c1957407er != null) {
            c1957407er.detachView();
        }
        this.mIsViewValid = false;
        this.compositeDisposable.clear();
        ProfileMonitor profileMonitor = this.profileMonitor;
        if (profileMonitor != null) {
            EndType endType = EndType.HideProfileWithReportDialog;
            profileMonitor.getClass();
            Intrinsics.checkNotNullParameter(endType, "endType");
            profileMonitor.LIZLLL = false;
            profileMonitor.LIZ(endType, "");
        }
        super.onDestroy();
    }

    private void queryUser() {
        String idString;
        IBaseUser iBaseUser;
        if (this.mRoom == null) {
            return;
        }
        if (TextUtils.isEmpty(this.mTargetSecUid)) {
            this.mTargetSecUid = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getSecUserId(this.mUserId);
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("target_uid", String.valueOf(this.mUserId));
        map.put("sec_target_uid", this.mTargetSecUid);
        if (this.mRoom.getOwner() != null) {
            idString = this.mRoom.getOwner().getIdString();
        } else {
            idString = "0";
        }
        map.put("anchor_id", idString);
        map.put("sec_anchor_id", ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getSecUserId(this.mRoom.getOwnerUserIdString()));
        map.put("packed_level", String.valueOf(2));
        map.put("current_room_id", String.valueOf(this.mRoom.getId()));
        map.put("request_from", "report");
        UserProfileEvent userProfileEvent = this.event;
        if (userProfileEvent != null && (iBaseUser = userProfileEvent.user) != null && !TextUtils.isEmpty(iBaseUser.getWebcastId())) {
            map.put("target_webcast_uid", this.event.user.getWebcastId());
        }
        map.put("target_display_role", String.valueOf(C1957607et.LIZ(this.event)));
        C1957407er c1957407er = this.mPresenter;
        if (c1957407er != null) {
            ProfileMonitor profileMonitor = this.profileMonitor;
            if (profileMonitor != null) {
                profileMonitor.LJIIIIZZ(TimeType.RequestStart);
            }
            ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().queryUserWithParamsMapExt(map).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS269S0200000_3(c1957407er, profileMonitor, 14), new AConsumerS269S0200000_3(c1957407er, profileMonitor, 15));
        }
    }

    public LiveRepoDialog setProfileMonitor(ProfileMonitor profileMonitor) {
        this.profileMonitor = profileMonitor;
        return this;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mIsViewValid = true;
        C1957407er c1957407er = this.mPresenter;
        if (c1957407er != null) {
            c1957407er.attachView(this);
        }
        setStyle(1, R.style.__res_0x7f120b78);
    }

    public void com_bytedance_android_live_profile_reportdialog_LiveRepoDialog__onClick$___twin___(View view) {
        if (view.getId() == R.id.tv_cancel) {
            dismiss();
        } else if (view.getId() == R.id._259_res_0x7f0abd1e) {
            if (this.mRoom != null && this.mActivity != null && this.mUser != null && this.event != null) {
                ((IMiddlewareReportService) ServiceManager.getService(IMiddlewareReportService.class)).reportWithUserProfileEvent(ReportConstant$BusinessSource.ReportAnonymityComment, this.mUser, this.mRoom, this.event);
                logForReportClicked(this.mFromSource, this.mUserId);
            } else {
                return;
            }
        }
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog = getDialog();
        if (dialog == null) {
            super.onActivityCreated(bundle);
            return;
        }
        super.onActivityCreated(bundle);
        Window window = dialog.getWindow();
        if (window != null) {
            if (PadConfigUtils.LIZJ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 8388693;
                window.setLayout(-1, -1);
                window.setAttributes(attributes);
            } else if (this.mIsVertical) {
                window.setLayout(-1, C1621630sBy.LJIL() - C1621630sBy.LJJII());
                window.setGravity(80);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
                int iLJIL = C1621630sBy.LJIL();
                WindowManager.LayoutParams attributes2 = window.getAttributes();
                attributes2.gravity = 8388693;
                window.setLayout(iLJIL, iLJIL);
                window.setAttributes(attributes2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 0, 65792);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public static void com_bytedance_android_live_profile_reportdialog_LiveRepoDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveRepoDialog liveRepoDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_live_profile_reportdialog_LiveRepoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveRepoDialog, view);
        } else {
            OperateMonitor.onClick(view, liveRepoDialog.getClass().getName());
            com_bytedance_android_live_profile_reportdialog_LiveRepoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveRepoDialog, view);
        }
    }

    @Override // X.InterfaceC1957507es
    public void onUserQuerySuccess(IBaseUser iBaseUser, boolean z) {
        if (!this.mIsViewValid) {
            return;
        }
        if (this.mRoom.getOwner() == null) {
            this.mTargetIsAnchor = false;
        } else {
            this.mTargetIsAnchor = Objects.equals(this.mRoom.getOwner().getIdString(), this.mUserId);
        }
        if (iBaseUser != null) {
            if (UserIdCompat.Companion.isValidUid(iBaseUser.getIdString())) {
                this.mUser = iBaseUser;
            }
        }
    }

    public static void com_bytedance_android_live_profile_reportdialog_LiveRepoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveRepoDialog liveRepoDialog, View view) {
        String simpleName;
        liveRepoDialog.com_bytedance_android_live_profile_reportdialog_LiveRepoDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveRepoDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.reportdialog.LiveRepoDialog", "com_bytedance_android_live_profile_reportdialog_LiveRepoDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        IBaseUser iBaseUser;
        super.onViewCreated(view, bundle);
        if (this.mRoom == null) {
            return;
        }
        logForReportDialogShow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._259_res_0x7f0abd1e), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_cancel), this);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        String str = this.mTvTitle;
        if (str != null && str.length() > 0) {
            textView.setText(this.mTvTitle);
        }
        UserProfileEvent userProfileEvent = this.event;
        if (userProfileEvent != null && (iBaseUser = userProfileEvent.user) != null && iBaseUser.isAnonymous()) {
            this.mUser = this.event.user;
            ALogger.i(TAG, "if the reported user is an anonymous user, there is no need to query once");
        } else {
            queryUser();
        }
    }

    private void logForReportClicked(String str, String str2) {
        boolean z;
        String str3;
        IBaseUser iBaseUser;
        if (!TextUtils.equals("personal_profile", str) && !TextUtils.equals("live_barrage", str)) {
            z = false;
        } else {
            z = true;
        }
        HashMap map = new HashMap();
        IMiddlewareReportService iMiddlewareReportService = (IMiddlewareReportService) ServiceManager.getService(IMiddlewareReportService.class);
        UserProfileEvent userProfileEvent = this.event;
        String str4 = "";
        if (userProfileEvent == null) {
            str3 = "";
        } else {
            str3 = userProfileEvent.mReportTypeForLog;
        }
        map.put("report_type", iMiddlewareReportService.getReportType(str, str3, z));
        IMiddlewareReportService iMiddlewareReportService2 = (IMiddlewareReportService) ServiceManager.getService(IMiddlewareReportService.class);
        UserProfileEvent userProfileEvent2 = this.event;
        if (userProfileEvent2 != null) {
            str4 = userProfileEvent2.mReportTypeForLog;
        }
        map.put("request_page", iMiddlewareReportService2.getRequestPage(str, str4));
        map.put("to_user_id", String.valueOf(str2));
        map.put("room_id", String.valueOf(this.mRoom.getId()));
        String str5 = ProfileManager.VERSION;
        map.put("livesdk_profile_hide_confirm", ProfileManager.VERSION);
        if (!this.mRoom.getHasCommerceGoods()) {
            str5 = "0";
        }
        map.put("is_sale", str5);
        if (this.mRoom.getRoomAuthStatus() != null && !this.mRoom.getRoomAuthStatus().isEnableUserCard() && (iBaseUser = this.mUser) != null && iBaseUser.getWebcastId() != null) {
            map.put(this.privacyUidReportKey, this.mUser.getWebcastId());
        }
        String strLIZ = C0C7G.LIZ(this.mRoom.getStreamType());
        if (TextUtils.isEmpty(strLIZ)) {
            if (this.mRoom.getStreamType() == LiveMode.MEDIA) {
                strLIZ = "media";
            } else if (this.mRoom.getStreamType() == LiveMode.OFFICIAL_ACTIVITY) {
                strLIZ = "official_activity";
            }
        }
        map.put("live_type", strLIZ);
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_user_report", map, IRoom.class, new C274780Aj3(), LiveAdLog.inst(), ReportPkParamLog.generateFrom(C1588110rJu.LIZ()));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3a86, viewGroup, false);
    }

    public static LiveRepoDialog getInstance(Context context, boolean z, String str, long j) {
        IRoom iRoom = (IRoom) C21248617yr.LIZLLL(IRoom.class);
        iRoom.setId(j);
        LiveRepoDialog liveRepoDialog = new LiveRepoDialog();
        liveRepoDialog.mUserId = str;
        liveRepoDialog.mRoom = iRoom;
        liveRepoDialog.mPresenter = new C1957407er();
        liveRepoDialog.mActivity = (Activity) context;
        liveRepoDialog.mIsVertical = z;
        return liveRepoDialog;
    }

    public static LiveRepoDialog getInstance(Context context, boolean z, IRoom iRoom, UserProfileEvent userProfileEvent, String str) {
        String idString;
        if (userProfileEvent == null) {
            userProfileEvent = new UserProfileEvent("0");
        }
        IBaseUser iBaseUser = userProfileEvent.user;
        if (iBaseUser == null) {
            idString = String.valueOf(userProfileEvent.getUserIdStr());
        } else {
            idString = iBaseUser.getIdString();
        }
        LiveRepoDialog liveRepoDialog = new LiveRepoDialog();
        liveRepoDialog.mUserId = idString;
        liveRepoDialog.mTargetSecUid = userProfileEvent.secUserId;
        liveRepoDialog.mTargetUnionId = userProfileEvent.unionId;
        liveRepoDialog.mRoom = iRoom;
        liveRepoDialog.mPresenter = new C1957407er();
        liveRepoDialog.mFromSource = userProfileEvent.mSource;
        liveRepoDialog.mActivity = (Activity) context;
        liveRepoDialog.commentReportModel = userProfileEvent.mCommentReportModel;
        liveRepoDialog.mReportSource = userProfileEvent.mReportSource;
        liveRepoDialog.mReportType = userProfileEvent.mReportTypeForLog;
        liveRepoDialog.mIsVertical = z;
        liveRepoDialog.event = userProfileEvent;
        liveRepoDialog.mTvTitle = str;
        return liveRepoDialog;
    }

    public static LiveRepoDialog getInstance(Context context, boolean z, IRoom iRoom, IBaseUser iBaseUser, UserProfileEvent userProfileEvent, String str) {
        return getInstance(context, z, iRoom, userProfileEvent, str);
    }

    public static void showCommentReportDialog(ProfileMonitor profileMonitor, FragmentActivity fragmentActivity, boolean z, IRoom iRoom, UserProfileEvent userProfileEvent, String str) {
        if (fragmentActivity == null) {
            return;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        String str2 = TAG;
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(str2);
        if (fragmentFindFragmentByTag == null) {
            LiveRepoDialog liveRepoDialog = getInstance(fragmentActivity, z, iRoom, userProfileEvent, str);
            liveRepoDialog.setProfileMonitor(profileMonitor);
            liveRepoDialog.show(fragmentActivity.getSupportFragmentManager(), str2);
            return;
        }
        LiveRepoDialog liveRepoDialog2 = (LiveRepoDialog) fragmentFindFragmentByTag;
        liveRepoDialog2.setProfileMonitor(profileMonitor);
        if (liveRepoDialog2.getDialog() != null && liveRepoDialog2.getDialog().isShowing() && !liveRepoDialog2.isRemoving()) {
            return;
        }
        liveRepoDialog2.show(fragmentActivity.getSupportFragmentManager(), str2);
    }
}
