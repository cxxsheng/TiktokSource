package X;

import android.view.View;
import com.bytedance.ies.ugc.aweme.dito.view.DitoStickyDragItemType;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16WN, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16WN {
    public final DitoStickyDragItemType LIZ;
    public final WeakReference<View> LIZIZ;
    public C16WP LIZJ;
    public final Boolean LIZLLL;
    public final Boolean LJ;
    public final String LJFF;

    public C16WN() {
        this(null, null, null, null, null, 63);
    }

    public final View LIZIZ() {
        WeakReference<View> weakReference = this.LIZIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final boolean LIZ(int i) {
        View nestedScrollTarget;
        Boolean boolValueOf;
        View nestedScrollTarget2;
        if (i > 0) {
            C16WP c16wp = this.LIZJ;
            if (c16wp == null || (nestedScrollTarget2 = c16wp.getNestedScrollTarget()) == null) {
                return true;
            }
            boolValueOf = Boolean.valueOf(nestedScrollTarget2.canScrollVertically(1));
        } else {
            C16WP c16wp2 = this.LIZJ;
            if (c16wp2 == null || (nestedScrollTarget = c16wp2.getNestedScrollTarget()) == null) {
                return true;
            }
            boolValueOf = Boolean.valueOf(nestedScrollTarget.canScrollVertically(-1));
        }
        if (boolValueOf == null) {
            return true;
        }
        return boolValueOf.booleanValue();
    }

    public C16WN(DitoStickyDragItemType type, WeakReference weakReference, Boolean bool, Boolean bool2, String str, int i) {
        type = (i & 1) != 0 ? DitoStickyDragItemType.DitoStickyDragItemTypeIllegal : type;
        weakReference = (i & 2) != 0 ? null : weakReference;
        bool = (i & 8) != 0 ? null : bool;
        bool2 = (i & 16) != 0 ? null : bool2;
        str = (i & 32) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = weakReference;
        this.LIZJ = null;
        this.LIZLLL = bool;
        this.LJ = bool2;
        this.LJFF = str;
    }
}
