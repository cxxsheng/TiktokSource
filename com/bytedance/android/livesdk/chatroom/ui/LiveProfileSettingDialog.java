package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import X.C1621630sBy;
import X.C1746806lz;
import X.C1747006m1;
import X.C1747206m3;
import X.C1747406m5;
import X.InterfaceC1746906m0;
import X.InterfaceC1747106m2;
import Y.ARunnableS342S0100000_3;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.FansClubData;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class LiveProfileSettingDialog extends LiveDialogFragment implements InterfaceC1747106m2, View.OnClickListener {
    public static final String TAG = "LiveProfileSettingDialog";
    public List<C1747406m5> fansClubMedals;
    public C1747206m3 mAdapter;
    public InterfaceC1746906m0 mCallback = new C1746806lz(this);
    public DataCenter mDataCenter;
    public RecyclerView mFansClubContainer;
    public boolean mIsVertical;
    public boolean mIsViewValid;
    public FansClubData mLastFansClub;
    public View mRootView;
    public TextView mSaveTv;
    public C1747406m5 mSelectedFansClub;
    public C1747006m1 mSettingPresenter;
    public IUser mUser;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_chatroom_ui_LiveProfileSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public LiveProfileSettingDialog() {
        setNoTitleAndCancelOutside(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.mIsViewValid = false;
        this.mSettingPresenter.detachView();
    }

    @Override // X.InterfaceC1747106m2
    public void onSetPreferSuccess() {
        if (!this.mIsViewValid) {
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11ae7c);
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1() {
        if (!this.mIsViewValid) {
            return;
        }
        int iLJIL = C1621630sBy.LJIL();
        ViewGroup.LayoutParams layoutParams = this.mRootView.getLayoutParams();
        layoutParams.width = iLJIL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.mRootView, layoutParams);
        this.mRootView.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(C1747406m5 c1747406m5) {
        this.mSelectedFansClub = c1747406m5;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (this.mIsVertical) {
            i = R.style.__res_0x7f120b78;
        } else {
            i = R.style.__res_0x7f120b7d;
        }
        setStyle(1, i);
        this.mIsViewValid = true;
        C1747006m1 c1747006m1 = new C1747006m1();
        this.mSettingPresenter = c1747006m1;
        c1747006m1.attachView(this);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_show_user_profile", new UserProfileEvent(this.mUser));
        }
    }

    @Override // X.InterfaceC1747106m2
    public void onSetPreferFailed(Throwable th) {
        if (this.mIsViewValid) {
            if (th instanceof ApiServerException) {
                ToastUtil.centerToast(((ApiServerException) th).getPrompt());
            } else {
                ExceptionUtils.handleException(getContext(), th);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog = getDialog();
        super.onActivityCreated(bundle);
        Window window = dialog.getWindow();
        if (window != null) {
            if (!this.mIsVertical) {
                window.setGravity(8388613);
                window.setLayout(-2, -1);
                window.setBackgroundDrawable(new ColorDrawable(0));
            } else {
                window.setGravity(80);
                window.setLayout(-1, -2);
                window.setBackgroundDrawable(new ColorDrawable(0));
            }
        }
    }

    public void com_bytedance_android_livesdk_chatroom_ui_LiveProfileSettingDialog__onClick$___twin___(View view) {
        if (view.getId() == R.id.ws2) {
            FansClubData fansClubData = this.mLastFansClub;
            if (fansClubData == null) {
                C1747406m5 c1747406m5 = this.mSelectedFansClub;
                if (c1747406m5 != null) {
                    this.mSettingPresenter.LJJJJL(String.valueOf(c1747406m5.LIZ().getIdStr()));
                    return;
                }
            } else if (this.mSelectedFansClub == null) {
                this.mSettingPresenter.LJJJJL("");
                return;
            } else if (this.mSelectedFansClub != null && !TextUtils.isEmpty(fansClubData.clubName) && !this.mLastFansClub.clubName.equals(this.mSelectedFansClub.LIZIZ().LIZIZ())) {
                this.mSettingPresenter.LJJJJL(String.valueOf(this.mSelectedFansClub.LIZ().getIdStr()));
                return;
            }
            onSetPreferSuccess();
        }
    }

    public void setFansClubList(List<C1747406m5> list, FansClubData fansClubData) {
        this.fansClubMedals = list;
        this.mLastFansClub = fansClubData;
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LiveProfileSettingDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveProfileSettingDialog liveProfileSettingDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_chatroom_ui_LiveProfileSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveProfileSettingDialog, view);
        } else {
            OperateMonitor.onClick(view, liveProfileSettingDialog.getClass().getName());
            com_bytedance_android_livesdk_chatroom_ui_LiveProfileSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveProfileSettingDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_ui_LiveProfileSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveProfileSettingDialog liveProfileSettingDialog, View view) {
        String simpleName;
        liveProfileSettingDialog.com_bytedance_android_livesdk_chatroom_ui_LiveProfileSettingDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveProfileSettingDialog.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LiveProfileSettingDialog", "com_bytedance_android_livesdk_chatroom_ui_LiveProfileSettingDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ws2);
        this.mSaveTv = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_1_res_0x7f0a3961);
        this.mFansClubContainer = recyclerView;
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        C1747206m3 c1747206m3 = new C1747206m3(this.fansClubMedals, this.mLastFansClub, this.mCallback);
        this.mAdapter = c1747206m3;
        this.mFansClubContainer.setAdapter(c1747206m3);
        if (!this.mIsVertical) {
            TimonTransmit.android_view_View_post(this.mRootView, new ARunnableS342S0100000_3(this, 22));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d3bd2, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static final LiveProfileSettingDialog instance(IUser iUser, boolean z, DataCenter dataCenter, List<C1747406m5> list, FansClubData fansClubData) {
        LiveProfileSettingDialog liveProfileSettingDialog = new LiveProfileSettingDialog();
        liveProfileSettingDialog.mUser = iUser;
        liveProfileSettingDialog.mIsVertical = z;
        liveProfileSettingDialog.fansClubMedals = list;
        liveProfileSettingDialog.mLastFansClub = fansClubData;
        liveProfileSettingDialog.mDataCenter = dataCenter;
        return liveProfileSettingDialog;
    }
}
