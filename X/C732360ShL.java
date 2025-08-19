package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ShL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732360ShL {
    public final View LIZ;
    public final ClipTransformDecoration LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C732360ShL)) {
            return false;
        }
        C732360ShL c732360ShL = (C732360ShL) obj;
        return Intrinsics.areEqual(this.LIZ, c732360ShL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c732360ShL.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        ClipTransformDecoration clipTransformDecoration = this.LIZIZ;
        return iHashCode + (clipTransformDecoration == null ? 0 : clipTransformDecoration.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniPreviewGestureStates(borderLineView=");
        sb.append(this.LIZ);
        sb.append(", transformDecorationOfActionStart=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C732360ShL(View borderLineView, ClipTransformDecoration clipTransformDecoration) {
        Intrinsics.checkNotNullParameter(borderLineView, "borderLineView");
        this.LIZ = borderLineView;
        this.LIZIZ = clipTransformDecoration;
    }

    public static C732360ShL LIZ(C732360ShL c732360ShL, ClipTransformDecoration clipTransformDecoration) {
        View borderLineView = c732360ShL.LIZ;
        c732360ShL.getClass();
        Intrinsics.checkNotNullParameter(borderLineView, "borderLineView");
        return new C732360ShL(borderLineView, clipTransformDecoration);
    }
}
