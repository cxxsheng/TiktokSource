package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DX7, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DX7 implements InterfaceC961310b0w {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivateVideoState(visibility=");
        sb.append(this.LIZ);
        sb.append(", drawableId=");
        sb.append(this.LIZIZ);
        sb.append(", drawableColor=");
        sb.append(this.LIZJ);
        sb.append(", accessibilityText=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ + this.LIZJ;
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
        if (!Intrinsics.areEqual(C1DX7.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.tab2.vh.components.PrivateVideoState");
        C1DX7 c1dx7 = (C1DX7) obj;
        if (this.LIZ == c1dx7.LIZ && this.LIZIZ == c1dx7.LIZIZ && this.LIZJ == c1dx7.LIZJ) {
            return true;
        }
        return false;
    }

    public C1DX7(int i, int i2, int i3, String accessibilityText) {
        Intrinsics.checkNotNullParameter(accessibilityText, "accessibilityText");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = accessibilityText;
    }
}
