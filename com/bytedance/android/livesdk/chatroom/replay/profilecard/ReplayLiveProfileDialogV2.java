package com.bytedance.android.livesdk.chatroom.replay.profilecard;

import X.AnonymousClass0701;
import X.C070G;
import X.C070N;
import X.C070Q;
import X.C070R;
import X.C070S;
import X.C070Z;
import X.C0XNL;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1696306dq;
import X.C1704406f9;
import X.C1706506fU;
import X.C1708206fl;
import X.C1721806hx;
import X.C1724606iP;
import X.C1737506kU;
import X.C1741306l6;
import X.C18341070e;
import X.C2308711FIk;
import X.C2397161Ilz;
import X.C847640X6x;
import X.C921803cD;
import X.C936910aNa;
import X.C945080aal;
import X.InterfaceC1627506Is;
import X.InterfaceC18337070a;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.replay.profilecard.ReplayLiveProfileDialogV2;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.DebouncingOnClickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ReplayLiveProfileDialogV2 extends LiveDialogFragment implements C070Q, View.OnClickListener {
    public C070Z anonymousFragment;
    public C070G event;
    public String followPostion;
    public boolean hasMonitorQueryFail;
    public Activity mActivity;
    public boolean mAnonymousIsSilence;
    public HSImageView mAvatarBorderView;
    public HSImageView mAvatarView;
    public View mAvatarWhiteBorder;
    public String mClickUserPosition;
    public DataCenter mDataCenter;
    public View mDebugView;
    public C070S mDetailFragment;
    public InterfaceC18337070a mDismissListener;
    public String mEnterLiveSource;
    public Episode mEpisode;
    public String mInteractLogLabel;
    public boolean mIsViewValid;
    public ViewGroup mLoadingView;
    public TextView mManageView;
    public C070R mPresenter;
    public ImageView mProfileFullBackgroundColorView;
    public HSImageView mProfileFullBackgroundImageView;
    public View mProfileHead;
    public View mProfileHeaderView;
    public View mProgressView;
    public HSImageView mReportIcon;
    public String mReportSource;
    public TextView mReportText;
    public String mReportType;
    public View mReportView;
    public View mRetryView;
    public View mRootView;
    public boolean mSelfIsAnchor;
    public View mSilentDivider;
    public TextView mSlientView;
    public boolean mTargetIsAnchor;
    public boolean mTargetIsSelf;
    public String mTargetSecUid;
    public IBaseUser mUser;
    public String mUserId;
    public ReplayDataContext mVSDataContext;
    public C070N vsLogHelper;
    public String mFromSource = "";
    public final CompositeDisposable compositeDisposable = new CompositeDisposable();
    public long pageStartTime = 0;
    public String mUriString = "";

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_chatroom_replay_profilecard_ReplayLiveProfileDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public void setOnDismissListener(InterfaceC18337070a interfaceC18337070a) {
    }

    @Override // X.C070Q
    public void hide() {
        dismiss();
    }

    private void showLoadingView() {
        this.mProfileHead.setVisibility(8);
        this.mLoadingView.setVisibility(0);
    }

    public ReplayLiveProfileDialogV2() {
        setNoTitleAndCancelOutside(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        C070R c070r = this.mPresenter;
        if (c070r != null) {
            c070r.detachView();
        }
        this.mIsViewValid = false;
        this.compositeDisposable.clear();
        super.onDestroy();
    }

    private void initProfileView() {
        if (this.mEpisode != null && this.mUser != null) {
            this.mLoadingView.setVisibility(4);
            this.mProgressView.setVisibility(4);
            LiveAccessibilityHelper.LIZIZ(this.mAvatarView, this.mUser.getNickName(), false);
            TimonTransmit.android_view_View_post(this.mLoadingView, new Runnable() { // from class: X.070M
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.mProfileHead.setVisibility(0);
                    ReplayLiveProfileDialogV2 replayLiveProfileDialogV2 = this.a;
                    ImageLoader.LJFF(replayLiveProfileDialogV2.mAvatarView, replayLiveProfileDialogV2.mUser.getAvatarThumb());
                    ReplayLiveProfileDialogV2 replayLiveProfileDialogV22 = this.a;
                    if (replayLiveProfileDialogV22.mActivity != null && OrientationUtils.LJIIIIZZ(replayLiveProfileDialogV22.getActivity())) {
                        this.a.mAvatarView.setBackgroundResource(0);
                        this.a.mAvatarBorderView.setVisibility(0);
                    } else {
                        View view = this.a.mAvatarWhiteBorder;
                        if (view != null) {
                            view.setVisibility(0);
                            this.a.mAvatarWhiteBorder.setVisibility(0);
                        }
                    }
                    this.a.updateManagerView();
                    ReplayLiveProfileDialogV2 replayLiveProfileDialogV23 = this.a;
                    replayLiveProfileDialogV23.mAvatarView.setTag(R.id.avatar, replayLiveProfileDialogV23.mUser);
                    if (this.a.mEpisode.getOwner() == null) {
                        this.a.mTargetIsAnchor = false;
                    } else {
                        ReplayLiveProfileDialogV2 replayLiveProfileDialogV24 = this.a;
                        replayLiveProfileDialogV24.mTargetIsAnchor = TextUtils.equals(replayLiveProfileDialogV24.mEpisode.getOwner().getIdString(), this.a.mUserId);
                    }
                    ReplayLiveProfileDialogV2 replayLiveProfileDialogV25 = this.a;
                    C070S c070s = replayLiveProfileDialogV25.mDetailFragment;
                    if (c070s != null) {
                        c070s.uV(replayLiveProfileDialogV25.mUser);
                    } else if (replayLiveProfileDialogV25.mUser.getAdversaryUserStatus() == 3) {
                        ReplayLiveProfileDialogV2 replayLiveProfileDialogV26 = this.a;
                        replayLiveProfileDialogV26.anonymousFragment.LIZ(replayLiveProfileDialogV26.mUser);
                    }
                    if (this.a.mUser.getPersonalCard() != null) {
                        ReplayLiveProfileDialogV2 replayLiveProfileDialogV27 = this.a;
                        replayLiveProfileDialogV27.showPersonalCard(replayLiveProfileDialogV27.mUser.getPersonalCard());
                    }
                    this.a.mDebugView.setVisibility(8);
                }
            });
        }
    }

    private void updatePersonalCardView() {
        ViewGroup.LayoutParams layoutParams;
        HSImageView hSImageView = this.mProfileFullBackgroundImageView;
        int iLIZJ = C1621630sBy.LIZJ(106.0f);
        if (hSImageView != null && (layoutParams = hSImageView.getLayoutParams()) != null && (layoutParams.width != -3 || layoutParams.height != iLIZJ)) {
            if (iLIZJ != -3) {
                layoutParams.height = iLIZJ;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
        }
        C921803cD.LIZ(this.mProfileFullBackgroundImageView, C1621630sBy.LIZJ(25.0f));
        this.mProfileFullBackgroundImageView.setVisibility(0);
        GenericDraweeHierarchy hierarchy = this.mProfileFullBackgroundImageView.getHierarchy();
        hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
        this.mProfileFullBackgroundImageView.setHierarchy(hierarchy);
        C921803cD.LIZ(this.mProfileFullBackgroundColorView, C1621630sBy.LIZJ(75.0f));
        this.mProfileFullBackgroundColorView.setVisibility(0);
        this.mProfileFullBackgroundColorView.setBackgroundColor(-1);
        View view = this.mProfileHeaderView;
        if (view != null) {
            view.setBackgroundColor(0);
        }
    }

    private void queryUser() {
        String idString;
        if (this.mEpisode == null) {
            return;
        }
        if (TextUtils.isEmpty(this.mTargetSecUid)) {
            this.mTargetSecUid = C1696306dq.LIZ().getSecUserId(this.mUserId);
        }
        HashMap map = new HashMap();
        map.put("target_uid", String.valueOf(this.mUserId));
        map.put("sec_target_uid", this.mTargetSecUid);
        map.put("packed_level", String.valueOf(C1696306dq.LIZ().LJIIJ()));
        map.put("current_room_id", String.valueOf(this.mEpisode.getIdExt()));
        map.put("request_from", "profile_card");
        if (this.mEpisode.getOwner() != null) {
            idString = this.mEpisode.getOwner().getIdString();
        } else {
            idString = "0";
        }
        map.put("anchor_id", idString);
        map.put("sec_anchor_id", C1696306dq.LIZ().getSecUserId(this.mEpisode.getOwner().getIdString()));
        C070R c070r = this.mPresenter;
        if (c070r != null) {
            C1696306dq.LIZ().LJFF(map, this.mUserId, Long.valueOf(this.mEpisode.getId()), idString).compose(new C2397161Ilz(C1706506fU.LIZ().LJIJ(), new HashMap(map))).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(c070r, 649), new AConsumerS91S0100000_3(c070r, 650));
        }
    }

    public void updateManagerView() {
        int i;
        int i2;
        if (!this.mUser.isVcdContentAuthorized()) {
            this.mManageView.setVisibility(8);
            if (this.mSelfIsAnchor) {
                TextView textView = this.mSlientView;
                if (this.mTargetIsSelf) {
                    i = 8;
                } else {
                    i = 0;
                }
                textView.setVisibility(i);
                if (this.mSlientView.getVisibility() == 0) {
                    this.mSilentDivider.setVisibility(0);
                }
                TextView textView2 = this.mSlientView;
                if (this.mAnonymousIsSilence) {
                    i2 = R.string.__res_0x7f11ad80;
                } else {
                    i2 = R.string.__res_0x7f11ad7f;
                }
                textView2.setText(C1621630sBy.LJJIII(i2));
            }
            if (!AnonymousClass0701.LJIJ().LJFF()) {
                this.mReportView.setVisibility(8);
                return;
            }
            AnonymousClass0701.LJIJ().LIZIZ(this.mReportIcon, this.mReportText);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mReportView, new DebouncingOnClickListener() { // from class: X.070O
                @Override // com.bytedance.android.uicomponent.DebouncingOnClickListener
                public final void LIZ(View view) {
                    C070K c070kLJFF = C1704906fE.LJFF();
                    ReplayLiveProfileDialogV2 replayLiveProfileDialogV2 = this.d;
                    Episode episode = replayLiveProfileDialogV2.mEpisode;
                    Activity activity = replayLiveProfileDialogV2.mActivity;
                    String str = replayLiveProfileDialogV2.mUserId;
                    boolean z = replayLiveProfileDialogV2.mTargetIsAnchor;
                    C070G c070g = replayLiveProfileDialogV2.event;
                    IBaseUser iBaseUser = replayLiveProfileDialogV2.mUser;
                    replayLiveProfileDialogV2.isVertical();
                    if (c070kLJFF.LIZIZ(episode, activity, str, z, c070g, iBaseUser, this.d.mDataCenter)) {
                        this.d.dismiss();
                    }
                }
            });
            logForReportShow(this.mFromSource, this.mReportType);
            return;
        }
        if (this.mTargetIsSelf) {
            this.mReportView.setVisibility(8);
        } else {
            this.mReportView.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mReportView, new DebouncingOnClickListener() { // from class: X.070P
                @Override // com.bytedance.android.uicomponent.DebouncingOnClickListener
                public final void LIZ(View view) {
                    C070K c070kLJFF = C1704906fE.LJFF();
                    ReplayLiveProfileDialogV2 replayLiveProfileDialogV2 = this.d;
                    Episode episode = replayLiveProfileDialogV2.mEpisode;
                    Activity activity = replayLiveProfileDialogV2.mActivity;
                    String str = replayLiveProfileDialogV2.mUserId;
                    boolean z = replayLiveProfileDialogV2.mTargetIsAnchor;
                    C070G c070g = replayLiveProfileDialogV2.event;
                    IBaseUser iBaseUser = replayLiveProfileDialogV2.mUser;
                    replayLiveProfileDialogV2.isVertical();
                    if (c070kLJFF.LIZIZ(episode, activity, str, z, c070g, iBaseUser, this.d.mDataCenter)) {
                        this.d.dismiss();
                    }
                }
            });
            logForReportShow(this.mFromSource, this.mReportType);
        }
        if (AnonymousClass0701.LJIJ().LIZJ()) {
            if (!AnonymousClass0701.LJIJ().LJII()) {
                this.mReportView.setVisibility(8);
            }
            AnonymousClass0701.LJIJ().LIZIZ(this.mReportIcon, this.mReportText);
        }
    }

    public void setDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
        ReplayDataContext.Q.getClass();
        this.mVSDataContext = C1704406f9.LIZIZ(dataCenter);
    }

    public void setEnterLiveSource(String str) {
        this.mEnterLiveSource = str;
        C070S c070s = this.mDetailFragment;
        if (c070s != null) {
            c070s.getClass();
        }
    }

    public void setInteractLogLabel(String str) {
        this.mInteractLogLabel = str;
        C070S c070s = this.mDetailFragment;
        if (c070s != null) {
            c070s.getClass();
        }
    }

    private void buildFragment(Fragment fragment) {
        if (fragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.ux5, fragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showPersonalCard$0(Bitmap bitmap) {
        if (bitmap != null && this.mIsViewValid) {
            this.mProfileFullBackgroundImageView.setBackgroundDrawable(new BitmapDrawable(bitmap));
            updatePersonalCardView();
        }
    }

    public void logEnterPersonalDetail(String str) {
        HashMap map = new HashMap();
        map.put("to_user_id", String.valueOf(str));
        map.put("vs_enter_user_profile_page_positioin", "head");
        this.vsLogHelper.LIZ(map);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) throws JSONException {
        super.onDismiss(dialogInterface);
        if (this.mDetailFragment == null && this.anonymousFragment == null && !this.hasMonitorQueryFail) {
            HashMap map = new HashMap();
            map.put("type", "native");
            C936910aNa.LJIIIZ(0, "ttlive_vs_profile_dismiss_while_loading", SystemClock.uptimeMillis() - this.pageStartTime, map);
        }
    }

    public void showPersonalCard(IImageModel iImageModel) {
        if (iImageModel != null && this.mProfileHeaderView != null && this.mProfileFullBackgroundImageView != null && this.mProfileFullBackgroundColorView != null) {
            Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(this, 648), new AConsumerS174S0000000_3(30));
        }
    }

    private void jump(IBaseUser iBaseUser) {
        if (this.mEpisode == null) {
            return;
        }
        HashMap map = new HashMap(1);
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            map.put("log_enter_live_source", dataCenter.get("log_enter_live_source"));
        } else {
            map.put("log_enter_live_source", this.mFromSource);
        }
        map.put("sec_user_id", iBaseUser.getSecUid());
        logEnterPersonalDetail(iBaseUser.getIdString());
        C1724606iP.LIZ().LIZ(getContext(), iBaseUser.getIdString(), map);
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws JSONException {
        int i;
        super.onCreate(bundle);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "native");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pro80.rep57", "oc", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C936910aNa.LJIIIIZZ("ttlive_vs_profile_create", 0, jSONObject);
        this.pageStartTime = SystemClock.uptimeMillis();
        if (isVertical()) {
            i = R.style.__res_0x7f120b78;
        } else {
            i = R.style.__res_0x7f120b7d;
        }
        setStyle(1, i);
        this.mIsViewValid = true;
        C070R c070r = this.mPresenter;
        if (c070r != null) {
            c070r.attachView(this);
        }
    }

    @Override // X.C070Q
    public void onUserQueryFailed(Throwable th) {
        if (!this.mIsViewValid) {
            return;
        }
        if (!this.hasMonitorQueryFail) {
            this.hasMonitorQueryFail = true;
            HashMap map = new HashMap();
            map.put("type", "native");
            C936910aNa.LJII("ttlive_profile_first_screen_fail", 0, map);
        }
        if (this.mRetryView.getVisibility() == 8) {
            if ((this.mRetryView instanceof TextView) && (th instanceof ApiServerException)) {
                ApiServerException apiServerException = (ApiServerException) th;
                if (!StringUtils.isEmpty(apiServerException.getPrompt())) {
                    ((TextView) this.mRetryView).setText(apiServerException.getPrompt());
                }
            }
            this.mProgressView.setVisibility(8);
            this.mRetryView.setVisibility(0);
            return;
        }
        if (th instanceof ApiServerException) {
            C1741306l6.LIZIZ(((ApiServerException) th).getPrompt(), 0);
        } else {
            C1741306l6.LIZ(R.string.__res_0x7f11adb6);
        }
    }

    private void setFragment(int i) {
        if (i == 100) {
            if (this.event != null) {
                HashMap map = new HashMap();
                map.put("to_comment_category", this.event.LJII);
                map.put("is_from_at_user_nickname", String.valueOf(this.event.LJIIIIZZ));
                map.put("to_discussion_board_comment_id", this.event.LJIIIZ);
                map.put("vs_profile_card_position", this.vsLogHelper.LIZIZ);
                this.vsLogHelper.LIZLLL = map;
            }
            Activity activity = this.mActivity;
            IBaseUser iBaseUser = this.mUser;
            Episode episode = this.mEpisode;
            boolean zIsVertical = isVertical();
            C070R c070r = this.mPresenter;
            DataCenter dataCenter = this.mDataCenter;
            long j = this.pageStartTime;
            String str = this.mClickUserPosition;
            C070N c070n = this.vsLogHelper;
            C070S c070s = new C070S();
            c070s.H = iBaseUser;
            if (iBaseUser != null) {
                c070s.K = iBaseUser.getIdString();
            }
            c070s.L = episode;
            c070s.M = zIsVertical;
            c070s.N = c070r;
            c070s.q = activity;
            c070s.r = dataCenter;
            c070s.Q = j;
            c070s.R = str;
            c070s.S = c070n;
            this.mDetailFragment = c070s;
            this.mDetailFragment.getClass();
            C070R c070r2 = this.mPresenter;
            if (c070r2 != null) {
                c070r2.b = this.mDetailFragment;
            }
            buildFragment(this.mDetailFragment);
            return;
        }
        if (i != 101) {
            return;
        }
        C18341070e c18341070eLIZ = AnonymousClass0701.LJIILLIIL().LIZ(this.mActivity, this.mUser.getNickName(), this.mUser.getSignature(), this.mUser, this.pageStartTime, isVertical());
        this.anonymousFragment = c18341070eLIZ;
        buildFragment(c18341070eLIZ.LIZIZ());
    }

    public void com_bytedance_android_livesdk_chatroom_replay_profilecard_ReplayLiveProfileDialogV2__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id.avatar) {
            if (C2308711FIk.LIZ && !this.mUser.isVcdContentAuthorized()) {
                AnonymousClass0701.LJIILLIIL().LIZIZ(this.mUser, this.mSelfIsAnchor);
                return;
            } else {
                if (!(view.getTag(R.id.avatar) instanceof IBaseUser) || this.mSelfIsAnchor) {
                    return;
                }
                jump((IBaseUser) view.getTag(R.id.avatar));
                dismiss();
                return;
            }
        }
        if (id == R.id.r2x) {
            this.mProgressView.setVisibility(0);
            this.mRetryView.setVisibility(8);
            queryUser();
            HashMap map = new HashMap();
            map.put("type", "native");
            C936910aNa.LJII("ttlive_profile_error_retry", 0, map);
            return;
        }
        if (id == R.id.o___res_0x7f0a65a0) {
            dismiss();
        } else if (id == R.id.fsi) {
            Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1627506Is.class);
            Intrinsics.checkNotNull(objProvideService);
            ((InterfaceC1627506Is) objProvideService).LIZ(this.mActivity);
            dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Dialog dialog = getDialog();
        super.onActivityCreated(bundle);
        Window window = dialog.getWindow();
        if (window != null) {
            if (!isVertical()) {
                window.setGravity(8388693);
                if (!isVertical()) {
                    if (getContext() != null) {
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.verticalMargin = C1621630sBy.LIZJ(12.0f) / C847640X6x.LIZLLL();
                        window.setAttributes(attributes);
                        window.setLayout(C1737506kU.LIZ().LJIIZILJ(getContext()), C847640X6x.LIZLLL() - C1621630sBy.LIZJ(24.0f));
                    }
                } else if (getContext() != null) {
                    WindowManager.LayoutParams attributes2 = window.getAttributes();
                    attributes2.verticalMargin = C1621630sBy.LIZJ(8.0f) / C847640X6x.LIZLLL();
                    window.setAttributes(attributes2);
                    window.setLayout(C1737506kU.LIZ().LJIIZILJ(getContext()), C847640X6x.LIZLLL() - C1621630sBy.LIZJ(16.0f));
                }
            } else {
                window.setLayout(C1737506kU.LIZ().LJIIZILJ(getContext()), C1621630sBy.LJIL() - C1621630sBy.LJJII());
                window.setGravity(80);
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_profilecard_ReplayLiveProfileDialogV2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ReplayLiveProfileDialogV2 replayLiveProfileDialogV2, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_chatroom_replay_profilecard_ReplayLiveProfileDialogV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(replayLiveProfileDialogV2, view);
        } else {
            OperateMonitor.onClick(view, replayLiveProfileDialogV2.getClass().getName());
            com_bytedance_android_livesdk_chatroom_replay_profilecard_ReplayLiveProfileDialogV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(replayLiveProfileDialogV2, view);
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_replay_profilecard_ReplayLiveProfileDialogV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ReplayLiveProfileDialogV2 replayLiveProfileDialogV2, View view) {
        String simpleName;
        replayLiveProfileDialogV2.com_bytedance_android_livesdk_chatroom_replay_profilecard_ReplayLiveProfileDialogV2__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(replayLiveProfileDialogV2.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.pro80.rep57", "com_bytedance_android_livesdk_chatroom_replay_profilecard_ReplayLiveProfileDialogV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C070Q
    public void onUserQuerySuccess(IBaseUser iBaseUser, boolean z) {
        int i;
        if (!this.mIsViewValid) {
            return;
        }
        if (iBaseUser != null && !TextUtils.isEmpty(iBaseUser.getIdString())) {
            this.mUser = iBaseUser;
            this.mAnonymousIsSilence = z;
            if (iBaseUser.isVcdContentAuthorized()) {
                i = 100;
            } else {
                i = 101;
            }
            setFragment(i);
            initProfileView();
            if (this.mUser.getFollowInfo() != null && this.mTargetIsAnchor) {
                this.mDataCenter.lambda$put$1("data_xt_followed_change", Long.valueOf(this.mUser.getFollowInfo().getFollowerCount()));
                return;
            }
            return;
        }
        onUserQueryFailed(new IllegalArgumentException("User is invalid"));
    }

    private void logForReportShow(String str, String str2) {
        boolean z;
        String str3;
        String secUid;
        String str4;
        boolean z2 = true;
        if (!TextUtils.equals("personal_profile", str) && !TextUtils.equals("live_barrage", str)) {
            z = false;
        } else {
            z = true;
        }
        IBaseUser currentUser = C1696306dq.LIZ().getCurrentUser();
        ReplayDataContext replayDataContext = this.mVSDataContext;
        if (replayDataContext != null && replayDataContext.getEpisode().getValue() != null && currentUser != null) {
            Episode value = this.mVSDataContext.getEpisode().getValue();
            if (this.mUser == null || !TextUtils.equals(C1708206fl.LIZ(value), this.mUser.getIdString())) {
                z2 = false;
            }
            HashMap map = new HashMap();
            if (z) {
                str3 = "report_message";
            } else if (z2) {
                str3 = "report_anchor";
            } else {
                str3 = "report_user";
            }
            map.put("report_type", str3);
            map.put("show_type", str2);
            IBaseUser iBaseUser = this.mUser;
            if (iBaseUser != null) {
                secUid = iBaseUser.getSecUid();
            } else {
                secUid = "";
            }
            map.put("to_user_id", secUid);
            if (this.mUser.isVcdContentAuthorized()) {
                str4 = ProfileManager.VERSION;
            } else {
                str4 = "0";
            }
            map.put("is_reported_user_authorized", str4);
            C1721806hx.LIZ(this.mDataCenter).LIZLLL("report_icon_show", map, new Object[0]);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x015f  */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r6, android.os.Bundle r7) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.profilecard.ReplayLiveProfileDialogV2.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d40ce, viewGroup, false);
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static ReplayLiveProfileDialogV2 getInstance(Context context, boolean z, Episode episode, C070G c070g) {
        String idString;
        boolean z2;
        IBaseUser iBaseUser = c070g.LIZ;
        if (iBaseUser == null) {
            idString = c070g.LJIIJ;
        } else {
            idString = iBaseUser.getIdString();
        }
        ReplayLiveProfileDialogV2 replayLiveProfileDialogV2 = new ReplayLiveProfileDialogV2();
        replayLiveProfileDialogV2.setVertical(z);
        replayLiveProfileDialogV2.mUserId = idString;
        replayLiveProfileDialogV2.mTargetSecUid = c070g.LIZJ;
        if (C1696306dq.LIZ().getCurrentUserId() == idString) {
            z2 = true;
        } else {
            z2 = false;
        }
        replayLiveProfileDialogV2.mTargetIsSelf = z2;
        replayLiveProfileDialogV2.mEpisode = episode;
        replayLiveProfileDialogV2.mPresenter = new C070R();
        replayLiveProfileDialogV2.mFromSource = c070g.LIZLLL;
        replayLiveProfileDialogV2.mActivity = (Activity) context;
        replayLiveProfileDialogV2.mReportSource = c070g.LJ;
        replayLiveProfileDialogV2.mReportType = c070g.LJFF;
        replayLiveProfileDialogV2.mClickUserPosition = c070g.LIZIZ;
        replayLiveProfileDialogV2.event = c070g;
        replayLiveProfileDialogV2.followPostion = c070g.LJI;
        return replayLiveProfileDialogV2;
    }
}
