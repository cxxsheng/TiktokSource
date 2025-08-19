package X;

import androidx.compose.ui.text.style.TextForegroundStyle$CC;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ULong;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FIG, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIG {
    public static final /* synthetic */ C0FIG LIZ = new C0FIG();

    public static C0FID LIZ(final long j) {
        if (j != C0FBA.LJII) {
            return new C0FID(j) { // from class: X.0FIH
                public final long LIZIZ;

                @Override // X.C0FID
                public final /* synthetic */ C0FID LIZIZ(C0FID c0fid) {
                    return TextForegroundStyle$CC.LIZ(this, c0fid);
                }

                @Override // X.C0FID
                public final C0F22 getBrush() {
                    return null;
                }

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ColorStyle(value=");
                    sb.append((Object) C0FBA.LJII(this.LIZIZ));
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                @Override // X.C0FID
                public final long LIZ() {
                    return this.LIZIZ;
                }

                @Override // X.C0FID
                public final float getAlpha() {
                    return C0FBA.LIZJ(this.LIZIZ);
                }

                public final int hashCode() {
                    long j2 = this.LIZIZ;
                    int i = C0FBA.LJIIIIZZ;
                    return ULong.m2052hashCodeimpl(j2);
                }

                @Override // X.C0FID
                public final C0FID LIZJ(Function0 function0) {
                    if (!Intrinsics.areEqual(this, C0FIJ.LIZIZ)) {
                        return this;
                    }
                    return (C0FID) function0.invoke();
                }

                {
                    this.LIZIZ = j;
                    if (j != C0FBA.LJII) {
                        return;
                    }
                    "ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.".toString();
                    throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof C0FIH)) {
                        return false;
                    }
                    long j2 = this.LIZIZ;
                    long j3 = ((C0FIH) obj).LIZIZ;
                    int i = C0FBA.LJIIIIZZ;
                    if (ULong.m2047equalsimpl0(j2, j3)) {
                        return true;
                    }
                    return false;
                }
            };
        }
        return C0FIJ.LIZIZ;
    }
}
