package com.bytedance.android.live.room.discovery.drawer;

import X.C04YG;
import X.C0B36;
import X.C0B3B;
import X.C0B44;
import X.C1295704vQ;
import X.C1408390me2;
import X.C1593260rSD;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1634400sWZ;
import X.C1637570sbg;
import X.C1875007Fx;
import X.C1ELP;
import X.C21247717yi;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C275840Akl;
import X.C276610Am0;
import X.C276620Am1;
import X.C284470Ayg;
import X.C286110B3e;
import X.C289910BHu;
import X.C912280Zjr;
import X.C912290Zjs;
import X.C912320Zjv;
import X.C945080aal;
import X.C950490ajU;
import X.InterfaceC1593270rSE;
import X.InterfaceC912590ZkM;
import X.InterfaceC918970Zue;
import X.RunnableC912300Zjt;
import X.RunnableC912340Zjx;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS136S0100000_49;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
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
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.view.LiveCircleView;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.discovery.drawer.NewLiveDrawerEntranceWidget;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostFeed;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.model.MoreLiveEntranceSyncData;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.performance.HwLayerOptHelper;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.VerticalTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.MatchDrawer;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSConfigDrawer;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.AnimationListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class NewLiveDrawerEntranceWidget extends LiveRecyclableWidget implements Observer<KVData>, WeakHandler.IHandler, InterfaceC1593270rSE {
    public static final List<String> y = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow"});
    public static boolean z = true;
    public Boolean a = Boolean.FALSE;
    public long b;
    public SimpleDraweeView c;
    public TextView d;
    public View e;
    public View f;
    public SimpleDraweeView g;
    public LiveCircleView h;
    public View i;
    public Disposable j;
    public C275840Akl k;
    public MoreLiveEntranceSyncData l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakHandler f6155m;
    public boolean n;
    public C1ELP o;
    public Disposable p;
    public Room q;
    public boolean r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public ScheduledFuture<?> f6156t;
    public C912320Zjv u;
    public final C912290Zjs v;
    public final RunnableC912300Zjt w;
    public final RunnableC912340Zjx x;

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
        return "NewLiveDrawerEntranceWidget";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 10;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return this.a;
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        return this.contentView;
    }

    public boolean wh() {
        if (!C286110B3e.LIZIZ()) {
            return false;
        }
        return OrientationUtils.LJIIL();
    }

    public final boolean vh() {
        Boolean value = C1408390me2.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public final boolean xh() {
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && roomContextLIZLLL.LLFZ() && roomContextLIZLLL.Tn1()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Zjt] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Zjx] */
    public NewLiveDrawerEntranceWidget() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "NewLiveDrawerEntranceWidget_<init>_mWeakHandler");
        this.f6155m = weakHandler;
        this.v = C912280Zjr.LIZ.getValue();
        this.w = new Runnable() { // from class: X.0Zjt
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r0v29, types: [X.0Zjv] */
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                final IFeatureService iFeatureService;
                long roomId;
                InterfaceC1162204Zt<Room> room;
                Room value;
                final NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget = this.a;
                newLiveDrawerEntranceWidget.getClass();
                Integer value2 = C911500Zib.LIZ.getValue();
                if (value2 != null && value2.intValue() == 2) {
                    C912280Zjr c912280Zjr = C912280Zjr.LIZ;
                    if (!c912280Zjr.getValue().LJIILIIL()) {
                        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
                        if (iAiService != null && (iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class)) != null) {
                            List<Integer> listLJFF = newLiveDrawerEntranceWidget.v.LJFF();
                            if (listLJFF != null) {
                                int iIntValue = ((Number) iFeatureService.getFeatureManager().getFeature("live_watch_count", -1)).intValue();
                                if (!listLJFF.isEmpty() && !listLJFF.contains(Integer.valueOf(iIntValue))) {
                                    return;
                                }
                            }
                            if (newLiveDrawerEntranceWidget.u == null) {
                                newLiveDrawerEntranceWidget.u = new InterfaceC912780Zkf() { // from class: X.0Zjv
                                    @Override // X.InterfaceC912780Zkf
                                    public final void LIZJ(Object obj, String name) {
                                        Intrinsics.checkNotNullParameter(name, "name");
                                        if (Intrinsics.areEqual("drawer_predict_value", name)) {
                                            int iIntValue2 = ((Number) iFeatureService.getFeatureManager().getFeature("drawer_predict_action", -1)).intValue();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("drawer_predict_value: ");
                                            sb.append(obj);
                                            sb.append(", drawer_predict_action: ");
                                            sb.append(iIntValue2);
                                            ALogger.d("LAI-Drawer", StringBuilderCache.release(sb));
                                            if (iIntValue2 == 1) {
                                                return;
                                            }
                                            if (iIntValue2 == 0 && !newLiveDrawerEntranceWidget.v.LJII()) {
                                                return;
                                            }
                                            if (iIntValue2 == 2 && !newLiveDrawerEntranceWidget.v.LJIIJ()) {
                                                return;
                                            }
                                            HashMap map = new HashMap();
                                            Object obj2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, "preload"), TuplesKt.to(2, "runtimePreload"), TuplesKt.to(-1, "unknown")).get(Integer.valueOf(iIntValue2));
                                            if (obj2 != null) {
                                                map.put("predict_action", obj2);
                                            }
                                            map.put("predict_value", String.valueOf(obj));
                                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                                            if (((Boolean) obj).booleanValue()) {
                                                newLiveDrawerEntranceWidget.getClass();
                                                newLiveDrawerEntranceWidget.Bh((ArrayList) iFeatureService.getFeatureManager().getFeature("drawer_predict_range_sec", new ArrayList()), map);
                                            }
                                            C2359291HGy.LIZLLL().sendLog("livesdk_liveai_drawer_predict", map, new Object[0]);
                                        }
                                    }
                                };
                            }
                            C912320Zjv c912320Zjv = newLiveDrawerEntranceWidget.u;
                            if (c912320Zjv != null) {
                                iFeatureService.getFeatureManager().LJIILLIIL(c912320Zjv, CollectionsKt__CollectionsJVMKt.listOf("drawer_predict_value"));
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("predict_action", 0);
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                                roomId = value.getRoomId();
                            } else {
                                roomId = -1;
                            }
                            jSONObject.put("room_id", roomId);
                            if (!newLiveDrawerEntranceWidget.v.LJII()) {
                                return;
                            }
                            if (((Boolean) iFeatureService.getFeatureManager().getFeature("ai_engine_ready", Boolean.FALSE)).booleanValue()) {
                                iAiService.triggerDrawerPredict(jSONObject);
                                return;
                            } else {
                                if (!c912280Zjr.getValue().LJIIL()) {
                                    return;
                                }
                                newLiveDrawerEntranceWidget.th();
                                return;
                            }
                        }
                        return;
                    }
                    newLiveDrawerEntranceWidget.th();
                }
            }
        };
        this.x = new Runnable() { // from class: X.0Zjx
            public CallbackRunnable _d_p;
            public long a;
            public final long b;
            public final long c;

            @Override // java.lang.Runnable
            public final void run() {
                DataCenter dataCenter;
                InterfaceC912590ZkM featureManager;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.a >= Math.max(this.b, this.c) && (dataCenter = this.d.dataCenter) != null) {
                    ALogger.d("LAI-Drawer", "will preload drawer");
                    this.a = jCurrentTimeMillis;
                    Boolean bool = Boolean.TRUE;
                    dataCenter.lambda$put$1("dta_smart_client_update_drawer_feed", bool);
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                        Integer numValueOf = Integer.valueOf(((Number) featureManager.getFeature("drawer_preload_count", 0)).intValue() + 1);
                        FeatureType featureType = FeatureType.DYNAMIC;
                        featureManager.LJIILL("drawer_preload_count", numValueOf, featureType);
                        featureManager.LJIILL("drawer_preload_count_app", Integer.valueOf(((Number) featureManager.getFeature("drawer_preload_count_app", 0)).intValue() + 1), featureType);
                        featureManager.LJIILL("drawer_preload_time", Long.valueOf(jCurrentTimeMillis), featureType);
                        featureManager.LJIILL("drawer_preload_time_app", Long.valueOf(jCurrentTimeMillis), featureType);
                        featureManager.LJIILL("drawer_preload_already", bool, featureType);
                    }
                }
            }

            {
                C912280Zjr c912280Zjr = C912280Zjr.LIZ;
                this.b = c912280Zjr.getValue().LJIIIIZZ();
                this.c = c912280Zjr.getValue().LIZIZ();
            }
        };
    }

    public final float Ig() {
        if (xh()) {
            return 22.0f;
        }
        String strUh = uh();
        if (Intrinsics.areEqual(strUh, "asset://com.ss.android.ies.live.sdk/ttlive_drawer_entrance_fl_webp_anim.webp")) {
            return 11.3f;
        }
        if (Intrinsics.areEqual(strUh, "asset://com.ss.android.ies.live.sdk/ttlive_drawer_entrance_webp_anim.webp")) {
            return 22.0f;
        }
        return 20.0f;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC912590ZkM featureManager;
        InterfaceC912590ZkM featureManager2;
        this.dataCenter.removeObserver(this);
        C1ELP c1elp = this.o;
        if (c1elp != null) {
            c1elp.LIZ();
        }
        if (!this.n) {
            Ah(false);
        }
        Boolean bool = Boolean.FALSE;
        this.a = bool;
        ScheduledFuture<?> scheduledFuture = this.f6156t;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.f6156t = null;
        }
        C912320Zjv c912320Zjv = this.u;
        if (c912320Zjv != null) {
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager2 = iFeatureService.getFeatureManager()) != null) {
                featureManager2.LJIIJ(c912320Zjv);
            }
            this.u = null;
        }
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.w);
        IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService2 != null && (featureManager = iFeatureService2.getFeatureManager()) != null) {
            featureManager.LJIILL("drawer_preload_already", bool, FeatureType.DYNAMIC);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        if (!C284470Ayg.LIZJ() && !wh()) {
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
        return super.startShowAnimation();
    }

    public final void th() {
        LiveData factor$default;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "drawer_preload", Boolean.FALSE, false, false, 12, null)) != null && Intrinsics.areEqual(factor$default.getValue(), Boolean.TRUE)) {
            HashMap map = new HashMap();
            map.put("predict_action", "strategy");
            Bh(null, map);
            C2359291HGy.LIZLLL().sendLog("livesdk_liveai_drawer_predict", map, new Object[0]);
        }
    }

    public final String uh() {
        String enterFromMerge;
        C0B36 liveOntologyRecord;
        String title;
        C0B36 liveOntologyRecord2;
        C0B36 liveOntologyRecord3;
        Room room = this.q;
        if (room != null && room.withAggregateColumn) {
            return "asset://com.ss.android.ies.live.sdk/merge_vertical_icon.png";
        }
        ILiveService liveService = TTLiveService.getLiveService();
        String str = "";
        if (liveService == null || (liveOntologyRecord3 = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord3.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        ILiveService liveService2 = TTLiveService.getLiveService();
        if (liveService2 != null && (liveOntologyRecord2 = liveService2.getLiveOntologyRecord()) != null) {
            liveOntologyRecord2.getEnterMethod();
        }
        ILiveService liveService3 = TTLiveService.getLiveService();
        if (liveService3 != null && (liveOntologyRecord = liveService3.getLiveOntologyRecord()) != null && (title = liveOntologyRecord.getTitle()) != null) {
            str = title;
        }
        if (TextUtils.isEmpty(str) && !C0B3B.LJ(enterFromMerge) && !C0B3B.LIZLLL(enterFromMerge)) {
            return "asset://com.ss.android.ies.live.sdk/ttlive_drawer_entrance_webp_anim.webp";
        }
        return "asset://com.ss.android.ies.live.sdk/ttlive_drawer_entrance_fl_webp_anim.webp";
    }

    public final void zh() {
        String str;
        String enterFromMerge;
        String str2;
        String enterFromMerge2;
        C950490ajU c950490ajU;
        C0B36 liveOntologyRecord;
        C0B36 liveOntologyRecord2;
        HashMap map = new HashMap();
        String str3 = "";
        if (this.n) {
            str = "follow";
        } else if (!TextUtils.isEmpty(this.s)) {
            str = this.s;
            if (str == null) {
                str = "";
            }
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("status", str);
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (liveOntologyRecord2 = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord2.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        map.put("drawer_page", enterFromMerge);
        C2359291HGy.LIZLLL().sendLog("livesdk_more_anchor_popup", map, new C274780Aj3(), Room.class);
        this.b = 0L;
        HashMap map2 = new HashMap();
        if (OrientationUtils.LJIIL()) {
            str2 = "landscape";
        } else {
            str2 = "portrait";
        }
        map2.put("screen_direction", str2);
        map2.put("user_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        ILiveService liveService2 = TTLiveService.getLiveService();
        if (liveService2 == null || (liveOntologyRecord = liveService2.getLiveOntologyRecord()) == null || (enterFromMerge2 = liveOntologyRecord.getEnterFromMerge()) == null) {
            enterFromMerge2 = "";
        }
        map2.put("drawer_page", enterFromMerge2);
        MoreLiveEntranceSyncData moreLiveEntranceSyncData = this.l;
        if (moreLiveEntranceSyncData != null && (c950490ajU = moreLiveEntranceSyncData.b) != null && c950490ajU.g == 11) {
            map2.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            String str4 = c950490ajU.k;
            if (str4 != null) {
                str3 = str4;
            }
            map2.put(MiPushMessage.KEY_EXTRA, str3);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_drawer_entrance_show", map2, C274780Aj3.class, Room.class);
    }

    public final void Ch() {
        String enterFromMerge;
        boolean zLIZJ;
        Room room;
        Room room2;
        EpisodeExtraInfo episodeExtraInfo;
        VSConfigDrawer vSConfigDrawer;
        MatchDrawer matchDrawer;
        C0B36 liveOntologyRecord;
        C0B36 liveOntologyRecord2;
        C0B36 liveOntologyRecord3;
        ILiveService liveService = TTLiveService.getLiveService();
        String str = "";
        if (liveService == null || (liveOntologyRecord3 = liveService.getLiveOntologyRecord()) == null || (enterFromMerge = liveOntologyRecord3.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        ILiveService liveService2 = TTLiveService.getLiveService();
        if (liveService2 != null && (liveOntologyRecord2 = liveService2.getLiveOntologyRecord()) != null) {
            liveOntologyRecord2.getEnterMethod();
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter.getMap().containsKey("enter_from_merge")) {
            str = filter.getMap().get("enter_from_merge");
        }
        if (filter.getMap().containsKey("enter_method")) {
            filter.getMap().get("enter_method");
        }
        ILiveService liveService3 = TTLiveService.getLiveService();
        if (liveService3 != null && (liveOntologyRecord = liveService3.getLiveOntologyRecord()) != null) {
            zLIZJ = liveOntologyRecord.LIZJ();
        } else {
            zLIZJ = false;
        }
        if (xh() && (room2 = this.q) != null && (episodeExtraInfo = room2.episodeExtra) != null && (vSConfigDrawer = episodeExtraInfo.vsConfigDrawer) != null && (matchDrawer = vSConfigDrawer.drawer) != null) {
            Jg(matchDrawer.getEntranceName());
            UIUtils.setText(this.d, String.valueOf(matchDrawer.getEntranceName()));
            View view = this.contentView;
            if (view != null) {
                LiveAccessibilityHelper.LIZIZ(view, matchDrawer.getEntranceName(), true);
                TextView textView = this.d;
                if (textView != null) {
                    textView.setFocusable(false);
                }
                TextView textView2 = this.d;
                if (textView2 != null) {
                    textView2.setImportantForAccessibility(2);
                    return;
                }
                return;
            }
            return;
        }
        if (TextUtils.equals("drawer_fresh", str) && (room = this.q) != null && room.isMediaRoom()) {
            UIUtils.setText(this.d, C1621630sBy.LJJIII(R.string.__res_0x7f11536a));
            return;
        }
        if (zLIZJ) {
            if (C0B3B.LJFF()) {
                UIUtils.setText(this.d, C0B3B.LIZJ(str, this.s));
                return;
            } else {
                UIUtils.setText(this.d, C0B3B.LIZJ(enterFromMerge, this.s));
                return;
            }
        }
        Jg(this.s);
        if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "drawer_", false, 2, null)) {
            UIUtils.setText(this.d, C0B3B.LIZJ(str, this.s));
        } else {
            UIUtils.setText(this.d, C0B3B.LIZJ(enterFromMerge, this.s));
        }
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        this.a = bool;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && 1 == message.what) {
            Ah(false);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PadConfigUtils.LIZJ()) {
            boolean z2 = false;
            if (configuration != null && configuration.orientation == 1) {
                z2 = true;
            }
            Lg(z2);
        }
    }

    public final void Jg(String str) {
        if (str != null && str.length() > 4) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
            }
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setMarqueeRepeatLimit(-1);
            }
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setFilters(new InputFilter[0]);
            }
            TextView textView4 = this.d;
            if (textView4 != null) {
                textView4.setMaxWidth(C1621630sBy.LIZJ(52.0f));
            }
            TextView textView5 = this.d;
            if (textView5 != null) {
                textView5.requestFocusFromTouch();
            }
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
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        if (!this.n) {
            return;
        }
        int action = liveEvent.getAction();
        if (5 == action || 17 == action || 8 == action || 78 == action || 6 == action) {
            Ah(false);
            long jLongValue = C276620Am1.LIZ.getValue().longValue() * 1000;
            PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_DRAWER_ENTRANCE_FOLLOW_TIME;
            C289910BHu.LJ(pluginProperty, Long.valueOf(pluginProperty.LIZ().longValue() - jLongValue));
        }
    }

    public final void Ah(boolean z2) {
        SimpleDraweeView simpleDraweeView;
        DraweeController controller;
        Animatable animatable;
        this.n = false;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_more_entrance_follow", Boolean.FALSE);
        }
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setVisibility(0);
        }
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setAlpha(1.0f);
        }
        TextView textView3 = this.d;
        if (textView3 != null) {
            textView3.setEllipsize(null);
        }
        TextView textView4 = this.d;
        if (textView4 != null) {
            textView4.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(4)});
        }
        if (vh()) {
            SimpleDraweeView simpleDraweeView2 = this.c;
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setVisibility(8);
            }
            View view = this.e;
            if (view != null) {
                view.setPadding(C1621630sBy.LIZJ(11.0f), 0, 0, 0);
            }
        } else {
            SimpleDraweeView simpleDraweeView3 = this.c;
            if (simpleDraweeView3 != null) {
                simpleDraweeView3.setVisibility(0);
            }
            View view2 = this.e;
            if (view2 != null) {
                view2.setPadding(0, 0, 0, 0);
            }
        }
        SimpleDraweeView simpleDraweeView4 = this.c;
        if (simpleDraweeView4 != null) {
            simpleDraweeView4.setAlpha(1.0f);
        }
        if ((!xh() || z2) && (simpleDraweeView = this.c) != null && (controller = simpleDraweeView.getController()) != null && (animatable = controller.getAnimatable()) != null) {
            animatable.stop();
        }
        this.r = true;
        View view3 = this.f;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        UIUtils.updateLayoutMargin(this.e, 0, 0, 0, 0);
        C1ELP c1elp = this.o;
        if (c1elp != null) {
            c1elp.LIZ();
        }
        Ch();
    }

    public final void Dh(AbstractDraweeController<Object, Object> abstractDraweeController) {
        ILiveService liveService;
        C0B36 liveOntologyRecord;
        if (this.c == null) {
            return;
        }
        if (!xh()) {
            if (!vh() && (liveService = TTLiveService.getLiveService()) != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null && liveOntologyRecord.LJII() == 1 && !C276610Am0.LIZIZ) {
                Room room = this.q;
                if (room != null && room.withAggregateColumn) {
                    return;
                }
            } else {
                return;
            }
        } else if (!z) {
            return;
        }
        abstractDraweeController.addControllerListener(new BaseControllerListener<Object>() { // from class: X.1ELV
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String id, Object obj, final Animatable animatable) {
                Intrinsics.checkNotNullParameter(id, "id");
                final NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget = this.LIZ;
                if (newLiveDrawerEntranceWidget.xh() && (animatable instanceof AnimatedDrawable2)) {
                    AnimatedDrawable2 animatedDrawable2 = (AnimatedDrawable2) animatable;
                    FrescoHackExtKt.setFrameScheduler(animatedDrawable2, null);
                    animatedDrawable2.setAnimationListener(new AnimationListener() { // from class: X.1ELW
                        @Override // com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationFrame(AnimatedDrawable2 animatedDrawable22, int i) {
                        }

                        @Override // com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationReset(AnimatedDrawable2 animatedDrawable22) {
                        }

                        @Override // com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStart(AnimatedDrawable2 animatedDrawable22) {
                        }

                        @Override // com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationRepeat(AnimatedDrawable2 animatedDrawable22) {
                            if (newLiveDrawerEntranceWidget.r) {
                                ((AnimatedDrawable2) animatable).stop();
                            }
                        }

                        @Override // com.facebook.fresco.animation.drawable.AnimationListener
                        public final void onAnimationStop(AnimatedDrawable2 animatedDrawable22) {
                            NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget2 = newLiveDrawerEntranceWidget;
                            newLiveDrawerEntranceWidget2.getClass();
                            if ((animatedDrawable22 instanceof AnimatedDrawable2) && animatedDrawable22.getFrameCount() > 0) {
                                animatedDrawable22.jumpToFrame(0);
                            }
                            if (newLiveDrawerEntranceWidget2.xh()) {
                                NewLiveDrawerEntranceWidget.z = false;
                            }
                        }
                    });
                }
                if (animatable != null) {
                    animatable.start();
                }
            }
        });
        Observable observableDelay = Observable.just(this).delay(30L, TimeUnit.SECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.j = ((InterfaceC918970Zue) observableDelay.compose(new C945080aal()).as(C1634230sWI.LIZIZ(C1634400sWZ.LIZIZ(getLifecycle(), Lifecycle.Event.ON_DESTROY)))).LIZJ(new AConsumerS136S0100000_49(this, 44), RxUtil.LIZIZ);
        if (!xh()) {
            C276610Am0.LIZIZ = true;
        }
    }

    public final void Eh(MoreLiveEntranceSyncData moreLiveEntranceSyncData) {
        CharSequence text;
        long j;
        long j2;
        C950490ajU c950490ajU;
        VerticalTypeInfo verticalTypeInfo;
        if (moreLiveEntranceSyncData != null && moreLiveEntranceSyncData.b != null) {
            TextView textView = this.d;
            String str = null;
            if (textView != null) {
                text = textView.getText();
            } else {
                text = null;
            }
            if (TextUtils.equals(text, "更多关注") || TextUtils.equals(text, "更多同城") || this.n || !C0B3B.LJFF()) {
                return;
            }
            MoreLiveEntranceSyncData moreLiveEntranceSyncData2 = this.l;
            if (moreLiveEntranceSyncData2 == null) {
                this.l = moreLiveEntranceSyncData;
            } else {
                C950490ajU c950490ajU2 = moreLiveEntranceSyncData.b;
                long j3 = -1;
                if (c950490ajU2 != null) {
                    j = c950490ajU2.i;
                } else {
                    j = -1;
                }
                C950490ajU c950490ajU3 = moreLiveEntranceSyncData2.b;
                if (c950490ajU3 != null) {
                    j2 = c950490ajU3.i;
                } else {
                    j2 = -1;
                }
                if (j >= j2) {
                    this.l = moreLiveEntranceSyncData;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    MoreLiveEntranceSyncData moreLiveEntranceSyncData3 = this.l;
                    if (moreLiveEntranceSyncData3 != null && (c950490ajU = moreLiveEntranceSyncData3.b) != null) {
                        j3 = c950490ajU.h;
                    }
                    if (jCurrentTimeMillis > j3) {
                        this.l = moreLiveEntranceSyncData;
                    }
                }
            }
            MoreLiveEntranceSyncData moreLiveEntranceSyncData4 = this.l;
            if (moreLiveEntranceSyncData4 != null) {
                C950490ajU c950490ajU4 = moreLiveEntranceSyncData4.b;
                if (c950490ajU4 != null) {
                    str = c950490ajU4.f;
                }
                this.s = str;
            }
            C21247717yi c21247717yi = MoreLiveEntranceSyncData.c;
            Room room = this.q;
            if (room != null) {
                if (room.mVerticalTypeInfo == null) {
                    room.mVerticalTypeInfo = new VerticalTypeInfo();
                }
                C950490ajU c950490ajU5 = moreLiveEntranceSyncData.b;
                if (c950490ajU5 != null && (verticalTypeInfo = room.mVerticalTypeInfo) != null) {
                    verticalTypeInfo.name = c950490ajU5.f;
                    verticalTypeInfo.tabType = Long.valueOf(c950490ajU5.g);
                    verticalTypeInfo.priority = c950490ajU5.i;
                    verticalTypeInfo.validTime = c950490ajU5.h;
                    verticalTypeInfo.extra = c950490ajU5.j;
                    verticalTypeInfo.eventExtra = c950490ajU5.k;
                }
            }
            Ch();
        }
    }

    public final void Lg(boolean z2) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (!xh()) {
            return;
        }
        if (z2) {
            View view = this.e;
            if (view != null) {
                view.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08603c));
            }
        } else {
            View view2 = this.e;
            if (view2 != null) {
                view2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08603e));
            }
        }
        SimpleDraweeView simpleDraweeView = this.c;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (simpleDraweeView != null) {
            layoutParams = simpleDraweeView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams;
        if (layoutParams4 != null) {
            layoutParams4.height = (int) UtilityKotlinExtentionsKt.LJIIIZ(Ig());
            layoutParams4.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(Ig());
            if (!z2) {
                SimpleDraweeView simpleDraweeView2 = this.c;
                if (simpleDraweeView2 != null) {
                    layoutParams2 = simpleDraweeView2.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                ((LinearLayout.LayoutParams) layoutParams2).leftMargin = C1621630sBy.LIZJ(8.0f);
                layoutParams4.rightMargin = C1621630sBy.LIZJ(3.0f);
                Kg(this.e, -2, C1621630sBy.LIZJ(24.0f));
            } else {
                layoutParams4.leftMargin = C1621630sBy.LIZJ(4.0f);
                layoutParams4.rightMargin = C1621630sBy.LIZJ(2.0f);
                Kg(this.e, -2, C1621630sBy.LIZJ(22.0f));
            }
            SimpleDraweeView simpleDraweeView3 = this.c;
            if (simpleDraweeView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView3, layoutParams4);
            }
        }
        View view3 = this.i;
        if (view3 != null) {
            layoutParams3 = view3.getLayoutParams();
        }
        LinearLayout.LayoutParams layoutParams5 = (LinearLayout.LayoutParams) layoutParams3;
        if (layoutParams5 != null) {
            if (!z2) {
                layoutParams5.leftMargin = C1621630sBy.LIZJ(4.0f);
                layoutParams5.rightMargin = C1621630sBy.LIZJ(8.0f);
            } else {
                layoutParams5.leftMargin = C1621630sBy.LIZJ(1.0f);
                layoutParams5.rightMargin = C1621630sBy.LIZJ(12.0f);
            }
            View view4 = this.i;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams5);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        FragmentActivity fragmentActivity;
        boolean zBooleanValue;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && kVData.getData() != null) {
            boolean zBooleanValue2 = false;
            int i = 0;
            if (Intrinsics.areEqual("DATA_DRAWER_LAYOUT_IS_OPEN", kVData.getKey())) {
                Boolean bool = (Boolean) kVData.getData();
                if (bool != null && bool.booleanValue()) {
                    Ah(false);
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual("data_keyboard_status_douyin", kVData.getKey())) {
                Boolean bool2 = (Boolean) kVData.getData();
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ViewGroup viewGroup = this.containerView;
                if (viewGroup == null) {
                    return;
                }
                if (zBooleanValue) {
                    i = 8;
                }
                viewGroup.setVisibility(i);
                return;
            }
            if (Intrinsics.areEqual("dta_smart_client_update_drawer_feed", kVData.getKey())) {
                Boolean bool3 = (Boolean) kVData.getData();
                if (bool3 != null) {
                    zBooleanValue2 = bool3.booleanValue();
                }
                if (((Boolean) this.dataCenter.get("DATA_DRAWER_LAYOUT_IS_OPEN", (String) Boolean.FALSE)).booleanValue() || !zBooleanValue2) {
                    return;
                }
                IRoomService iRoomService = (IRoomService) ServiceManager.getService(IRoomService.class);
                if (iRoomService != null) {
                    iRoomService.setLiveRoomDetail(this.dataCenter);
                }
                Activity activityLIZ = C1295704vQ.LIZ(getContext());
                if (!(activityLIZ instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityLIZ) == null) {
                    return;
                }
                ((IHostFeed) ServiceManager.LJIIJ(IHostFeed.class)).preloadDrawerFeed(fragmentActivity, C0B3B.LJFF());
                return;
            }
            if (Intrinsics.areEqual("cmd_widget_loaded", kVData.getKey())) {
                TextView textView = this.d;
                if (textView == null) {
                    return;
                }
                if (!Intrinsics.areEqual(textView.getText(), C0B44.LIZ(1)) && !this.v.LIZ()) {
                    return;
                }
                if (!this.v.LJII() && !this.v.LJIIJ()) {
                    return;
                }
                GlobalHandler.LIZIZ().postDelayed(this.w, this.v.LJI());
                return;
            }
            if (!Intrinsics.areEqual("data_media_introduction_showing", kVData.getKey())) {
                return;
            }
            Boolean bool4 = (Boolean) kVData.getData(Boolean.FALSE);
            if (bool4 != null && bool4.booleanValue()) {
                View view = this.contentView;
                if (view == null) {
                    return;
                }
                view.setImportantForAccessibility(4);
                return;
            }
            View view2 = this.contentView;
            if (view2 == null) {
                return;
            }
            view2.setImportantForAccessibility(0);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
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
        this.d = textView;
        View view4 = this.contentView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.htl);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view5 = this.contentView;
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.ale);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view6 = this.contentView;
        if (view6 != null) {
            simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.iv_avatar);
        } else {
            simpleDraweeView2 = null;
        }
        this.g = simpleDraweeView2;
        View view7 = this.contentView;
        if (view7 != null) {
            liveCircleView = (LiveCircleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.mqt);
        } else {
            liveCircleView = null;
        }
        this.h = liveCircleView;
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.htd);
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (PadConfigUtils.LIZJ() && (view = this.i) != null) {
            LayoutParamExtensionsKt.LJIILIIL(view, C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cc2));
        }
        if (objArr != null && objArr.length != 0) {
            Object obj = objArr[0];
            if (obj instanceof Boolean) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                ((Boolean) obj).booleanValue();
            }
        }
        SimpleDraweeView simpleDraweeView3 = this.g;
        C1ELP c1elp = new C1ELP(simpleDraweeView3, this.h);
        this.o = c1elp;
        simpleDraweeView3.removeOnAttachStateChangeListener(c1elp.LJIIJ);
        simpleDraweeView3.addOnAttachStateChangeListener(c1elp.LJIIJ);
        if (c1elp.LIZJ) {
            c1elp.LIZJ(0);
            c1elp.LIZLLL();
        } else {
            c1elp.LIZ();
            c1elp.LIZJ(8);
        }
        this.p = RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS933S0100000_49(this, 95), 436));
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.contentView, new View.OnClickListener() { // from class: X.06R9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view8) {
                ViewEventTracker.onViewClick(view8);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view8);
                } else {
                    OperateMonitor.onClick(view8, C06R9.class.getName());
                    LIZ(this, view8);
                }
            }

            public static void LIZ(C06R9 c06r9, View view8) {
                boolean z2;
                C06XK c06xkProvideVSPlayerViewControlService;
                C275840Akl c275840Akl;
                String simpleName;
                c06r9.getClass();
                InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                if (NewLiveDrawerEntranceWidget.y.contains(reqFrom) && !interfaceC1485280oe3User.isLogin()) {
                    Context context = this.context;
                    MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
                    builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
                    builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
                    builder.setEnterFrom("live_detail");
                    builder.setSource("live");
                    builder.setFromType(1);
                    interfaceC1485280oe3User.login(context, builder.build()).subscribe(new LiveEmptyObserver());
                } else {
                    NewLiveDrawerEntranceWidget newLiveDrawerEntranceWidget = this;
                    Room room = newLiveDrawerEntranceWidget.q;
                    if (room != null && room.withAggregateColumn && (c275840Akl = newLiveDrawerEntranceWidget.k) != null) {
                        c275840Akl.n = true;
                    }
                    Bundle bundle = new Bundle();
                    bundle.putString("pull_type", "button");
                    if (TextUtils.isEmpty(str) && TextUtils.equals(reqFrom, "homepage_fresh")) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bundle.putBoolean("home_refresh", z2);
                    bundle.putBoolean("switch_follow", this.n);
                    ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).openDrawer(C1295704vQ.LIZ(this.getContext()), true, bundle, this.dataCenter);
                    if (this.n) {
                        PluginProperty<Long> pluginProperty = LivePluginProperties.LIVE_DRAWER_ENTRANCE_FOLLOW_TIME;
                        C289910BHu.LJ(pluginProperty, Long.valueOf(pluginProperty.LIZ().longValue() - jLongValue));
                    }
                    IVSPlayerService iVSPlayerService = (IVSPlayerService) ServiceManager.getService(IVSPlayerService.class);
                    if (iVSPlayerService != null && (c06xkProvideVSPlayerViewControlService = iVSPlayerService.provideVSPlayerViewControlService(this.dataCenter)) != null) {
                        c06xkProvideVSPlayerViewControlService.setVisibilityStatus(false);
                    }
                    this.Ah(true);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c06r9.toString());
                        sb.append(',');
                        if (view8 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view8.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.r.dis.dra6.NewLiveDrawerEntranceWidget$onInit$2", "com_bytedance_android_live_room_discovery_drawer_NewLiveDrawerEntranceWidget$onInit$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView2 = this.d;
        if (textView2 != null) {
            textView2.setAccessibilityDelegate(C1875007Fx.LIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x025e  */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, com.bytedance.android.livesdk.message.model.MoreLiveEntranceSyncData] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r12) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.room.discovery.drawer.NewLiveDrawerEntranceWidget.onLoad(java.lang.Object[]):void");
    }

    public final void Bh(ArrayList<Float> arrayList, Map<String, String> map) {
        ScheduledFuture<?> scheduledFuture = this.f6156t;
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
            this.f6156t = TTExecutors.getScheduledThreadPool().schedule(this.x, jLongValue, TimeUnit.SECONDS);
            return;
        }
        this.f6156t = TTExecutors.getScheduledThreadPool().schedule(this.x, 0L, TimeUnit.SECONDS);
    }

    public final void Kg(View view, int i, int i2) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = i;
                layoutParams.height = i2;
            }
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }
}
