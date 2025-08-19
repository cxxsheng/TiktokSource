package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.sidebar.LiteComponentManager;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0XFX, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XFX extends LiteComponentManager<BaseSideBarCellComponent> {
    public final Map<List<String>, Pair<Set<BaseSideBarCellComponent>, Set<BaseSideBarCellComponent>>> e = new LinkedHashMap();
    public final Map<C827090WPw, Integer> f = new LinkedHashMap();

    @Override // com.ss.android.ugc.aweme.sidebar.LiteComponentManager
    public final void LIZJ() {
        this.c.lock();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_clear(this.d);
            ((LinkedHashMap) this.e).clear();
            this.c.unlock();
            ((LinkedHashMap) this.f).clear();
        } catch (Throwable th) {
            this.c.unlock();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.LiteComponentManager, com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJII() {
        this.b.lock();
        try {
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                ((BaseSideBarCellComponent) ((Map.Entry) it.next()).getValue()).LJII();
            }
            this.b.unlock();
            Iterator it2 = ((LinkedHashMap) this.f).entrySet().iterator();
            while (it2.hasNext()) {
                this.f.put(((Map.Entry) it2.next()).getKey(), 5);
            }
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.sidebar.LiteComponentManager, com.ss.android.ugc.aweme.sidebar.ILiteComponentLifeCycle
    public final void LJIIIZ() {
        this.b.lock();
        try {
            Iterator it = this.d.entrySet().iterator();
            while (it.hasNext()) {
                ((BaseSideBarCellComponent) ((Map.Entry) it.next()).getValue()).LJIIIZ();
            }
            this.b.unlock();
            Iterator it2 = ((LinkedHashMap) this.f).entrySet().iterator();
            while (it2.hasNext()) {
                this.f.put(((Map.Entry) it2.next()).getKey(), 6);
            }
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.sidebar.LiteComponentManager
    public final void LIZLLL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.c.lock();
        try {
            BaseSideBarCellComponent baseSideBarCellComponent = (BaseSideBarCellComponent) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_remove(this.d, id);
            for (Map.Entry entry : ((LinkedHashMap) this.e).entrySet()) {
                TypeIntrinsics.asMutableCollection((Collection) ((Pair) entry.getValue()).getFirst()).remove(baseSideBarCellComponent);
                TypeIntrinsics.asMutableCollection((Collection) ((Pair) entry.getValue()).getSecond()).remove(baseSideBarCellComponent);
            }
        } finally {
            this.c.unlock();
        }
    }

    public final Set<BaseSideBarCellComponent> LJFF(C827090WPw position) {
        Intrinsics.checkNotNullParameter(position, "position");
        this.b.lock();
        try {
            Set<BaseSideBarCellComponent> set = null;
            if (position.LIZIZ) {
                Pair pair = (Pair) ((LinkedHashMap) this.e).get(position.LIZ);
                if (pair != null) {
                    set = (Set) pair.getSecond();
                }
            } else {
                Pair pair2 = (Pair) ((LinkedHashMap) this.e).get(position.LIZ);
                if (pair2 != null) {
                    set = (Set) pair2.getFirst();
                }
            }
            return set;
        } finally {
            this.b.unlock();
        }
    }

    public final void LJI(C827090WPw position) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(position, "position");
        Integer num = (Integer) ((LinkedHashMap) this.f).get(position);
        if (num != null && (iIntValue = num.intValue()) >= 1 && iIntValue < 6) {
            this.b.lock();
            try {
                Set<BaseSideBarCellComponent> setLJFF = LJFF(position);
                if (setLJFF != null) {
                    Iterator<T> it = setLJFF.iterator();
                    while (it.hasNext()) {
                        ((BaseSideBarCellComponent) it.next()).LJIIJJI();
                    }
                }
                this.b.unlock();
                this.f.put(position, 4);
            } catch (Throwable th) {
                this.b.unlock();
                throw th;
            }
        }
    }

    public final void LJIIIIZZ(C827090WPw position) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(position, "position");
        Integer num = (Integer) ((LinkedHashMap) this.f).get(position);
        if (num != null && (iIntValue = num.intValue()) >= 1 && iIntValue < 6) {
            this.b.lock();
            try {
                Set<BaseSideBarCellComponent> setLJFF = LJFF(position);
                if (setLJFF != null) {
                    Iterator<T> it = setLJFF.iterator();
                    while (it.hasNext()) {
                        ((BaseSideBarCellComponent) it.next()).LJIJ();
                    }
                }
                this.b.unlock();
                this.f.put(position, 3);
            } catch (Throwable th) {
                this.b.unlock();
                throw th;
            }
        }
    }

    public final void LJIIJ(C827090WPw position) {
        Intrinsics.checkNotNullParameter(position, "position");
        Integer num = (Integer) ((LinkedHashMap) this.f).get(position);
        if (num != null && num.intValue() >= 1) {
            this.b.lock();
            try {
                Set<BaseSideBarCellComponent> setLJFF = LJFF(position);
                if (setLJFF != null) {
                    Iterator<T> it = setLJFF.iterator();
                    while (it.hasNext()) {
                        ((BaseSideBarCellComponent) it.next()).LJJJI();
                    }
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    public final void LJIIL(C827090WPw position) {
        Intrinsics.checkNotNullParameter(position, "position");
        Integer num = (Integer) ((LinkedHashMap) this.f).get(position);
        if (num != null && num.intValue() >= 1) {
            this.b.lock();
            try {
                Set<BaseSideBarCellComponent> setLJFF = LJFF(position);
                if (setLJFF != null) {
                    Iterator<T> it = setLJFF.iterator();
                    while (it.hasNext()) {
                        ((BaseSideBarCellComponent) it.next()).LJJJ();
                    }
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    public final void LJ(String id, BaseSideBarCellComponent component, C827090WPw position) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(position, "position");
        this.c.lock();
        try {
            this.d.put(id, component);
            if (((LinkedHashMap) this.e).get(position.LIZ) == null) {
                this.e.put(position.LIZ, new Pair<>(new LinkedHashSet(), new LinkedHashSet()));
            }
            Set<BaseSideBarCellComponent> setLJFF = LJFF(position);
            if (setLJFF != null) {
                setLJFF.add(component);
            }
        } finally {
            this.c.unlock();
        }
    }
}
