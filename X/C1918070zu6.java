package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1918070zu6 {
    public final boolean LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final List<String> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final List<C965400b7X> LJI;
    public final C16P6 LJII;

    public C1918070zu6() {
        this(0, 0, null, false, false, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918070zu6)) {
            return false;
        }
        C1918070zu6 c1918070zu6 = (C1918070zu6) obj;
        return this.LIZ == c1918070zu6.LIZ && this.LIZIZ == c1918070zu6.LIZIZ && this.LIZJ == c1918070zu6.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1918070zu6.LIZLLL) && this.LJ == c1918070zu6.LJ && this.LJFF == c1918070zu6.LJFF && Intrinsics.areEqual(this.LJI, c1918070zu6.LJI) && Intrinsics.areEqual(this.LJII, c1918070zu6.LJII);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        List<String> list = this.LIZLLL;
        int iHashCode = (((((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        List<C965400b7X> list2 = this.LJI;
        return ((iHashCode + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadManagerConfig(doLoadWhileDitoRequest=");
        sb.append(this.LIZ);
        sb.append(", preCreatedViewSizeWhenAsync=");
        sb.append(this.LIZIZ);
        sb.append(", preCreatedViewSizeWhenSync=");
        sb.append(this.LIZJ);
        sb.append(", v1SchemaList=");
        sb.append(this.LIZLLL);
        sb.append(", cacheBizData=");
        sb.append(this.LJ);
        sb.append(", enablePreloadOnPoi=");
        sb.append(this.LJFF);
        sb.append(", v2SchemaInfoList=");
        sb.append(this.LJI);
        sb.append(", lynxLoadConfig=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1918070zu6(int i, int i2, List list, boolean z, boolean z2, List list2, C16P6 c16p6, int i3) {
        int i4 = i;
        List list3 = list;
        int i5 = i2;
        C16P6 lynxLoadConfig = c16p6;
        boolean z3 = z;
        boolean z4 = false;
        if ((i3 & 1) != 0) {
            String[] strArr = C16PJ.LIZ;
            C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
            if (c16pi != null && (c16pi.LJJJIL() & 1) != 0) {
                z4 = true;
            }
        }
        i4 = (i3 & 2) != 0 ? 6 : i4;
        i5 = (i3 & 4) != 0 ? 4 : i5;
        list3 = (i3 & 8) != 0 ? null : list3;
        z3 = (i3 & 16) != 0 ? true : z3;
        boolean z5 = (i3 & 32) == 0 ? z2 : true;
        List list4 = (i3 & 64) == 0 ? list2 : null;
        lynxLoadConfig = (i3 & 128) != 0 ? new C16P6(Boolean.FALSE, Boolean.FALSE, null, Boolean.FALSE, Boolean.FALSE) : lynxLoadConfig;
        Intrinsics.checkNotNullParameter(lynxLoadConfig, "lynxLoadConfig");
        this.LIZ = z4;
        this.LIZIZ = i4;
        this.LIZJ = i5;
        this.LIZLLL = list3;
        this.LJ = z3;
        this.LJFF = z5;
        this.LJI = list4;
        this.LJII = lynxLoadConfig;
    }
}
