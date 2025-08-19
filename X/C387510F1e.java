package X;

import X.AbstractC389370F8i;
import X.C0F40;
import X.InterfaceC388400F4p;
import X.InterfaceC389360F8h;
import android.graphics.RenderEffect;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387510F1e {
    public static InterfaceC387190Ezy LIZ(InterfaceC387190Ezy interfaceC387190Ezy, final float f) {
        final boolean z;
        final int i;
        final C388230F3y c388230F3y = C387520F1f.LIZ;
        if (c388230F3y != null) {
            i = 0;
            z = true;
        } else {
            z = false;
            i = 3;
        }
        float f2 = 0;
        if ((Float.compare(f, f2) > 0 && Float.compare(f, f2) > 0) || z) {
            return C388950F6s.LIZ(interfaceC387190Ezy, new Function1<InterfaceC389360F8h, Unit>() { // from class: androidx.compose.ui.draw.BlurKt$blur$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC389360F8h interfaceC389360F8h) {
                    AbstractC389370F8i abstractC389370F8i;
                    InterfaceC389360F8h interfaceC389360F8h2 = interfaceC389360F8h;
                    float fLJJLIIIJJIZ = interfaceC389360F8h2.LJJLIIIJJIZ(f);
                    float fLJJLIIIJJIZ2 = interfaceC389360F8h2.LJJLIIIJJIZ(f);
                    if (fLJJLIIIJJIZ > 0.0f && fLJJLIIIJJIZ2 > 0.0f) {
                        abstractC389370F8i = new AbstractC389370F8i(fLJJLIIIJJIZ, fLJJLIIIJJIZ2, i) { // from class: X.0F8f
                            public final AbstractC389370F8i LIZIZ = null;
                            public final float LIZJ;
                            public final float LIZLLL;
                            public final int LJ;

                            @Override // X.AbstractC389370F8i
                            public final RenderEffect LIZ() {
                                return C389350F8g.LIZ.LIZ(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
                            }

                            public final int hashCode() {
                                int iHashCode;
                                AbstractC389370F8i abstractC389370F8i2 = this.LIZIZ;
                                if (abstractC389370F8i2 != null) {
                                    iHashCode = abstractC389370F8i2.hashCode();
                                } else {
                                    iHashCode = 0;
                                }
                                return (((((iHashCode * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ;
                            }

                            public final String toString() {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("BlurEffect(renderEffect=");
                                sb.append(this.LIZIZ);
                                sb.append(", radiusX=");
                                sb.append(this.LIZJ);
                                sb.append(", radiusY=");
                                sb.append(this.LIZLLL);
                                sb.append(", edgeTreatment=");
                                sb.append((Object) C0EY2.LIZ(this.LJ));
                                sb.append(')');
                                return StringBuilderCache.release(sb);
                            }

                            public final boolean equals(Object obj) {
                                if (this == obj) {
                                    return true;
                                }
                                if (!(obj instanceof C389340F8f)) {
                                    return false;
                                }
                                C389340F8f c389340F8f = (C389340F8f) obj;
                                if (this.LIZJ == c389340F8f.LIZJ && this.LIZLLL == c389340F8f.LIZLLL && this.LJ == c389340F8f.LJ && Intrinsics.areEqual(this.LIZIZ, c389340F8f.LIZIZ)) {
                                    return true;
                                }
                                return false;
                            }

                            {
                                this.LIZJ = fLJJLIIIJJIZ;
                                this.LIZLLL = fLJJLIIIJJIZ2;
                                this.LJ = i;
                            }
                        };
                    } else {
                        abstractC389370F8i = null;
                    }
                    interfaceC389360F8h2.LJIIIZ(abstractC389370F8i);
                    InterfaceC388400F4p interfaceC388400F4p = c388230F3y;
                    if (interfaceC388400F4p == null) {
                        interfaceC388400F4p = C0F40.LIZ;
                    }
                    interfaceC389360F8h2.LJJIFFI(interfaceC388400F4p);
                    interfaceC389360F8h2.LJIILIIL(z);
                    return Unit.INSTANCE;
                }
            });
        }
        return interfaceC387190Ezy;
    }
}
