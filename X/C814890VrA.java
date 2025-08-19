package X;

import android.view.View;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.pad.framework.PadFeedBreakPoint;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C814890VrA {
    public static final /* synthetic */ int LJFF = 0;
    public final int LIZ;
    public final PadFeedBreakPoint LIZIZ;
    public final PadFeedBreakPoint LIZJ;
    public final AvailableWindowSize LIZLLL;
    public final WeakReference<View> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C814890VrA)) {
            return false;
        }
        C814890VrA c814890VrA = (C814890VrA) obj;
        return this.LIZ == c814890VrA.LIZ && this.LIZIZ == c814890VrA.LIZIZ && this.LIZJ == c814890VrA.LIZJ && Intrinsics.areEqual(this.LIZLLL, c814890VrA.LIZLLL) && Intrinsics.areEqual(this.LJ, c814890VrA.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        WeakReference<View> weakReference = this.LJ;
        return iHashCode + (weakReference == null ? 0 : weakReference.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PadFeedBreakPointUpdate(orientation=");
        sb.append(this.LIZ);
        sb.append(", horizontalBreakPoint=");
        sb.append(this.LIZIZ);
        sb.append(", verticalBreakPoint=");
        sb.append(this.LIZJ);
        sb.append(", pageSize=");
        sb.append(this.LIZLLL);
        sb.append(", viewWR=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C814890VrA(int i, PadFeedBreakPoint horizontalBreakPoint, PadFeedBreakPoint verticalBreakPoint, AvailableWindowSize pageSize, WeakReference<View> weakReference) {
        Intrinsics.checkNotNullParameter(horizontalBreakPoint, "horizontalBreakPoint");
        Intrinsics.checkNotNullParameter(verticalBreakPoint, "verticalBreakPoint");
        Intrinsics.checkNotNullParameter(pageSize, "pageSize");
        this.LIZ = i;
        this.LIZIZ = horizontalBreakPoint;
        this.LIZJ = verticalBreakPoint;
        this.LIZLLL = pageSize;
        this.LJ = weakReference;
    }
}
