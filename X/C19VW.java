package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19VW, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19VW {
    public View LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public C19VW() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19VW)) {
            return false;
        }
        C19VW c19vw = (C19VW) obj;
        return Intrinsics.areEqual(this.LIZ, c19vw.LIZ) && this.LIZIZ == c19vw.LIZIZ && this.LIZJ == c19vw.LIZJ && this.LIZLLL == c19vw.LIZLLL;
    }

    public final int hashCode() {
        View view = this.LIZ;
        return ((((((view == null ? 0 : view.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoViewParams(videoView=");
        sb.append(this.LIZ);
        sb.append(", originVideoWidth=");
        sb.append(this.LIZIZ);
        sb.append(", originVideoHeight=");
        sb.append(this.LIZJ);
        sb.append(", originTopMargin=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C19VW(int i) {
        this(0, 0, 0, null);
    }

    public C19VW(int i, int i2, int i3, View view) {
        this.LIZ = view;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
