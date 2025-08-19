package X;

import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.ClassType;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.ConfigType;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.LabelMode;
import com.bytedance.android.accessibilityLib_Core.config.remote.dsl.SelectMode;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LwC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563210LwC {
    public final String LIZ;
    public final C563140Lw5 LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final SelectMode LJ;
    public final boolean LJFF;
    public final LabelMode LJI;
    public final ConfigType LJII;
    public final String LJIIIIZZ;
    public final C563140Lw5[] LJIIIZ;
    public final C563180Lw9 LJIIJ;
    public final C563140Lw5 LJIIJJI;
    public final C563140Lw5 LJIIL;
    public final List<C563190LwA> LJIILIIL;
    public final boolean LJIILJJIL;
    public final String LJIILL;
    public final ClassType LJIILLIIL;

    public final int hashCode() {
        int i;
        int iHashCode;
        int i2;
        int i3;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8 = this.LIZIZ.hashCode() * 31;
        int i4 = 1231;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i5 = (iHashCode8 + i) * 31;
        SelectMode selectMode = this.LJ;
        int iHashCode9 = 0;
        if (selectMode != null) {
            iHashCode = selectMode.hashCode();
        } else {
            iHashCode = 0;
        }
        int i6 = (i5 + iHashCode) * 31;
        if (this.LIZLLL) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i7 = (i6 + i2) * 31;
        if (this.LJFF) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int i8 = (i7 + i3) * 31;
        ConfigType configType = this.LJII;
        if (configType != null) {
            iHashCode2 = configType.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i9 = (i8 + iHashCode2) * 31;
        String str = this.LJIIIIZZ;
        if (str != null) {
            iHashCode3 = str.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i10 = (i9 + iHashCode3) * 31;
        C563140Lw5[] c563140Lw5Arr = this.LJIIIZ;
        if (c563140Lw5Arr != null) {
            iHashCode4 = Arrays.hashCode(c563140Lw5Arr);
        } else {
            iHashCode4 = 0;
        }
        int i11 = (i10 + iHashCode4) * 31;
        C563180Lw9 c563180Lw9 = this.LJIIJ;
        if (c563180Lw9 != null) {
            iHashCode5 = c563180Lw9.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i12 = (i11 + iHashCode5) * 31;
        C563140Lw5 c563140Lw5 = this.LJIIJJI;
        if (c563140Lw5 != null) {
            iHashCode6 = c563140Lw5.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i13 = (i12 + iHashCode6) * 31;
        C563140Lw5 c563140Lw52 = this.LJIIL;
        if (c563140Lw52 != null) {
            iHashCode7 = c563140Lw52.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i14 = (i13 + iHashCode7) * 31;
        List<C563190LwA> list = this.LJIILIIL;
        if (list != null) {
            iHashCode9 = list.hashCode();
        }
        int i15 = (i14 + iHashCode9) * 31;
        if (!this.LJIILJJIL) {
            i4 = 1237;
        }
        return ((((i15 + i4) * 31) + this.LJIILL.hashCode()) * 31) + this.LJIILLIIL.hashCode();
    }

    public final String toString() {
        String strName;
        StringBuilder sb = new StringBuilder("ViewConfigDsl(viewIdentifyDsl=");
        sb.append(this.LIZIZ);
        sb.append(", needFocus=");
        sb.append(this.LIZJ);
        sb.append(", overWrite=");
        sb.append(this.LIZLLL);
        sb.append(", select=");
        SelectMode selectMode = this.LJ;
        String string = null;
        if (selectMode != null) {
            strName = selectMode.name();
        } else {
            strName = null;
        }
        sb.append(strName);
        sb.append(", disableClick=");
        sb.append(this.LJFF);
        sb.append(",labelMode=");
        sb.append(this.LJI);
        sb.append(",\nconfigType=");
        sb.append(this.LJII);
        sb.append(",panelTitle=");
        sb.append(this.LJIIIIZZ);
        sb.append(",hideExcludeFocus=");
        C563140Lw5[] c563140Lw5Arr = this.LJIIIZ;
        if (c563140Lw5Arr != null) {
            string = Arrays.toString(c563140Lw5Arr);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        sb.append(string);
        sb.append(", label=");
        sb.append(this.LJIIJ);
        sb.append(",before=");
        sb.append(this.LJIIJJI);
        sb.append(",after=");
        sb.append(this.LJIIL);
        sb.append(", \nverify=");
        sb.append(this.LJIILJJIL);
        sb.append(",appMode=");
        sb.append(this.LJIILL);
        sb.append(",classType=");
        sb.append(this.LJIILLIIL.getValue());
        sb.append(')');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C563210LwC.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.accessibilityLib_Core.config.remote.dsl.ViewConfigDsl");
        C563210LwC c563210LwC = (C563210LwC) obj;
        if (!Intrinsics.areEqual(this.LIZIZ, c563210LwC.LIZIZ) || this.LIZJ != c563210LwC.LIZJ || this.LIZLLL != c563210LwC.LIZLLL || this.LJFF != c563210LwC.LJFF || this.LJ != c563210LwC.LJ || this.LJII != c563210LwC.LJII || !Intrinsics.areEqual(this.LJIIIIZZ, c563210LwC.LJIIIIZZ)) {
            return false;
        }
        C563140Lw5[] c563140Lw5Arr = this.LJIIIZ;
        if (c563140Lw5Arr != null) {
            C563140Lw5[] c563140Lw5Arr2 = c563210LwC.LJIIIZ;
            if (c563140Lw5Arr2 == null || !Arrays.equals(c563140Lw5Arr, c563140Lw5Arr2)) {
                return false;
            }
        } else if (c563210LwC.LJIIIZ != null) {
            return false;
        }
        if (Intrinsics.areEqual(this.LJIIJ, c563210LwC.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c563210LwC.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c563210LwC.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c563210LwC.LJIILIIL) && this.LJIILJJIL == c563210LwC.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c563210LwC.LJIILL) && this.LJIILLIIL == c563210LwC.LJIILLIIL) {
            return true;
        }
        return false;
    }

    public C563210LwC(String configNameDesc, C563140Lw5 viewIdentifyDsl, boolean z, boolean z2, SelectMode selectMode, boolean z3, LabelMode labelMode, ConfigType configType, String str, C563140Lw5[] c563140Lw5Arr, C563180Lw9 c563180Lw9, C563140Lw5 c563140Lw5, C563140Lw5 c563140Lw52, List<C563190LwA> list, boolean z4, String appModeStr, ClassType classType) {
        Intrinsics.checkNotNullParameter(configNameDesc, "configNameDesc");
        Intrinsics.checkNotNullParameter(viewIdentifyDsl, "viewIdentifyDsl");
        Intrinsics.checkNotNullParameter(appModeStr, "appModeStr");
        Intrinsics.checkNotNullParameter(classType, "classType");
        this.LIZ = configNameDesc;
        this.LIZIZ = viewIdentifyDsl;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = selectMode;
        this.LJFF = z3;
        this.LJI = labelMode;
        this.LJII = configType;
        this.LJIIIIZZ = str;
        this.LJIIIZ = c563140Lw5Arr;
        this.LJIIJ = c563180Lw9;
        this.LJIIJJI = c563140Lw5;
        this.LJIIL = c563140Lw52;
        this.LJIILIIL = list;
        this.LJIILJJIL = z4;
        this.LJIILL = appModeStr;
        this.LJIILLIIL = classType;
    }
}
