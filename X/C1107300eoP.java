package X;

import Y.AObjectS163S0100000_25;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0eoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107300eoP implements C04C9 {
    public final Function0<InterfaceC1107500eoj> LIZ;
    public CopyOnWriteArraySet<String> LIZIZ;
    public final Keva LIZJ;
    public Function1<? super Boolean, Unit> LIZLLL;
    public final AtomicBoolean LJ;
    public Integer LJFF;
    public Integer LJI;
    public final AObjectS163S0100000_25 LJII;
    public final C1107310eoQ LJIIIIZZ;

    public final void LIZJ() {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1107040enz)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            interfaceC1103330ei0.LIZLLL(this.LJII);
        }
        EventCenter.unregisterJsEventSubscriber("coin_pendant_click_event", this.LJIIIIZZ);
        this.LJ.getAndSet(false);
    }

    public final int LIZIZ() {
        C1107600eot c1107600eot;
        C0CZE c0czeLIZJ;
        boolean z;
        String userId;
        if (CrowdIncentiveService.LIZIZ()) {
            return 0;
        }
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(C0UKK.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(C0UKK.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String userId2 = null;
        if (!(obj instanceof C0UKK)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1107600eot = (C1107600eot) interfaceC1103330ei0.getValue()) != null && (c0czeLIZJ = c1107600eot.LIZJ()) != null && c0czeLIZJ.LIZ()) {
            Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
            if (obj2 == null) {
                CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("inject not found: ");
                sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
            }
            if (!(obj2 instanceof InterfaceC1106530enA)) {
                obj2 = null;
            }
            InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj2;
            if (interfaceC1106530enA != null && interfaceC1106530enA.isLogin()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("user_last_coin_edge_state");
                Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                if (obj3 == null) {
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("inject not found: ");
                    sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                    campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb4));
                }
                if (!(obj3 instanceof InterfaceC1106530enA)) {
                    obj3 = null;
                }
                InterfaceC1106530enA interfaceC1106530enA2 = (InterfaceC1106530enA) obj3;
                if (interfaceC1106530enA2 != null && interfaceC1106530enA2.isLogin()) {
                    Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj4 == null) {
                        CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("inject not found: ");
                        sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger4.e("CampaignServiceManager", StringBuilderCache.release(sb5));
                    }
                    if (!(obj4 instanceof InterfaceC1106530enA)) {
                        obj4 = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA3 = (InterfaceC1106530enA) obj4;
                    if (interfaceC1106530enA3 != null) {
                        userId = interfaceC1106530enA3.getUserId();
                    } else {
                        userId = null;
                    }
                } else {
                    userId = "0";
                }
                sb3.append(userId);
                String strRelease = StringBuilderCache.release(sb3);
                Keva keva = this.LIZJ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(strRelease);
                Object obj5 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                if (obj5 == null) {
                    CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("inject not found: ");
                    sb7.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                    campaignLogger5.e("CampaignServiceManager", StringBuilderCache.release(sb7));
                }
                if (!(obj5 instanceof InterfaceC1106530enA)) {
                    obj5 = null;
                }
                InterfaceC1106530enA interfaceC1106530enA4 = (InterfaceC1106530enA) obj5;
                if (interfaceC1106530enA4 != null) {
                    userId2 = interfaceC1106530enA4.getUserId();
                }
                sb6.append(userId2);
                int i = keva.getInt(StringBuilderCache.release(sb6), 0);
                if (i != 0) {
                    if (i == 3) {
                        CampaignLogger.INSTANCE.d("CoinPendantStateManager", "get init state last login state: edge");
                        return 3;
                    }
                } else {
                    CampaignLogger.INSTANCE.d("CoinPendantStateManager", "get init state last login state: expanded");
                    return 0;
                }
            }
            int i2 = this.LIZJ.getInt("last_pendant_coin_view_state", 0);
            if (i2 != 0) {
                if (i2 != 3) {
                    CampaignLogger.INSTANCE.d("CoinPendantStateManager", "get init state last state: not found ");
                } else {
                    CampaignLogger.INSTANCE.d("CoinPendantStateManager", "get init state last state: edge");
                    return 3;
                }
            } else {
                CampaignLogger.INSTANCE.d("CoinPendantStateManager", "get init state last state: expanded ");
                return 0;
            }
        }
        return 0;
    }

    @Override // X.C04C9
    public final void LIZ(int i) {
        this.LJI = Integer.valueOf(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0eoQ] */
    public C1107300eoP(Function0<? extends InterfaceC1107500eoj> pendantViewContainer) {
        Intrinsics.checkNotNullParameter(pendantViewContainer, "pendantViewContainer");
        this.LIZ = pendantViewContainer;
        this.LIZJ = Keva.getRepo("coin_pendant_state_manager_storage_name");
        this.LJ = new AtomicBoolean(false);
        this.LJII = new AObjectS163S0100000_25(this, 32);
        this.LJIIIIZZ = new JsEventSubscriber() { // from class: X.0eoQ
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Function1<? super Boolean, Unit> function1;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.a.LIZJ.storeLong("last_click_time", System.currentTimeMillis());
                XReadableMap params = jsEvent.getParams();
                if (params != null && !params.getBoolean("is_close_click")) {
                    Function1<? super Boolean, Unit> function12 = this.a.LIZLLL;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                } else {
                    XReadableMap params2 = jsEvent.getParams();
                    if (params2 != null && params2.getBoolean("is_close_click") && (function1 = this.a.LIZLLL) != null) {
                        function1.invoke(Boolean.TRUE);
                    }
                }
                CopyOnWriteArraySet<String> copyOnWriteArraySet = this.a.LIZIZ;
                if (copyOnWriteArraySet != null) {
                    copyOnWriteArraySet.clear();
                }
                CampaignLogger.INSTANCE.i("CoinPendantStateManager", "click coin pendant view,storage current time to keva");
            }
        };
    }

    @Override // X.C04C9
    public final void onChange(int i) {
        String userId;
        this.LJFF = Integer.valueOf(i);
        if (!CrowdIncentiveService.LIZIZ()) {
            C1039703vE.LIZ.getClass();
            ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
            Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
            if (obj == null) {
                CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("inject not found: ");
                sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
            }
            String userId2 = null;
            if (!(obj instanceof InterfaceC1106530enA)) {
                obj = null;
            }
            InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
            if (interfaceC1106530enA != null && interfaceC1106530enA.isLogin()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("user_last_coin_edge_state");
                Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                if (obj2 == null) {
                    CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("inject not found: ");
                    sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                    campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb3));
                }
                if (!(obj2 instanceof InterfaceC1106530enA)) {
                    obj2 = null;
                }
                InterfaceC1106530enA interfaceC1106530enA2 = (InterfaceC1106530enA) obj2;
                if (interfaceC1106530enA2 != null && interfaceC1106530enA2.isLogin()) {
                    Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                    if (obj3 == null) {
                        CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("inject not found: ");
                        sb4.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                        campaignLogger3.e("CampaignServiceManager", StringBuilderCache.release(sb4));
                    }
                    if (!(obj3 instanceof InterfaceC1106530enA)) {
                        obj3 = null;
                    }
                    InterfaceC1106530enA interfaceC1106530enA3 = (InterfaceC1106530enA) obj3;
                    if (interfaceC1106530enA3 != null) {
                        userId = interfaceC1106530enA3.getUserId();
                    } else {
                        userId = null;
                    }
                } else {
                    userId = "0";
                }
                sb2.append(userId);
                String strRelease = StringBuilderCache.release(sb2);
                Keva keva = this.LIZJ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(strRelease);
                Object obj4 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
                if (obj4 == null) {
                    CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("inject not found: ");
                    sb6.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                    campaignLogger4.e("CampaignServiceManager", StringBuilderCache.release(sb6));
                }
                if (!(obj4 instanceof InterfaceC1106530enA)) {
                    obj4 = null;
                }
                InterfaceC1106530enA interfaceC1106530enA4 = (InterfaceC1106530enA) obj4;
                if (interfaceC1106530enA4 != null) {
                    userId2 = interfaceC1106530enA4.getUserId();
                }
                sb5.append(userId2);
                keva.storeInt(StringBuilderCache.release(sb5), i);
                return;
            }
            Keva keva2 = this.LIZJ;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("last_pendant_coin_view_state");
            Object obj5 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
            if (obj5 == null) {
                CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("inject not found: ");
                sb8.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
                campaignLogger5.e("CampaignServiceManager", StringBuilderCache.release(sb8));
            }
            if (!(obj5 instanceof InterfaceC1106530enA)) {
                obj5 = null;
            }
            InterfaceC1106530enA interfaceC1106530enA5 = (InterfaceC1106530enA) obj5;
            if (interfaceC1106530enA5 != null) {
                userId2 = interfaceC1106530enA5.getUserId();
            }
            sb7.append(userId2);
            keva2.storeInt(StringBuilderCache.release(sb7), i);
        }
    }
}
