package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177660gdt {
    public float LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final ArrayList<PropertyHolder<?>> LIZLLL;

    public C1177660gdt() {
        this(0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1177660gdt)) {
            return false;
        }
        C1177660gdt c1177660gdt = (C1177660gdt) obj;
        return Float.compare(this.LIZ, c1177660gdt.LIZ) == 0 && this.LIZIZ == c1177660gdt.LIZIZ && this.LIZJ == c1177660gdt.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1177660gdt.LIZLLL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((Float.floatToIntBits(this.LIZ) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        ArrayList<PropertyHolder<?>> arrayList = this.LIZLLL;
        return iFloatToIntBits + (arrayList == null ? 0 : arrayList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PropertyStatus(ratio=");
        sb.append(this.LIZ);
        sb.append(", source=");
        sb.append(this.LIZIZ);
        sb.append(", force=");
        sb.append(this.LIZJ);
        sb.append(", targetHolders=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1177660gdt(int i, int i2) {
        ArrayList arrayList;
        i = (i2 & 2) != 0 ? 5 : i;
        if ((i2 & 8) != 0) {
            arrayList = new ArrayList();
        } else {
            arrayList = null;
        }
        this(0.0f, i, false, arrayList);
    }

    public C1177660gdt(float f, int i, boolean z, ArrayList<PropertyHolder<?>> arrayList) {
        this.LIZ = f;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = arrayList;
    }
}
