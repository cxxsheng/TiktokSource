package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.preview.ArrowLocation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744800T3j {
    public final View LIZ;
    public final int LIZIZ;
    public final ArrowLocation LIZJ;

    public C744800T3j() {
        this(null, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C744800T3j)) {
            return false;
        }
        C744800T3j c744800T3j = (C744800T3j) obj;
        return Intrinsics.areEqual(this.LIZ, c744800T3j.LIZ) && this.LIZIZ == c744800T3j.LIZIZ && this.LIZJ == c744800T3j.LIZJ;
    }

    public final int hashCode() {
        View view = this.LIZ;
        return ((((view == null ? 0 : view.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExitConfig(anchor=");
        sb.append(this.LIZ);
        sb.append(", gravity=");
        sb.append(this.LIZIZ);
        sb.append(", arrowLocation=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C744800T3j(View view, int i) {
        int i2;
        view = (i & 1) != 0 ? null : view;
        if ((i & 2) != 0) {
            i2 = 80;
        } else {
            i2 = 0;
        }
        this(view, i2, (i & 4) != 0 ? ArrowLocation.LEFT : null);
    }

    public C744800T3j(View view, int i, ArrowLocation arrowLocation) {
        Intrinsics.checkNotNullParameter(arrowLocation, "arrowLocation");
        this.LIZ = view;
        this.LIZIZ = i;
        this.LIZJ = arrowLocation;
    }
}
