package com.bytedance.android.live.profile;

import X.C07YI;
import X.C0BZY;
import X.C0W7A;
import X.C0ZMZ;
import X.C1430760nE7;
import X.C1460470o02;
import X.C1634230sWI;
import X.C1816106xA;
import X.C936910aNa;
import X.C944720aaB;
import X.C954740aqL;
import X.C954840aqV;
import X.C955110aqw;
import X.C955810as4;
import X.C955830as6;
import X.C956630atO;
import X.C956690atU;
import X.C956760atb;
import X.C956780atd;
import X.C957030au2;
import X.C957150auE;
import X.C957170auG;
import X.C957190auI;
import X.C957240auN;
import X.InterfaceC1461790o2A;
import X.InterfaceC1484970odY;
import X.InterfaceC1647906Qo;
import X.InterfaceC2244641CmZ;
import X.InterfaceC918970Zue;
import X.InterfaceC954870aqY;
import X.InterfaceC955240ar9;
import X.InterfaceC957100au9;
import X.InterfaceC957380aub;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS59S0100000_22;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS146S0100000_6;
import Y.AObjectS160S0100000_22;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.PointF;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.Appointment;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.base.model.user.UserProfileDataResp;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ChannelUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profile.NewLiveProfileDialogFragment;
import com.bytedance.android.live.profile.customview.TransitionConstraintLayout;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.model.ProfileRoomProxy;
import com.bytedance.android.live.profile.monitor.DataType;
import com.bytedance.android.live.profile.monitor.EndType;
import com.bytedance.android.live.profile.monitor.EventType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.monitor.TimeType;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.live.profile.ui.base.BaseUiBehavior;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.profile.usecase.NewProfileEnterExitUseCase;
import com.bytedance.android.live.profile.usecase.NewProfileTrackUseCase;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.android.live.service.prerequest.PreRequestManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LiveProfileDialogDismissEvent;
import com.bytedance.android.livesdk.chatroom.event.NewLiveProfileDialogShowEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.widget.LiveStandardSheetDialog;
import com.bytedance.android.livesdkapi.depend.event.FollowStateChangeEvent;
import com.bytedance.android.livesdkapi.depend.model.live.follow.IFollowPair;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class NewLiveProfileDialogFragment extends LiveDialogFragment implements InterfaceC2244641CmZ {
    public static final C956690atU Companion = new C956690atU();
    public static long lastOpenTime;
    public final long DEFAULT_PUSH_STATUS;
    public final long PERSONALISE_PUSH_STATUS;
    public BaseUiBehavior baseUiBehavior;
    public final CompositeDisposable compositeDisposable;
    public final Observer<KVData> currentUserUpdateObserver;
    public final Lazy dressUpCard$delegate;
    public boolean enableAdaptFold;
    public long enterAnimEndTime;
    public C956780atd inputData;
    public boolean isFollowed;
    public boolean isPreOpen;
    public boolean isWhiteMode;
    public DataCenter mDataCenter;
    public boolean mIsViewValid;
    public final Lazy mNewProfileInfoViewModel$delegate;
    public View mRootView;
    public C957030au2 mTransitionDialogInfo;
    public final String monitorName;
    public final InterfaceC1484970odY panelInfoProvider;
    public ProfileMonitor profileMonitor;
    public long reqStartTime;
    public C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> response;
    public boolean shouldUpdate;
    public final Lazy transitionLayout$delegate;
    public InterfaceC957380aub transitionManager;

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public String getDegradeTag() {
        return "profile_parallax";
    }

    @Override // X.InterfaceC2244641CmZ
    public LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/profile/NewLiveProfileDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "NewLiveProfileDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public boolean getEnableAdaptFold() {
        return this.enableAdaptFold;
    }

    private final boolean isPad() {
        return PadConfigUtils.LIZJ();
    }

    public void directDismiss() {
        dismiss(true);
    }

    @Override // X.InterfaceC2244641CmZ
    public void normalDismiss() {
        dismiss(false);
    }

    private final C0W7A getDressUpCard() {
        return (C0W7A) this.dressUpCard$delegate.getValue();
    }

    private final TransitionConstraintLayout getTransitionLayout() {
        return (TransitionConstraintLayout) this.transitionLayout$delegate.getValue();
    }

    private final boolean isWindowDimAmountZero() {
        ProfileMode profileMode;
        C956780atd c956780atd = this.inputData;
        if (c956780atd != null) {
            profileMode = c956780atd.LJII;
        } else {
            profileMode = null;
        }
        if (profileMode != ProfileMode.NONE) {
            return true;
        }
        return false;
    }

    public final NewProfileInfoViewModel getMNewProfileInfoViewModel() {
        return (NewProfileInfoViewModel) this.mNewProfileInfoViewModel$delegate.getValue();
    }

    private final ProfilePreInflateViewInfo getPreInflateViewInfo() {
        if (isPad()) {
            return ProfilePreInflateViewInfo.TTLIVE_PROFILE_LAYOUT_HD;
        }
        if (isVertical()) {
            return ProfilePreInflateViewInfo.TTLIVE_PROFILE_LAYOUT_PORT;
        }
        return ProfilePreInflateViewInfo.TTLIVE_PROFILE_LAYOUT_LAND;
    }

    private final void notifyPanelOpen() {
        long id;
        ProfileRoomProxy profileRoomProxy;
        DataCenter dataCenter = this.mDataCenter;
        C956780atd c956780atd = this.inputData;
        if (c956780atd != null && (profileRoomProxy = c956780atd.LIZJ) != null) {
            id = profileRoomProxy.getId();
        } else {
            id = 0;
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(dataCenter, id);
        if (c07yiLIZ != null) {
            c07yiLIZ.Nl(PanelName.Profile, this.panelInfoProvider);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment
    public int getContentViewHeight() {
        C954840aqV c954840aqV;
        InterfaceC954870aqY interfaceC954870aqYLJIILIIL;
        BaseUiBehavior baseUiBehavior = this.baseUiBehavior;
        if (baseUiBehavior != null && (c954840aqV = baseUiBehavior.LJIIJ) != null && (interfaceC954870aqYLJIILIIL = ProfileContextKt.LJIILIIL(c954840aqV)) != null) {
            return interfaceC954870aqYLJIILIIL.LJI();
        }
        return 0;
    }

    @Override // X.InterfaceC2244641CmZ
    public Pair<Integer, Integer> getDialogWidthHeight() {
        int width;
        View view = this.mRootView;
        int height = 0;
        if (view != null) {
            width = view.getWidth();
        } else {
            width = 0;
        }
        Integer numValueOf = Integer.valueOf(width);
        View view2 = this.mRootView;
        if (view2 != null) {
            height = view2.getHeight();
        }
        return TuplesKt.to(numValueOf, Integer.valueOf(height));
    }

    public final boolean isProfileSpecialMode() {
        ProfileMode profileMode;
        if (this.transitionManager != null) {
            C956780atd c956780atd = this.inputData;
            if (c956780atd != null) {
                profileMode = c956780atd.LJII;
            } else {
                profileMode = null;
            }
            if (profileMode != ProfileMode.NONE) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void updateFail() {
        ALogger.i("NewUserProfile_ProfilePre", "二次刷新接口请求失败");
        ProfileMonitor profileMonitor = this.profileMonitor;
        if (profileMonitor != null) {
            profileMonitor.LIZLLL(DataType.UpdateTimeNode, -1);
        }
        getMNewProfileInfoViewModel().bl1();
    }

    private final void cleanFocusGreenBox() {
        Dialog dialog;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        if (new SettingKey<Boolean>() { // from class: X.07zc
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && Build.VERSION.SDK_INT >= 26 && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setDefaultFocusHighlightEnabled(false);
        }
    }

    private final void configExit() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        if (!C955110aqw.LIZ.getValue().LIZJ()) {
            return;
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, new ACListenerS59S0100000_22(this, 7));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0atW
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    String string;
                    ProfileMode profileMode;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("dialog: ");
                    String string2 = null;
                    if (dialogInterface != null) {
                        string = dialogInterface.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    sb.append(", keyCode: ");
                    sb.append(i);
                    sb.append(", event: ");
                    if (keyEvent != null) {
                        string2 = keyEvent.toString();
                    }
                    sb.append(string2);
                    ALogger.i("NewUserProfile", StringBuilderCache.release(sb));
                    if (i != 4 || keyEvent == null || keyEvent.getAction() != 1) {
                        return false;
                    }
                    ALogger.i("NewUserProfile", "keyCode is back");
                    ProfileMonitor profileMonitor = this.a.profileMonitor;
                    if (profileMonitor != null) {
                        profileMonitor.LJI(EventType.ClickBackCode);
                    }
                    if (this.a.isProfileSpecialMode()) {
                        NewLiveProfileDialogFragment newLiveProfileDialogFragment = this.a;
                        InterfaceC957380aub interfaceC957380aub = newLiveProfileDialogFragment.transitionManager;
                        if (interfaceC957380aub != null) {
                            C956780atd c956780atd = newLiveProfileDialogFragment.inputData;
                            if (c956780atd == null || (profileMode = c956780atd.LJII) == null) {
                                profileMode = ProfileMode.NEVER;
                            }
                            interfaceC957380aub.LIZIZ(profileMode, newLiveProfileDialogFragment);
                        }
                    } else {
                        this.a.getMNewProfileInfoViewModel().ol1();
                    }
                    return true;
                }
            });
        }
    }

    private final void configTransitionLayoutIfNeed() {
        ProfileMode profileMode;
        ProfileMonitor profileMonitor = this.profileMonitor;
        ProfileMode profileMode2 = null;
        if (profileMonitor != null) {
            DataType dataType = DataType.ProfileMode;
            C956780atd c956780atd = this.inputData;
            if (c956780atd != null) {
                profileMode = c956780atd.LJII;
            } else {
                profileMode = null;
            }
            profileMonitor.LIZLLL(dataType, profileMode);
        }
        C957030au2 c957030au2 = this.mTransitionDialogInfo;
        if (c957030au2 == null) {
            return;
        }
        C956780atd c956780atd2 = this.inputData;
        if (c956780atd2 != null) {
            profileMode2 = c956780atd2.LJII;
        }
        if (profileMode2 != ProfileMode.NONE) {
            TransitionConstraintLayout transitionLayout = getTransitionLayout();
            if (transitionLayout != null) {
                transitionLayout.setTransitionType(c957030au2.LIZ);
            }
            TransitionConstraintLayout transitionLayout2 = getTransitionLayout();
            if (transitionLayout2 != null) {
                transitionLayout2.setSrcBitmap(c957030au2.LIZIZ);
            }
        }
    }

    private final void notifyTransitionManagerEnterIfNeed() {
        ProfileMode profileMode;
        C956780atd c956780atd = this.inputData;
        if (c956780atd == null || (profileMode = c956780atd.LJII) == null || profileMode == ProfileMode.NONE) {
            return;
        }
        RxUtilKt.LIZIZ(getMNewProfileInfoViewModel().B.filter(new C957150auE(AFLambdaS380S0000000_22.get$arr$(44))).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, profileMode, 23), 22)), this.compositeDisposable);
    }

    private final void prepareViews() {
        ConstraintHelper constraintHelper;
        View view = this.mRootView;
        if (view != null && (constraintHelper = (ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r69)) != null) {
            constraintHelper.setReferencedIds(new int[]{R.id.new_profile_content_white_bg, R.id.new_profile_top_skin_image, R.id.new_profile_top_skin_image_static_2, R.id.new_profile_top_skin_image_extend, R.id.new_live_profile_top_dynamic_icon_area, R.id.new_profile_dynamic_top_icon_for_relation_layout});
        }
    }

    public final void resetResponse() {
        Appointment appointment;
        Long lValueOf;
        Appointment appointment2;
        C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> c1430760nE7 = this.response;
        if (c1430760nE7 != null && (appointment = getMNewProfileInfoViewModel().f.appointment) != null && (lValueOf = Long.valueOf(appointment.PushStates)) != null && lValueOf.longValue() == this.DEFAULT_PUSH_STATUS) {
            Appointment appointment3 = c1430760nE7.data.profileUser.appointment;
            if (appointment3 != null) {
                appointment3.PushStates = this.PERSONALISE_PUSH_STATUS;
            }
            NewProfileUser newProfileUser = getMNewProfileInfoViewModel().d;
            if (newProfileUser != null && (appointment2 = newProfileUser.appointment) != null) {
                appointment2.PushStates = this.PERSONALISE_PUSH_STATUS;
            }
        }
    }

    public NewLiveProfileDialogFragment() {
        setNoTitleAndCancelOutside(true);
        this.mNewProfileInfoViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 292));
        this.monitorName = "ttlive_new_profile_page_loading";
        this.compositeDisposable = new CompositeDisposable();
        this.PERSONALISE_PUSH_STATUS = 2L;
        this.transitionLayout$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 295));
        this.dressUpCard$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 291));
        this.panelInfoProvider = new InterfaceC1484970odY() { // from class: X.0BkB
            @Override // X.InterfaceC1484970odY
            public final PanelName LIZIZ() {
                return PanelName.Profile;
            }

            @Override // X.InterfaceC1484970odY
            public final int getUnionId() {
                return hashCode();
            }

            @Override // X.InterfaceC1484970odY
            public final void LIZ(final Function1<? super Integer, Unit> continueAction, Function1<? super String, Unit> stopAction) {
                Intrinsics.checkNotNullParameter(continueAction, "continueAction");
                Intrinsics.checkNotNullParameter(stopAction, "stopAction");
                final NewLiveProfileDialogFragment newLiveProfileDialogFragment = this.LIZ;
                View view = newLiveProfileDialogFragment.mRootView;
                if (view != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0BkC
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            continueAction.invoke(Integer.valueOf(newLiveProfileDialogFragment.getContentViewHeight()));
                        }
                    });
                } else {
                    stopAction.invoke("root view is null");
                }
            }
        };
        Boolean value = C957170auG.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.enableAdaptFold = value.booleanValue();
        this.currentUserUpdateObserver = new AObjectS160S0100000_22(this, 29);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0025, code lost:
    
        if (r0.LJIIIZ == true) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
    
        if (isVertical() != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
    
        return com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3a43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        return com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3a45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (X.C957480aul.LIZ != false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0018, code lost:
    
        if (isPad() == false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001a, code lost:
    
        return com.ss.android.ugc.aweme.R.layout.__res_0x7f0d3a41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final int getLayoutId() {
        /*
            r2 = this;
            X.0arA r0 = X.C955250arA.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1e
            boolean r0 = X.C957480aul.LIZ
            boolean r0 = X.C957480aul.LIZ
            if (r0 == 0) goto L36
        L14:
            boolean r0 = r2.isPad()
            if (r0 == 0) goto L28
            r0 = 2131573313(0x7f0d3a41, float:1.8772362E38)
            return r0
        L1e:
            X.0atd r0 = r2.inputData
            if (r0 == 0) goto L36
            boolean r1 = r0.LJIIIZ
            r0 = 1
            if (r1 != r0) goto L36
            goto L14
        L28:
            boolean r0 = r2.isVertical()
            if (r0 != 0) goto L32
            r0 = 2131573315(0x7f0d3a43, float:1.8772366E38)
            return r0
        L32:
            r0 = 2131573317(0x7f0d3a45, float:1.877237E38)
            return r0
        L36:
            boolean r0 = r2.isPad()
            if (r0 == 0) goto L40
            r0 = 2131573314(0x7f0d3a42, float:1.8772364E38)
            return r0
        L40:
            r0 = 2131573316(0x7f0d3a44, float:1.8772368E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.NewLiveProfileDialogFragment.getLayoutId():int");
    }

    @Override // X.InterfaceC2244641CmZ
    public PointF getDressUpCardLocation() {
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i;
        TransitionConstraintLayout transitionLayout = getTransitionLayout();
        if (transitionLayout == null) {
            return new PointF(0.0f, 0.0f);
        }
        Object dressUpCard = getDressUpCard();
        if (dressUpCard instanceof View) {
            view = (View) dressUpCard;
        } else {
            view = null;
        }
        int i2 = 0;
        if (view != null && isVertical()) {
            int[] locationInAncestor = UIUtils.getLocationInAncestor(view, transitionLayout);
            if (locationInAncestor == null) {
                return new PointF(0.0f, 0.0f);
            }
            if (locationInAncestor.length > 0) {
                i = locationInAncestor[0];
            } else {
                i = 0;
            }
            double width = i + (view.getWidth() * 0.5d);
            if (1 < locationInAncestor.length) {
                i2 = locationInAncestor[1];
            }
            return new PointF((float) width, (float) (i2 + (view.getHeight() * 0.5d)));
        }
        View view2 = this.mRootView;
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.r6h)) != null) {
            int[] locationInAncestor2 = UIUtils.getLocationInAncestor(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, transitionLayout);
            if (locationInAncestor2 == null) {
                return new PointF(0.0f, 0.0f);
            }
            double width2 = transitionLayout.getWidth() * 0.67d;
            if (1 < locationInAncestor2.length) {
                i2 = locationInAncestor2[1];
            }
            return new PointF((float) width2, (float) (i2 + (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight() * 0.5d)));
        }
        return new PointF(0.0f, 0.0f);
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public void setEnableAdaptFold(boolean z) {
        this.enableAdaptFold = z;
    }

    public final void setIsPreOpen(boolean z) {
        this.isPreOpen = z;
    }

    @Override // X.InterfaceC2244641CmZ
    public void setTransitionDialogInfo(C957030au2 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.mTransitionDialogInfo = info;
    }

    @Override // X.InterfaceC2244641CmZ
    public void setDialogMarkOffset(float f) {
        TransitionConstraintLayout transitionLayout = getTransitionLayout();
        if (transitionLayout != null) {
            transitionLayout.setOffset(f);
        }
    }

    @Override // X.InterfaceC2244641CmZ
    public void setDialogMarkStartPoint(PointF pointF) {
        Intrinsics.checkNotNullParameter(pointF, "pointF");
        TransitionConstraintLayout transitionLayout = getTransitionLayout();
        if (transitionLayout != null) {
            transitionLayout.setStartPoint(pointF);
        }
    }

    public void setDressIconAlpha(float f) {
        C0W7A dressUpCard = getDressUpCard();
        if (dressUpCard != null) {
            dressUpCard.setDressIconAlpha(f);
        }
    }

    @Override // X.InterfaceC2244641CmZ
    public void setDressIconScale(float f) {
        C0W7A dressUpCard = getDressUpCard();
        if (dressUpCard != null) {
            dressUpCard.setDressIconScale(f);
        }
    }

    public final void setInteractLogLabel(String str) {
        if (str != null) {
            NewProfileInfoViewModel mNewProfileInfoViewModel = getMNewProfileInfoViewModel();
            mNewProfileInfoViewModel.getClass();
            NewProfileTrackUseCase newProfileTrackUseCase = mNewProfileInfoViewModel.y;
            newProfileTrackUseCase.getClass();
            newProfileTrackUseCase.LIZLLL = str;
        }
    }

    private final void monitorProfileCardShow(boolean z) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        C944720aaB c944720aaB = new C944720aaB(this.monitorName, LiveTracingMonitor.EventModule.common);
        c944720aaB.LJIIIZ(jUptimeMillis - this.reqStartTime);
        c944720aaB.LJIILIIL(!z ? 1 : 0);
        c944720aaB.LIZJ("live");
        c944720aaB.LIZ().LIZ();
    }

    public final void dismiss(boolean z) {
        if (!z && C955110aqw.LIZ.getValue().LIZJ()) {
            ProfileMonitor profileMonitor = this.profileMonitor;
            if (profileMonitor != null) {
                profileMonitor.LJI(EventType.CallDismiss);
            }
            getMNewProfileInfoViewModel().ol1();
            return;
        }
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        NewProfileInfoViewModel mNewProfileInfoViewModel = getMNewProfileInfoViewModel();
        mNewProfileInfoViewModel.z.LIZJ.LIZJ(new C955810as4(EnterExitStateType.SLIDE_DISMISS));
        mNewProfileInfoViewModel.z.LIZJ.LIZJ(new C955810as4(EnterExitStateType.COMPLETE));
        mNewProfileInfoViewModel.z.LIZJ.onComplete();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        ProfileMonitor profileMonitor = this.profileMonitor;
        if (profileMonitor != null) {
            profileMonitor.LJIIIIZZ(TimeType.DialogOnCreateDialog);
        }
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (PadConfigUtils.LIZJ() && (dialogOnCreateDialog instanceof LiveStandardSheetDialog)) {
            Boolean value = new SettingKey<Boolean>() { // from class: X.07zy
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue() && (window = dialogOnCreateDialog.getWindow()) != null) {
                window.setWindowAnimations(R.style.__res_0x7f120c97);
            }
        }
        return dialogOnCreateDialog;
    }

    public final void onEvent(FollowStateChangeEvent followStateChangeEvent) {
        IFollowPair followPair;
        String str;
        IFollowPair followPair2;
        if (followStateChangeEvent != null && (followPair = followStateChangeEvent.getFollowPair()) != null) {
            String userIdString = followPair.getUserIdString();
            C956780atd c956780atd = this.inputData;
            if (c956780atd == null || (str = c956780atd.LIZ) == null) {
                str = null;
            }
            if (Intrinsics.areEqual(userIdString, str) && (followPair2 = followStateChangeEvent.getFollowPair()) != null) {
                int followStatus = followPair2.getFollowStatus();
                boolean z = true;
                if (followStatus != 1 && followStatus != 2) {
                    z = false;
                }
                this.isFollowed = z;
                getMNewProfileInfoViewModel().x.LIZIZ(followStatus);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws JSONException {
        int i;
        ProfileMode profileMode;
        ProfileMonitor profileMonitor = this.profileMonitor;
        if (profileMonitor != null) {
            profileMonitor.LJIIIIZZ(TimeType.DialogOnCreate);
        }
        super.onCreate(bundle);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "native");
            jSONObject.put("is_new", "true");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.new90", "oc", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C936910aNa.LJIIIIZZ("ttlive_profile_create", 0, jSONObject);
        if (isVertical()) {
            i = R.style.__res_0x7f120b7a;
        } else {
            i = R.style.__res_0x7f120c95;
        }
        setStyle(1, i);
        this.mIsViewValid = true;
        this.enterAnimEndTime = System.currentTimeMillis();
        C956780atd c956780atd = this.inputData;
        if (c956780atd != null) {
            profileMode = c956780atd.LJII;
        } else {
            profileMode = null;
        }
        if (profileMode != ProfileMode.NONE || (c956780atd != null && c956780atd.LJIIIZ)) {
            setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0av3
                @Override // X.InterfaceC1461790o2A
                public final /* synthetic */ boolean LIZ(int i2) {
                    return true;
                }

                @Override // X.InterfaceC1461790o2A
                public final boolean LIZIZ() {
                    return true;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void update(C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> c1430760nE7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("调用面板update, 状态: ");
        sb.append(((C955810as4) getMNewProfileInfoViewModel().B.c).LIZ);
        ALogger.i("NewUserProfile_ProfilePre", StringBuilderCache.release(sb));
        ProfileMonitor profileMonitor = this.profileMonitor;
        if (profileMonitor != null) {
            profileMonitor.LIZLLL(DataType.UpdateTimeNode, Integer.valueOf(((C955810as4) getMNewProfileInfoViewModel().B.c).LIZ.ordinal()));
        }
        Disposable disposableLJII = ProfileContextKt.LJII(getMNewProfileInfoViewModel(), EnterExitStateType.WILL_ENTER, new ALambdaS495S0200000_22(this, (NewLiveProfileDialogFragment) c1430760nE7, (C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>) 24));
        if (disposableLJII != null) {
            RxUtilKt.LIZIZ(disposableLJII, this.compositeDisposable);
        }
    }

    public final void onDataLoadSuccess(NewProfileUser newProfileUser) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ProfileCustomSkin profileCustomSkin;
        Disposable disposableLJIIIZ = ProfileContextKt.LJIIIZ(getMNewProfileInfoViewModel(), new ALambdaS906S0100000_22(this, 96));
        if (disposableLJIIIZ != null) {
            RxUtilKt.LIZIZ(disposableLJIIIZ, this.compositeDisposable);
        }
        monitorProfileCardShow(true);
        NewProfileInfoViewModel mNewProfileInfoViewModel = getMNewProfileInfoViewModel();
        View view = this.mRootView;
        ProfileCustomSkin.Panel panel = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r8f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        ALambdaS853S0100000_22 aLambdaS853S0100000_22 = new ALambdaS853S0100000_22(this, 293);
        NewProfileEnterExitUseCase newProfileEnterExitUseCase = mNewProfileInfoViewModel.A;
        ProfileSkin profileSkin = mNewProfileInfoViewModel.f.mProfileSkin;
        if (profileSkin != null && (profileCustomSkin = profileSkin.skin) != null) {
            panel = profileCustomSkin.panel;
        }
        newProfileEnterExitUseCase.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, panel, aLambdaS853S0100000_22);
        InterfaceC957100au9 interfaceC957100au9LIZ = C957240auN.LIZ();
        if (interfaceC957100au9LIZ != null) {
            interfaceC957100au9LIZ.xr0(interfaceC957100au9LIZ.getOpenPanelCount() + 1);
            ProfileMonitor profileMonitor = this.profileMonitor;
            if (profileMonitor != null) {
                profileMonitor.LIZLLL(DataType.OpenPanelCount, Integer.valueOf(interfaceC957100au9LIZ.getOpenPanelCount()));
            }
            if (ProfileContextKt.LJIIJJI(getMNewProfileInfoViewModel())) {
                interfaceC957100au9LIZ.qt0(interfaceC957100au9LIZ.Tt0() + 1);
                ProfileMonitor profileMonitor2 = this.profileMonitor;
                if (profileMonitor2 != null) {
                    profileMonitor2.LIZLLL(DataType.OpenAnchorPanelCount, Integer.valueOf(interfaceC957100au9LIZ.Tt0()));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0168  */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onActivityCreated(android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.NewLiveProfileDialogFragment.onActivityCreated(android.os.Bundle):void");
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        boolean z;
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        long id;
        String str;
        boolean zLIZJ;
        PreRequestManager preRequestManagerWu;
        NewProfileUser newProfileUser;
        PreRequestManager preRequestManagerWu2;
        PreRequestManager preRequestManagerWu3;
        String str2;
        ProfileRoomProxy profileRoomProxy;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ProfileMonitor profileMonitor = this.profileMonitor;
        if (profileMonitor != null) {
            profileMonitor.LJIIIIZZ(TimeType.DialogOnDismiss);
        }
        super.onDismiss(dialog);
        C956780atd c956780atd = this.inputData;
        if (c956780atd != null && c956780atd.LJIIIZ) {
            z = true;
        } else {
            z = false;
        }
        Long lValueOf = null;
        if (z) {
            NewProfileTrackUseCase newProfileTrackUseCase = getMNewProfileInfoViewModel().y;
            long j = this.enterAnimEndTime;
            newProfileTrackUseCase.getClass();
            newProfileTrackUseCase.LJJ("livesdk_my_live_duration", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("stay_duration", String.valueOf(System.currentTimeMillis() - j))));
        } else {
            NewProfileTrackUseCase newProfileTrackUseCase2 = getMNewProfileInfoViewModel().y;
            long j2 = this.enterAnimEndTime;
            newProfileTrackUseCase2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            String strValueOf = String.valueOf(currentUserIdStr);
            String idStr = newProfileTrackUseCase2.LIZ.I().baseProfileInfo.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            linkedHashMap.put("request_page", C954740aqL.LIZ(strValueOf, idStr, newProfileTrackUseCase2.LIZ.getRoom().getOwnerUserIdStr()));
            linkedHashMap.put("to_user_id", newProfileTrackUseCase2.LIZ.I().baseProfileInfo.getIdStr());
            linkedHashMap.put("duration", String.valueOf(System.currentTimeMillis() - j2));
            newProfileTrackUseCase2.LJI.LIZ(linkedHashMap);
            newProfileTrackUseCase2.LJJ("livesdk_profile_card_duration", linkedHashMap);
        }
        ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("dress_usercard");
        this.compositeDisposable.clear();
        BaseUiBehavior baseUiBehavior = this.baseUiBehavior;
        if (baseUiBehavior != null) {
            Iterator<InterfaceC955240ar9> it = baseUiBehavior.LJI.iterator();
            while (it.hasNext()) {
                baseUiBehavior.LJIIIZ(it.next());
            }
            baseUiBehavior.LJIIJJI.clear();
        }
        this.baseUiBehavior = null;
        RxBus.LIZJ().LIZ(new NewLiveProfileDialogShowEvent(false));
        DataCenter dataCenter = this.mDataCenter;
        C956780atd c956780atd2 = this.inputData;
        long jLongValue = 0;
        if (c956780atd2 != null && (profileRoomProxy = c956780atd2.LIZJ) != null) {
            id = profileRoomProxy.getId();
        } else {
            id = 0;
        }
        C07YI c07yiLIZ = C1460470o02.LIZ(dataCenter, id);
        if (c07yiLIZ != null) {
            c07yiLIZ.HO0(PanelName.Profile, this.panelInfoProvider);
        }
        if (this.isFollowed) {
            C956780atd c956780atd3 = this.inputData;
            if (c956780atd3 == null || (str2 = c956780atd3.LIZ) == null) {
                str2 = "0";
            }
            RxBus.LIZJ().LIZ(new LiveProfileDialogDismissEvent(str2));
            this.isFollowed = false;
        }
        DataCenter dataCenter2 = this.mDataCenter;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this.currentUserUpdateObserver);
        }
        C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> c1430760nE7 = this.response;
        if (c1430760nE7 != null) {
            Appointment appointment = getMNewProfileInfoViewModel().f.appointment;
            if (appointment != null) {
                lValueOf = Long.valueOf(appointment.PushStates);
            }
            Appointment appointment2 = c1430760nE7.data.profileUser.appointment;
            if (appointment2 != null) {
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                }
                appointment2.PushStates = jLongValue;
            }
            C956780atd c956780atd4 = this.inputData;
            if (c956780atd4 == null || (str = c956780atd4.LIZ) == null) {
                str = "";
            }
            InterfaceC957100au9 interfaceC957100au9LIZ = C957240auN.LIZ();
            if (interfaceC957100au9LIZ != null && (preRequestManagerWu3 = interfaceC957100au9LIZ.wu()) != null) {
                zLIZJ = preRequestManagerWu3.LIZJ(str);
            } else {
                zLIZJ = false;
            }
            if (C957190auI.LIZ.getValue().booleanValue() && zLIZJ) {
                InterfaceC957100au9 interfaceC957100au9LIZ2 = C957240auN.LIZ();
                if (interfaceC957100au9LIZ2 != null && (preRequestManagerWu2 = interfaceC957100au9LIZ2.wu()) != null) {
                    preRequestManagerWu2.LJFF(str, c1430760nE7);
                }
            } else if (ProfileContextKt.LJIIJJI(getMNewProfileInfoViewModel())) {
                UserProfileDataResp userProfileDataResp = c1430760nE7.data;
                if (userProfileDataResp != null && (newProfileUser = userProfileDataResp.profileUser) != null) {
                    newProfileUser.setFromOtherIntercomRoom(false);
                }
                InterfaceC957100au9 interfaceC957100au9LIZ3 = C957240auN.LIZ();
                if (interfaceC957100au9LIZ3 != null && (preRequestManagerWu = interfaceC957100au9LIZ3.wu()) != null) {
                    preRequestManagerWu.LJFF(str, c1430760nE7);
                }
            }
        }
        ProfileMonitor profileMonitor2 = this.profileMonitor;
        if (profileMonitor2 != null) {
            DataType dataType = DataType.PreInflateType;
            Lazy lazy = ProfilePreInflateUtil.LIZ;
            Integer value = C0ZMZ.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            profileMonitor2.LIZLLL(dataType, Integer.valueOf(value.intValue()));
        }
        Lazy lazy2 = ProfilePreInflateUtil.LIZ;
        ProfileMonitor profileMonitor3 = this.profileMonitor;
        if (profileMonitor3 != null) {
            profileMonitor3.LIZLLL(DataType.GetXmlCacheCount, Integer.valueOf(ProfilePreInflateUtil.LJ));
            profileMonitor3.LIZLLL(DataType.HitXmlCacheCount, Integer.valueOf(ProfilePreInflateUtil.LIZLLL));
            ProfilePreInflateUtil.LIZIZ += ProfilePreInflateUtil.LJ;
            ProfilePreInflateUtil.LIZJ += ProfilePreInflateUtil.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current check count: ");
            sb.append(ProfilePreInflateUtil.LJ);
            sb.append(", hit count: ");
            sb.append(ProfilePreInflateUtil.LIZLLL);
            sb.append(", hit percentage: ");
            sb.append(ProfilePreInflateUtil.LIZLLL / ProfilePreInflateUtil.LJ);
            ALogger.i("NewUserProfile_PreLayout", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("total check count: ");
            sb2.append(ProfilePreInflateUtil.LIZIZ);
            sb2.append(", hit count: ");
            sb2.append(ProfilePreInflateUtil.LIZJ);
            sb2.append(", hit percentage: ");
            sb2.append(ProfilePreInflateUtil.LIZJ / ProfilePreInflateUtil.LIZIZ);
            ALogger.i("NewUserProfile_PreLayout", StringBuilderCache.release(sb2));
            ProfilePreInflateUtil.LJ = 0;
            ProfilePreInflateUtil.LIZLLL = 0;
        }
        ProfileMonitor profileMonitor4 = this.profileMonitor;
        if (profileMonitor4 != null) {
            profileMonitor4.LIZ(EndType.Success, "NewUserProfile");
        }
    }

    @Override // X.InterfaceC2244641CmZ
    public void setSeeSelfTransitionManager(InterfaceC957380aub manager, ProfileMode profileMode) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(profileMode, "profileMode");
        this.transitionManager = manager;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        boolean z;
        String str;
        String str2;
        String clickUserPosition;
        IBaseUser iBaseUser;
        C956760atb c956760atb;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(view, "view");
        ProfileMonitor profileMonitor = this.profileMonitor;
        if (profileMonitor != null) {
            profileMonitor.LJIIIIZZ(TimeType.DialogOnViewCreated);
        }
        super.onViewCreated(view, bundle);
        if (this.mRootView == null) {
            return;
        }
        if (new SettingKey<Boolean>() { // from class: X.07za
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            DataCenter dataCenter = this.mDataCenter;
            if (dataCenter != null) {
                dataCenter.observe("data_user_in_room", this.currentUserUpdateObserver);
            }
        } else {
            DataCenter dataCenter2 = this.mDataCenter;
            if (dataCenter2 != null) {
                dataCenter2.observe("data_user_in_room", new AObjectS160S0100000_22(this, 30));
            }
        }
        C956780atd c956780atd = this.inputData;
        String currentUserIdStr = null;
        if (c956780atd != null) {
            NewProfileInfoViewModel mNewProfileInfoViewModel = getMNewProfileInfoViewModel();
            getContext();
            DataCenter dataCenter3 = this.mDataCenter;
            mNewProfileInfoViewModel.getClass();
            ProfileRoomProxy profileRoomProxy = c956780atd.LIZJ;
            if (profileRoomProxy != null) {
                mNewProfileInfoViewModel.k = profileRoomProxy;
            }
            mNewProfileInfoViewModel.o = c956780atd.LJFF;
            mNewProfileInfoViewModel.i = c956780atd.LIZ;
            mNewProfileInfoViewModel.j = c956780atd.LIZIZ;
            mNewProfileInfoViewModel.n = c956780atd.LJ;
            mNewProfileInfoViewModel.q = c956780atd.LJI;
            mNewProfileInfoViewModel.l = c956780atd.LIZLLL;
            mNewProfileInfoViewModel.c = dataCenter3;
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
            }
            String strValueOf = String.valueOf(currentUserIdStr);
            mNewProfileInfoViewModel.f6039m = strValueOf;
            UserProfileEvent userProfileEvent = c956780atd.LJI;
            if (userProfileEvent != null) {
                z = userProfileEvent.forceShowRoomEntrance;
            } else {
                z = false;
            }
            mNewProfileInfoViewModel.s = new C955830as6(mNewProfileInfoViewModel.k, strValueOf, mNewProfileInfoViewModel.i, z);
            mNewProfileInfoViewModel.f6040t = new C956630atO(mNewProfileInfoViewModel.n, mNewProfileInfoViewModel);
            NewProfileTrackUseCase newProfileTrackUseCase = mNewProfileInfoViewModel.y;
            C1816106xA c1816106xA = new C1816106xA();
            C955830as6 c955830as6 = mNewProfileInfoViewModel.s;
            boolean z2 = c955830as6.LJFF;
            boolean z3 = c955830as6.LJ;
            boolean z4 = c955830as6.LJI;
            if (!z2) {
                if (!z3) {
                    if (!z4) {
                        str = "audience_c_audience";
                    } else {
                        str = "audience_c_other_anchor";
                    }
                } else if (!z4) {
                    str = "audience_c_anchor";
                } else {
                    str = "un_known";
                }
            } else if (!z3) {
                if (!z4) {
                    str = "anchor_c_audience";
                } else {
                    str = "anchor_c_other_anchor";
                }
            } else {
                str = "anchor_c_anchor";
            }
            c1816106xA.LIZ = str;
            if (mNewProfileInfoViewModel.k.isMediaRoom()) {
                str2 = "media";
            } else {
                str2 = LiveAudienceAvatarConfig.DEFAULT;
            }
            c1816106xA.LIZIZ = str2;
            String str3 = mNewProfileInfoViewModel.i;
            str3.toString();
            c1816106xA.LIZJ = str3;
            String str4 = mNewProfileInfoViewModel.f6039m;
            str4.toString();
            c1816106xA.LJ = str4;
            newProfileTrackUseCase.getClass();
            newProfileTrackUseCase.LIZIZ = c1816106xA;
            NewProfileTrackUseCase newProfileTrackUseCase2 = mNewProfileInfoViewModel.y;
            UserProfileEvent userProfileEvent2 = mNewProfileInfoViewModel.q;
            if (userProfileEvent2 == null || (clickUserPosition = userProfileEvent2.getClickUserPosition()) == null) {
                clickUserPosition = "";
            }
            newProfileTrackUseCase2.getClass();
            newProfileTrackUseCase2.LJ = clickUserPosition;
            mNewProfileInfoViewModel.u = new C956760atb(mNewProfileInfoViewModel);
            DataCenter dataCenter4 = mNewProfileInfoViewModel.c;
            if (dataCenter4 != null && (iBaseUser = (IBaseUser) dataCenter4.get("data_user_in_room")) != null && (c956760atb = mNewProfileInfoViewModel.u) != null) {
                c956760atb.LIZIZ(iBaseUser);
            }
            ProfileMode profileMode = c956780atd.LJII;
            Intrinsics.checkNotNullParameter(profileMode, "<set-?>");
            mNewProfileInfoViewModel.D = profileMode;
            mNewProfileInfoViewModel.E = c956780atd.LJIIIIZZ;
            mNewProfileInfoViewModel.G = c956780atd.LJIIIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livesdk_new_profile_init_");
            C955830as6 c955830as62 = mNewProfileInfoViewModel.s;
            c955830as62.getClass();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mTargetIsSelf=");
            sb2.append(c955830as62.LIZLLL);
            sb2.append(",mTargetIsAnchor=");
            sb2.append(c955830as62.LJ);
            sb2.append(", mSelfIsAnchor=");
            sb2.append(c955830as62.LJFF);
            sb2.append(", mTargetIsLinkCrossAnchor=");
            sb2.append(c955830as62.LJI);
            sb.append(StringBuilderCache.release(sb2));
            ALogger.i("NewUserProfile", StringBuilderCache.release(sb));
            if (mNewProfileInfoViewModel.c == null) {
                ALogger.i("NewUserProfile", "livesdk_new_profile_data_center_is_null");
            }
            getMNewProfileInfoViewModel().b.observe(this, new AObjectS146S0100000_6(this, 60));
            getMNewProfileInfoViewModel().a.observe(this, new AObjectS160S0100000_22(this, 31));
            getMNewProfileInfoViewModel().gl1(this.response);
            notifyTransitionManagerEnterIfNeed();
            ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(FollowStateChangeEvent.class).compose(RxUtil.LIZJ(this)).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 97), 22));
            ((InterfaceC1647906Qo) ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().currentUserStateChange().LJJI().LJIILJJIL(new C957150auE(AFLambdaS380S0000000_22.get$arr$(45))).LIZ(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 98), 22));
            RxUtilKt.LIZIZ(C0BZY.LIZJ().registerLiveEventEnd(new ALambdaS853S0100000_22(this, 294)), this.compositeDisposable);
        }
        if (ChannelUtils.isPerformanceTest()) {
            View view2 = this.mRootView;
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.fsi)) != null) {
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                    textView.setText("调试");
                }
                UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS43S0100000_6(this, 213));
            }
            View view3 = this.mRootView;
            if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.fqq)) != null) {
                UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 214));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int layoutId = getLayoutId();
        ProfileMonitor profileMonitor = this.profileMonitor;
        if (profileMonitor != null) {
            profileMonitor.LJIIIIZZ(TimeType.InflateViewStart);
        }
        if (ProfilePreInflateUtil.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = ProfilePreInflateUtil.LIZJ(getPreInflateViewInfo(), getContext(), inflater, viewGroup, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutId, viewGroup, false);
        }
        this.mRootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ProfileMonitor profileMonitor2 = this.profileMonitor;
        if (profileMonitor2 != null) {
            profileMonitor2.LJIIIIZZ(TimeType.InflateViewEnd);
        }
        prepareViews();
        configTransitionLayoutIfNeed();
        notifyPanelOpen();
        return this.mRootView;
    }
}
