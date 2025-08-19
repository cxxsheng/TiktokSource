package X;

import androidx.compose.ui.unit.LayoutDirection;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F0H, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F0H implements InterfaceC387450F0y, InterfaceC387460F0z {
    public final float LIZ;
    public final boolean LIZIZ;
    public final Function2<Integer, LayoutDirection, Integer> LIZJ;
    public final float LIZLLL;

    public C0F0H() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F0H)) {
            return false;
        }
        C0F0H c0f0h = (C0F0H) obj;
        return C386750EzG.LIZIZ(this.LIZ, c0f0h.LIZ) && this.LIZIZ == c0f0h.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0f0h.LIZJ);
    }

    @Override // X.InterfaceC387450F0y, X.InterfaceC387460F0z
    public final float LIZ() {
        return this.LIZLLL;
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        int iFloatToIntBits = Float.floatToIntBits(this.LIZ) * 31;
        if (this.LIZIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = (iFloatToIntBits + i) * 31;
        Function2<Integer, LayoutDirection, Integer> function2 = this.LIZJ;
        if (function2 == null) {
            iHashCode = 0;
        } else {
            iHashCode = function2.hashCode();
        }
        return i2 + iHashCode;
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        if (this.LIZIZ) {
            str = "";
        } else {
            str = "Absolute";
        }
        sb.append(str);
        sb.append("Arrangement#spacedAligned(");
        sb.append((Object) C386750EzG.LIZJ(this.LIZ));
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0F0H(float f, Function2 function2) {
        this.LIZ = f;
        this.LIZIZ = true;
        this.LIZJ = function2;
        this.LIZLLL = f;
    }

    @Override // X.InterfaceC387460F0z
    public final void LIZIZ(InterfaceC371120Ea3 interfaceC371120Ea3, int i, int[] iArr, int[] iArr2) {
        LIZJ(interfaceC371120Ea3, i, iArr, LayoutDirection.Ltr, iArr2);
    }

    @Override // X.InterfaceC387450F0y
    public final void LIZJ(InterfaceC371120Ea3 interfaceC371120Ea3, int i, int[] iArr, LayoutDirection layoutDirection, int[] iArr2) {
        boolean z;
        int i2;
        int iMin;
        if (iArr.length == 0) {
            return;
        }
        int iLJJIJIIJIL = interfaceC371120Ea3.LJJIJIIJIL(this.LIZ);
        if (this.LIZIZ && layoutDirection == LayoutDirection.Rtl) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            int length = iArr.length;
            int i3 = 0;
            i2 = 0;
            iMin = 0;
            int i4 = 0;
            while (i3 < length) {
                int i5 = iArr[i3];
                int iMin2 = Math.min(i2, i - i5);
                iArr2[i4] = iMin2;
                iMin = Math.min(iLJJIJIIJIL, (i - iMin2) - i5);
                i2 = iArr2[i4] + i5 + iMin;
                i3++;
                i4++;
            }
        } else {
            i2 = 0;
            iMin = 0;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i6 = iArr[length2];
                int iMin3 = Math.min(i2, i - i6);
                iArr2[length2] = iMin3;
                iMin = Math.min(iLJJIJIIJIL, (i - iMin3) - i6);
                i2 = iArr2[length2] + i6 + iMin;
            }
        }
        int i7 = i2 - iMin;
        Function2<Integer, LayoutDirection, Integer> function2 = this.LIZJ;
        if (function2 != null && i7 < i) {
            int iIntValue = function2.invoke(Integer.valueOf(i - i7), layoutDirection).intValue();
            int length3 = iArr2.length;
            for (int i8 = 0; i8 < length3; i8++) {
                iArr2[i8] = iArr2[i8] + iIntValue;
            }
        }
    }
}
