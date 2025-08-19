package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yeW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1869970yeW {
    public final Object LIZ;
    public final String[] LIZIZ;
    public final InterfaceC1870800yfr<? extends Object> LIZJ;
    public final InterfaceC1870030yec LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1869970yeW)) {
            return false;
        }
        C1869970yeW c1869970yeW = (C1869970yeW) obj;
        return Intrinsics.areEqual(this.LIZ, c1869970yeW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1869970yeW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1869970yeW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1869970yeW.LIZLLL) && this.LJ == c1869970yeW.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String[] strArr = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC1870030yec interfaceC1870030yec = this.LIZLLL;
        return ((iHashCode2 + (interfaceC1870030yec != null ? interfaceC1870030yec.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AttributeConfigItem(key=");
        sb.append(this.LIZ);
        sb.append(", arrayKey=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", valueSetCallback=");
        sb.append(this.LIZJ);
        sb.append(", preDataProcess=");
        sb.append(this.LIZLLL);
        sb.append(", index=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1869970yeW(Object key, String[] strArr, InterfaceC1870800yfr<? extends Object> valueSetCallback, InterfaceC1870030yec interfaceC1870030yec, int i) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(valueSetCallback, "valueSetCallback");
        this.LIZ = key;
        this.LIZIZ = strArr;
        this.LIZJ = valueSetCallback;
        this.LIZLLL = interfaceC1870030yec;
        this.LJ = i;
    }
}
