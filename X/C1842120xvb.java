package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842120xvb {
    public static final C1842120xvb LJII;
    public final String LIZ;
    public final String LIZIZ;
    public final Object LIZJ;
    public final InterfaceC1838630xpy LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1842120xvb)) {
            return false;
        }
        C1842120xvb c1842120xvb = (C1842120xvb) obj;
        return Intrinsics.areEqual(this.LIZ, c1842120xvb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1842120xvb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1842120xvb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1842120xvb.LIZLLL) && this.LJ == c1842120xvb.LJ && this.LJFF == c1842120xvb.LJFF && Intrinsics.areEqual(this.LJI, c1842120xvb.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        String str = this.LJI;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PickerListUIModel(id=");
        sb.append(this.LIZ);
        sb.append(", headId=");
        sb.append(this.LIZIZ);
        sb.append(", rawData=");
        sb.append(this.LIZJ);
        sb.append(", uiState=");
        sb.append(this.LIZLLL);
        sb.append(", isChecked=");
        sb.append(this.LJ);
        sb.append(", isEnable=");
        sb.append(this.LJFF);
        sb.append(", buttonStateId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object[] objArr = 0 == true ? 1 : 0;
        Object[] objArr2 = 0 == true ? 1 : 0;
        Object[] objArr3 = 0 == true ? 1 : 0;
        Object[] objArr4 = 0 == true ? 1 : 0;
        LJII = new C1842120xvb("", 0 == true ? 1 : 0, "", new C1842150xve((UrlModel) null, (C1838640xpz) objArr, (String) objArr2, (String) objArr3, (C1838600xpv) objArr4, 50), 114);
    }

    public static C1842120xvb LIZ(C1842120xvb c1842120xvb, boolean z, int i) {
        String id;
        String headId;
        Object rawData;
        InterfaceC1838630xpy uiState;
        boolean z2;
        boolean z3 = z;
        String str = null;
        if ((i & 1) != 0) {
            id = c1842120xvb.LIZ;
        } else {
            id = null;
        }
        if ((i & 2) != 0) {
            headId = c1842120xvb.LIZIZ;
        } else {
            headId = null;
        }
        if ((i & 4) != 0) {
            rawData = c1842120xvb.LIZJ;
        } else {
            rawData = null;
        }
        if ((i & 8) != 0) {
            uiState = c1842120xvb.LIZLLL;
        } else {
            uiState = null;
        }
        if ((i & 16) != 0) {
            z3 = c1842120xvb.LJ;
        }
        if ((i & 32) != 0) {
            z2 = c1842120xvb.LJFF;
        } else {
            z2 = false;
        }
        if ((i & 64) != 0) {
            str = c1842120xvb.LJI;
        }
        c1842120xvb.getClass();
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(headId, "headId");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        return new C1842120xvb(id, headId, rawData, uiState, z3, z2, str);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1842120xvb(String str, String str2, Object obj, InterfaceC1838630xpy interfaceC1838630xpy, int i) {
        boolean z;
        String str3 = (i & 2) != 0 ? "" : str2;
        if ((i & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        this(str, str3, obj, interfaceC1838630xpy, false, z, null);
    }

    public C1842120xvb(String id, String headId, Object rawData, InterfaceC1838630xpy uiState, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(headId, "headId");
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        this.LIZ = id;
        this.LIZIZ = headId;
        this.LIZJ = rawData;
        this.LIZLLL = uiState;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = str;
    }
}
