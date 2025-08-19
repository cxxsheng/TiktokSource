package X;

import androidx.compose.ui.graphics.painter.Painter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.ULong;

/* renamed from: X.0F2w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387950F2w {
    public static final /* synthetic */ int LIZJ = 0;
    public final C0F8A LIZ;
    public final C0F4K LIZIZ;

    static {
        new C387940F2v();
    }

    public C387950F2w(C0F8A c0f8a, C0F4K c0f4k) {
        ArrayList<C387960F2x> arrayList = C387960F2x.LIZ;
        final long jLIZLLL = C0FB9.LIZLLL(4294967295L);
        new Painter(jLIZLLL) { // from class: X.0Ezw
            public final long f;
            public C0FD9 h;
            public float g = 1.0f;
            public final long i = C387000Ezf.LIZJ;

            @Override // androidx.compose.ui.graphics.painter.Painter
            public final long LJII() {
                return this.i;
            }

            public final int hashCode() {
                long j = this.f;
                int i = C0FBA.LJIIIIZZ;
                return ULong.m2052hashCodeimpl(j);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ColorPainter(color=");
                sb.append((Object) C0FBA.LJII(this.f));
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            @Override // androidx.compose.ui.graphics.painter.Painter
            public final boolean LIZ(float f) {
                this.g = f;
                return true;
            }

            @Override // androidx.compose.ui.graphics.painter.Painter
            public final boolean LJ(C0FD9 c0fd9) {
                this.h = c0fd9;
                return true;
            }

            {
                this.f = jLIZLLL;
            }

            @Override // androidx.compose.ui.graphics.painter.Painter
            public final void LJIIIIZZ(InterfaceC388360F4l interfaceC388360F4l) {
                C388380F4n.LJFF(interfaceC388360F4l, this.f, 0L, this.g, this.h, 86);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C387170Ezw)) {
                    return false;
                }
                long j = this.f;
                long j2 = ((C387170Ezw) obj).f;
                int i = C0FBA.LJIIIIZZ;
                if (ULong.m2047equalsimpl0(j, j2)) {
                    return true;
                }
                return false;
            }
        };
        this.LIZ = C0F87.LIZ;
        this.LIZ = c0f8a;
        this.LIZIZ = c0f4k;
    }
}
