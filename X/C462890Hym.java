package X;

import android.widget.RemoteViews;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462890Hym {
    public RemoteViews LIZ = null;
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C462890Hym)) {
            return false;
        }
        C462890Hym c462890Hym = (C462890Hym) obj;
        return Intrinsics.areEqual(this.LIZ, c462890Hym.LIZ) && Intrinsics.areEqual(this.LIZIZ, c462890Hym.LIZIZ);
    }

    public final int hashCode() {
        RemoteViews remoteViews = this.LIZ;
        int iHashCode = (remoteViews == null ? 0 : remoteViews.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconWidgetBuildResult(remoteViews=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append((Object) this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C462890Hym(String str) {
        this.LIZIZ = str;
    }
}
