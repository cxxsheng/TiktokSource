package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.store.SceneStoreConfig;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Rp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C886203Rp implements InterfaceC886103Ro {
    public static final C886203Rp LIZ = new C886203Rp();
    public static final C886303Rq LIZIZ = new C886303Rq(null);
    public static final ConcurrentHashMap<String, C885903Rm<?>> LIZJ = new ConcurrentHashMap<>();
    public static long LIZLLL;

    @Override // X.InterfaceC886103Ro
    public final String LIZ() {
        return "global";
    }

    @Override // X.InterfaceC886103Ro
    public final InterfaceC886103Ro getParent() {
        return null;
    }

    @Override // X.InterfaceC886103Ro
    public final C886303Rq LIZIZ() {
        return LIZIZ;
    }

    @Override // X.InterfaceC886103Ro
    public final Map getFeatures() {
        return LIZJ;
    }

    @Override // X.InterfaceC886103Ro
    public final long getModifyTime() {
        return LIZLLL;
    }

    @Override // X.InterfaceC886103Ro
    public final void setModifyTime(long j) {
        LIZLLL = j;
    }

    public final C885903Rm<?> LIZLLL(InterfaceC885603Rj sceneSelector, String featureKey) {
        InterfaceC886103Ro interfaceC886103Ro;
        Intrinsics.checkNotNullParameter(sceneSelector, "sceneSelector");
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        List listLIZJ = LIZJ(sceneSelector, false, this);
        if (listLIZJ != null && (interfaceC886103Ro = (InterfaceC886103Ro) CollectionsKt___CollectionsKt.firstOrNull(listLIZJ)) != null) {
            return interfaceC886103Ro.getFeatures().get(featureKey);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List LIZJ(InterfaceC885603Rj interfaceC885603Rj, boolean z, InterfaceC886103Ro interfaceC886103Ro) {
        boolean z2;
        final InterfaceC886703Ru interfaceC886703Ru;
        List<String> scenes = interfaceC885603Rj.getScenes();
        if (scenes != null && !scenes.isEmpty()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return null;
        }
        if (z) {
            interfaceC886703Ru = new InterfaceC886703Ru() { // from class: X.02bO
                public LinkedList<C420501dY> LIZ;

                {
                    LinkedList<C420501dY> linkedList = new LinkedList<>();
                    C420501dY c420501dY = C420401dX.LIZ;
                    linkedList.add(C420401dX.LIZ);
                    this.LIZ = linkedList;
                }

                @Override // X.InterfaceC886703Ru
                public final C886303Rq getStore() {
                    SceneStoreConfig sceneStoreConfig;
                    LinkedList<C420501dY> linkedList = this.LIZ;
                    ArrayList arrayList = new ArrayList();
                    Iterator<C420501dY> it = linkedList.iterator();
                    while (it.hasNext()) {
                        C420501dY next = it.next();
                        if (next.LIZIZ != null) {
                            arrayList.add(next);
                        }
                    }
                    CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.02B9
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            int priority;
                            SceneStoreConfig sceneStoreConfig2 = ((C420501dY) t3).LIZIZ;
                            int priority2 = 0;
                            if (sceneStoreConfig2 != null) {
                                priority = sceneStoreConfig2.getPriority();
                            } else {
                                priority = 0;
                            }
                            Integer numValueOf = Integer.valueOf(priority);
                            SceneStoreConfig sceneStoreConfig3 = ((C420501dY) t2).LIZIZ;
                            if (sceneStoreConfig3 != null) {
                                priority2 = sceneStoreConfig3.getPriority();
                            }
                            return ComparisonsKt__ComparisonsKt.compareValues(numValueOf, Integer.valueOf(priority2));
                        }
                    });
                    C420501dY c420501dY = (C420501dY) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                    if (c420501dY != null) {
                        sceneStoreConfig = c420501dY.LIZIZ;
                    } else {
                        sceneStoreConfig = null;
                    }
                    return new C886303Rq(sceneStoreConfig);
                }

                @Override // X.InterfaceC886703Ru
                public final void LIZ(String sceneKey) {
                    Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
                    LinkedList<C420501dY> linkedList = new LinkedList<>();
                    if (Intrinsics.areEqual(sceneKey, ".")) {
                        Iterator<C420501dY> it = this.LIZ.iterator();
                        while (it.hasNext()) {
                            linkedList.addAll(it.next().LIZJ.values());
                        }
                    } else {
                        while (!this.LIZ.isEmpty()) {
                            C420501dY c420501dYPop = this.LIZ.pop();
                            C420501dY c420501dY = c420501dYPop.LIZJ.get(sceneKey);
                            if (c420501dY != null) {
                                linkedList.add(c420501dY);
                            }
                            C420501dY c420501dY2 = c420501dYPop.LIZJ.get(".");
                            if (c420501dY2 != null) {
                                linkedList.add(c420501dY2);
                            }
                        }
                    }
                    this.LIZ = linkedList;
                }
            };
        } else {
            interfaceC886703Ru = new InterfaceC886703Ru() { // from class: X.02bP
                @Override // X.InterfaceC886703Ru
                public final void LIZ(String sceneKey) {
                    Intrinsics.checkNotNullParameter(sceneKey, "sceneKey");
                }

                @Override // X.InterfaceC886703Ru
                public final C886303Rq getStore() {
                    return new C886303Rq(null);
                }
            };
        }
        LinkedList linkedList = new LinkedList();
        linkedList.push(interfaceC886103Ro);
        for (final String str : scenes) {
            if (!Intrinsics.areEqual(str, interfaceC886103Ro.LIZ())) {
                interfaceC886703Ru.LIZ(str);
                LinkedList linkedList2 = new LinkedList();
                while (!linkedList.isEmpty()) {
                    final InterfaceC886103Ro interfaceC886103Ro2 = (InterfaceC886103Ro) linkedList.pop();
                    if (Intrinsics.areEqual(str, ".")) {
                        C886303Rq c886303RqLIZIZ = interfaceC886103Ro2.LIZIZ();
                        if (!c886303RqLIZIZ.isEmpty()) {
                            linkedList2.addAll(c886303RqLIZIZ.values());
                        }
                    } else {
                        Object obj = interfaceC886103Ro2.LIZIZ().get(str);
                        if (obj == null) {
                            if (z) {
                                obj = new InterfaceC886103Ro(str, interfaceC886703Ru, interfaceC886103Ro2) { // from class: X.03Rr
                                    public final String LIZ;
                                    public final C886303Rq LIZIZ;
                                    public final ConcurrentHashMap<String, C885903Rm<?>> LIZJ = new ConcurrentHashMap<>();
                                    public long LIZLLL = System.nanoTime();
                                    public final InterfaceC886103Ro LJ;

                                    @Override // X.InterfaceC886103Ro
                                    public final String LIZ() {
                                        return this.LIZ;
                                    }

                                    @Override // X.InterfaceC886103Ro
                                    public final C886303Rq LIZIZ() {
                                        return this.LIZIZ;
                                    }

                                    @Override // X.InterfaceC886103Ro
                                    public final Map getFeatures() {
                                        return this.LIZJ;
                                    }

                                    @Override // X.InterfaceC886103Ro
                                    public final long getModifyTime() {
                                        return this.LIZLLL;
                                    }

                                    @Override // X.InterfaceC886103Ro
                                    public final InterfaceC886103Ro getParent() {
                                        return this.LJ;
                                    }

                                    @Override // X.InterfaceC886103Ro
                                    public final void setModifyTime(long j) {
                                        this.LIZLLL = j;
                                    }

                                    {
                                        this.LIZ = str;
                                        this.LIZIZ = interfaceC886703Ru.getStore();
                                        this.LJ = interfaceC886103Ro2;
                                    }
                                };
                                interfaceC886103Ro2.LIZIZ().put(str, obj);
                            }
                        }
                        linkedList2.add(obj);
                    }
                }
                linkedList = linkedList2;
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        return linkedList;
    }
}
