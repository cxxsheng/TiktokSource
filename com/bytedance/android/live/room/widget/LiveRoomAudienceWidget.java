package com.bytedance.android.live.room.widget;

import X.C06KL;
import X.C06XR;
import X.C06XS;
import X.C079C;
import X.C0AXZ;
import X.C1539405td;
import X.C1593260rSD;
import X.C1604930rl2;
import X.C1604940rl3;
import X.C1605000rl9;
import X.C1605020rlB;
import X.C1605100rlJ;
import X.C1605120rlL;
import X.C1605160rlP;
import X.C1605200rlT;
import X.C1605270rla;
import X.C1605300rld;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C1GQ6;
import X.C274780Aj3;
import X.C289910BHu;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1593270rSE;
import X.InterfaceC1604920rl1;
import X.InterfaceC1604950rl4;
import X.InterfaceC1604990rl8;
import X.InterfaceC1605040rlD;
import X.InterfaceC1605130rlM;
import X.InterfaceC1689806cn;
import X.InterfaceC1703006ev;
import X.InterfaceC918970Zue;
import X.ViewOnLayoutChangeListenerC1604970rl6;
import Y.AActionS571S0100000_3;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.backend.BackendSwitchConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.api.ILiveExperienceProxyService;
import com.bytedance.android.live.room.incentiveinfo.datamonitor.AnchorTrafficSupportDataChangeMonitor;
import com.bytedance.android.live.room.incentiveinfo.datamonitor.DouPlusDataChangeMonitor;
import com.bytedance.android.live.room.incentiveinfo.datamonitor.FreshmanSupportInfoDataChangeMonitor;
import com.bytedance.android.live.room.navi.userinfo_p.utils.RoomUserInfoUtil;
import com.bytedance.android.live.room.widget.LiveRoomAudienceWidget;
import com.bytedance.android.live.room.widget.NoTouchRecyclerView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.chatroom.ui.StrokeTextView;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.LiveOnMeasureOptConfig;
import com.bytedance.android.livesdk.config.PCUMarginConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.livesdk.performance.HwLayerOptHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS1017S0100000_32;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class LiveRoomAudienceWidget extends MiddlewareRoomRecyclableWidget implements InterfaceC1689806cn, Observer<KVData>, InterfaceC1593270rSE {
    public static final int v = C1621630sBy.LIZJ(4.0f);
    public static final int w = C1621630sBy.LIZJ(6.0f);
    public static final int x = C1621630sBy.LIZJ(8.0f);
    public IRoom d;
    public boolean e;
    public boolean f;
    public RelativeLayout g;
    public View h;
    public StrokeTextView i;
    public NoTouchRecyclerView j;
    public ViewGroup k;
    public C1604940rl3 l;

    /* renamed from: m, reason: collision with root package name */
    public C1605200rlT f6171m;
    public int n;
    public C1605000rl9 o;
    public int p;
    public LiveOnMeasureOptConfig s;
    public final int a = (int) C1621630sBy.LJJIJIIJIL(6.0f);
    public final int b = (int) C1621630sBy.LJJIJIIJIL(2.0f);
    public final int c = C1621630sBy.LIZJ(26.0f);
    public boolean q = true;
    public boolean r = true;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f6172t = new CompositeDisposable();
    public final ViewOnLayoutChangeListenerC1604970rl6 u = new View.OnLayoutChangeListener() { // from class: X.0rl6
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9;
            int i10 = i3 - i;
            LiveRoomAudienceWidget liveRoomAudienceWidget = this.a;
            if (view != null && view.getVisibility() == 0 && i10 > 0) {
                i9 = -2;
            } else {
                i9 = liveRoomAudienceWidget.c;
            }
            UIUtils.updateLayout(liveRoomAudienceWidget.h, -3, i9);
        }
    };

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Bc() {
        return C1593260rSD.LIZIZ(this);
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Wb() {
        return C1593260rSD.LIZJ(this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a197";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // X.InterfaceC1593270rSE
    public final String na() {
        return "LiveRoomAudienceWidget";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 283;
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        return this.contentView;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return Boolean.valueOf(this.f);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.start();
        return objectAnimatorOfFloat;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        boolean zBooleanValue;
        Boolean bool;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.e = zBooleanValue;
        this.p = (int) UIUtils.dip2Px(this.context, 24.0f);
        return R.layout.__res_0x7f0d3f94;
    }

    public final void Jg() {
        int iLIZJ;
        ViewGroup viewGroup;
        if (this.e) {
            return;
        }
        int i = v;
        SettingKey<PCUMarginConfig> settingKey = LiveInfraSettingKeys.LIVE_PCU_MARGIN_CONFIG;
        if (settingKey.getValue().getOptMarginEnable()) {
            iLIZJ = C1621630sBy.LIZJ(settingKey.getValue().getRightMargin());
        } else {
            iLIZJ = -3;
        }
        RelativeLayout relativeLayout = this.g;
        if (relativeLayout != null && relativeLayout.getVisibility() == 8 && (viewGroup = this.k) != null && viewGroup.getVisibility() == 8) {
            i = 0;
        }
        UIUtils.updateLayoutMargin(this.h, iLIZJ, -3, i, -3);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ViewGroup.LayoutParams layoutParams;
        ALogger.i("updateWatchUser LiveRoomWatchUserWidget onUnload", "");
        this.n = 0;
        this.f = false;
        StrokeTextView strokeTextView = this.i;
        if (strokeTextView != null) {
            strokeTextView.setText("");
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        C1605200rlT c1605200rlT = this.f6171m;
        if (c1605200rlT != null) {
            c1605200rlT.detachView();
        }
        C1604940rl3 c1604940rl3 = this.l;
        if (c1604940rl3 != null) {
            ((ArrayList) c1604940rl3.f).clear();
            c1604940rl3.notifyDataSetChanged();
        }
        this.f6172t.clear();
        PluginProperty<Long> pluginProperty = LivePluginProperties.LJIILLIIL;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, 0L);
        PluginProperty<Long> pluginProperty2 = LivePluginProperties.LJIIZILJ;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, 0L);
        RelativeLayout relativeLayout = this.g;
        if (relativeLayout != null && (layoutParams = relativeLayout.getLayoutParams()) != null) {
            layoutParams.width = -2;
        }
        C1605000rl9 c1605000rl9 = this.o;
        if (c1605000rl9 != null) {
            ALogger.d("IncentiveInfoManager", "incentiveInfoManager release");
            c1605000rl9.LIZ();
            c1605000rl9.LJFF.setAdapter(null);
        }
        RelativeLayout relativeLayout2 = this.g;
        if (relativeLayout2 != null) {
            relativeLayout2.removeOnLayoutChangeListener(this.u);
        }
    }

    public final void Kg() {
        IRoom iRoomMiddlewareRoom;
        ILiveExperienceProxyService iLiveExperienceProxyService;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        ObservableSource observableSourceCompose;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this room enableClickOnline  : ");
        sb.append(this.q);
        ALogger.i("LiveRoomAudienceWidget", StringBuilderCache.release(sb));
        if (!this.q) {
            return;
        }
        if (!C06XS.LIZ.getValue().booleanValue() || ((iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService.user()) != null && iMiddlewareUserCenterUser2.isLogin())) {
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenter)) != null && (iLiveExperienceProxyService = (ILiveExperienceProxyService) ServiceManager.getService(ILiveExperienceProxyService.class)) != null) {
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                iLiveExperienceProxyService.showUserDialog(-1, context, dataCenter2, iRoomMiddlewareRoom);
            }
            C06XR.LIZ(this.d);
            return;
        }
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService2 != null && (iMiddlewareUserCenterUser = iMiddlewareUserService2.user()) != null) {
            Context context2 = this.context;
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setEnterFrom("live_detail");
            builder.setEnterMethod("click_live_rank");
            Observable<IBaseUser> observableLogin = iMiddlewareUserCenterUser.login(context2, builder.build());
            if (observableLogin != null && (observableSourceCompose = observableLogin.compose(getAutoUnbindTransformer())) != null) {
                observableSourceCompose.subscribe(new LiveEmptyObserver());
            }
        }
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.f = zBooleanValue;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        View view = this.contentView;
        if (view != null) {
            if (i != 1 && i != 8 && i != 16 && i != 256) {
                if (HwLayerOptHelper.liveRoomWatchUserWidgetEnable() && i == 2 && 2 != view.getLayerType()) {
                    view.setLayerType(2, null);
                    ALogger.i("ttlive_widget", "LiveRoomWatchUserWidget Set LAYER_TYPE_HARDWARE");
                    return;
                }
                return;
            }
            view.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        View view = this.contentView;
        if (view != null) {
            if (i != 1 && i != 8 && i != 16 && i != 256) {
                if (HwLayerOptHelper.liveRoomWatchUserWidgetEnable() && i == 2 && 2 == view.getLayerType()) {
                    view.setLayerType(0, null);
                    ALogger.i("ttlive_widget", "LiveRoomWatchUserWidget Set LAYER_TYPE_NONE");
                    return;
                }
                return;
            }
            view.setVisibility(0);
        }
    }

    public final void th(IRoom iRoom) {
        RoomViewStats viewStats;
        boolean z;
        if (!isViewValid()) {
            return;
        }
        if (iRoom != null) {
            IRoomAuthStatus roomAuthStatus = iRoom.getRoomAuthStatus();
            boolean z2 = true;
            if (roomAuthStatus != null && roomAuthStatus.isEnableRoomContributor()) {
                z = true;
            } else {
                z = false;
            }
            this.r = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("this room enableContributor  : ");
            sb.append(this.r);
            ALogger.i("LiveRoomAudienceWidget", StringBuilderCache.release(sb));
            IRoomAuthStatus roomAuthStatus2 = iRoom.getRoomAuthStatus();
            if (roomAuthStatus2 == null || !roomAuthStatus2.isEnableUpRightStatsFloatingLayer()) {
                z2 = false;
            }
            this.q = z2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("this room enableClickOnline  : ");
            sb2.append(this.q);
            ALogger.i("LiveRoomAudienceWidget", StringBuilderCache.release(sb2));
        }
        C1605200rlT c1605200rlT = this.f6171m;
        if (c1605200rlT != null) {
            Long lValueOf = null;
            if (iRoom != null) {
                viewStats = iRoom.getViewStats();
                lValueOf = Long.valueOf(iRoom.getRoomId());
            } else {
                viewStats = null;
            }
            c1605200rlT.LJJJJZI(viewStats, lValueOf);
        }
        Jg();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Boolean bool;
        boolean zBooleanValue;
        Boolean bool2;
        Boolean bool3;
        KVData kVData = (KVData) obj;
        if (isViewValid()) {
            boolean zBooleanValue2 = true;
            int i = 0;
            if (kVData != null) {
                String key2 = kVData.getKey();
                if ((key2 != null && key2.length() == 0) || (key = kVData.getKey()) == null) {
                    return;
                }
                int iHashCode = key.hashCode();
                if (iHashCode != 146203553) {
                    if (iHashCode != 294674590) {
                        if (iHashCode != 817781422 || !key.equals("cmd_enable_room_contributor")) {
                            return;
                        }
                        if (kVData != null && (bool3 = (Boolean) kVData.getData()) != null) {
                            zBooleanValue2 = bool3.booleanValue();
                        }
                        this.r = zBooleanValue2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cmd  isShowContributor is :  ");
                        sb.append(this.r);
                        ALogger.i("LiveRoomAudienceWidget", StringBuilderCache.release(sb));
                        NoTouchRecyclerView noTouchRecyclerView = this.j;
                        if (!this.r) {
                            i = 8;
                        }
                        UIUtils.setViewVisibility(noTouchRecyclerView, i);
                        return;
                    }
                    if (!key.equals("data_keyboard_status_douyin")) {
                        return;
                    }
                    if (kVData != null && (bool2 = (Boolean) kVData.getData()) != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    ViewGroup viewGroup = this.containerView;
                    if (zBooleanValue) {
                        i = 4;
                    }
                    UIUtils.setViewVisibility(viewGroup, i);
                    return;
                }
                if (!key.equals("cmd_enable_click_online")) {
                    return;
                }
                if (kVData != null && (bool = (Boolean) kVData.getData()) != null) {
                    zBooleanValue2 = bool.booleanValue();
                }
                this.q = zBooleanValue2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cmd  enableClickOnline is :  ");
                sb2.append(this.q);
                ALogger.i("LiveRoomAudienceWidget", StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0162, code lost:
    
        if ((r6 - r0.longValue()) < X.C1147104Ty.LIZ.getValue().intValue()) goto L68;
     */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b0  */
    @Override // X.InterfaceC1689806cn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void er(java.util.List<X.C1604930rl2> r11) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.widget.LiveRoomAudienceWidget.er(java.util.List):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RelativeLayout relativeLayout;
        StrokeTextView strokeTextView;
        NoTouchRecyclerView noTouchRecyclerView;
        ViewGroup viewGroup;
        StrokeTextView strokeTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = this.contentView;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sjf);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.contentView;
        if (view2 != null) {
            relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sje);
        } else {
            relativeLayout = null;
        }
        this.g = relativeLayout;
        View view3 = this.contentView;
        if (view3 != null) {
            strokeTextView = (StrokeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.omj);
        } else {
            strokeTextView = null;
        }
        this.i = strokeTextView;
        View view4 = this.contentView;
        if (view4 != null) {
            noTouchRecyclerView = (NoTouchRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._49d_res_0x7f0aca40);
        } else {
            noTouchRecyclerView = null;
        }
        this.j = noTouchRecyclerView;
        int i = 0;
        if (noTouchRecyclerView != null) {
            noTouchRecyclerView.setNestedScrollingEnabled(false);
        }
        View view5 = this.contentView;
        if (view5 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ga6);
        } else {
            viewGroup = null;
        }
        this.k = viewGroup;
        View view6 = this.contentView;
        if (view6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.akq)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        this.f6171m = new C1605200rlT();
        C1604940rl3 c1604940rl3 = new C1604940rl3(this.context, this.dataCenter, this.j);
        c1604940rl3.setHasStableIds(true);
        c1604940rl3.d = new InterfaceC1604920rl1() { // from class: X.0rlC
            @Override // X.InterfaceC1604920rl1
            public final void onShow() {
                this.LIZ.Kg();
            }
        };
        this.l = c1604940rl3;
        NoTouchRecyclerView noTouchRecyclerView2 = this.j;
        if (noTouchRecyclerView2 != null) {
            noTouchRecyclerView2.setItemAnimator(null);
            noTouchRecyclerView2.setLayoutManager(new SSLinearLayoutManager(noTouchRecyclerView2.getContext(), 0));
            noTouchRecyclerView2.setAdapter(this.l);
        }
        UIUtils.setClickListener(true, this.g, new ACListenerS40S0100000_2(this, 508));
        NoTouchRecyclerView noTouchRecyclerView3 = this.j;
        if (noTouchRecyclerView3 != null) {
            noTouchRecyclerView3.setVisibility(8);
        }
        LiveOnMeasureOptConfig value = LiveInfraSettingKeys.LIVE_ON_MEASURE_OPT_CONFIG.getValue();
        this.s = value;
        if (value != null && value.getWatchUserOnMeasureOpt() && (strokeTextView2 = this.i) != null) {
            Paint paint = new Paint();
            paint.setTextSize(strokeTextView2.getTextSize());
            do {
                float fMeasureText = paint.measureText(String.valueOf(i));
                if (fMeasureText > C1605020rlB.LIZ) {
                    C1605020rlB.LIZ = fMeasureText;
                }
                i++;
            } while (i < 10);
            C1605020rlB.LIZIZ = paint.measureText(".");
            C1605020rlB.LIZJ = paint.measureText("+");
            C1605020rlB.LIZLLL = paint.measureText("万");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v111, types: [X.0rlK] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Unit unit;
        ViewGroup.LayoutParams layoutParams;
        boolean zBooleanValue;
        boolean zIsNewFeedStyle;
        MiddlewareRoomContext middlewareRoomContext;
        IRoomModuleService iRoomModuleService;
        ILiveRoomBackendUtils liveRoomBackendUtils;
        long roomId;
        boolean z;
        int i;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyPl1;
        NoTouchRecyclerView noTouchRecyclerView;
        MiddlewareRoomContext middlewareRoomContext2;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableLJ;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyOl1;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyOl12;
        long roomId2;
        InterfaceC1605040rlD<C1605160rlP> interfaceC1605040rlD;
        Boolean bool;
        ALogger.i("updateWatchUser LiveRoomWatchUserWidget onLoad", "");
        if (new SSettingKey<Boolean>() { // from class: X.0Okd
            {
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            try {
                View view = this.contentView;
                if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) layoutParams).gravity = 5;
                        View view2 = this.contentView;
                        if (view2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                        }
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.r.w.liv191", "cor2ali2", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C1605200rlT c1605200rlT = this.f6171m;
        if (c1605200rlT != null) {
            c1605200rlT.attachView((C1605200rlT) this);
        }
        this.d = (IRoom) this.dataCenter.get("data_room", (String) null);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.e = zBooleanValue;
        C1605200rlT c1605200rlT2 = this.f6171m;
        if (c1605200rlT2 != null) {
            c1605200rlT2.c = zBooleanValue;
        }
        IMiddlewareRoomService iMiddlewareRoomService = (IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class);
        if (iMiddlewareRoomService != null) {
            zIsNewFeedStyle = iMiddlewareRoomService.isNewFeedStyle(this.dataCenter);
        } else {
            zIsNewFeedStyle = true;
        }
        C1604940rl3 c1604940rl3 = this.l;
        if (c1604940rl3 != null) {
            c1604940rl3.g = this.e;
            c1604940rl3.a = this.dataCenter;
            c1604940rl3.b = zIsNewFeedStyle;
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("data_keyboard_status_douyin", this);
            dataCenter2.observe("cmd_enable_click_online", this);
            dataCenter2.observe("cmd_enable_room_contributor", this);
        }
        AConsumerS119S0100000_32 aConsumerS119S0100000_32 = new AConsumerS119S0100000_32(this, 94);
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1605100rlJ.class);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        ((InterfaceC918970Zue) observableLIZIZ.compose(new C945080aal()).as(autoDispose())).LIZ(aConsumerS119S0100000_32);
        if (this.k != null && this.h != null) {
            Context context = this.context;
            DataCenter dataCenter3 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
            C1627510sLS c1627510sLS = this.dataContext;
            ViewGroup viewGroup = this.k;
            Intrinsics.checkNotNull(viewGroup);
            IRoom iRoom = this.d;
            View view3 = this.h;
            Intrinsics.checkNotNull(view3);
            final C1605000rl9 c1605000rl9 = new C1605000rl9(context, dataCenter3, c1627510sLS, viewGroup, iRoom, view3);
            ALogger.d("IncentiveInfoManager", "adapter init");
            ((ArrayList) c1605000rl9.LJIIIIZZ).clear();
            C1605300rld c1605300rld = c1605000rl9.LJI;
            if (c1605300rld != null && (interfaceC1605040rlD = c1605300rld.LJ) != null) {
                interfaceC1605040rlD.onChange();
            }
            C1605300rld c1605300rld2 = new C1605300rld(c1605000rl9.LJIIIIZZ, c1605000rl9.LIZIZ, c1605000rl9.LJ);
            c1605000rl9.LJI = c1605300rld2;
            c1605000rl9.LJFF.setAdapter(c1605300rld2);
            c1605000rl9.LJFF.setItemHolderPool(c1605000rl9.LJII);
            ((ArrayList) c1605000rl9.LJIIIIZZ).clear();
            c1605000rl9.LIZ();
            List<InterfaceC1604990rl8<C1605120rlL>> list = c1605000rl9.LJIIIZ;
            ArrayList arrayList = new ArrayList();
            DataCenter dataCenter4 = c1605000rl9.LIZIZ;
            if (dataCenter4 != null && C079C.LIZ(dataCenter4, false)) {
                arrayList.add(new FreshmanSupportInfoDataChangeMonitor(c1605000rl9.LIZ, c1605000rl9.LIZLLL, c1605000rl9.LIZIZ));
            }
            if (LiveInfraSettingKeys.LIVE_FLOW_STIMULATE_CONFIG.getValue().LIZ) {
                arrayList.add(new AnchorTrafficSupportDataChangeMonitor(c1605000rl9.LIZ, c1605000rl9.LIZLLL, c1605000rl9.LIZIZ));
            }
            if (new SSettingKey<Boolean>() { // from class: X.0Okj
                {
                    Boolean bool2 = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                arrayList.add(new C1605270rla(c1605000rl9.LIZ, c1605000rl9.LIZLLL, c1605000rl9.LIZIZ));
            }
            arrayList.add(new DouPlusDataChangeMonitor(c1605000rl9.LIZ, c1605000rl9.LIZLLL, c1605000rl9.LIZIZ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data monitors created, it's size ");
            sb.append(arrayList.size());
            ALogger.d("IncentiveInfoManager", StringBuilderCache.release(sb));
            ((ArrayList) list).addAll(arrayList);
            Iterator it = ((ArrayList) c1605000rl9.LJIIIZ).iterator();
            while (it.hasNext()) {
                InterfaceC1604990rl8 interfaceC1604990rl8 = (InterfaceC1604990rl8) it.next();
                interfaceC1604990rl8.LIZ();
                interfaceC1604990rl8.LIZIZ(new InterfaceC1605130rlM<C1605120rlL>() { // from class: X.0rlK
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.InterfaceC1605130rlM
                    public final void onChange(C1605120rlL c1605120rlL) throws Resources.NotFoundException {
                        InterfaceC1605040rlD<C1605160rlP> interfaceC1605040rlD2;
                        InterfaceC1605390rlm interfaceC1605390rlm;
                        C1605420rlp c1605420rlpLIZ;
                        InterfaceC1605040rlD<C1605160rlP> interfaceC1605040rlD3;
                        C1605120rlL data = c1605120rlL;
                        Intrinsics.checkNotNullParameter(data, "data");
                        C1605000rl9 c1605000rl92 = c1605000rl9;
                        c1605000rl92.getClass();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("change tab dataSet.the operate is ");
                        sb2.append(data.LIZ);
                        sb2.append("\tthe tabData is ");
                        sb2.append(data.LIZIZ);
                        ALogger.d("IncentiveInfoManager", StringBuilderCache.release(sb2));
                        int i2 = C773970UHo.LIZ[data.LIZ.ordinal()];
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 == 3) {
                                    if (((ArrayList) c1605000rl92.LJIIIIZZ).contains(data.LIZIZ)) {
                                        c1605000rl92.LIZJ(data);
                                    }
                                    c1605000rl92.LJFF.LIZLLL(((ArrayList) c1605000rl92.LJIIIIZZ).indexOf(data.LIZIZ));
                                    return;
                                }
                                throw new NoWhenBranchMatchedException();
                            }
                            ((ArrayList) c1605000rl92.LJIIIIZZ).remove(data.LIZIZ);
                            c1605000rl92.LIZIZ();
                            C1605300rld c1605300rld3 = c1605000rl92.LJI;
                            if (c1605300rld3 != null && (interfaceC1605040rlD3 = c1605300rld3.LJ) != null) {
                                interfaceC1605040rlD3.onChange();
                            }
                            C1605050rlE<InterfaceC1605390rlm> c1605050rlE = c1605000rl92.LJII;
                            int iLIZ = c1605050rlE.LIZ(data.LIZIZ.LIZ.getValue(), data.LIZIZ.LJ);
                            if (iLIZ == -1) {
                                return;
                            }
                            Pair pair = c1605050rlE.LIZ[iLIZ];
                            if (pair != null && (interfaceC1605390rlm = (InterfaceC1605390rlm) pair.getSecond()) != null && (c1605420rlpLIZ = C1605310rle.LIZ(interfaceC1605390rlm.getItemView())) != null) {
                                c1605420rlpLIZ.LIZ = null;
                                c1605420rlpLIZ.LIZIZ = null;
                            }
                            c1605050rlE.LIZ[iLIZ] = 0;
                            return;
                        }
                        if (((ArrayList) c1605000rl92.LJIIIIZZ).contains(data.LIZIZ)) {
                            c1605000rl92.LIZJ(data);
                        } else {
                            List<C1605160rlP> list2 = c1605000rl92.LJIIIIZZ;
                            C1605160rlP c1605160rlP = new C1605160rlP(data.LIZIZ.LIZ);
                            C1605160rlP c1605160rlP2 = data.LIZIZ;
                            c1605160rlP.LIZJ = c1605160rlP2.LIZJ;
                            c1605160rlP.LIZIZ = c1605160rlP2.LIZIZ;
                            c1605160rlP.LIZLLL = c1605160rlP2.LIZLLL;
                            c1605160rlP.LJ = c1605160rlP2.LJ;
                            ((ArrayList) list2).add(c1605160rlP);
                            C1605300rld c1605300rld4 = c1605000rl92.LJI;
                            if (c1605300rld4 != null && (interfaceC1605040rlD2 = c1605300rld4.LJ) != null) {
                                interfaceC1605040rlD2.onChange();
                            }
                        }
                        if (!data.LIZJ) {
                            return;
                        }
                        c1605000rl92.LJFF.LIZJ(((ArrayList) c1605000rl92.LJIIIIZZ).indexOf(data.LIZIZ), data.LIZLLL);
                    }
                });
            }
            this.o = c1605000rl9;
            if (C06KL.LIZIZ(this.dataCenter)) {
                UIUtils.updateLayout(this.h, -3, this.c);
                ViewGroup viewGroup2 = this.k;
                if (viewGroup2 != null) {
                    viewGroup2.addOnLayoutChangeListener(this.u);
                }
            }
        }
        C1GQ6 c1gq6 = new C1GQ6() { // from class: X.06eA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String ownerUserIdString;
                String idStr;
                ViewTreeObserver viewTreeObserver;
                final C1605200rlT c1605200rlT3;
                IBaseUser owner;
                ILiveDouPlusService iLiveDouPlusService;
                IMiddlewareUserCenter iMiddlewareUserCenterUser;
                IBaseUser currentUser;
                final LiveRoomAudienceWidget liveRoomAudienceWidget = this.c;
                String secUid = null;
                if (!liveRoomAudienceWidget.e) {
                    try {
                        String[] strArr = {"money", "fans", "nothing", "room_money"};
                        HashMap map = new HashMap();
                        IRoom iRoom2 = liveRoomAudienceWidget.d;
                        if (iRoom2 == null || (ownerUserIdString = iRoom2.getOwnerUserIdString()) == null) {
                            ownerUserIdString = "";
                        }
                        map.put("anchor_id", ownerUserIdString);
                        IRoom iRoom3 = liveRoomAudienceWidget.d;
                        if (iRoom3 != null) {
                            idStr = iRoom3.getIdStr();
                        } else {
                            idStr = null;
                        }
                        map.put("room_id", String.valueOf(idStr));
                        map.put("rank_type", strArr[3]);
                        IHostLog iHostLog = (IHostLog) ServiceManager.getService(IHostLog.class);
                        if (iHostLog != null) {
                            iHostLog.logV3("livesdk_live_room_info", map);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.r.w.liv191", "pre2volo", "java/lang/Exception", ProfileManager.VERSION);
                        Logger.throwException(e);
                    }
                }
                liveRoomAudienceWidget.th(liveRoomAudienceWidget.d);
                liveRoomAudienceWidget.runWithRoomEntered(new ALambdaS887S0100000_3(liveRoomAudienceWidget, 141));
                IRoom iRoom4 = liveRoomAudienceWidget.d;
                if (iRoom4 != null && (c1605200rlT3 = liveRoomAudienceWidget.f6171m) != null && (owner = iRoom4.getOwner()) != null && (!c1605200rlT3.c)) {
                    long id = iRoom4.getId();
                    IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                    if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
                        secUid = currentUser.getSecUid();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(secUid);
                    sb2.append(id);
                    if (DouPlusUtil.LJI(StringBuilderCache.release(sb2)).LIZ().booleanValue() && (iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class)) != null) {
                        String secUid2 = owner.getSecUid();
                        secUid2.toString();
                        iLiveDouPlusService.getDouLiveIndicatorStatus(secUid2, id, false, new InterfaceC1698806eF() { // from class: X.06eC
                            @Override // X.InterfaceC1698806eF
                            public final void onChanged(Object obj) {
                                C1698606eD c1698606eD = (C1698606eD) obj;
                                if (c1698606eD != null && c1605200rlT3.getViewInterface() != null) {
                                    int i2 = c1698606eD.LIZ;
                                    int i3 = c1698606eD.LIZIZ;
                                    if (i2 != 1 && i2 != 4) {
                                        return;
                                    }
                                    RxBus.LIZJ().LIZ(new C1698706eE(Integer.valueOf(i2), Integer.valueOf(i3)));
                                }
                            }
                        });
                    }
                }
                NoTouchRecyclerView noTouchRecyclerView2 = liveRoomAudienceWidget.j;
                if (noTouchRecyclerView2 != null && (viewTreeObserver = noTouchRecyclerView2.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.06eB
                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            int width;
                            ViewTreeObserver viewTreeObserver2;
                            NoTouchRecyclerView noTouchRecyclerView3 = liveRoomAudienceWidget.j;
                            if (noTouchRecyclerView3 != null) {
                                width = noTouchRecyclerView3.getWidth();
                                if (width < 0) {
                                    return;
                                }
                            } else {
                                width = 0;
                            }
                            LiveRoomAudienceWidget liveRoomAudienceWidget2 = liveRoomAudienceWidget;
                            int i2 = liveRoomAudienceWidget2.p;
                            if (width <= i2 * 2) {
                                NoTouchRecyclerView noTouchRecyclerView4 = liveRoomAudienceWidget2.j;
                                if (noTouchRecyclerView4 != null) {
                                    noTouchRecyclerView4.setFadingEdgeLength(LiveRoomAudienceWidget.w);
                                }
                            } else {
                                NoTouchRecyclerView noTouchRecyclerView5 = liveRoomAudienceWidget2.j;
                                if (noTouchRecyclerView5 != null) {
                                    noTouchRecyclerView5.setFadingEdgeLength(i2);
                                }
                            }
                            NoTouchRecyclerView noTouchRecyclerView6 = liveRoomAudienceWidget.j;
                            if (noTouchRecyclerView6 != null && (viewTreeObserver2 = noTouchRecyclerView6.getViewTreeObserver()) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                            }
                        }
                    });
                }
                LIZIZ(true);
            }

            {
                super("live_room_watch_widget_load");
            }
        };
        C1627510sLS c1627510sLS2 = this.dataContext;
        if (c1627510sLS2 != null) {
            if (C1539405td.LIZ.getValue().booleanValue()) {
                UIUtils.setViewVisibility(this.contentView, 0);
            } else {
                ILiveExperienceProxyService iLiveExperienceProxyService = (ILiveExperienceProxyService) ServiceManager.getService(ILiveExperienceProxyService.class);
                if (iLiveExperienceProxyService != null) {
                    View contentView = this.contentView;
                    Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                    iLiveExperienceProxyService.scheduleP0WidgetLoadTask(c1627510sLS2, c1gq6, contentView);
                }
            }
            ILiveExperienceProxyService iLiveExperienceProxyService2 = (ILiveExperienceProxyService) ServiceManager.getService(ILiveExperienceProxyService.class);
            if (iLiveExperienceProxyService2 != null) {
                C1627510sLS c1627510sLS3 = this.dataContext;
                IRoom iRoom2 = this.d;
                if (iRoom2 != null) {
                    roomId2 = iRoom2.getRoomId();
                } else {
                    roomId2 = 0;
                }
                iLiveExperienceProxyService2.requestRankBackend(c1627510sLS3, roomId2, this, new InterfaceC1604950rl4() { // from class: X.0rl7
                    @Override // X.InterfaceC1604950rl4
                    public final void LIZ(List<C1604930rl2> list2) {
                        this.LIZ.er(list2);
                    }
                });
            }
        }
        MiddlewareRoomContext middlewareRoomContext3 = getMiddlewareRoomContext();
        if ((middlewareRoomContext3 == null || (interfaceC1162704ZyOl12 = middlewareRoomContext3.Ol1()) == null || !Intrinsics.areEqual(interfaceC1162704ZyOl12.getValue(), Boolean.TRUE)) && (((middlewareRoomContext = getMiddlewareRoomContext()) == null || (interfaceC1162704ZyPl1 = middlewareRoomContext.Pl1()) == null || !Intrinsics.areEqual(interfaceC1162704ZyPl1.getValue(), Boolean.TRUE)) && (iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)) != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null)) {
            IRoom iRoom3 = this.d;
            if (iRoom3 != null) {
                roomId = iRoom3.getRoomId();
            } else {
                roomId = 0;
            }
            C1627510sLS c1627510sLS4 = this.dataContext;
            BackendSwitchConfig value = LiveInfraSettingKeys.LIVE_ROOM_BACKEND_BUSINESS_SWITCH.getValue();
            if (value != null && value.getRank()) {
                z = true;
            } else {
                z = false;
            }
            i = 0;
            ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, roomId, c1627510sLS4, RoomRankMessage.class, AFLambdaS330S0000000_32.get$arr$(50), null, new ALambdaS1017S0100000_32(this, 2), null, this, null, z, false, false, 3152, null);
        } else {
            i = 0;
        }
        MiddlewareRoomContext middlewareRoomContext4 = getMiddlewareRoomContext();
        if (middlewareRoomContext4 != null && (interfaceC1162704ZyOl1 = middlewareRoomContext4.Ol1()) != null) {
            interfaceC1162704ZyOl1.setValue(Boolean.TRUE);
        }
        if (RoomUserInfoUtil.LIZ(this.dataCenter) && (middlewareRoomContext2 = getMiddlewareRoomContext()) != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) middlewareRoomContext2.K7.LIZ(middlewareRoomContext2, MiddlewareRoomContext.z8[261])) != null) {
            NoTouchRecyclerView noTouchRecyclerView2 = this.j;
            if (noTouchRecyclerView2 != null && Intrinsics.areEqual((Float) interfaceC1162704Zy.getValue(), 0.0f) && noTouchRecyclerView2.getAlpha() != 0.3f) {
                noTouchRecyclerView2.setAlpha(0.3f);
            }
            NoTouchRecyclerView noTouchRecyclerView3 = this.j;
            if (noTouchRecyclerView3 != null && Intrinsics.areEqual((Float) interfaceC1162704Zy.getValue(), 1.0f) && noTouchRecyclerView3.getAlpha() != 1.0f) {
                noTouchRecyclerView3.setAlpha(1.0f);
            }
            this.f6172t.add(Disposables.LIZ(new AActionS571S0100000_3(this, 5)));
            Observable observableOnValueChanged = interfaceC1162704Zy.onValueChanged();
            if (observableOnValueChanged != null && (observableLJ = RxUtilKt.LJ(observableOnValueChanged)) != null && (disposableSubscribe = observableLJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS887S0100000_3(this, 140), 93))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.f6172t);
            }
        }
        if (C06KL.LIZIZ(this.dataCenter) && (noTouchRecyclerView = this.j) != null) {
            LayoutParamExtensionsKt.LJIIL(noTouchRecyclerView, i);
        }
    }

    public final void Lg(int i, String str) {
        int iLJIIIIZZ;
        boolean z;
        int iLJIIIIZZ2;
        int i2;
        int i3;
        int i4;
        int i5;
        if (this.e) {
            StrokeTextView strokeTextView = this.i;
            if (strokeTextView != null) {
                if (i < 100000) {
                    strokeTextView.setMinWidth(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d63));
                    strokeTextView.setPadding(0, 0, 0, 0);
                    return;
                } else {
                    strokeTextView.setMinWidth(0);
                    int i6 = x;
                    strokeTextView.setPadding(i6, 0, i6, 0);
                    return;
                }
            }
            return;
        }
        if (C06KL.LIZIZ(this.dataCenter)) {
            iLJIIIIZZ = this.c;
        } else {
            iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d64);
        }
        LiveOnMeasureOptConfig liveOnMeasureOptConfig = this.s;
        if (liveOnMeasureOptConfig != null && liveOnMeasureOptConfig.getWatchUserOnMeasureOpt()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (str == null) {
                i3 = 0;
            } else {
                char[] charArray = str.toCharArray();
                Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
                int i7 = 0;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                for (char c : charArray) {
                    if (c == '+') {
                        i9++;
                    } else if (c == '.') {
                        i8++;
                    } else if ('0' <= c && c < ':') {
                        i7++;
                    } else {
                        i10++;
                    }
                }
                i3 = (int) ((i7 * C1605020rlB.LIZ) + (i8 * C1605020rlB.LIZIZ) + (i9 * C1605020rlB.LIZJ) + (i10 * C1605020rlB.LIZLLL));
            }
            if (i < 100) {
                i4 = 0;
            } else {
                i4 = this.a * 2;
            }
            int iMax = Math.max(i3 + i4, iLJIIIIZZ);
            if (i < 100) {
                i5 = 0;
            } else {
                i5 = this.b;
            }
            StrokeTextView strokeTextView2 = this.i;
            if (strokeTextView2 == null) {
                return;
            }
            if (strokeTextView2.getWidth() != iMax) {
                strokeTextView2.setWidth(iMax);
            }
            if (strokeTextView2.getPaddingLeft() == i5 && strokeTextView2.getPaddingRight() == i5) {
                return;
            }
            strokeTextView2.setPadding(i5, 0, i5, 0);
            return;
        }
        if (i < 100) {
            iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070d64);
            i2 = 0;
        } else {
            iLJIIIIZZ2 = 0;
            i2 = w;
        }
        StrokeTextView strokeTextView3 = this.i;
        if (strokeTextView3 == null) {
            return;
        }
        if (strokeTextView3.getMinWidth() != iLJIIIIZZ2) {
            strokeTextView3.setMinWidth(iLJIIIIZZ2);
        }
        if (strokeTextView3.getPaddingLeft() == i2 && strokeTextView3.getPaddingRight() == i2) {
            return;
        }
        strokeTextView3.setPadding(i2, 0, i2, 0);
    }

    public static void Ig(Long l, String str, List list) {
        long jLongValue;
        String str2;
        List<C1604930rl2> listTake;
        String str3;
        String idString;
        String webcastId;
        IImageModel avatarThumb;
        List<String> urls;
        InterfaceC1703006ev border;
        ImageModel imageModelLIZJ;
        List<String> urls2;
        try {
            JSONArray jSONArray = new JSONArray();
            if (list != null && (listTake = CollectionsKt___CollectionsKt.take(list, 3)) != null) {
                for (C1604930rl2 c1604930rl2 : listTake) {
                    JSONObject jSONObject = new JSONObject();
                    IBaseUser iBaseUser = c1604930rl2.LIZ;
                    String str4 = null;
                    if (iBaseUser != null && (border = iBaseUser.getBorder()) != null && (imageModelLIZJ = ((C0AXZ) border).LIZJ()) != null && (urls2 = imageModelLIZJ.getUrls()) != null) {
                        str3 = urls2.get(0);
                    } else {
                        str3 = null;
                    }
                    jSONObject.put("avatar_border_url", str3);
                    IBaseUser iBaseUser2 = c1604930rl2.LIZ;
                    if (iBaseUser2 != null && (avatarThumb = iBaseUser2.getAvatarThumb()) != null && (urls = avatarThumb.getUrls()) != null) {
                        str4 = urls.get(0);
                    }
                    jSONObject.put("avatar_url", str4);
                    IBaseUser iBaseUser3 = c1604930rl2.LIZ;
                    String str5 = "";
                    if (iBaseUser3 == null || (idString = iBaseUser3.getIdString()) == null) {
                        idString = "";
                    }
                    jSONObject.put("user_id", idString);
                    IBaseUser iBaseUser4 = c1604930rl2.LIZ;
                    if (iBaseUser4 != null && (webcastId = iBaseUser4.getWebcastId()) != null) {
                        str5 = webcastId;
                    }
                    jSONObject.put("webcast_id", str5);
                    jSONArray.put(jSONObject);
                }
            }
            MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
            Pair[] pairArr = new Pair[3];
            long jLongValue2 = -1;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            pairArr[0] = TuplesKt.to("audience_count_num", String.valueOf(jLongValue));
            if (str == null) {
                str2 = GeckoXAdapter.INVALID_BUCKET_ID;
            } else {
                str2 = str;
            }
            pairArr[1] = TuplesKt.to("audience_count_str", str2);
            pairArr[2] = TuplesKt.to("user_list", jSONArray.toString());
            middlewareLiveLoggerInst.sendLog("live_rd_client_online_user_info", MapsKt__MapsKt.mapOf(pairArr), Integer.TYPE, C274780Aj3.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("audience_count_num : ");
            if (l != null) {
                jLongValue2 = l.longValue();
            }
            sb.append(jLongValue2);
            sb.append(" ___ audience_count_str ");
            if (str == null) {
                str = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            sb.append(str);
            sb.append(" ___ user_list");
            sb.append(jSONArray);
            ALogger.i("live_rd_client_online_user_info", StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.r.w.liv191", "lran1iref", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x008d, code lost:
    
        if ((r4 - r0.longValue()) < X.C1147104Ty.LIZ.getValue().intValue()) goto L20;
     */
    @Override // X.InterfaceC1689806cn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yv(long r9, java.lang.String r11, java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.widget.LiveRoomAudienceWidget.Yv(long, java.lang.String, java.lang.String, boolean):void");
    }
}
