package X;

import android.webkit.PermissionRequest;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.engine.LegacyEngineManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iT1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247800iT1 implements InterfaceC1248060iTR {
    public static boolean LIZ;
    public static final ConcurrentHashMap<String, List<InterfaceC1248060iTR>> LIZJ;
    public static final C1247800iT1 LIZLLL = new C1247800iT1();
    public static final List<InterfaceC447901hy> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC447901hy() { // from class: X.01hW
        public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(100012);

        @Override // X.InterfaceC447901hy
        public final boolean LIZJ(int i, Object[] objArr, Map<String, ? extends Object> map) {
            return false;
        }

        @Override // X.InterfaceC447901hy
        public final List<Integer> LIZ() {
            return LIZ;
        }

        @Override // X.InterfaceC447901hy
        public final Set<Map<String, ?>> LIZIZ(int i, Object[] objArr) {
            String string;
            String string2;
            if (objArr != null && objArr.length == 3) {
                Pair[] pairArr = new Pair[3];
                Object obj = objArr[0];
                String string3 = null;
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                pairArr[0] = TuplesKt.to("extra_parameter_origin", string);
                Object obj2 = objArr[1];
                if (obj2 != null) {
                    string2 = obj2.toString();
                } else {
                    string2 = null;
                }
                pairArr[1] = TuplesKt.to("extra_parameter_allow", string2);
                Object obj3 = objArr[2];
                if (obj3 != null) {
                    string3 = obj3.toString();
                }
                pairArr[2] = TuplesKt.to("extra_parameter_retain", string3);
                return SetsKt__SetsJVMKt.setOf(MapsKt__MapsKt.hashMapOf(pairArr));
            }
            return SetsKt__SetsKt.emptySet();
        }
    }, new InterfaceC447901hy() { // from class: X.01hX
        public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(100003);

        @Override // X.InterfaceC447901hy
        public final boolean LIZJ(int i, Object[] objArr, Map<String, ? extends Object> map) {
            return false;
        }

        @Override // X.InterfaceC447901hy
        public final List<Integer> LIZ() {
            return LIZ;
        }

        @Override // X.InterfaceC447901hy
        public final Set<Map<String, ?>> LIZIZ(int i, Object[] objArr) {
            String string;
            if (objArr != null && objArr.length != 0) {
                Object obj = objArr[0];
                if (obj != null) {
                    string = obj.toString();
                } else {
                    string = null;
                }
                return SetsKt__SetsJVMKt.setOf(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_origin", string)));
            }
            return SetsKt__SetsKt.emptySet();
        }
    }, new InterfaceC447901hy() { // from class: X.01hY
        public static final List<Integer> LIZ = CollectionsKt__CollectionsJVMKt.listOf(102604);

        @Override // X.InterfaceC447901hy
        public final boolean LIZJ(int i, Object[] objArr, Map<String, ? extends Object> map) {
            return false;
        }

        @Override // X.InterfaceC447901hy
        public final List<Integer> LIZ() {
            return LIZ;
        }

        @Override // X.InterfaceC447901hy
        public final Set<Map<String, ?>> LIZIZ(int i, Object[] objArr) {
            if (objArr != null && objArr.length == 1) {
                Object obj = objArr[0];
                if (obj instanceof PermissionRequest) {
                    if (obj != null) {
                        PermissionRequest permissionRequest = (PermissionRequest) obj;
                        return SetsKt__SetsJVMKt.setOf(MapsKt__MapsKt.hashMapOf(TuplesKt.to("extra_parameter_origin", permissionRequest.getOrigin().toString()), TuplesKt.to("extra_parameter_resources", permissionRequest.getResources())));
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.webkit.PermissionRequest");
                }
            }
            return SetsKt__SetsKt.emptySet();
        }
    });

    @Override // X.InterfaceC1248060iTR
    public final String type() {
        return "both_engine";
    }

    static {
        ConcurrentHashMap<String, List<InterfaceC1248060iTR>> concurrentHashMap = new ConcurrentHashMap<>();
        LIZJ = concurrentHashMap;
        C1246580iR3 c1246580iR3 = C1246580iR3.LIZ;
        concurrentHashMap.put("rule_engine", ArraysKt___ArraysJvmKt.asList(new InterfaceC1248060iTR[]{c1246580iR3}));
        LegacyEngineManager legacyEngineManager = LegacyEngineManager.LIZLLL;
        concurrentHashMap.put("legacy_engine", ArraysKt___ArraysJvmKt.asList(new InterfaceC1248060iTR[]{legacyEngineManager}));
        concurrentHashMap.put("both_engine", ArraysKt___ArraysJvmKt.asList(new InterfaceC1248060iTR[]{legacyEngineManager, c1246580iR3}));
    }

    @Override // X.InterfaceC1248070iTS
    public final void onNewSettings(C1248410iU0 c1248410iU0) {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        List<InterfaceC1248060iTR> list = LIZJ.get(heliosEnvImpl.LJIIL.LJIILL());
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC1248070iTS) it.next()).onNewSettings(c1248410iU0);
                LIZ = true;
            }
        }
    }

    @Override // X.InterfaceC1248060iTR
    public final boolean LIZIZ(PrivacyEventLegacy privacyEventLegacy, boolean z) {
        String str;
        String str2;
        boolean z2 = false;
        if (!LIZ) {
            return false;
        }
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        List<InterfaceC1248060iTR> list = LIZJ.get(heliosEnvImpl.LJIIL.LJIILL());
        if (list != null) {
            z2 = false;
            for (InterfaceC1248060iTR interfaceC1248060iTR : list) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (!interfaceC1248060iTR.LIZIZ(privacyEventLegacy, z) && !z2) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                StringBuilder sb = StringBuilderCache.get();
                if (Intrinsics.areEqual(interfaceC1248060iTR.type(), "rule_engine")) {
                    str = "rule";
                } else {
                    str = "legacy";
                }
                sb.append(str);
                if (z) {
                    str2 = "F";
                } else {
                    str2 = "G";
                }
                sb.append(str2);
                sb.append("EngineExecute");
                C1247660iSn.LIZ(jCurrentTimeMillis, StringBuilderCache.release(sb), true);
            }
        }
        return z2;
    }
}
