package X;

import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.operators.OperatorConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.provider.ProcessedFeatureProvider;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.scene.FeatureRankedHashMap;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.ThreadSafeLinkedHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public abstract class AbstractC886003Rn<Value> implements InterfaceC886503Rs<Value> {
    public final C886603Rt<Value> a;

    @Override // X.InterfaceC886503Rs
    public List<OperatorConfig> LJIIIIZZ() {
        return null;
    }

    public AbstractC886003Rn() {
        C886603Rt<Value> c886603Rt = new C886603Rt<>();
        this.a = c886603Rt;
        c886603Rt.addObserver(new Observer(this) { // from class: X.03Rl
            public final /* synthetic */ AbstractC886003Rn<Value> a;

            {
                this.a = this;
            }

            @Override // java.util.Observer
            public final void update(Observable observable, Object obj) {
                List<String> scenes;
                boolean z;
                Object objLIZ;
                Object objLIZIZ;
                List<String> scenes2;
                C886303Rq c886303RqLIZIZ;
                C886303Rq c886303RqLIZIZ2;
                C886303Rq c886303RqLIZIZ3;
                Object obj2;
                AbstractC886003Rn<Value> abstractC886003Rn = this.a;
                abstractC886003Rn.getClass();
                Map<String, C03QL> map = C03QJ.LIZ;
                InterfaceC885603Rj sceneSelector = abstractC886003Rn.LJI();
                if (sceneSelector != null) {
                    scenes = sceneSelector.getScenes();
                } else {
                    scenes = null;
                }
                if (scenes != null && !scenes.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && (objLIZ = abstractC886003Rn.a.LIZ) != null) {
                    List<OperatorConfig> listLJIIIIZZ = abstractC886003Rn.LJIIIIZZ();
                    if (listLJIIIIZZ != null && !listLJIIIIZZ.isEmpty()) {
                        C885903Rm<?> c885903RmLIZLLL = C886203Rp.LIZ.LIZLLL(sceneSelector, abstractC886003Rn.LJII());
                        if (c885903RmLIZLLL != null) {
                            obj2 = c885903RmLIZLLL.LIZIZ;
                        } else {
                            obj2 = null;
                        }
                        Map<String, C03SB> map2 = C03SC.LIZ;
                        objLIZ = C03SC.LIZ(obj2, objLIZ, abstractC886003Rn.LJIIIIZZ());
                        if (objLIZ == null) {
                            return;
                        }
                    }
                    C886203Rp c886203Rp = C886203Rp.LIZ;
                    C885903Rm<?> c885903Rm = new C885903Rm<>(abstractC886003Rn.LJII(), objLIZ);
                    Intrinsics.checkNotNullParameter(sceneSelector, "sceneSelector");
                    List<InterfaceC886103Ro> listLIZJ = C886203Rp.LIZJ(sceneSelector, true, c886203Rp);
                    if (listLIZJ != null) {
                        long jNanoTime = System.nanoTime();
                        for (InterfaceC886103Ro interfaceC886103Ro : listLIZJ) {
                            interfaceC886103Ro.getFeatures().put(c885903Rm.LIZ, c885903Rm);
                            interfaceC886103Ro.setModifyTime(jNanoTime);
                            InterfaceC886103Ro parent = interfaceC886103Ro.getParent();
                            if (parent != null && (c886303RqLIZIZ = parent.LIZIZ()) != null) {
                                Map<String, InterfaceC886103Ro> map3 = c886303RqLIZIZ.a;
                                if (!(map3 instanceof ConcurrentHashMap)) {
                                    if (map3 instanceof ThreadSafeLinkedHashMap) {
                                        InterfaceC886103Ro parent2 = interfaceC886103Ro.getParent();
                                        if (parent2 != null && (c886303RqLIZIZ3 = parent2.LIZIZ()) != null) {
                                            c886303RqLIZIZ3.remove(interfaceC886103Ro.LIZ());
                                        }
                                        InterfaceC886103Ro parent3 = interfaceC886103Ro.getParent();
                                        if (parent3 != null && (c886303RqLIZIZ2 = parent3.LIZIZ()) != null) {
                                            String key = interfaceC886103Ro.LIZ();
                                            Intrinsics.checkNotNullParameter(key, "key");
                                            c886303RqLIZIZ2.a.put(key, interfaceC886103Ro);
                                        }
                                    } else if (map3 instanceof FeatureRankedHashMap) {
                                        ((FeatureRankedHashMap) map3).trim(interfaceC886103Ro, c885903Rm);
                                    }
                                }
                            }
                        }
                    }
                    C03QL c03ql = (C03QL) ((LinkedHashMap) C03QJ.LIZ).get(abstractC886003Rn.LJII());
                    if (c03ql == null) {
                        return;
                    }
                    Iterator<ProcessedFeatureProvider> it = c03ql.LIZ.iterator();
                    while (it.hasNext()) {
                        ProcessedFeatureProvider next = it.next();
                        Map<String, C03SB> map4 = C03SC.LIZ;
                        List<OperatorConfig> list = next.e;
                        if (list == null) {
                            objLIZIZ = objLIZ;
                        } else {
                            objLIZIZ = objLIZ;
                            for (OperatorConfig operatorConfig : list) {
                                C03SB c03sb = C03SC.LIZIZ.get(operatorConfig.getType());
                                if (c03sb == null || (objLIZIZ = c03sb.LIZIZ(objLIZ, operatorConfig)) == null) {
                                    break;
                                }
                            }
                        }
                        InterfaceC885603Rj interfaceC885603RjLJI = abstractC886003Rn.LJI();
                        if (interfaceC885603RjLJI != null) {
                            scenes2 = interfaceC885603RjLJI.getScenes();
                        } else {
                            scenes2 = null;
                        }
                        next.LJIIIZ(scenes2);
                        next.a.LIZ(objLIZIZ);
                    }
                }
            }
        });
    }
}
