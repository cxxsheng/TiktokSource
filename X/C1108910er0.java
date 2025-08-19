package X;

import X.C1108910er0;
import X.C1108960er5;
import X.C856600XcF;
import Y.AObjectS163S0100000_25;
import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService;
import com.ss.android.ugc.aweme.campaign_impl.CampaignPendantAndDialogManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS103S0400000_25;
import kotlin.jvm.internal.ALambdaS7S1310000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0er0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108910er0 extends AbstractC1106950enq implements InterfaceC1109000er9, Observer<C1104270ejW> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f2936m = 0;
    public Long d;
    public Long e;
    public int f;
    public C856600XcF g;
    public final AtomicBoolean h;
    public final AObjectS163S0100000_25 i;
    public volatile CopyOnWriteArrayList<AbstractC1108950er4> j;
    public volatile CopyOnWriteArrayList<C1108960er5> k;
    public String l;

    @Override // X.AbstractC1106950enq, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LJIIIIZZ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CampaignPopupManager_startTimeOtToReleasePopup");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0er3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C856600XcF c856600XcF = this.a.g;
                if (c856600XcF != null) {
                    c856600XcF.LIZIZ();
                }
                C1108910er0 c1108910er0 = this.a;
                c1108910er0.g = null;
                c1108910er0.h.set(false);
                CampaignLogger.INSTANCE.i("CampaignPopupManager", "release resource when timeout");
            }
        }, 2000L);
    }

    public final void LJII() {
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        Object obj2 = null;
        if (!(obj instanceof InterfaceC1102640egt)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null) {
            interfaceC1103330ei0.LIZLLL(this.i);
        }
        Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
        if (obj3 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (obj3 instanceof InterfaceC1107040enz) {
            obj2 = obj3;
        }
        InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
        if (interfaceC1103330ei02 != null) {
            interfaceC1103330ei02.LIZLLL(this);
        }
        this.h.set(false);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        LJIIIZ(true, this.g);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1108910er0(FragmentActivity lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.h = new AtomicBoolean(false);
        this.i = new AObjectS163S0100000_25(this, 36);
    }

    @Override // X.InterfaceC1109000er9
    public final synchronized void LIZLLL(List<C1108930er2> popups) {
        CopyOnWriteArrayList<AbstractC1108950er4> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(popups, "popups");
        if (this.j == null) {
            this.j = new CopyOnWriteArrayList<>();
        }
        for (C1108930er2 c1108930er2 : popups) {
            String str = c1108930er2.LIZ;
            C1108960er5 c1108960er5 = new C1108960er5(c1108930er2.LIZIZ, c1108930er2.LJFF, str, c1108930er2.LIZJ, c1108930er2.LJ, c1108930er2.LIZLLL);
            CopyOnWriteArrayList<AbstractC1108950er4> copyOnWriteArrayList2 = this.j;
            if (copyOnWriteArrayList2 != null && !copyOnWriteArrayList2.contains(c1108960er5) && (copyOnWriteArrayList = this.j) != null) {
                copyOnWriteArrayList.add(c1108960er5);
            }
        }
        this.f = popups.size();
        this.e = Long.valueOf(SpecActUtilImpl.LIZIZ().getServerTime());
    }

    @Override // X.InterfaceC1109000er9
    public final synchronized boolean LJ(C856600XcF c856600XcF) {
        AbstractC1108950er4 abstractC1108950er4;
        Integer numValueOf;
        Activity currentActivity;
        FragmentActivity fragmentActivity;
        String str;
        String str2;
        C1104270ejW value;
        AbstractC1108950er4 abstractC1108950er42;
        C1025390cgI value2;
        C1025390cgI value3;
        Configuration configuration;
        C1108960er5 c1108960er5;
        if (this.j == null) {
            this.j = new CopyOnWriteArrayList<>();
        }
        ICampaignPendantAndDialogService iCampaignPendantAndDialogServiceLIZIZ = CampaignPendantAndDialogManager.LIZIZ();
        if (iCampaignPendantAndDialogServiceLIZIZ != null && iCampaignPendantAndDialogServiceLIZIZ.LIZ()) {
            CopyOnWriteArrayList<AbstractC1108950er4> copyOnWriteArrayList = this.j;
            Object obj = null;
            if (copyOnWriteArrayList != null) {
                abstractC1108950er4 = (AbstractC1108950er4) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList);
            } else {
                abstractC1108950er4 = null;
            }
            if ((abstractC1108950er4 instanceof C1108960er5) && (c1108960er5 = (C1108960er5) abstractC1108950er4) != null) {
                String str3 = c1108960er5.LIZJ;
                this.l = str3;
                if (Intrinsics.areEqual("gold", str3)) {
                    C1039703vE.LIZ.getClass();
                    ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
                    Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
                    if (obj2 == null) {
                        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("inject not found: ");
                        sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                        campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                    }
                    if (!(obj2 instanceof InterfaceC1102640egt)) {
                        obj2 = null;
                    }
                    InterfaceC1102640egt interfaceC1102640egt = (InterfaceC1102640egt) obj2;
                    if (interfaceC1102640egt != null) {
                        interfaceC1102640egt.LJIIL(ProcessLifecycleOwner.Companion.get(), this.i);
                    }
                    Object obj3 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
                    if (obj3 == null) {
                        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("inject not found: ");
                        sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                        campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb2));
                    }
                    if (obj3 instanceof InterfaceC1107040enz) {
                        obj = obj3;
                    }
                    InterfaceC1107040enz interfaceC1107040enz = (InterfaceC1107040enz) obj;
                    if (interfaceC1107040enz != null) {
                        interfaceC1107040enz.LJIIL(ProcessLifecycleOwner.Companion.get(), this);
                    }
                    if (this.k == null) {
                        this.k = new CopyOnWriteArrayList<>();
                    }
                    CopyOnWriteArrayList<C1108960er5> copyOnWriteArrayList2 = this.k;
                    if (copyOnWriteArrayList2 != null) {
                        copyOnWriteArrayList2.add(c1108960er5);
                    }
                    LJIIIZ(false, c856600XcF);
                    this.g = c856600XcF;
                    CopyOnWriteArrayList<AbstractC1108950er4> copyOnWriteArrayList3 = this.j;
                    if (copyOnWriteArrayList3 != null) {
                        copyOnWriteArrayList3.remove(c1108960er5);
                    }
                    CampaignLogger campaignLogger3 = CampaignLogger.INSTANCE;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("tryShowPopup: showed order=");
                    sb3.append(c1108960er5.LIZ);
                    campaignLogger3.i("CampaignPopupManager", StringBuilderCache.release(sb3));
                    return true;
                }
            }
            CopyOnWriteArrayList<AbstractC1108950er4> copyOnWriteArrayList4 = this.j;
            if (copyOnWriteArrayList4 != null && !copyOnWriteArrayList4.isEmpty()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("tryShowPopup: size=");
                CopyOnWriteArrayList<AbstractC1108950er4> copyOnWriteArrayList5 = this.j;
                if (copyOnWriteArrayList5 != null) {
                    numValueOf = Integer.valueOf(copyOnWriteArrayList5.size());
                } else {
                    numValueOf = null;
                }
                sb4.append(numValueOf);
                StringBuilderCache.release(sb4);
                if (!this.b) {
                    if (c856600XcF != null) {
                        c856600XcF.LIZJ();
                    }
                    return false;
                }
                C1039703vE.LIZ.getClass();
                ConcurrentHashMap<KClass<?>, Object> concurrentHashMap2 = C1039703vE.LIZIZ;
                Object obj4 = concurrentHashMap2.get(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class));
                if (obj4 == null) {
                    CampaignLogger campaignLogger4 = CampaignLogger.INSTANCE;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("inject not found: ");
                    sb5.append(Reflection.getOrCreateKotlinClass(InterfaceC1106670enO.class).getQualifiedName());
                    campaignLogger4.e("CampaignServiceManager", StringBuilderCache.release(sb5));
                }
                if (!(obj4 instanceof InterfaceC1106670enO)) {
                    obj4 = null;
                }
                InterfaceC1106670enO interfaceC1106670enO = (InterfaceC1106670enO) obj4;
                if (interfaceC1106670enO != null) {
                    currentActivity = interfaceC1106670enO.getCurrentActivity();
                } else {
                    currentActivity = null;
                }
                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                    Resources resources = fragmentActivity.getResources();
                    if (resources != null && (configuration = resources.getConfiguration()) != null && configuration.orientation == 2) {
                        if (c856600XcF != null) {
                            c856600XcF.LIZJ();
                        }
                        LJFF(this.l, "evade_from_landscape");
                        return false;
                    }
                    Object obj5 = concurrentHashMap2.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
                    if (obj5 == null) {
                        CampaignLogger campaignLogger5 = CampaignLogger.INSTANCE;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("inject not found: ");
                        sb6.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                        campaignLogger5.e("CampaignServiceManager", StringBuilderCache.release(sb6));
                    }
                    if (!(obj5 instanceof InterfaceC1102640egt)) {
                        obj5 = null;
                    }
                    InterfaceC1102640egt interfaceC1102640egt2 = (InterfaceC1102640egt) obj5;
                    if (interfaceC1102640egt2 != null && (value3 = interfaceC1102640egt2.getValue()) != null) {
                        str = value3.LIZ;
                    } else {
                        str = null;
                    }
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("current page = ");
                    Object obj6 = concurrentHashMap2.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
                    if (obj6 == null) {
                        CampaignLogger campaignLogger6 = CampaignLogger.INSTANCE;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("inject not found: ");
                        sb8.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                        campaignLogger6.e("CampaignServiceManager", StringBuilderCache.release(sb8));
                    }
                    if (!(obj6 instanceof InterfaceC1102640egt)) {
                        obj6 = null;
                    }
                    InterfaceC1102640egt interfaceC1102640egt3 = (InterfaceC1102640egt) obj6;
                    if (interfaceC1102640egt3 != null && (value2 = interfaceC1102640egt3.getValue()) != null) {
                        str2 = value2.LIZ;
                    } else {
                        str2 = null;
                    }
                    sb7.append(str2);
                    StringBuilderCache.release(sb7);
                    if (Intrinsics.areEqual(str, "login")) {
                        if (c856600XcF != null) {
                            c856600XcF.LIZJ();
                        }
                        LJFF(this.l, "evade_from_login_page");
                        return false;
                    }
                    if (Intrinsics.areEqual(str, "splashAd")) {
                        if (c856600XcF != null) {
                            c856600XcF.LIZJ();
                        }
                        LJFF(this.l, "evade_from_splash_ad");
                        return false;
                    }
                    Object obj7 = concurrentHashMap2.get(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class));
                    if (obj7 == null) {
                        CampaignLogger campaignLogger7 = CampaignLogger.INSTANCE;
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("inject not found: ");
                        sb9.append(Reflection.getOrCreateKotlinClass(InterfaceC1107040enz.class).getQualifiedName());
                        campaignLogger7.e("CampaignServiceManager", StringBuilderCache.release(sb9));
                    }
                    if (!(obj7 instanceof InterfaceC1107040enz)) {
                        obj7 = null;
                    }
                    InterfaceC1107040enz interfaceC1107040enz2 = (InterfaceC1107040enz) obj7;
                    if (interfaceC1107040enz2 != null) {
                        value = interfaceC1107040enz2.getValue();
                    } else {
                        value = null;
                    }
                    if (!LJIIJ(value, false)) {
                        if (c856600XcF != null) {
                            c856600XcF.LIZJ();
                        }
                        return false;
                    }
                    CopyOnWriteArrayList<AbstractC1108950er4> copyOnWriteArrayList6 = this.j;
                    if (copyOnWriteArrayList6 != null && (abstractC1108950er42 = (AbstractC1108950er4) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList6)) != null) {
                        abstractC1108950er42.LIZ(fragmentActivity, null, c856600XcF);
                        this.g = c856600XcF;
                        LJIIIIZZ();
                        CopyOnWriteArrayList<AbstractC1108950er4> copyOnWriteArrayList7 = this.j;
                        if (copyOnWriteArrayList7 != null) {
                            copyOnWriteArrayList7.remove(abstractC1108950er42);
                        }
                        CampaignLogger campaignLogger8 = CampaignLogger.INSTANCE;
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append("tryShowPopup: showed order=");
                        sb10.append(abstractC1108950er42.LIZ);
                        campaignLogger8.i("CampaignPopupManager", StringBuilderCache.release(sb10));
                        return true;
                    }
                    if (c856600XcF != null) {
                        c856600XcF.LIZJ();
                    }
                    return false;
                }
                if (c856600XcF != null) {
                    c856600XcF.LIZJ();
                }
                return false;
            }
            if (c856600XcF != null) {
                c856600XcF.LIZJ();
            }
            return false;
        }
        if (c856600XcF != null) {
            c856600XcF.LIZJ();
        }
        return false;
    }

    public static void LJFF(String str, String str2) {
        HashMap map = new HashMap();
        if (str == null) {
            str = "";
        }
        map.put("biz_type", str);
        map.put("evade_scene", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_monitor_pendant_popup_evade", map, "com.ss.android.ugc.campaign.popup.CampaignPopupManager", "com.ss.android.ugc.campaign.popup.CampaignPopupManager", "mobFePopupEvadeEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(java.lang.String r17, java.lang.String r18) {
        /*
            r16 = this;
            java.lang.String r7 = "popup_name"
            X.03vE r0 = X.C1039703vE.LIZ
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap<kotlin.reflect.KClass<?>, java.lang.Object> r1 = X.C1039703vE.LIZIZ
            java.lang.Class<X.0egt> r0 = X.InterfaceC1102640egt.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r3 = r1.get(r0)
            if (r3 != 0) goto L36
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "inject not found: "
            r1.append(r0)
            java.lang.Class<X.0egt> r0 = X.InterfaceC1102640egt.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = r0.getQualifiedName()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CampaignServiceManager"
            r2.e(r0, r1)
        L36:
            boolean r0 = r3 instanceof X.InterfaceC1102640egt
            if (r0 != 0) goto L3b
            r3 = 0
        L3b:
            X.0ei0 r3 = (X.InterfaceC1103330ei0) r3
            java.lang.String r6 = ""
            if (r3 == 0) goto L47
            java.lang.Object r8 = r3.getValue()
            if (r8 != 0) goto L48
        L47:
            r8 = r6
        L48:
            int r0 = r17.length()     // Catch: java.lang.Exception -> L64
            if (r0 <= 0) goto L62
            android.net.Uri r1 = android.net.Uri.parse(r17)     // Catch: java.lang.Exception -> L64
            java.lang.String r0 = "version"
            java.lang.String r9 = r1.getQueryParameter(r0)     // Catch: java.lang.Exception -> L64
            if (r9 != 0) goto L5b
            r9 = r6
        L5b:
            java.lang.String r0 = r1.getQueryParameter(r7)     // Catch: java.lang.Exception -> L67
            if (r0 == 0) goto L8c
            goto L8b
        L62:
            r5 = r6
            goto L8e
        L64:
            r4 = move-exception
            r9 = r6
            goto L68
        L67:
            r4 = move-exception
        L68:
            java.lang.String r3 = "c.s.a.u.cam.po.cam28"
            java.lang.String r2 = "mfepops"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Exception when parse params "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CampaignPopupManager"
            r2.e(r0, r1)
            goto L8c
        L8b:
            r6 = r0
        L8c:
            r5 = r6
            r6 = r9
        L8e:
            java.lang.String r9 = "coin_popup_scene_show_result"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "show_scene"
            r4.appendParam(r0, r8)
            long r2 = java.lang.System.currentTimeMillis()
            r0 = r16
            java.lang.Long r0 = r0.d
            if (r0 == 0) goto Lce
            long r0 = r0.longValue()
        La7:
            long r2 = r2 - r0
            java.lang.String r0 = "cost_time"
            r4.appendParam(r0, r2)
            java.lang.String r0 = "type"
            r1 = r18
            r4.appendParam(r0, r1)
            java.lang.String r0 = "biz_version"
            r4.appendParam(r0, r6)
            r4.appendParam(r7, r5)
            java.util.Map r10 = r4.builder()
            java.lang.String r11 = "com.ss.android.ugc.campaign.popup.CampaignPopupManager"
            java.lang.String r12 = "com.ss.android.ugc.campaign.popup.CampaignPopupManager"
            java.lang.String r13 = "mobFePopupShow"
            java.lang.String r14 = "(Ljava/lang/String;Ljava/lang/String;)V"
            java.lang.String r15 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r9, r10, r11, r12, r13, r14, r15)
            return
        Lce:
            r0 = 0
            goto La7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1108910er0.LJI(java.lang.String, java.lang.String):void");
    }

    public final void LJIIIZ(final boolean z, final C856600XcF c856600XcF) {
        boolean z2;
        final String str;
        C1025390cgI c1025390cgI;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryShowCoin fromPageChange=");
        sb.append(z);
        campaignLogger.i("CampaignPopupManager", StringBuilderCache.release(sb));
        if (this.h.get()) {
            campaignLogger.i("CampaignPopupManager", "has popup showing, return");
            return;
        }
        CopyOnWriteArrayList<C1108960er5> copyOnWriteArrayList = this.k;
        if (copyOnWriteArrayList != null && copyOnWriteArrayList.isEmpty()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (c856600XcF != null) {
                c856600XcF.LIZJ();
            }
            this.g = null;
            return;
        }
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("inject not found: ");
            sb2.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb2));
        }
        if (!(obj instanceof InterfaceC1102640egt)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1025390cgI = (C1025390cgI) interfaceC1103330ei0.getValue()) != null) {
            str = c1025390cgI.LIZ;
        } else {
            str = null;
        }
        String[] strArr = {""};
        try {
            strArr = (String[]) SettingsManager.getInstance().getValueSafely("gold_popup_show_pages", String[].class, null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.cam.po.gol20", "ggolpopset1", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (strArr != null) {
            for (String str2 : strArr) {
                C1146530fpg.LIZ(str, str2);
            }
        }
        if (!C1146530fpg.LIZ(str, "recommend") && !C1146530fpg.LIZ(str, "nearby") && !C1146530fpg.LIZ(str, "study") && !C1146530fpg.LIZ(str, "follow") && !C1146530fpg.LIZ(str, "friend_moment") && !C1146530fpg.LIZ(str, "detail")) {
            LJFF(this.l, "evade_from_page");
        } else {
            ThreadUtils.LIZJ(300L, new Runnable() { // from class: com.ss.android.ugc.campaign.popup.CampaignPopupManager$tryShowCoin$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1108960er5 c1108960er5;
                    String str3;
                    CopyOnWriteArrayList<C1108960er5> copyOnWriteArrayList2 = this.a.k;
                    if (copyOnWriteArrayList2 != null && (c1108960er5 = (C1108960er5) CollectionsKt___CollectionsKt.firstOrNull((List) copyOnWriteArrayList2)) != null) {
                        C1108910er0 c1108910er0 = this.a;
                        String str4 = str;
                        boolean z3 = z;
                        C856600XcF c856600XcF2 = c856600XcF;
                        ALambdaS7S1310000_25 aLambdaS7S1310000_25 = new ALambdaS7S1310000_25(c1108910er0, str4, c1108960er5, z3, c856600XcF2, 1);
                        if (Intrinsics.areEqual(c1108960er5.LJFF, Boolean.TRUE) && (str3 = c1108960er5.LJ) != null && str3.length() != 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("start check sidebar id:");
                            sb3.append(c1108960er5.LJ);
                            ALog.d("CampaignPopupManager", StringBuilderCache.release(sb3));
                            HomeSideBarServiceProxy.INSTANCE.businessInHomeSideBar(c1108960er5.LJ, new ALambdaS103S0400000_25((Function0) aLambdaS7S1310000_25, (Function0<Unit>) c856600XcF2, (C856600XcF) c1108910er0, (C1108910er0) c1108960er5, (C1108960er5) 10));
                            return;
                        }
                        aLambdaS7S1310000_25.invoke();
                    }
                }
            });
        }
    }

    public final boolean LJIIJ(C1104270ejW c1104270ejW, boolean z) {
        String str;
        String str2;
        String str3;
        String str4;
        C1025390cgI c1025390cgI;
        C1025390cgI c1025390cgI2;
        if (c1104270ejW == null && z) {
            return true;
        }
        C1039703vE.LIZ.getClass();
        ConcurrentHashMap<KClass<?>, Object> concurrentHashMap = C1039703vE.LIZIZ;
        Object obj = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        String str5 = null;
        if (!(obj instanceof InterfaceC1102640egt)) {
            obj = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
        if (interfaceC1103330ei0 != null && (c1025390cgI2 = (C1025390cgI) interfaceC1103330ei0.getValue()) != null) {
            str = c1025390cgI2.LIZ;
        } else {
            str = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, "nearby");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("validVideo: page=");
        Object obj2 = concurrentHashMap.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
        if (obj2 == null) {
            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("inject not found: ");
            sb3.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
            campaignLogger2.e("CampaignServiceManager", StringBuilderCache.release(sb3));
        }
        if (!(obj2 instanceof InterfaceC1102640egt)) {
            obj2 = null;
        }
        InterfaceC1103330ei0 interfaceC1103330ei02 = (InterfaceC1103330ei0) obj2;
        if (interfaceC1103330ei02 != null && (c1025390cgI = (C1025390cgI) interfaceC1103330ei02.getValue()) != null) {
            str2 = c1025390cgI.LIZ;
        } else {
            str2 = null;
        }
        sb2.append(str2);
        StringBuilderCache.release(sb2);
        if (c1104270ejW == null) {
            if (zAreEqual) {
                str3 = null;
            }
            LJFF(this.l, "evade_from_video");
            return false;
        }
        str3 = c1104270ejW.LIZIZ;
        if (!Intrinsics.areEqual(str3, "all_ad")) {
            if (c1104270ejW != null) {
                str4 = c1104270ejW.LIZIZ;
            } else {
                str4 = null;
            }
            if (!Intrinsics.areEqual(str4, "landscape")) {
                if (c1104270ejW != null) {
                    str5 = c1104270ejW.LIZIZ;
                }
                if (!Intrinsics.areEqual(str5, "anti_addiction")) {
                    return true;
                }
            }
        }
        LJFF(this.l, "evade_from_video");
        return false;
    }
}
