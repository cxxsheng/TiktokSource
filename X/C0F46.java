package X;

import androidx.compose.ui.graphics.painter.Painter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0F46, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F46 extends Painter {
    public final C0EV3 f;
    public final long g;
    public final long h;
    public int i = 1;
    public final long j;
    public float k;
    public C0FD9 l;

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final long LJII() {
        return C386400Eyh.LIZIZ(this.j);
    }

    public final int hashCode() {
        int iHashCode = this.f.hashCode() * 31;
        long j = this.g;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.h;
        return ((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.i;
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BitmapPainter(image=");
        sb.append(this.f);
        sb.append(", srcOffset=");
        sb.append((Object) C387380F0r.LIZLLL(this.g));
        sb.append(", srcSize=");
        sb.append((Object) C0F47.LIZJ(this.h));
        sb.append(", filterQuality=");
        int i = this.i;
        if (i == 0) {
            str = "None";
        } else if (i == 1) {
            str = "Low";
        } else if (i == 2) {
            str = "Medium";
        } else if (i == 3) {
            str = "High";
        } else {
            str = "Unknown";
        }
        sb.append((Object) str);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean LIZ(float f) {
        this.k = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean LJ(C0FD9 c0fd9) {
        this.l = c0fd9;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void LJIIIIZZ(InterfaceC388360F4l interfaceC388360F4l) {
        C388380F4n.LIZJ(interfaceC388360F4l, this.f, this.g, this.h, C386400Eyh.LIZ(MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZLLL(interfaceC388360F4l.LIZIZ())), MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZIZ(interfaceC388360F4l.LIZIZ()))), this.k, this.l, this.i, 328);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F46)) {
            return false;
        }
        C0F46 c0f46 = (C0F46) obj;
        if (Intrinsics.areEqual(this.f, c0f46.f) && C387380F0r.LIZIZ(this.g, c0f46.g) && C0F47.LIZ(this.h, c0f46.h) && this.i == c0f46.i) {
            return true;
        }
        return false;
    }

    public C0F46(C0EV3 c0ev3, long j, long j2) {
        int i;
        this.f = c0ev3;
        this.g = j;
        this.h = j2;
        if (((int) (j >> 32)) >= 0 && C387380F0r.LIZJ(j) >= 0 && (i = (int) (j2 >> 32)) >= 0 && C0F47.LIZIZ(j2) >= 0 && i <= c0ev3.getWidth() && C0F47.LIZIZ(j2) <= c0ev3.getHeight()) {
            this.j = j2;
            this.k = 1.0f;
        } else {
            "Failed requirement.".toString();
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
