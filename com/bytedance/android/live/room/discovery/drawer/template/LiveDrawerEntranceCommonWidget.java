package com.bytedance.android.live.room.discovery.drawer.template;

import X.C04YG;
import X.C0B36;
import X.C1127404Mj;
import X.C1295704vQ;
import X.C1408390me2;
import X.C1593260rSD;
import X.C1621630sBy;
import X.C1E2R;
import X.C1E2Z;
import X.C1ELP;
import X.C1GQ6;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C275840Akl;
import X.C276620Am1;
import X.C286110B3e;
import X.C289910BHu;
import X.C912290Zjs;
import X.C912330Zjw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1593270rSE;
import X.InterfaceC1668106Yi;
import X.InterfaceC1702406ep;
import X.InterfaceC2278981E2b;
import X.InterfaceC912590ZkM;
import X.RunnableC912310Zju;
import X.RunnableC912350Zjy;
import Y.AConsumerS136S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.res.Configuration;
import android.graphics.drawable.Animatable;
import android.os.Bundle;
import android.os.Message;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.view.LiveCircleView;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.discovery.drawer.processor.MARQUEE_TRIGGER_STYLE;
import com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveEntranceMarqueeProcessorController;
import com.bytedance.android.live.room.discovery.drawer.processor.MoreLiveMarqueeProcessorContext;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.performance.HwLayerOptHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.DrawerConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFeedData;
import com.bytedance.android.livesdkapi.depend.model.live.VerticalTypeInfo;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeDrawer, needDynamicControl = true, type = PlayerViewControl.Type.TOP)
/* loaded from: classes46.dex */
public final class LiveDrawerEntranceCommonWidget extends LiveRecyclableWidget implements Observer<KVData>, WeakHandler.IHandler, InterfaceC1593270rSE, InterfaceC1668106Yi {
    public static final List<String> F = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow"});
    public static boolean G = true;
    public final C912290Zjs A;
    public final RunnableC912310Zju B;
    public final RunnableC912350Zjy C;
    public boolean D;
    public Disposable E;
    public Room a;
    public DrawerConfig b;
    public SimpleDraweeView c;
    public boolean d;
    public Disposable e;
    public TextView f;
    public View g;
    public View h;
    public SimpleDraweeView i;
    public LiveCircleView j;
    public View k;
    public C1ELP l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f6157m;
    public boolean n;
    public boolean o;
    public long p;
    public final WeakHandler q;
    public C275840Akl r;
    public Boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6158t;
    public MoreLiveEntranceMarqueeProcessorController u;
    public boolean v;
    public final int w;
    public boolean x;
    public ScheduledFuture<?> y;
    public C912330Zjw z;

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Bc() {
        return C1593260rSD.LIZIZ(this);
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ String Wb() {
        return C1593260rSD.LIZJ(this);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3834;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a205";
    }

    @Override // X.InterfaceC1593270rSE
    public final String na() {
        return "LiveDrawerEntranceCommonWidget";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 10;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return this.s;
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        return this.contentView;
    }

    public final InterfaceC2278981E2b th() {
        return (InterfaceC2278981E2b) this.f6158t.getValue();
    }

    public final Float Ig() {
        DrawerConfig.EntranceIcon entranceIcon;
        String height;
        DrawerConfig drawerConfig = this.b;
        if (drawerConfig != null && (entranceIcon = drawerConfig.getEntranceIcon()) != null && (height = entranceIcon.getHeight()) != null) {
            return Float.valueOf(Float.parseFloat(height));
        }
        return null;
    }

    public final boolean Lg() {
        Room room;
        InterfaceC2278981E2b interfaceC2278981E2bTh = th();
        if (interfaceC2278981E2bTh != null && interfaceC2278981E2bTh.LIZIZ(C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2)) && (room = this.a) != null && !room.withAggregateColumn) {
            return true;
        }
        return false;
    }

