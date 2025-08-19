package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.livepullstream.api.apm.APMEvent;
import com.bytedance.android.live.livepullstream.api.apm.APMEventCreator;
import com.bytedance.android.live.platformplayer.api.ILandSlideService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.ViewPagerDelegate;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_AUTO_PAGE_CHANGE;
import com.bytedance.android.livesdk.config.LIVE_FINISH_AUTO_PAGE_CONFIG;
import com.bytedance.android.livesdk.config.LiveFinishedAutoPageConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZyL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921260ZyL implements IAutoPageChangeManager, ByteXGenericLifecycleObserver {
    public final ViewPagerDelegate a;
    public PagerAdapter b;
    public final Map<String, ? extends InterfaceC921270ZyM> c;
    public boolean d;
    public String e;
    public boolean f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final boolean isSlideUp() {
        return this.f;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        reset();
        this.b = null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final boolean isAutoPageChange() {
        if (this.d && Intrinsics.areEqual(this.e, "reason_enter_failed")) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final void reset() {
        this.d = false;
        this.e = null;
        Iterator<Map.Entry<String, ? extends InterfaceC921270ZyM>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().reset();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final void notifyPageChange(boolean z) {
        this.f = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final void setSlideUp(boolean z) {
        this.f = z;
    }

    public C921260ZyL(LifecycleOwner lifecycleOwner, ViewPagerDelegate viewPagerDelegate, PagerAdapter pagerAdapter) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = viewPagerDelegate;
        this.b = pagerAdapter;
        this.c = MapsKt__MapsKt.mapOf(TuplesKt.to("reason_enter_failed", new InterfaceC921270ZyM() { // from class: X.0ZyJ
            public int LIZ;

            @Override // X.InterfaceC921270ZyM
            public final int LIZLLL() {
                return 1000;
            }

            @Override // X.InterfaceC921270ZyM
            public final void reset() {
                this.LIZ = 0;
            }

            @Override // X.InterfaceC921270ZyM
            public final boolean LIZ() {
                if (this.LIZ >= 2) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC921270ZyM
            public final void LIZJ(int i) {
                if (i != 1) {
                    if (i == 2) {
                        this.LIZ++;
                        return;
                    }
                    return;
                }
                this.LIZ++;
            }

            @Override // X.InterfaceC921270ZyM
            public final boolean LIZIZ(Bundle bundle, boolean z) {
                if (!LiveFlavorUtils.isDouyin || !Intrinsics.areEqual(LIVE_ENABLE_AUTO_PAGE_CHANGE.INSTANCE.getValue(), Boolean.TRUE)) {
                    return false;
                }
                String enterFromMerge = ((IMiddlewareLiveService) ServiceManager.LJIIJ(IMiddlewareLiveService.class)).getLiveOntologyRecord().getEnterFromMerge();
                if (C633810Omm.LIZ.getValue().booleanValue()) {
                    if (!Intrinsics.areEqual(enterFromMerge, "homepage_tablive") && !Intrinsics.areEqual(enterFromMerge, "homepage_hot") && !Intrinsics.areEqual(enterFromMerge, "live_merge")) {
                        return false;
                    }
                    return true;
                }
                if (!Intrinsics.areEqual(enterFromMerge, "live_merge") && !Intrinsics.areEqual(enterFromMerge, "homepage_hot")) {
                    return false;
                }
                return true;
            }
        }), TuplesKt.to("reason_live_finish", new InterfaceC921270ZyM() { // from class: X.0AtU
            public int LIZ;
            public final LiveFinishedAutoPageConfig LIZIZ = LIVE_FINISH_AUTO_PAGE_CONFIG.INSTANCE.getValue();

            @Override // X.InterfaceC921270ZyM
            public final int LIZLLL() {
                return 0;
            }

            @Override // X.InterfaceC921270ZyM
            public final void reset() {
                this.LIZ = 0;
            }

            @Override // X.InterfaceC921270ZyM
            public final boolean LIZ() {
                LiveFinishedAutoPageConfig liveFinishedAutoPageConfig = this.LIZIZ;
                if (liveFinishedAutoPageConfig != null) {
                    int i = this.LIZ;
                    Intrinsics.checkNotNull(liveFinishedAutoPageConfig);
                    if (i < liveFinishedAutoPageConfig.getTimes()) {
                        return false;
                    }
                    return true;
                }
                return true;
            }

            @Override // X.InterfaceC921270ZyM
            public final void LIZJ(int i) {
                String currentUserIdStr;
                long j;
                C281260AtV c281260AtV;
                C281260AtV c281260AtV2;
                if (i != 1 && i != 2) {
                    return;
                }
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a46d));
                this.LIZ++;
                C281230AtS c281230AtSLIZJ = C281240AtT.LIZJ();
                if (c281230AtSLIZJ != null && c281230AtSLIZJ.b == 1) {
                    MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                    HashMap mapLIZIZ = C281240AtT.LIZIZ();
                    IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
                    String str = null;
                    if (iMiddlewareUserCenterUser != null) {
                        currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                    } else {
                        currentUserIdStr = null;
                    }
                    C281230AtS c281230AtSLIZJ2 = C281240AtT.LIZJ();
                    if (c281230AtSLIZJ2 != null && (c281260AtV2 = c281230AtSLIZJ2.f) != null) {
                        j = c281260AtV2.LIZ;
                    } else {
                        j = 0;
                    }
                    C281230AtS c281230AtSLIZJ3 = C281240AtT.LIZJ();
                    if (c281230AtSLIZJ3 != null && (c281260AtV = c281230AtSLIZJ3.f) != null) {
                        str = c281260AtV.LIZIZ;
                    }
                    middlewareLiveLoggerInst.sendLog("livesdk_landscape_toast_show", MapsKt__MapsKt.plus(mapLIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("room_id", String.valueOf(j)), TuplesKt.to("anchor_id", String.valueOf(str)), TuplesKt.to("user_id", String.valueOf(currentUserIdStr)))), new Object[0]);
                }
                MiddlewareLiveLogger.inst().sendLog("room_skip", Room.class, C274780Aj3.class);
            }

            @Override // X.InterfaceC921270ZyM
            public final boolean LIZIZ(Bundle bundle, boolean z) {
                LiveFinishedAutoPageConfig liveFinishedAutoPageConfig = this.LIZIZ;
                if (bundle == null || liveFinishedAutoPageConfig == null) {
                    return false;
                }
                C279790Ar8.h.getClass();
                boolean zLIZIZ = C1138404Qp.LIZIZ();
                if ((bundle.getBoolean("enter_room_succeed_tag", false) && !zLIZIZ) || !liveFinishedAutoPageConfig.getEnableAutoPage()) {
                    return false;
                }
                Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
                String string = bundle.getString("enter_from_merge");
                String string2 = null;
                if (string == null) {
                    if (enterLiveExtra != null) {
                        string = enterLiveExtra.getString("enter_from_merge");
                    } else {
                        string = null;
                    }
                }
                String string3 = bundle.getString("enter_method");
                if (string3 == null) {
                    if (enterLiveExtra != null) {
                        string2 = enterLiveExtra.getString("enter_method");
                    }
                } else {
                    string2 = string3;
                }
                if (string == null || string2 == null || !z) {
                    return false;
                }
                List<String> firstSkipList = liveFinishedAutoPageConfig.getFirstSkipList();
                if (firstSkipList != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(string);
                    sb.append('_');
                    sb.append(string2);
                    if (firstSkipList.contains(StringBuilderCache.release(sb))) {
                        if (bundle.getBoolean("first_enter_room", false) && !zLIZIZ) {
                            return false;
                        }
                        return true;
                    }
                }
                List<String> sourceList = liveFinishedAutoPageConfig.getSourceList();
                if (sourceList != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(string);
                    sb2.append('_');
                    sb2.append(string2);
                    if (sourceList.contains(StringBuilderCache.release(sb2))) {
                        return true;
                    }
                }
                List<String> sourceList2 = liveFinishedAutoPageConfig.getSourceList();
                if (sourceList2 == null || !sourceList2.contains(string2)) {
                    return false;
                }
                return true;
            }
        }), TuplesKt.to("reason_live_pull_stream_timeout", new InterfaceC921270ZyM() { // from class: X.0ZyJ
            public int LIZ;

            @Override // X.InterfaceC921270ZyM
            public final int LIZLLL() {
                return 1000;
            }

            @Override // X.InterfaceC921270ZyM
            public final void reset() {
                this.LIZ = 0;
            }

            @Override // X.InterfaceC921270ZyM
            public final boolean LIZ() {
                if (this.LIZ >= 2) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC921270ZyM
            public final void LIZJ(int i) {
                if (i != 1) {
                    if (i == 2) {
                        this.LIZ++;
                        return;
                    }
                    return;
                }
                this.LIZ++;
            }

            @Override // X.InterfaceC921270ZyM
            public final boolean LIZIZ(Bundle bundle, boolean z) {
                if (!LiveFlavorUtils.isDouyin || !Intrinsics.areEqual(LIVE_ENABLE_AUTO_PAGE_CHANGE.INSTANCE.getValue(), Boolean.TRUE)) {
                    return false;
                }
                String enterFromMerge = ((IMiddlewareLiveService) ServiceManager.LJIIJ(IMiddlewareLiveService.class)).getLiveOntologyRecord().getEnterFromMerge();
                if (C633810Omm.LIZ.getValue().booleanValue()) {
                    if (!Intrinsics.areEqual(enterFromMerge, "homepage_tablive") && !Intrinsics.areEqual(enterFromMerge, "homepage_hot") && !Intrinsics.areEqual(enterFromMerge, "live_merge")) {
                        return false;
                    }
                    return true;
                }
                if (!Intrinsics.areEqual(enterFromMerge, "live_merge") && !Intrinsics.areEqual(enterFromMerge, "homepage_hot")) {
                    return false;
                }
                return true;
            }
        }));
        this.f = true;
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final int triggerAutoPageChange(Context context, Bundle bundle, String reason, AbstractC904960ZVj abstractC904960ZVj, String str) {
        Activity activity;
        InterfaceC921270ZyM interfaceC921270ZyM;
        int i;
        LiveZygoteEventHub liveZygoteEventHub;
        MutableLiveData<APMEvent> apmEvent;
        ILandSlideService iLandSlideService;
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if ((activity != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) != 1 && (iLandSlideService = (ILandSlideService) ServiceManager.LJ(ILandSlideService.class, true)) != null && Boolean.valueOf(iLandSlideService.isSlideAble()) != null) || (interfaceC921270ZyM = this.c.get(reason)) == null) {
            return 0;
        }
        PagerAdapter pagerAdapter = this.b;
        if (this.a != null && pagerAdapter != null) {
            if (!interfaceC921270ZyM.LIZIZ(bundle, this.f)) {
                interfaceC921270ZyM.LIZJ(0);
                return 0;
            }
            if (interfaceC921270ZyM.LIZ()) {
                interfaceC921270ZyM.LIZJ(3);
                return 3;
            }
            int currentItem = this.a.getCurrentItem();
            if (this.a.canScrollVertically(1) && currentItem < pagerAdapter.getCount() - 1) {
                this.e = reason;
                this.d = true;
                this.a.setCanScroll(false);
                if (this.f) {
                    i = 1;
                } else {
                    i = 2;
                }
                interfaceC921270ZyM.LIZJ(i);
                if (abstractC904960ZVj != null && (liveZygoteEventHub = abstractC904960ZVj.LJ) != null && (apmEvent = liveZygoteEventHub.getApmEvent()) != null) {
                    APMEvent.Level level = APMEvent.Level.I;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reason : ");
                    sb.append(reason);
                    sb.append(", result_code : ");
                    sb.append(i);
                    sb.append("， errorMsg: ");
                    sb.append(str);
                    apmEvent.setValue(APMEventCreator.create(level, "auto page change", StringBuilderCache.release(sb)));
                }
                if (interfaceC921270ZyM.LIZLLL() > 0) {
                    this.a.setCurrentItemWithAppointedDuration(currentItem + 1, interfaceC921270ZyM.LIZLLL());
                    return i;
                }
                this.a.setCurrentItem(currentItem + 1, false);
                return i;
            }
            interfaceC921270ZyM.LIZJ(0);
            return 0;
        }
        interfaceC921270ZyM.LIZJ(0);
        return 0;
    }
}
