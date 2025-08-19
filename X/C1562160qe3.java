package X;

import O.O;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.base.BaseInfoConfig;
import com.bytedance.lynx.hybrid.resource.config.GeckoConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qe3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562160qe3 implements InterfaceC1562250qeC {
    public final String LIZ;
    public List<String> LIZIZ;
    public GeckoConfig LIZJ;
    public Map<String, GeckoConfig> LIZLLL;
    public final Object LJ;
    public final Object LJFF;
    public InterfaceC1562310qeI LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public List<String> LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1562160qe3)) {
            return false;
        }
        C1562160qe3 c1562160qe3 = (C1562160qe3) obj;
        return Intrinsics.areEqual(this.LIZ, c1562160qe3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1562160qe3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1562160qe3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1562160qe3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1562160qe3.LJ) && Intrinsics.areEqual(this.LJFF, c1562160qe3.LJFF) && Intrinsics.areEqual(this.LJI, c1562160qe3.LJI) && this.LJII == c1562160qe3.LJII && this.LJIIIIZZ == c1562160qe3.LJIIIIZZ && this.LJIIIZ == c1562160qe3.LJIIIZ && this.LJIIJ == c1562160qe3.LJIIJ && this.LJIIJJI == c1562160qe3.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c1562160qe3.LJIIL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list != null ? list.hashCode() : 0)) * 31;
        GeckoConfig geckoConfig = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (geckoConfig != null ? geckoConfig.hashCode() : 0)) * 31;
        Map<String, GeckoConfig> map = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (map != null ? map.hashCode() : 0)) * 31;
        Object obj = this.LJ;
        int iHashCode5 = (iHashCode4 + (obj != null ? obj.hashCode() : 0)) * 31;
        Object obj2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        InterfaceC1562310qeI interfaceC1562310qeI = this.LJI;
        int iHashCode7 = (((((iHashCode6 + (interfaceC1562310qeI != null ? interfaceC1562310qeI.hashCode() : 0)) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        boolean z = this.LJIIIZ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode7 + i) * 31;
        boolean z2 = this.LJIIJ;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (((i2 + i3) * 31) + (this.LJIIJJI ? 1 : 0)) * 31;
        List<String> list2 = this.LJIIL;
        return i4 + (list2 != null ? list2.hashCode() : 0);
    }

    public static String LIZ() {
        String appId;
        HybridEnvironment.LJI.getClass();
        BaseInfoConfig baseInfoConfig = C1562830qf8.LIZ().LIZLLL;
        if (baseInfoConfig != null && (appId = baseInfoConfig.getAppId()) != null) {
            return appId;
        }
        return "";
    }

    public static String LIZIZ() {
        String appVersion;
        HybridEnvironment.LJI.getClass();
        BaseInfoConfig baseInfoConfig = C1562830qf8.LIZ().LIZLLL;
        if (baseInfoConfig != null && (appVersion = baseInfoConfig.getAppVersion()) != null) {
            return appVersion;
        }
        return "";
    }

    public static String LIZJ() {
        String did;
        HybridEnvironment.LJI.getClass();
        BaseInfoConfig baseInfoConfig = C1562830qf8.LIZ().LIZLLL;
        if (baseInfoConfig != null && (did = baseInfoConfig.getDid()) != null) {
            return did;
        }
        return "";
    }

    public static String LIZLLL() {
        String region;
        HybridEnvironment.LJI.getClass();
        BaseInfoConfig baseInfoConfig = C1562830qf8.LIZ().LIZLLL;
        if (baseInfoConfig != null && (region = baseInfoConfig.getRegion()) != null) {
            return region;
        }
        return "";
    }

    public final String toString() {
        String str = this.LIZ;
        String strLIZLLL = LIZLLL();
        Object[] array = this.LIZIZ.toArray(new String[0]);
        if (array != null) {
            String string = Arrays.toString(array);
            Intrinsics.checkExpressionValueIsNotNull(string, "java.util.Arrays.toString(this)");
            return O.C("{[host]=", str, ",[region]=", strLIZLLL, ",[prefix]=", string, ",[appId]=", LIZ(), ",[appVersion]=", LIZIZ(), ",[did]=", LIZJ(), '}');
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public /* synthetic */ C1562160qe3(String str, List list, GeckoConfig geckoConfig) {
        this(str, list, geckoConfig, new LinkedHashMap(), null, null, new C1562050qds(), 10, 83886080, false, false, false, new ArrayList());
    }

    public C1562160qe3(String str, List<String> list, GeckoConfig geckoConfig, Map<String, GeckoConfig> map, Object obj, Object obj2, InterfaceC1562310qeI interfaceC1562310qeI, int i, int i2, boolean z, boolean z2, boolean z3, List<String> list2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = geckoConfig;
        this.LIZLLL = map;
        this.LJ = obj;
        this.LJFF = obj2;
        this.LJI = interfaceC1562310qeI;
        this.LJII = i;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = z;
        this.LJIIJ = z2;
        this.LJIIJJI = z3;
        this.LJIIL = list2;
    }
}