    public final boolean vh() {
        DrawerConfig.EntranceLayout entranceLayout;
        DrawerConfig drawerConfig = this.b;
        if (drawerConfig != null && (entranceLayout = drawerConfig.getEntranceLayout()) != null && entranceLayout.getLayoutParams() == 1) {
            return OrientationUtils.LJIIL();
        }
        if (!C286110B3e.LIZIZ()) {
            return false;
        }
        return OrientationUtils.LJIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0067  */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0Zju] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Zjy] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveDrawerEntranceCommonWidget() {
        /*
            r3 = this;
            r3.<init>()
            com.bytedance.common.utility.collection.WeakHandler r1 = new com.bytedance.common.utility.collection.WeakHandler
            r1.<init>(r3)
            java.lang.String r0 = "LiveDrawerEntranceCommonWidget_<init>_mWeakHandler"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            com.bytedance.common.utility.collection.WeakHandler r1 = (com.bytedance.common.utility.collection.WeakHandler) r1
            r3.q = r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.s = r0
            r0 = 36
            kotlin.jvm.internal.AFLambdaS347S0000000_49 r0 = kotlin.jvm.internal.AFLambdaS347S0000000_49.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS347S0000000_49 r0 = (kotlin.jvm.internal.AFLambdaS347S0000000_49) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r3.f6158t = r0
            X.06cN r0 = X.C1687206cN.LIZ
            java.lang.Object r0 = r0.getValue()
            X.06cO r0 = (X.C1687306cO) r0
            int r0 = r0.LIZIZ()
            r3.w = r0
            X.0Zjr r0 = X.C912280Zjr.LIZ
            java.lang.Object r0 = r0.getValue()
            X.0Zjs r0 = (X.C912290Zjs) r0
            r3.A = r0
            X.0Zju r0 = new X.0Zju
            r0.<init>()
            r3.B = r0
            X.0Zjy r0 = new X.0Zjy
            r0.<init>()
            r3.C = r0
            java.lang.Class<com.bytedance.android.live.room.api.experience.service.ILiveExpOptService> r0 = com.bytedance.android.live.room.api.experience.service.ILiveExpOptService.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService r2 = (com.bytedance.android.live.room.api.experience.service.ILiveExpMiddlewareService) r2
            if (r2 == 0) goto L67
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r3.dataCenter
            X.0rup r0 = X.C1611000rup.LJ
            X.0sAn r0 = r2.getSceneState(r1, r0)
            if (r0 == 0) goto L67
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L67
        L64:
            r3.D = r0
            return
        L67:
            r0 = 0
            goto L64
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.drawer.template.LiveDrawerEntranceCommonWidget.<init>():void");
    }

    public final void Bh() {
        String text;
        DrawerConfig.EntranceTitle entranceTitle;
        String strLJII;
        if (Lg()) {
            ALogger.i("LiveDrawerEntrance", "moreLiveToLiveTab setText call");
            InterfaceC2278981E2b interfaceC2278981E2bTh = th();
            if (interfaceC2278981E2bTh == null || (strLJII = interfaceC2278981E2bTh.LJII()) == null) {
                strLJII = "更多直播";
            }
            UIUtils.setText(this.f, strLJII);
            return;
        }
        DrawerConfig drawerConfig = this.b;
        if (drawerConfig != null && (entranceTitle = drawerConfig.getEntranceTitle()) != null) {
            text = entranceTitle.getText();
            if (text != null && text.length() > 4) {
                Ch(52.0f);
            }
        } else {
            text = null;
        }
        UIUtils.setText(this.f, text);
    }

    public final void Kg() {
        LiveData factor$default;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "drawer_preload", Boolean.FALSE, false, false, 12, null)) != null && Intrinsics.areEqual(factor$default.getValue(), Boolean.TRUE)) {
            HashMap map = new HashMap();
            map.put("predict_action", "strategy");
            Ah(null, map);
            C2359291HGy.LIZLLL().sendLog("livesdk_liveai_drawer_predict", map, new Object[0]);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        if (this.D) {
            return null;
        }
        if (vh()) {
            View view = this.contentView;
            if (view != null) {
                view.setTranslationX(0.0f);
            }
            return super.startShowAnimation();
        }
        float f = 120;
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "translationX", UtilityKotlinExtentionsKt.LJIIIZ(f), UtilityKotlinExtentionsKt.LJIIIZ(f)).setDuration(500L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.contentView, "translationX", UtilityKotlinExtentionsKt.LJIIIZ(f), 0.0f).setDuration(300L);
        Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2);
        animatorSet.start();
        return animatorSet;
    }

    public final boolean uh() {
        DrawerConfig drawerConfig;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        DrawerConfig.EntranceLayout entranceLayout;
        if (C1408390me2.LIZ.getValue().booleanValue()) {
            return true;
        }
        int i = this.w;
        if ((i == 1 || (i == 2 && !this.n)) && (((drawerConfig = this.b) == null || (entranceLayout = drawerConfig.getEntranceLayout()) == null || entranceLayout.getLayoutParams() != 1) && ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || !value.isMediaRoom()))) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC912590ZkM featureManager;
        InterfaceC912590ZkM featureManager2;
        this.dataCenter.removeObserver(this);
        C1ELP c1elp = this.l;
        if (c1elp != null) {
            c1elp.LIZ();
        }
        if (!this.n) {
            zh(false);
        }
        this.s = Boolean.FALSE;
        ScheduledFuture<?> scheduledFuture = this.y;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.y = null;
        }
        C912330Zjw c912330Zjw = this.z;
        if (c912330Zjw != null) {
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager2 = iFeatureService.getFeatureManager()) != null) {
                featureManager2.LJIIJ(c912330Zjw);
            }
            this.z = null;
        }
        MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController = this.u;
        if (moreLiveEntranceMarqueeProcessorController != null) {
            Job job = moreLiveEntranceMarqueeProcessorController.LIZJ;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            QmiHandler.removeCallbacksAndMessages2(moreLiveEntranceMarqueeProcessorController.LJFF, null);
            Iterator it = ((ArrayList) moreLiveEntranceMarqueeProcessorController.LJ).iterator();
            while (it.hasNext()) {
                ((C1E2Z) it.next()).LIZ();
            }
        }
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.B);
        IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService2 != null && (featureManager = iFeatureService2.getFeatureManager()) != null) {
            featureManager.LJIILL("drawer_preload_already", Boolean.FALSE, FeatureType.DYNAMIC);
        }
        Disposable disposable = this.E;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void xh() {
        String text;
        DrawerConfig.EntranceTitle entranceTitle;
        String enterFromMerge;
        String str;
        C0B36 liveOntologyRecord;
        String enterFromMerge2;
        C0B36 liveOntologyRecord2;
        HashMap map = new HashMap();
        if (this.n) {
            text = "follow";
        } else {
            DrawerConfig drawerConfig = this.b;
            if (drawerConfig == null || (entranceTitle = drawerConfig.getEntranceTitle()) == null || (text = entranceTitle.getText()) == null) {
                text = LiveAudienceAvatarConfig.DEFAULT;
            }
        }
        map.put("status", text);
        ILiveService liveService = TTLiveService.getLiveService();
        String str2 = "";
        if (liveService == null || (liveOntologyRecord2 = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord2.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        map.put("drawer_page", enterFromMerge);
        C2359291HGy.LIZLLL().sendLog("livesdk_more_anchor_popup", map, new C274780Aj3(), Room.class);
        this.p = 0L;
        HashMap map2 = new HashMap();
        if (OrientationUtils.LJIIL()) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        map2.put("screen_direction", str);
        map2.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        ILiveService liveService2 = TTLiveService.getLiveService();
        if (liveService2 != null && (liveOntologyRecord = liveService2.getLiveOntologyRecord()) != null && (enterFromMerge2 = liveOntologyRecord.getEnterFromMerge()) != null) {
            str2 = enterFromMerge2;
        }
        map2.put("drawer_page", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_drawer_entrance_show", map2, C274780Aj3.class, Room.class);
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        this.s = bool;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && 1 == message.what) {
            zh(false);
        }
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        boolean zIsPortrait;
        Intrinsics.checkNotNullParameter(key, "key");
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter, true);
        } else {
            zIsPortrait = true;
        }
        return !zIsPortrait;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PadConfigUtils.LIZJ()) {
            boolean z = false;
            if (configuration != null && configuration.orientation == 1) {
                z = true;
            }
            Jg(z);
        }
    }

    public final void Ch(float f) {
        TextView textView = this.f;
        if (textView != null) {
            textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setMarqueeRepeatLimit(-1);
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setFilters(new InputFilter[0]);
        }
        TextView textView4 = this.f;
        if (textView4 != null) {
            textView4.setMaxWidth(C1621630sBy.LIZJ(f));
        }
        TextView textView5 = this.f;
        if (textView5 != null) {
            textView5.requestFocusFromTouch();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        View view;
        View view2;
        if (i == 8 && (view2 = this.contentView) != null) {
            UtilityKotlinExtentionsKt.LJIJI(view2);
        }
        if (HwLayerOptHelper.newLiveDrawerEntranceWidgetEnable() && (view = this.contentView) != null && i == 2 && 2 != view.getLayerType()) {
            this.contentView.setLayerType(2, null);
            ALogger.i("ttlive_widget", "NewLiveDrawerEntranceWidget Set LAYER_TYPE_HARDWARE");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        View view;
        View view2;
        if (i == 8 && (view2 = this.contentView) != null) {
            UtilityKotlinExtentionsKt.LJIL(view2);
        }
        if (HwLayerOptHelper.newLiveDrawerEntranceWidgetEnable() && (view = this.contentView) != null && i == 2 && 2 == view.getLayerType()) {
            this.contentView.setLayerType(0, null);
            ALogger.i("ttlive_widget", "NewLiveDrawerEntranceWidget Set LAYER_TYPE_NONE");
        }
    }

    public final void onLiveEvent(LiveEvent liveEvent) {
        Disposable disposable = this.f6157m;
        if (disposable != null) {
            disposable.dispose();
        }
        if (!this.n) {
            return;
        }
        int action = liveEvent.getAction();
        if (5 == action || 17 == action || 8 == action || 78 == action || 6 == action) {
            zh(false);
            long jLongValue = C276620Am1.LIZ.getValue().longValue() * 1000;
            PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_DRAWER_ENTRANCE_FOLLOW_TIME;
            Long lValueOf = Long.valueOf(pluginProperty.LIZ().longValue() - jLongValue);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, lValueOf);
        }
    }

    public final void zh(boolean z) {
        SimpleDraweeView simpleDraweeView;
        DraweeController controller;
        Animatable animatable;
        DrawerConfig.EntranceIcon entranceIcon;
        this.n = false;
        this.v = false;
        this.x = false;
        this.o = false;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_more_entrance_follow", Boolean.FALSE);
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setAlpha(1.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setEllipsize(null);
        }
        TextView textView4 = this.f;
        if (textView4 != null) {
            textView4.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
        }
        if (uh()) {
            SimpleDraweeView simpleDraweeView2 = this.c;
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setVisibility(8);
            }
            View view = this.g;
            if (view != null) {
                view.setPadding(C1621630sBy.LIZJ(11.0f), 0, 0, 0);
            }
        } else {
            SimpleDraweeView simpleDraweeView3 = this.c;
            if (simpleDraweeView3 != null) {
                simpleDraweeView3.setVisibility(0);
            }
            View view2 = this.g;
            if (view2 != null) {
                view2.setPadding(0, 0, 0, 0);
            }
        }
        SimpleDraweeView simpleDraweeView4 = this.c;
        if (simpleDraweeView4 != null) {
            simpleDraweeView4.setAlpha(1.0f);
        }
        DrawerConfig drawerConfig = this.b;
        if (((drawerConfig != null && (entranceIcon = drawerConfig.getEntranceIcon()) != null && entranceIcon.getAnimStopMethod() == 1) || z) && (simpleDraweeView = this.c) != null && (controller = simpleDraweeView.getController()) != null && (animatable = controller.getAnimatable()) != null) {
            animatable.stop();
        }
        this.d = true;
        View view3 = this.h;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        C1ELP c1elp = this.l;
        if (c1elp != null) {
            c1elp.LIZ();
        }
        Bh();
    }

    public final void Jg(boolean z) {
        ViewGroup.LayoutParams layoutParams;
        DrawerConfig.EntranceLayout entranceLayout;
        DrawerConfig.EntranceLayout entranceLayout2;
        ViewGroup.LayoutParams layoutParams2;
        boolean z2 = true;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (z) {
            DrawerConfig drawerConfig = this.b;
            if (drawerConfig != null && (entranceLayout2 = drawerConfig.getEntranceLayout()) != null && entranceLayout2.getLayoutParams() == 1) {
                View view = this.g;
                if (view != null) {
                    view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08603c));
                }
                SimpleDraweeView simpleDraweeView = this.c;
                if (simpleDraweeView != null) {
                    layoutParams2 = simpleDraweeView.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams2;
                Float fIg = Ig();
                if (fIg != null) {
                    float fFloatValue = fIg.floatValue();
                    if (layoutParams4 != null) {
                        layoutParams4.height = (int) UtilityKotlinExtentionsKt.LJIIIZ(fFloatValue);
                        layoutParams4.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(fFloatValue);
                        layoutParams4.leftMargin = C1621630sBy.LIZJ(4.0f);
                        layoutParams4.rightMargin = C1621630sBy.LIZJ(2.0f);
                    }
                }
                SimpleDraweeView simpleDraweeView2 = this.c;
                if (simpleDraweeView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView2, layoutParams4);
                }
                View view2 = this.k;
                if (view2 != null) {
                    layoutParams3 = view2.getLayoutParams();
                }
                LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams3;
                if (layoutParams5 != null) {
                    layoutParams5.leftMargin = C1621630sBy.LIZJ(1.0f);
                    layoutParams5.rightMargin = C1621630sBy.LIZJ(12.0f);
                }
                View view3 = this.k;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams5);
                    return;
                }
                return;
            }
            return;
        }
        View view4 = this.g;
        if (view4 != null) {
            view4.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08603e));
        }
        SimpleDraweeView simpleDraweeView3 = this.c;
        if (simpleDraweeView3 != null) {
            layoutParams = simpleDraweeView3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams;
        View view5 = this.k;
        if (view5 != null) {
            layoutParams3 = view5.getLayoutParams();
        }
        LinearLayout.LayoutParams layoutParams7 = (LinearLayout.LayoutParams) layoutParams3;
        DrawerConfig drawerConfig2 = this.b;
        if (drawerConfig2 == null || (entranceLayout = drawerConfig2.getEntranceLayout()) == null || entranceLayout.getLayoutParams() != 1) {
            z2 = false;
        }
        if (z2) {
            View view6 = this.g;
            int iLIZJ = C1621630sBy.LIZJ(24.0f);
            if (view6 != null) {
                ViewGroup.LayoutParams layoutParams8 = view6.getLayoutParams();
                if (layoutParams8 != null) {
                    layoutParams8.width = -2;
                    layoutParams8.height = iLIZJ;
                }
                if (view6 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view6, layoutParams8);
                }
            }
            Float fIg2 = Ig();
            if (fIg2 != null) {
                float fFloatValue2 = fIg2.floatValue();
                if (layoutParams6 != null) {
                    layoutParams6.height = (int) UtilityKotlinExtentionsKt.LJIIIZ(fFloatValue2);
                    layoutParams6.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(fFloatValue2);
                    layoutParams6.leftMargin = C1621630sBy.LIZJ(8.0f);
                    layoutParams6.rightMargin = C1621630sBy.LIZJ(3.0f);
                }
            }
        } else {
            View view7 = this.g;
            int iLIZJ2 = C1621630sBy.LIZJ(20.0f);
            if (view7 != null) {
                ViewGroup.LayoutParams layoutParams9 = view7.getLayoutParams();
                if (layoutParams9 != null) {
                    layoutParams9.width = -2;
                    layoutParams9.height = iLIZJ2;
                }
                if (view7 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams9);
                }
            }
            Float fIg3 = Ig();
            if (fIg3 != null) {
                float fFloatValue3 = fIg3.floatValue();
                if (layoutParams6 != null) {
                    layoutParams6.height = (int) UtilityKotlinExtentionsKt.LJIIIZ(fFloatValue3);
                    layoutParams6.width = C1621630sBy.LIZJ(25.0f);
                }
            }
        }
        if (layoutParams7 != null) {
            layoutParams7.leftMargin = C1621630sBy.LIZJ(4.0f);
            layoutParams7.rightMargin = C1621630sBy.LIZJ(8.0f);
        }
        SimpleDraweeView simpleDraweeView4 = this.c;
        if (simpleDraweeView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView4, layoutParams6);
        }
        View view8 = this.k;
        if (view8 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, layoutParams7);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        SimpleDraweeView simpleDraweeView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        SimpleDraweeView simpleDraweeView2;
        LiveCircleView liveCircleView;
        final String reqFrom;
        C0B36 liveOntologyRecord;
        String title;
        C0B36 liveOntologyRecord2;
        DrawerConfig.AvatarArea avatarArea;
        View view;
        View view2 = this.contentView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (view2 != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.htc);
        } else {
            simpleDraweeView = null;
        }
        this.c = simpleDraweeView;
        View view3 = this.contentView;
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.entrance_text);
        } else {
            textView = null;
        }
        this.f = textView;
        View view4 = this.contentView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.htl);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view5 = this.contentView;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ale);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view6 = this.contentView;
        if (view6 != null) {
            simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.iv_avatar);
        } else {
            simpleDraweeView2 = null;
        }
        this.i = simpleDraweeView2;
        View view7 = this.contentView;
        if (view7 != null) {
            liveCircleView = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.mqt);
        } else {
            liveCircleView = null;
        }
        this.j = liveCircleView;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.htd);
        }
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (PadConfigUtils.LIZJ() && (view = this.k) != null) {
            LayoutParamExtensionsKt.LJIILIIL(view, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cc2));
        }
        C1ELP c1elp = new C1ELP(this.i, this.j);
        this.l = c1elp;
        boolean z = this.D;
        c1elp.LJIIIZ = z;
        if (z && c1elp.LIZIZ) {
            c1elp.LIZ();
        }
        C1ELP c1elp2 = this.l;
        if (c1elp2 != null) {
            c1elp2.LIZLLL.removeOnAttachStateChangeListener(c1elp2.LJIIJ);
            c1elp2.LIZLLL.addOnAttachStateChangeListener(c1elp2.LJIIJ);
            if (c1elp2.LIZJ) {
                c1elp2.LIZJ(0);
                c1elp2.LIZLLL();
            } else {
                c1elp2.LIZ();
                c1elp2.LIZJ(8);
            }
        }
        DrawerConfig drawerConfig = this.b;
        if (drawerConfig != null && (avatarArea = drawerConfig.getAvatarArea()) != null && avatarArea.getCanShowFollow() == 1) {
            this.f6157m = RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 100), 45));
        }
        final long jLongValue = C276620Am1.LIZ.getValue().longValue() * 1000;
        ILiveService liveService = TTLiveService.getLiveService();
        final String str = "";
        if (liveService == null || (liveOntologyRecord2 = liveService.getLiveOntologyRecord()) == null || (reqFrom = liveOntologyRecord2.getReqFrom()) == null) {
            reqFrom = "";
        }
        ILiveService liveService2 = TTLiveService.getLiveService();
        if (liveService2 != null && (liveOntologyRecord = liveService2.getLiveOntologyRecord()) != null && (title = liveOntologyRecord.getTitle()) != null) {
            str = title;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.contentView, new View.OnClickListener() { // from class: X.1E2a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view8) {
                ViewEventTracker.onViewClick(view8);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view8);
                } else {
                    OperateMonitor.onClick(view8, ViewOnClickListenerC2278971E2a.class.getName());
                    LIZ(this, view8);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:104:0x0212 A[Catch: Exception -> 0x0258, TryCatch #0 {Exception -> 0x0258, blocks: (B:102:0x020c, B:104:0x0212, B:106:0x021a, B:108:0x023d, B:109:0x0245), top: B:114:0x020c }] */
            /* JADX WARN: Removed duplicated region for block: B:116:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00ee  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0107  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void LIZ(X.ViewOnClickListenerC2278971E2a r15, android.view.View r16) {
                /*
                    Method dump skipped, instructions count: 613
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC2278971E2a.LIZ(X.1E2a, android.view.View):void");
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:0x01ac, code lost:
    
        if (r8.n == false) goto L108;
     */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 622
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.drawer.template.LiveDrawerEntranceCommonWidget.onChanged(java.lang.Object):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        DrawerConfig drawerConfig;
        boolean z;
        String text;
        DrawerConfig.EntranceTitle entranceTitle;
        C275840Akl c275840Akl;
        MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHm1;
        DrawerConfig drawerConfig2;
        DrawerConfig.EntranceLayout entranceLayout;
        FragmentActivity fragmentActivity;
        InterfaceC1702406ep<DelegateWidgetLoadTaskScheduler> interfaceC1702406epQn1;
        DrawerConfig drawerConfig3;
        String str;
        VerticalTypeInfo verticalTypeInfo;
        RoomFeedData roomFeedData;
        Integer numValueOf = null;
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        this.a = room;
        if (room != null && (roomFeedData = room.roomFeedData) != null) {
            drawerConfig = roomFeedData.getDrawerConfig();
        } else {
            drawerConfig = null;
        }
        this.b = drawerConfig;
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("DATA_DRAWER_LAYOUT_IS_OPEN", this);
        dataCenter.observeForever("data_keyboard_status_douyin", this);
        dataCenter.observe("dta_smart_client_update_drawer_feed", this);
        dataCenter.observe("cmd_widget_loaded", this);
        dataCenter.observe("data_media_introduction_showing", this);
        dataCenter.observe("action_click_panel_watch_later", this);
        this.v = false;
        Room room2 = this.a;
        if (room2 != null && room2.withAggregateColumn) {
            z = true;
        } else {
            z = false;
        }
        if (z && (drawerConfig3 = this.b) != null) {
            DrawerConfig.EntranceLayout entranceLayout2 = drawerConfig3.getEntranceLayout();
            if (entranceLayout2 != null) {
                entranceLayout2.b = 3;
            }
            DrawerConfig.EntranceTitle entranceTitle2 = drawerConfig3.getEntranceTitle();
            if (entranceTitle2 != null) {
                Room room3 = this.a;
                if (room3 == null || (verticalTypeInfo = room3.mVerticalTypeInfo) == null || (str = verticalTypeInfo.name) == null) {
                    str = "更多直播";
                }
                entranceTitle2.b = str;
            }
            DrawerConfig.EntranceIcon entranceIcon = drawerConfig3.getEntranceIcon();
            if (entranceIcon != null) {
                entranceIcon.c = 0;
                ImageModel image = entranceIcon.getImage();
                if (image != null) {
                    image.mUrls = CollectionsKt__CollectionsJVMKt.listOf(OfflineImageUtils.getWebpUri("/drawer/", "asset://com.ss.android.ies.live.sdk/merge_vertical_icon.png").toString());
                }
                entranceIcon.e = "20";
            }
        }
        if (this.n) {
            text = "follow";
        } else {
            DrawerConfig drawerConfig4 = this.b;
            if (drawerConfig4 == null || (entranceTitle = drawerConfig4.getEntranceTitle()) == null || (text = entranceTitle.getText()) == null) {
                text = LiveAudienceAvatarConfig.DEFAULT;
            }
        }
        RxBus.LIZJ().LIZ(new C1127404Mj("button", text));
        C1GQ6 c1gq6 = new C1GQ6() { // from class: X.1ELN
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:201:0x0350  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0122  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 861
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1ELN.run():void");
            }

            {
                super("live_drawer_entrance_load");
            }
        };
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1702406epQn1 = roomContextLIZLLL.qn1()) != null) {
            interfaceC1702406epQn1.LIZ(new ALambdaS521S0200000_49(c1gq6, this, 14));
        }
        Jg(!vh());
        Activity activityLIZ = C1295704vQ.LIZ(getContext());
        if ((activityLIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZ) != null) {
            c275840Akl = (C275840Akl) ViewModelProviders.of(fragmentActivity).get(C275840Akl.class);
        } else {
            c275840Akl = null;
        }
        this.r = c275840Akl;
        if (c275840Akl != null && c275840Akl.e && c275840Akl.i && !c275840Akl.d && (drawerConfig2 = this.b) != null && (entranceLayout = drawerConfig2.getEntranceLayout()) != null && entranceLayout.getLayoutParams() == 3) {
            this.contentView.callOnClick();
            c275840Akl.i = false;
        }
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL2 != null && (interfaceC1162204ZtHm1 = roomContextLIZLLL2.hm1()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openDrawerWhenRoomOpen: ");
            sb.append(interfaceC1162204ZtHm1.getValue().booleanValue());
            ALogger.i("DrawerEntrance", StringBuilderCache.release(sb));
            if (interfaceC1162204ZtHm1.getValue().booleanValue() && VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getSchemaSupportOpenDrawer()) {
                GlobalHandler.LIZIZ().postDelayed(new Runnable() { // from class: X.06RB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).openDrawer(C1295704vQ.LIZ(this.a.getContext()), true, new Bundle(), this.a.dataCenter);
                    }
                }, 500L);
            }
            interfaceC1162204ZtHm1.setValue(Boolean.FALSE);
        }
        InterfaceC2278981E2b interfaceC2278981E2bTh = th();
        if (interfaceC2278981E2bTh != null && interfaceC2278981E2bTh.LIZLLL() && Lg()) {
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
            MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController2 = this.u;
            if (moreLiveEntranceMarqueeProcessorController2 == null) {
                this.u = new MoreLiveEntranceMarqueeProcessorController(new MoreLiveMarqueeProcessorContext(roomContextLIZLLL3, this.dataCenter));
            } else {
                moreLiveEntranceMarqueeProcessorController2.LJIIJ(roomContextLIZLLL3, this.dataCenter);
            }
            MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController3 = this.u;
            if (moreLiveEntranceMarqueeProcessorController3 != null) {
                moreLiveEntranceMarqueeProcessorController3.LIZLLL(new ALambdaS880S0100000_49(this, 78), new ALambdaS933S0100000_49(this, 99));
            }
            MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController4 = this.u;
            if (moreLiveEntranceMarqueeProcessorController4 != null) {
                moreLiveEntranceMarqueeProcessorController4.LJI();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ensureMoreEntranceMarqueeChainRecently controller: ");
            MoreLiveEntranceMarqueeProcessorController moreLiveEntranceMarqueeProcessorController5 = this.u;
            if (moreLiveEntranceMarqueeProcessorController5 != null) {
                numValueOf = Integer.valueOf(moreLiveEntranceMarqueeProcessorController5.hashCode());
            }
            sb2.append(numValueOf);
            C1E2R.LIZ(StringBuilderCache.release(sb2));
        } else {
            C1E2R.LIZ("ensureMoreEntranceMarqueeChainRecently close, will use onLine");
        }
        InterfaceC2278981E2b interfaceC2278981E2bTh2 = th();
        if (interfaceC2278981E2bTh2 != null && interfaceC2278981E2bTh2.LIZLLL() && Lg()) {
            InterfaceC2278981E2b interfaceC2278981E2bTh3 = th();
            if ((interfaceC2278981E2bTh3 != null && interfaceC2278981E2bTh3.LJIIIIZZ()) || (moreLiveEntranceMarqueeProcessorController = this.u) == null) {
                return;
            }
            moreLiveEntranceMarqueeProcessorController.LIZIZ(MARQUEE_TRIGGER_STYLE.OLD_TRIGGER_STYLE, new LinkedHashMap());
        }
    }

    public static void wh(String str, String str2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("event_type", str);
        linkedHashMap.put("content_category", str2);
        C2359291HGy.LIZLLL().sendLog("livesdk_more_link", linkedHashMap, Room.class);
    }

    public final void Ah(ArrayList<Float> arrayList, Map<String, String> map) {
        ScheduledFuture<?> scheduledFuture = this.y;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            Iterator<Float> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            float fFloatValue = 0.0f;
            while (it.hasNext()) {
                Float next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                fFloatValue += next.floatValue();
            }
            long jLongValue = ((Long) Float.valueOf(fFloatValue / arrayList.size())).longValue();
            ((HashMap) map).put("range_sec", String.valueOf(arrayList));
            this.y = TTExecutors.getScheduledThreadPool().schedule(this.C, jLongValue, TimeUnit.SECONDS);
            return;
        }
        this.y = TTExecutors.getScheduledThreadPool().schedule(this.C, 0L, TimeUnit.SECONDS);
    }
}
