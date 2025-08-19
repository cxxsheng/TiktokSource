package X;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501090JeC {
    public final View LIZ;
    public final FrameLayout LIZIZ;
    public final FrameLayout LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C501090JeC)) {
            return false;
        }
        C501090JeC c501090JeC = (C501090JeC) obj;
        return Intrinsics.areEqual(this.LIZ, c501090JeC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c501090JeC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c501090JeC.LIZJ);
    }

    public final int hashCode() {
        View view = this.LIZ;
        int iHashCode = (view == null ? 0 : view.hashCode()) * 31;
        FrameLayout frameLayout = this.LIZIZ;
        int iHashCode2 = (iHashCode + (frameLayout == null ? 0 : frameLayout.hashCode())) * 31;
        FrameLayout frameLayout2 = this.LIZJ;
        return iHashCode2 + (frameLayout2 != null ? frameLayout2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MuteCoverView(muteRightSpace=");
        sb.append(this.LIZ);
        sb.append(", muteRemindView=");
        sb.append(this.LIZIZ);
        sb.append(", muteCoverContainer=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C501090JeC(View view, FrameLayout frameLayout, FrameLayout frameLayout2) {
        this.LIZ = view;
        this.LIZIZ = frameLayout;
        this.LIZJ = frameLayout2;
    }
}
