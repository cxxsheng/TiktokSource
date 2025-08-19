package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUH, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUH {
    public final C0XTF LIZ;
    public final Bitmap LIZIZ;
    public final InterfaceC852270XOs LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XUH)) {
            return false;
        }
        C0XUH c0xuh = (C0XUH) obj;
        return Intrinsics.areEqual(this.LIZ, c0xuh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xuh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xuh.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        InterfaceC852270XOs interfaceC852270XOs = this.LIZJ;
        return iHashCode + (interfaceC852270XOs == null ? 0 : interfaceC852270XOs.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InjectSideBarEntryAnimData(animStyle=");
        sb.append(this.LIZ);
        sb.append(", bitMap=");
        sb.append(this.LIZIZ);
        sb.append(", listener=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XUH(C0XTF animStyle, Bitmap bitMap, InterfaceC852270XOs interfaceC852270XOs) {
        Intrinsics.checkNotNullParameter(animStyle, "animStyle");
        Intrinsics.checkNotNullParameter(bitMap, "bitMap");
        this.LIZ = animStyle;
        this.LIZIZ = bitMap;
        this.LIZJ = interfaceC852270XOs;
    }
}
