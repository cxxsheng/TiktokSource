package X;

import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.decoupling.service.AwemeModelAdaptServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.AwemeModelAdaptService;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.140V, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C140V<UNREAD_ID> implements IUnwatchStateMachine<UNREAD_ID> {
    public final List<C140W<UNREAD_ID>> a = new ArrayList();
    public final Map<String, Set<C19470910zo<UNREAD_ID>>> b = new ConcurrentHashMap();
    public final Map<String, CopyOnWriteArrayList<String>> c = new ConcurrentHashMap();
    public final ConcurrentHashSet<String> d = new ConcurrentHashSet<>();

    public final void LJI() {
        ((ConcurrentHashMap) this.b).clear();
        ((ArrayList) this.a).clear();
        this.d.clear();
        ((ConcurrentHashMap) this.c).clear();
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final void LIZJ(C140W<UNREAD_ID> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.a).remove(listener);
    }

    public final List<String> LJIIJ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return (List) ((ConcurrentHashMap) this.c).get(uid);
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final Set<C19470910zo<UNREAD_ID>> query(String str) {
        if (str == null) {
            return null;
        }
        return (Set) ((ConcurrentHashMap) this.b).get(str);
    }

    public final void LJ(String str) {
        if (str == null) {
            return;
        }
        if (((ConcurrentHashMap) this.b).containsKey(str)) {
            this.d.add(str);
        }
        ((ConcurrentHashMap) this.b).remove(str);
        Iterator<C140W<UNREAD_ID>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJJIII(str);
        }
    }

    public final boolean LJII(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Set<C19470910zo<UNREAD_ID>> setQuery = query(uid);
        if (setQuery != null) {
            if ((setQuery instanceof Collection) && setQuery.isEmpty()) {
                return false;
            }
            Iterator<T> it = setQuery.iterator();
            while (it.hasNext()) {
                if (((C19470910zo) it.next()).LIZJ) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final void LIZLLL(Map<String, ? extends Set<C19470910zo<UNREAD_ID>>> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        for (Map.Entry<String, ? extends Set<C19470910zo<UNREAD_ID>>> entry : data.entrySet()) {
            if (((ConcurrentHashMap) this.b).containsKey(entry.getKey())) {
                Set set = (Set) ((ConcurrentHashMap) this.b).get(entry.getKey());
                if (set != null) {
                    set.addAll(entry.getValue());
                }
            } else {
                ((ConcurrentHashMap) this.b).put(entry.getKey(), CollectionsKt___CollectionsKt.toMutableSet(entry.getValue()));
                if (this.d.contains(entry.getKey())) {
                    this.d.remove(entry.getKey());
                    Iterator it = ((ArrayList) this.a).iterator();
                    while (it.hasNext()) {
                        ((C140W) it.next()).LJJLIIIJLJLI(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final void LIZ(final LifecycleOwner lifecycleOwner, final C140W<UNREAD_ID> listener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        ((ArrayList) this.a).add(listener);
        lifecycleOwner.getLifecycle().addObserver(new LifecycleEventObserver(this, lifecycleOwner, listener) { // from class: X.140X
            public final LifecycleOwner a;
            public final C140W<UNREAD_ID> b;
            public final /* synthetic */ C140V<UNREAD_ID> c;

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                    this.c.LIZJ(this.b);
                }
            }

            {
                Intrinsics.checkNotNullParameter(lifecycleOwner, "mOwner");
                Intrinsics.checkNotNullParameter(listener, "mWrapped");
                this.c = this;
                this.a = lifecycleOwner;
                this.b = listener;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public final boolean LIZIZ(Object obj, String str) {
        Set<C19470910zo<UNREAD_ID>> setQuery;
        if (str != null && obj != null && (setQuery = query(str)) != null && (!(setQuery instanceof Collection) || !setQuery.isEmpty())) {
            Iterator<T> it = setQuery.iterator();
            while (it.hasNext()) {
                C19470910zo c19470910zo = (C19470910zo) it.next();
                if (Intrinsics.areEqual(c19470910zo.LIZ, obj) && c19470910zo.LIZJ) {
                    return true;
                }
            }
        }
        return false;
    }

    public final C19470910zo LJIIIZ(Object obj, String str) {
        Set set;
        Object obj2 = null;
        if (str == null || obj == null || (set = (Set) ((ConcurrentHashMap) this.b).get(str)) == null) {
            return null;
        }
        Iterator it = set.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C19470910zo) next).LIZ, obj)) {
                obj2 = next;
                break;
            }
        }
        return (C19470910zo) obj2;
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public void onPlayEvent(IUnwatchStateMachine.WatchedScene scene, String str) {
        AwemeModelAdaptService awemeModelAdaptServiceLIZ;
        Aweme awemeById;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AwemeModelAdaptService.class, false);
        if (serviceFromMap != null) {
            awemeModelAdaptServiceLIZ = (AwemeModelAdaptService) serviceFromMap;
        } else {
            awemeModelAdaptServiceLIZ = AwemeModelAdaptServiceImpl.LIZ();
        }
        if (awemeModelAdaptServiceLIZ != null && (awemeById = awemeModelAdaptServiceLIZ.getAwemeById(str)) != null) {
            onPlayEvent(scene, awemeById);
        }
    }

    public final void LJFF(String str, Collection<? extends UNREAD_ID> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        if (str == null) {
            return;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Set set = (Set) ((ConcurrentHashMap) this.b).get(str);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                C19470910zo c19470910zo = (C19470910zo) it.next();
                if (items.contains(c19470910zo.LIZ)) {
                    linkedHashSet.add(c19470910zo);
                    it.remove();
                }
            }
        }
        Iterator<C140W<UNREAD_ID>> it2 = this.a.iterator();
        while (it2.hasNext()) {
            it2.next().LJJIL(str, linkedHashSet);
        }
    }

    @Override // com.ss.android.ugc.aweme.utils.IUnwatchStateMachine
    public void onPlayEvent(IUnwatchStateMachine.WatchedScene scene, Aweme aweme) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (aweme == null) {
            CrashlyticsWrapper.log(5, "IUnwatchStateMachine", "UnwatchStatusManager.onPlayEvent with illegal arguments, aweme == null");
            return;
        }
        if (TextUtils.isEmpty(aweme.getAuthorUid())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UnwatchStatusManager.onPlayEvent with illegal arguments, author id empty is ");
            sb.append(TextUtils.isEmpty(aweme.getAuthorUid()));
            CrashlyticsWrapper.log(5, "IUnwatchStateMachine", StringBuilderCache.release(sb));
            return;
        }
        Set<C19470910zo<UNREAD_ID>> set = (Set) ((ConcurrentHashMap) this.b).get(aweme.getAuthorUid());
        if (set != null) {
            boolean z = true;
            if (!set.isEmpty()) {
                if ((set instanceof Collection) && set.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        if (((C19470910zo) it.next()).LIZJ) {
                            break;
                        }
                    }
                    z = false;
                }
                for (C19470910zo<UNREAD_ID> c19470910zo : set) {
                    if (TextUtils.equals(aweme.getAid(), String.valueOf(c19470910zo.LIZ)) && c19470910zo.LIZJ) {
                        c19470910zo.LIZJ = false;
                        c19470910zo.LIZLLL = scene;
                        Iterator<C140W<UNREAD_ID>> it2 = this.a.iterator();
                        while (it2.hasNext()) {
                            it2.next().LJJJJI(scene, c19470910zo);
                        }
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : set) {
                    if (((C19470910zo) obj).LIZJ) {
                        arrayList.add(obj);
                    }
                }
                int size = arrayList.size();
                if (z && size <= 0) {
                    for (C140W<UNREAD_ID> c140w : this.a) {
                        String authorUid = aweme.getAuthorUid();
                        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
                        c140w.LJJJJL(scene, authorUid);
                    }
                }
            }
        }
    }

    public final void LJIIIIZZ(String uid, List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            return;
        }
        if (((ConcurrentHashMap) this.c).containsKey(uid)) {
            if (z) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) ((ConcurrentHashMap) this.c).get(uid);
                if (copyOnWriteArrayList != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        String aid = ((Aweme) it.next()).getAid();
                        if (aid != null) {
                            arrayList.add(aid);
                        }
                    }
                    copyOnWriteArrayList.addAll(0, arrayList);
                    return;
                }
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) ((ConcurrentHashMap) this.c).get(uid);
            if (copyOnWriteArrayList2 != null) {
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it2 = list.iterator();
                while (it2.hasNext()) {
                    String aid2 = ((Aweme) it2.next()).getAid();
                    if (aid2 != null) {
                        arrayList2.add(aid2);
                    }
                }
                copyOnWriteArrayList2.addAll(arrayList2);
                return;
            }
            return;
        }
        Map<String, CopyOnWriteArrayList<String>> map = this.c;
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it3 = list.iterator();
        while (it3.hasNext()) {
            String aid3 = ((Aweme) it3.next()).getAid();
            if (aid3 != null) {
                arrayList3.add(aid3);
            }
        }
        ((ConcurrentHashMap) map).put(uid, new CopyOnWriteArrayList(arrayList3));
    }
}
