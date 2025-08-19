package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.benchmark.port.BTCFeature;
import com.benchmark.port.BXDefined$BXStrategyInfoEvent;
import com.benchmark.port.BXFeatureParamAdapter;
import com.benchmark.runtime.nativePort.BXStrategyManagePort;
import com.benchmark.strategy.nativePort.ByteBenchStrategyPort;
import com.bytedance.creativex.camerakit.camera.bytebench.impl.DefaultBTCSessionServiceImpl;
import com.bytedance.creativex.camerakit.camera.bytebench.manager.DefaultBTCInfoPersistenceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.tools.CukaieManifest;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wVN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1787420wVN {
    public static C1787420wVN LIZJ;
    public final BXStrategyManagePort LIZ = new BXStrategyManagePort();
    public final ConcurrentHashMap<Integer, InterfaceC1778310wGg> LIZIZ = new ConcurrentHashMap<>();

    public static C1787420wVN LIZJ() {
        if (LIZJ == null) {
            synchronized (C1787420wVN.class) {
                if (LIZJ == null) {
                    LIZJ = new C1787420wVN();
                }
            }
        }
        return LIZJ;
    }

    public final InterfaceC1778310wGg LIZ() {
        if (!C2268001Dj9.LJIJI.LIZIZ()) {
            return null;
        }
        return LIZIZ(C2268001Dj9.LJIJI.LIZLLL);
    }

    public final synchronized InterfaceC1778310wGg LIZIZ(final int i) {
        InterfaceC1778310wGg interfaceC1778310wGg = null;
        if (!C2268001Dj9.LJIJI.LIZIZ()) {
            return null;
        }
        if (i <= 0) {
            i = C2268001Dj9.LJIJI.LIZLLL;
        }
        if (this.LIZIZ.containsKey(Integer.valueOf(i))) {
            return this.LIZIZ.get(Integer.valueOf(i));
        }
        synchronized (C1787420wVN.class) {
            if (!this.LIZIZ.containsKey(Integer.valueOf(i))) {
                if (C2268001Dj9.LJIJI.LIZIZ()) {
                    interfaceC1778310wGg = new InterfaceC1778310wGg(i) { // from class: X.0wVM
                        public C1787430wVO LIZ;
                        public final ConcurrentHashMap<String, InterfaceC1787470wVS> LIZIZ = new ConcurrentHashMap<>();
                        public volatile boolean LIZJ = false;
                        public final int LIZLLL;
                        public final ByteBenchStrategyPort LJ;

                        @Override // X.InterfaceC1778310wGg
                        public final int LIZIZ() {
                            int i2 = this.LIZLLL;
                            if (i2 <= 0) {
                                C2268001Dj9 c2268001Dj9 = C2268001Dj9.LJIJI;
                                if (c2268001Dj9 != null) {
                                    return c2268001Dj9.LIZLLL;
                                }
                                return 0;
                            }
                            return i2;
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final void LJIIL() {
                            C1377320lpv c1377320lpv = new InterfaceC1377360lpz() { // from class: X.0lpv
                                @Override // X.InterfaceC1377360lpz
                                public final void LIZ(BXDefined$BXStrategyInfoEvent bXDefined$BXStrategyInfoEvent) {
                                    List listEmptyList;
                                    String str;
                                    List<C1377340lpx> listEmptyList2;
                                    String[] strArrLJIILJJIL;
                                    if (bXDefined$BXStrategyInfoEvent == BXDefined$BXStrategyInfoEvent.BX_STRATEGY_PULL_DONE) {
                                        DefaultBTCSessionServiceImpl defaultBTCSessionServiceImpl = C704480RdT.LIZIZ.LIZ;
                                        defaultBTCSessionServiceImpl.getClass();
                                        CukaieManifest.LJFF().i("CameraKit_DefaultBTCSessionServiceImpl. #btc info update init, start");
                                        C1377380lq1 c1377380lq1 = defaultBTCSessionServiceImpl.LIZ;
                                        c1377380lq1.getClass();
                                        CukaieManifest.LJFF().i("CameraKitBTC_DefaultBTCSessionFunctionalityImpl.  update data from btc task start");
                                        C1377330lpw.LIZ = System.currentTimeMillis();
                                        C1377330lpw.LIZIZ = System.currentTimeMillis();
                                        CukaieManifest.LJFF().i("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpaceListFromBTC, start");
                                        InterfaceC1778310wGg interfaceC1778310wGgLIZ = C1787420wVN.LIZJ().LIZ();
                                        if (interfaceC1778310wGgLIZ == null || (strArrLJIILJJIL = interfaceC1778310wGgLIZ.LJIILJJIL()) == null || (listEmptyList = ArraysKt___ArraysKt.toList(strArrLJIILJJIL)) == null) {
                                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        CukaieManifest.LJFF().i("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getSpaceListFromBTC, finish");
                                        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getMainAndSubSpaceId, all space list is ");
                                        sb.append(CollectionsKt___CollectionsKt.joinToString$default(listEmptyList, null, null, null, 0, null, null, 63, null));
                                        interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
                                        ArrayList arrayList = new ArrayList();
                                        for (Object obj : listEmptyList) {
                                            if (StringsKt__StringsKt.indexOf$default((CharSequence) obj, "camera_kit", 0, false, 6, (Object) null) >= 0) {
                                                arrayList.add(obj);
                                            }
                                        }
                                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getMainAndSubSpaceId, camera Kit space list is ");
                                        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, null, 63, null));
                                        interfaceC699930RQuLJFF2.e(StringBuilderCache.release(sb2));
                                        if (arrayList.isEmpty()) {
                                            CukaieManifest.LJFF().e("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getMainAndSubSpaceId, space list is empty");
                                        }
                                        if (C1377330lpw.LIZIZ > 0) {
                                            CukaieManifest.LJI().onEvent("camera_kit_get_all_space_id", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - C1377330lpw.LIZIZ))));
                                            C1377330lpw.LIZIZ = 0L;
                                        }
                                        C1377330lpw.LIZJ = System.currentTimeMillis();
                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            String str2 = (String) it.next();
                                            InterfaceC699930RQu interfaceC699930RQuLJFF3 = CukaieManifest.LJFF();
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getAllStrategiesFromBTCSpace, start, spaceId: ");
                                            sb3.append(str2);
                                            interfaceC699930RQuLJFF3.i(StringBuilderCache.release(sb3));
                                            C1377330lpw.LIZLLL = System.currentTimeMillis();
                                            InterfaceC1778310wGg interfaceC1778310wGgLIZ2 = C1787420wVN.LIZJ().LIZ();
                                            if (interfaceC1778310wGgLIZ2 == null || (listEmptyList2 = interfaceC1778310wGgLIZ2.LJIJI(str2)) == null) {
                                                listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                                            }
                                            ArrayList arrayList2 = new ArrayList();
                                            ArrayList arrayList3 = new ArrayList();
                                            for (C1377340lpx c1377340lpx : listEmptyList2) {
                                                if (c1377340lpx.LIZJ == 0) {
                                                    String mKey = c1377340lpx.LIZ;
                                                    Intrinsics.checkNotNullExpressionValue(mKey, "mKey");
                                                    arrayList2.add(mKey);
                                                } else {
                                                    String mKey2 = c1377340lpx.LIZ;
                                                    Intrinsics.checkNotNullExpressionValue(mKey2, "mKey");
                                                    arrayList3.add(mKey2);
                                                }
                                            }
                                            if (C1377330lpw.LIZLLL > 0) {
                                                CukaieManifest.LJI().onEvent("camera_kit_get_single_space_strategies", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - C1377330lpw.LIZLLL))));
                                            }
                                            InterfaceC699930RQu interfaceC699930RQuLJFF4 = CukaieManifest.LJFF();
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getAllStrategiesFromBTCSpace, static strategies: ");
                                            sb4.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 0, null, null, 63, null));
                                            sb4.append(", dynamic strategies: ");
                                            sb4.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, 0, null, null, 63, null));
                                            sb4.append('}');
                                            interfaceC699930RQuLJFF4.e(StringBuilderCache.release(sb4));
                                            InterfaceC699930RQu interfaceC699930RQuLJFF5 = CukaieManifest.LJFF();
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getAllStrategiesFromBTCSpace, finish, spaceId: ");
                                            sb5.append(str2);
                                            interfaceC699930RQuLJFF5.i(StringBuilderCache.release(sb5));
                                            Pair pair = new Pair(arrayList2, arrayList3);
                                            linkedHashMap.put(str2, pair.getFirst());
                                            linkedHashMap2.put(str2, pair.getSecond());
                                        }
                                        if (C1377330lpw.LIZJ > 0) {
                                            CukaieManifest.LJI().onEvent("camera_kit_get_all_space_strategies", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(System.currentTimeMillis() - C1377330lpw.LIZJ))));
                                            C1377330lpw.LIZJ = 0L;
                                        }
                                        Pair pair2 = new Pair(linkedHashMap, linkedHashMap2);
                                        Map<String, ? extends List<String>> map = (Map) pair2.getFirst();
                                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                        Iterator it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            String str3 = (String) it2.next();
                                            linkedHashMap3.put(str3, c1377380lq1.LIZLLL(str3, map));
                                        }
                                        ArrayList arrayList4 = new ArrayList();
                                        Iterator it3 = arrayList.iterator();
                                        while (it3.hasNext()) {
                                            Object next = it3.next();
                                            if (Intrinsics.areEqual(next, "camera_kit_main")) {
                                                arrayList4.add(next);
                                            }
                                        }
                                        if (arrayList4.isEmpty()) {
                                            CukaieManifest.LJFF().e("CameraKitBTC_DefaultBTCSessionFunctionalityImpl. #getMainAndSubSpaceId, main space id is not existed");
                                            str = "";
                                        } else {
                                            str = (String) arrayList4.get(0);
                                        }
                                        if (str.length() > 0) {
                                            C1377110lpa c1377110lpa = new C1377110lpa(str, arrayList, (Map) pair2.getFirst(), (Map) pair2.getSecond(), linkedHashMap3);
                                            c1377380lq1.LIZIZ.LIZIZ(c1377110lpa);
                                            if (c1377110lpa.LIZ.length() > 0) {
                                                CukaieManifest.LJFF().i("CameraKitBTC_DefaultBTCSessionFunctionalityImpl.  #storeBasicInfo2Cache, start");
                                                DefaultBTCInfoPersistenceManager defaultBTCInfoPersistenceManager = c1377380lq1.LIZ;
                                                defaultBTCInfoPersistenceManager.getClass();
                                                if (c1377110lpa.LIZ.length() > 0) {
                                                    InterfaceC699930RQu interfaceC699930RQuLJFF6 = CukaieManifest.LJFF();
                                                    StringBuilder sb6 = StringBuilderCache.get();
                                                    sb6.append("BTC_store, info data class struct: ");
                                                    sb6.append(c1377110lpa);
                                                    interfaceC699930RQuLJFF6.e(StringBuilderCache.release(sb6));
                                                    defaultBTCInfoPersistenceManager.LIZIZ().storeString("btc_info_model_main_space_id", c1377110lpa.LIZ);
                                                    defaultBTCInfoPersistenceManager.LIZIZ().storeString("btc_info_model_space_list", GsonProtectorUtils.toJson(CukaieManifest.LJ(), c1377110lpa.LIZIZ));
                                                    defaultBTCInfoPersistenceManager.LIZIZ().storeString("btc_info_model_static_strategy_map", GsonProtectorUtils.toJson(CukaieManifest.LJ(), c1377110lpa.LIZJ));
                                                    defaultBTCInfoPersistenceManager.LIZIZ().storeString("btc_info_model_dynamic_strategy_map", GsonProtectorUtils.toJson(CukaieManifest.LJ(), c1377110lpa.LIZLLL));
                                                    defaultBTCInfoPersistenceManager.LIZIZ().storeString("btc_info_model_static_struct_map", GsonProtectorUtils.toJson(CukaieManifest.LJ(), c1377110lpa.LJ));
                                                    InterfaceC699930RQu interfaceC699930RQuLJFF7 = CukaieManifest.LJFF();
                                                    StringBuilder sb7 = StringBuilderCache.get();
                                                    sb7.append("BTC_store, CukaieManifest.gson.toJson(info.staticStruct): ");
                                                    sb7.append(GsonProtectorUtils.toJson(CukaieManifest.LJ(), c1377110lpa.LJ));
                                                    interfaceC699930RQuLJFF7.e(StringBuilderCache.release(sb7));
                                                }
                                                CukaieManifest.LJFF().i("CameraKitBTC_DefaultBTCSessionFunctionalityImpl.  #storeBasicInfo2Cache, end");
                                            }
                                        }
                                        C1377330lpw.LIZ(false);
                                        CukaieManifest.LJFF().i("CameraKitBTC_DefaultBTCSessionFunctionalityImpl.  update data from btc task end");
                                        CukaieManifest.LJFF().i("CameraKit_DefaultBTCSessionServiceImpl. #btc info update init, end");
                                    }
                                }
                            };
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return;
                            }
                            this.LJ.registerBXStrategyInfoCallback(c1377320lpv);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final String[] LJIILJJIL() {
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return null;
                            }
                            return this.LJ.getAllChildrenSpaceID();
                        }

                        {
                            new Gson();
                            this.LIZLLL = i;
                            this.LJ = new ByteBenchStrategyPort(i);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final boolean LIZ(String str) {
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return false;
                            }
                            return this.LJ.contains(str);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final Boolean LJIJ(HashMap<String, String> map) {
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return Boolean.FALSE;
                            }
                            this.LJ.getDeviceFeatureForServer(map);
                            return Boolean.TRUE;
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final List<C1377340lpx> LJIJI(String str) {
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return null;
                            }
                            return this.LJ.getOneSpaceKeyList(str);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final boolean LJIJJ(C1787450wVQ<Boolean> c1787450wVQ) {
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return false;
                            }
                            return this.LJ.registerBoolStrategy(c1787450wVQ);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final int LJFF(C1787430wVO c1787430wVO) throws JSONException {
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return -105;
                            }
                            if (this.LIZJ) {
                                return 0;
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            this.LIZ = c1787430wVO;
                            int i2 = c1787430wVO.LIZIZ;
                            if (i2 > 0 && i2 != this.LIZLLL) {
                                C1784050wPw.LIZIZ("ByteBenchStrategy");
                                return -100;
                            }
                            this.LIZJ = true;
                            this.LJ.init(this.LIZ);
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("init cost: ");
                            sb.append(jCurrentTimeMillis2);
                            sb.append("  the app id is: ");
                            sb.append(this.LIZLLL);
                            StringBuilderCache.release(sb);
                            C1784050wPw.LIZJ("ByteBenchStrategy");
                            try {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("cost_time", jCurrentTimeMillis2);
                                jSONObject.put("strategy_origin_id", this.LIZLLL);
                                C1791950wcg.onEvent("bytebench_strategy_init_v2", jSONObject);
                            } catch (JSONException unused) {
                            }
                            return 0;
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final <T extends InterfaceC1787470wVS> T LIZLLL(Class<T> cls) {
                            T t2;
                            InterfaceC1787470wVS interfaceC1787470wVS;
                            long jCurrentTimeMillis;
                            String strRelease;
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return null;
                            }
                            String name = cls.getName();
                            T t3 = (T) this.LIZIZ.get(name);
                            if (t3 == null) {
                                synchronized (cls.getName()) {
                                    t2 = (T) this.LIZIZ.get(name);
                                    new JSONObject();
                                    if (t2 == null) {
                                        try {
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(cls.getName());
                                            sb.append("$$Imp");
                                            strRelease = StringBuilderCache.release(sb);
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("obtain class name: ");
                                            sb2.append(strRelease);
                                            StringBuilderCache.release(sb2);
                                            C1784050wPw.LIZ("ByteBenchStrategy");
                                            Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strRelease, true, cls.getClassLoader()).getConstructor(new Class[0]);
                                            constructor.setAccessible(true);
                                            interfaceC1787470wVS = (InterfaceC1787470wVS) constructor.newInstance(new Object[0]);
                                        } catch (Exception e) {
                                            e = e;
                                            interfaceC1787470wVS = t2;
                                        }
                                        try {
                                            interfaceC1787470wVS.setByteBenchStrategy(this);
                                            this.LIZIZ.put(strRelease, interfaceC1787470wVS);
                                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("create IBXStrategy instance cost: ");
                                            sb3.append(jCurrentTimeMillis2);
                                            StringBuilderCache.release(sb3);
                                            C1784050wPw.LIZ("ByteBenchStrategy");
                                        } catch (Exception e2) {
                                            e = e2;
                                            e.getMessage();
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            t2 = (T) interfaceC1787470wVS;
                                            return t2;
                                        }
                                        t2 = (T) interfaceC1787470wVS;
                                    }
                                }
                                return t2;
                            }
                            return t3;
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final String LJI(String str, String str2) {
                            return LJIILIIL(str, str2, null, true, "");
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final String LJIIJJI(String str, String str2) {
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(str)) != null) {
                                return (String) objLIZ;
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return str2;
                            }
                            return this.LJ.obtainStaticStrStrategy(str, str2);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final Boolean LJIIZILJ(BTCFeature[] bTCFeatureArr, Bundle bundle) {
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return Boolean.FALSE;
                            }
                            C1787390wVK.LIZIZ.LIZ.getDeviceFeature(C2268001Dj9.LJIJI.LIZLLL, bTCFeatureArr, bundle);
                            return Boolean.TRUE;
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final float LIZJ(float f, String str) {
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(str)) != null) {
                                return ((Float) objLIZ).floatValue();
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return f;
                            }
                            return this.LJ.obtainFloatStrategy(str, f, "{}", "", false);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final String LJ(String str, String str2) {
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(str)) != null) {
                                return (String) objLIZ;
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return str2;
                            }
                            return this.LJ.obtainStrStrategy(str, str2, "{}", "", false);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final int LJII(int i2, String str) {
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(str)) != null) {
                                return ((Integer) objLIZ).intValue();
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return i2;
                            }
                            return this.LJ.obtainIntStrategy(str, i2, "{}", "", false);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final long LJIIIIZZ(long j, String str) {
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(str)) != null) {
                                return ((Long) objLIZ).longValue();
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return j;
                            }
                            return this.LJ.obtainLongStrategy(str, j, "{}", "", false);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final float LJIIIZ(String str, float f) {
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(LJIL(this.LIZLLL, str, ""))) != null) {
                                return ((Float) objLIZ).floatValue();
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return f;
                            }
                            return this.LJ.obtainFloatStrategy(str, f, "{}", "", true);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final boolean LJIIJ(String str, boolean z) {
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(str)) != null) {
                                return ((Boolean) objLIZ).booleanValue();
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return z;
                            }
                            return this.LJ.obtainBoolStrategy(str, z, "{}", "", false);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final int LJIILL(String str, int i2) {
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(LJIL(this.LIZLLL, str, ""))) != null) {
                                return ((Integer) objLIZ).intValue();
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return i2;
                            }
                            return this.LJ.obtainIntStrategy(str, i2, "{}", "", true);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final boolean LJIILLIIL(String str, boolean z) {
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(LJIL(this.LIZLLL, str, ""))) != null) {
                                return ((Boolean) objLIZ).booleanValue();
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return z;
                            }
                            return this.LJ.obtainBoolStrategy(str, z, "{}", "", true);
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final long LJIJJLI(String str, long j) {
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(LJIL(this.LIZLLL, str, ""))) != null) {
                                return ((Long) objLIZ).longValue();
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return j;
                            }
                            return this.LJ.obtainLongStrategy(str, j, "{}", "", true);
                        }

                        public static String LJIL(int i2, String str, String str2) {
                            if (str2 != null && !str2.isEmpty() && i2 > 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append("_in_");
                                sb.append(i2);
                                sb.append("_");
                                sb.append(str2);
                                return StringBuilderCache.release(sb);
                            }
                            return str;
                        }

                        @Override // X.InterfaceC1778310wGg
                        public final String LJIILIIL(String str, String str2, C1293030jdy[] c1293030jdyArr, boolean z, String str3) {
                            String json;
                            Object objLIZ;
                            if (C2268001Dj9.LJIJI.LJIIJ && (objLIZ = C2268041DjD.LIZ(LJIL(this.LIZLLL, str, str3))) != null) {
                                return (String) objLIZ;
                            }
                            if (!C2268001Dj9.LJIJI.LIZIZ()) {
                                return str2;
                            }
                            if (c1293030jdyArr != null) {
                                GsonBuilder gsonBuilder = new GsonBuilder();
                                gsonBuilder.registerTypeAdapter(C1293030jdy.class, new BXFeatureParamAdapter());
                                json = GsonProtectorUtils.toJson(gsonBuilder.create(), c1293030jdyArr);
                            } else {
                                json = "{}";
                            }
                            return this.LJ.obtainStrStrategy(str, str2, json, str3, z);
                        }
                    };
                    this.LIZ.LIZ(i);
                    this.LIZIZ.put(Integer.valueOf(i), interfaceC1778310wGg);
                }
            } else {
                interfaceC1778310wGg = this.LIZIZ.get(Integer.valueOf(i));
            }
        }
        return interfaceC1778310wGg;
    }
}
