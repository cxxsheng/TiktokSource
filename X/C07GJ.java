package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.arch.mvvm.Property;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07GJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07GJ extends ViewModel implements C07GC {
    public final HashMap<String, C07GI> a = new HashMap<>();

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.clear();
    }

    @Override // X.C07GC
    public final Property<C1873007Fd> dB(String key) {
        boolean z;
        C07GI c07gi;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || (c07gi = this.a.get(key)) == null) {
            return null;
        }
        return c07gi.b;
    }

    @Override // X.C07GC
    public final C1873007Fd Rh0(String key) {
        boolean z;
        C07GI c07gi;
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z || (c07gi = this.a.get(key)) == null) {
            return null;
        }
        return c07gi.LIZIZ();
    }

    @Override // X.C07GC
    public final C07GI Oc1(String key, C07GG rule) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (key.length() == 0) {
            return new C07GI();
        }
        if (this.a.get(key) == null) {
            this.a.put(key, new C07GI());
        }
        C07GI c07gi = this.a.get(key);
        if (c07gi != null) {
            c07gi.c.remove(rule);
            c07gi.c.add(rule);
        }
        C07GI c07gi2 = this.a.get(key);
        if (c07gi2 == null) {
            return new C07GI();
        }
        return c07gi2;
    }

    @Override // X.C07GC
    public final void fI0(String key, C07GD rule) {
        C1873007Fd c1873007FdLIZIZ;
        C07GG next;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (key.length() == 0) {
            return;
        }
        if (this.a.get(key) == null) {
            this.a.put(key, new C07GI());
        }
        C07GI c07gi = this.a.get(key);
        if (c07gi != null) {
            Iterator<C07GG> it = c07gi.c.iterator();
            while (true) {
                c1873007FdLIZIZ = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next, rule)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C07GG c07gg = next;
            if (c07gg != null) {
                c1873007FdLIZIZ = c07gg.LIZIZ();
            }
            if (!Intrinsics.areEqual(c1873007FdLIZIZ, rule.LIZIZ())) {
                c07gi.c.remove(rule);
                c07gi.c.add(rule);
                c07gi.a.LIZJ(c07gi.LIZIZ());
            }
        }
    }

    @Override // X.C07GC
    public final C1873007Fd sW0(String key, C07GF config) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(config, "config");
        if (key.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        C1873007Fd c1873007FdLIZIZ = null;
        C07GG c07gg = null;
        if (z) {
            return null;
        }
        C07GI c07gi = this.a.get(key);
        if (c07gi != null) {
            Iterator<C07GG> it = c07gi.c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C07GG next = it.next();
                if (Intrinsics.areEqual(next.LIZJ(), config)) {
                    c07gg = next;
                    break;
                }
            }
            C07GG c07gg2 = c07gg;
            if (c07gg2 == null || (c1873007FdLIZIZ = c07gg2.LIZIZ()) == null) {
                return C1873007Fd.LIZLLL;
            }
        }
        return c1873007FdLIZIZ;
    }
}
