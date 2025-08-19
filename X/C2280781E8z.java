package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1E8z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2280781E8z {
    public final ArrayList<Fragment> LIZ = new ArrayList<>();
    public final HashMap<String, C2280751E8w> LIZIZ = new HashMap<>();
    public C1E8V LIZJ;

    public final List<C2280751E8w> LIZLLL() {
        ArrayList arrayList = new ArrayList();
        for (C2280751E8w c2280751E8w : this.LIZIZ.values()) {
            if (c2280751E8w != null) {
                arrayList.add(c2280751E8w);
            }
        }
        return arrayList;
    }

    public final List<Fragment> LJFF() {
        ArrayList arrayList;
        if (this.LIZ.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.LIZ) {
            arrayList = new ArrayList(this.LIZ);
        }
        return arrayList;
    }

    public final List<Fragment> LJ() {
        ArrayList arrayList = new ArrayList();
        for (C2280751E8w c2280751E8w : this.LIZIZ.values()) {
            if (c2280751E8w != null) {
                arrayList.add(c2280751E8w.LIZJ);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public final Fragment LIZIZ(String str) {
        C2280751E8w c2280751E8w = this.LIZIZ.get(str);
        if (c2280751E8w != null) {
            return c2280751E8w.LIZJ;
        }
        return null;
    }

    public final void LJII(C2280751E8w c2280751E8w) {
        Fragment fragment = c2280751E8w.LIZJ;
        if (fragment.mRetainInstance) {
            this.LIZJ.al1(fragment);
        }
        if (this.LIZIZ.put(fragment.mWho, null) == null) {
            return;
        }
        FragmentManager.isLoggingEnabled(2);
    }

    public final void LIZ(Fragment fragment) {
        if (!this.LIZ.contains(fragment)) {
            synchronized (this.LIZ) {
                this.LIZ.add(fragment);
            }
            fragment.mAdded = true;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Fragment already added: ");
        sb.append(fragment);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final Fragment LIZJ(String str) {
        Fragment fragmentFindFragmentByWho;
        for (C2280751E8w c2280751E8w : this.LIZIZ.values()) {
            if (c2280751E8w != null && (fragmentFindFragmentByWho = c2280751E8w.LIZJ.findFragmentByWho(str)) != null) {
                return fragmentFindFragmentByWho;
            }
        }
        return null;
    }

    public final void LJI(C2280751E8w c2280751E8w) {
        Fragment fragment = c2280751E8w.LIZJ;
        if (this.LIZIZ.get(fragment.mWho) != null) {
            return;
        }
        this.LIZIZ.put(fragment.mWho, c2280751E8w);
        if (fragment.mRetainInstanceChangedWhileDetached) {
            if (fragment.mRetainInstance) {
                this.LIZJ.Yk1(fragment);
            } else {
                this.LIZJ.al1(fragment);
            }
            fragment.mRetainInstanceChangedWhileDetached = false;
        }
        FragmentManager.isLoggingEnabled(2);
    }
}
