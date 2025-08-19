package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.reflect.KClass;

/* renamed from: X.1E8V, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E8V extends ViewModel {
    public static final C1300490jq0 h = new ViewModelProvider.Factory() { // from class: X.0jq0
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> cls) {
            return new C1E8V(true);
        }
    };
    public final boolean d;
    public final HashMap<String, Fragment> a = new HashMap<>();
    public final HashMap<String, C1E8V> b = new HashMap<>();
    public final HashMap<String, ViewModelStore> c = new HashMap<>();
    public boolean e = false;
    public boolean f = false;
    public boolean g = false;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        FragmentManager.isLoggingEnabled(3);
        this.e = true;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public final C1E8O Zk1() {
        if (this.a.isEmpty() && this.b.isEmpty() && this.c.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, C1E8V> entry : this.b.entrySet()) {
            C1E8O c1e8oZk1 = entry.getValue().Zk1();
            if (c1e8oZk1 != null) {
                map.put(entry.getKey(), c1e8oZk1);
            }
        }
        this.f = true;
        if (this.a.isEmpty() && map.isEmpty() && this.c.isEmpty()) {
            return null;
        }
        return new C1E8O(new ArrayList(this.a.values()), map, new HashMap(this.c));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.a.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.b.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.c.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public final void Yk1(Fragment fragment) {
        if (this.g) {
            FragmentManager.isLoggingEnabled(2);
        } else {
            if (this.a.containsKey(fragment.mWho)) {
                return;
            }
            this.a.put(fragment.mWho, fragment);
            FragmentManager.isLoggingEnabled(2);
        }
    }

    public final void al1(Fragment fragment) {
        if (this.g) {
            FragmentManager.isLoggingEnabled(2);
        } else if (this.a.remove(fragment.mWho) != null) {
            FragmentManager.isLoggingEnabled(2);
        }
    }

    public C1E8V(boolean z) {
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1E8V.class != obj.getClass()) {
            return false;
        }
        C1E8V c1e8v = (C1E8V) obj;
        if (this.a.equals(c1e8v.a) && this.b.equals(c1e8v.b) && this.c.equals(c1e8v.c)) {
            return true;
        }
        return false;
    }

    public final void bl1(C1E8O c1e8o) {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        if (c1e8o != null) {
            Collection<Fragment> collection = c1e8o.LIZ;
            if (collection != null) {
                for (Fragment fragment : collection) {
                    if (fragment != null) {
                        this.a.put(fragment.mWho, fragment);
                    }
                }
            }
            Map<String, C1E8O> map = c1e8o.LIZIZ;
            if (map != null) {
                for (Map.Entry<String, C1E8O> entry : map.entrySet()) {
                    C1E8V c1e8v = new C1E8V(this.d);
                    c1e8v.bl1(entry.getValue());
                    this.b.put(entry.getKey(), c1e8v);
                }
            }
            Map<String, ViewModelStore> map2 = c1e8o.LIZJ;
            if (map2 != null) {
                this.c.putAll(map2);
            }
        }
        this.f = false;
    }
}
