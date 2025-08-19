package X;

import X.AbstractC1579430r5u;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1579410r5s<T extends AbstractC1579430r5u> {
    public final boolean LIZ;
    public final InterfaceC1579420r5t<T> LIZIZ;
    public final Set<T> LIZJ;
    public final Set<T> LIZLLL;
    public boolean LJ;

    public abstract Set<T> LIZIZ();

    public abstract Set<T> LIZJ();

    public final void LIZLLL() {
        this.LIZJ.clear();
        this.LIZLLL.clear();
        LIZ(null, null);
    }

    public AbstractC1579410r5s(boolean z, InterfaceC1579420r5t<T> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = z;
        this.LIZIZ = callback;
        this.LIZJ = new LinkedHashSet();
        this.LIZLLL = new LinkedHashSet();
        this.LJ = z;
    }

    public final void LJ(T factor, boolean z) {
        Set<T> set;
        Intrinsics.checkNotNullParameter(factor, "factor");
        if (LIZIZ().contains(factor)) {
            set = this.LIZLLL;
        } else if (!LIZJ().contains(factor)) {
            return;
        } else {
            set = this.LIZJ;
        }
        if (z) {
            set.add(factor);
        } else {
            set.remove(factor);
        }
        LIZ(factor, Boolean.valueOf(z));
    }

    public final void LIZ(T t2, Boolean bool) {
        String strLIZ;
        boolean z = true;
        if (!this.LIZLLL.isEmpty()) {
            z = false;
        } else if (!(!this.LIZJ.isEmpty())) {
            z = this.LIZ;
        }
        if (z != this.LJ) {
            this.LJ = z;
            StringBuilder sb = StringBuilderCache.get();
            String strLIZIZ = null;
            if (t2 != null) {
                strLIZ = t2.LIZ();
            } else {
                strLIZ = null;
            }
            sb.append(strLIZ);
            sb.append("'s visibility turn to ");
            sb.append(z);
            sb.append(", cause ");
            if (t2 != null) {
                strLIZIZ = t2.LIZIZ();
            }
            sb.append(strLIZIZ);
            sb.append(" status turn to ");
            sb.append(bool);
            ALogger.i("VisibilityHelperLogger", StringBuilderCache.release(sb));
            if (z) {
                this.LIZIZ.LIZ(bool, t2);
            } else {
                this.LIZIZ.LIZIZ(bool, t2);
            }
        }
    }
}
