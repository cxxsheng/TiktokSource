package X;

import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LTa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547630LTa {
    public final WeakReference<View> LIZ;
    public Bitmap LIZIZ;
    public final C0LTZ LIZJ;
    public final Map<String, Object> LIZLLL;

    public C547630LTa() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C547630LTa)) {
            return false;
        }
        C547630LTa c547630LTa = (C547630LTa) obj;
        return Intrinsics.areEqual(this.LIZ, c547630LTa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c547630LTa.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c547630LTa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c547630LTa.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Bitmap bitmap = this.LIZIZ;
        return ((((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SnapShotContext(view=");
        sb.append(this.LIZ);
        sb.append(", bitmap=");
        sb.append(this.LIZIZ);
        sb.append(", SnapShotStats=");
        sb.append(this.LIZJ);
        sb.append(", extras=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C547630LTa(WeakReference view) {
        C0LTZ c0ltz = new C0LTZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = null;
        this.LIZJ = c0ltz;
        this.LIZLLL = linkedHashMap;
    }
}
