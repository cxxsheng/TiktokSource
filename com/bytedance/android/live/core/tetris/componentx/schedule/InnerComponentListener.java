package com.bytedance.android.live.core.tetris.componentx.schedule;

import X.C06L8;
import X.C06LH;
import X.C06LR;
import X.C06LS;
import X.C06LT;
import X.C16000068d;
import X.InterfaceC1625206Hv;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.android.live.core.tetris.componentx.component.ComponentCenter;
import com.bytedance.android.live.core.tetris.componentx.schedule.BatchTogetherConditionManager;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.container.ContainerElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* loaded from: classes34.dex */
public final class InnerComponentListener implements C06LS {
    public ComponentSchedulingManager LIZIZ;
    public int LIZLLL;
    public Job LJIIIIZZ;
    public LayerContext LJIIIZ;
    public final Map<String, Boolean> LIZ = new LinkedHashMap();
    public int LIZJ = UserPublishActiveness.INVALID_VALUE;
    public final String LJ = "InnerComponentListener";
    public final Map<String, Object> LJFF = new LinkedHashMap();
    public final Map<String, C06L8> LJI = new LinkedHashMap();
    public final Map<String, C06L8> LJII = new LinkedHashMap();

    @Override // X.C06LS
    public final void LIZIZ(Element element) {
        Intrinsics.checkNotNullParameter(element, "element");
    }

    @Override // X.C06LS
    public final void LIZJ(ComponentCenter componentCenter) {
        Intrinsics.checkNotNullParameter(componentCenter, "componentCenter");
    }

    @Override // X.C06LS
    public final void LJ(Element element, InterfaceC1625206Hv component) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // X.C06LS
    public final void LJI(ElementType elementType) {
        Intrinsics.checkNotNullParameter(elementType, "elementType");
    }

    @Override // X.C06LS
    public final void LJII(InterfaceC1625206Hv component) {
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // X.C06LS
    public final void LJIIIIZZ(LayerDescriptorList descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
    }

    @Override // X.C06LS
    public final void LJIIIZ(Element element, InterfaceC1625206Hv component) {
        Intrinsics.checkNotNullParameter(element, "element");
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // X.C06LS
    public final void LJIIJ(InterfaceC1625206Hv component) {
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // X.C06LS
    public final void onDestroy() {
        Map<String, Boolean> map = this.LIZ;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        Job job = this.LJIIIIZZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LIZIZ = null;
        Map<String, Object> map2 = this.LJFF;
        if (map2 != null) {
            ((LinkedHashMap) map2).clear();
        }
        Map<String, C06L8> map3 = this.LJI;
        if (map3 != null) {
            ((LinkedHashMap) map3).clear();
        }
        Map<String, C06L8> map4 = this.LJII;
        if (map4 != null) {
            ((LinkedHashMap) map4).clear();
        }
    }

    @Override // X.C06LS
    public final void LJFF(InterfaceC1625206Hv<LayerContext> component) {
        Intrinsics.checkNotNullParameter(component, "component");
    }

    @Override // X.C06LS
    public final void LIZLLL(InterfaceC1625206Hv<LayerContext> component) {
        String str;
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.LJII.containsKey(LJIILIIL(component))) {
            this.LJFF.put(LJIILIIL(component), component);
            String strLJIILIIL = LJIILIIL(component);
            ElementType elementType = component.getElementType();
            if (elementType != null) {
                str = elementType.LIZ;
            } else {
                str = null;
            }
            LJIIJJI(strLJIILIIL, str);
        }
    }

    public final void LJIILL(C06LT c06lt) {
        List<C06L8> list;
        if (c06lt != null && (list = c06lt.LIZ) != null) {
            for (C06L8 c06l8 : list) {
                if (this.LJII.containsKey(c06l8.LIZ)) {
                    String str = this.LJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Error： 已经有此组件了 ");
                    sb.append(c06l8.LIZ);
                    ALogger.i(str, StringBuilderCache.release(sb));
                }
                this.LJII.put(c06l8.LIZ, c06l8);
            }
        }
    }

    public final void LJIILLIIL(long j) {
        if (j > 0) {
            CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
            this.LJIIIIZZ = BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new InnerComponentListener$handleTimeoutOptJob$1(j, this, CoroutineScope, null), 3, null);
        }
    }

    public static String LJIILIIL(InterfaceC1625206Hv interfaceC1625206Hv) {
        String tag;
        String tag2;
        String str;
        ElementType elementType = interfaceC1625206Hv.getElementType();
        String str2 = null;
        if (elementType != null) {
            tag = elementType.getTag();
        } else {
            tag = null;
        }
        if (TextUtils.isEmpty(tag)) {
            ElementType elementType2 = interfaceC1625206Hv.getElementType();
            if (elementType2 != null) {
                str = elementType2.LIZ;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                String simpleName = interfaceC1625206Hv.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                return simpleName;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        ElementType elementType3 = interfaceC1625206Hv.getElementType();
        if (elementType3 != null) {
            tag2 = elementType3.getTag();
        } else {
            tag2 = null;
        }
        sb.append(tag2);
        ElementType elementType4 = interfaceC1625206Hv.getElementType();
        if (elementType4 != null) {
            str2 = elementType4.LIZ;
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String LJIILJJIL(Element element) {
        String tag;
        String tag2;
        String str;
        ElementType elementType = element.e;
        String str2 = null;
        if (elementType != null) {
            tag = elementType.getTag();
        } else {
            tag = null;
        }
        if (TextUtils.isEmpty(tag)) {
            ElementType elementType2 = element.e;
            if (elementType2 != null) {
                str = elementType2.LIZ;
            } else {
                str = null;
            }
            if (TextUtils.isEmpty(str)) {
                String simpleName = element.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                return simpleName;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        ElementType elementType3 = element.e;
        if (elementType3 != null) {
            tag2 = elementType3.getTag();
        } else {
            tag2 = null;
        }
        sb.append(tag2);
        ElementType elementType4 = element.e;
        if (elementType4 != null) {
            str2 = elementType4.LIZ;
        }
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C06LS
    public final void LIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if ((element instanceof ContainerElement) || (element instanceof C16000068d) || (element instanceof C06LH)) {
            if (ComponentManagerABHelper.LIZIZ()) {
                String str = this.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("当前加载完成的组件是 elementType = ");
                sb.append(element.e);
                sb.append(" fromElementType = ");
                sb.append(element.getFromElementType());
                ALogger.i(str, StringBuilderCache.release(sb));
            }
            if (this.LJII.containsKey(LJIILJJIL(element))) {
                this.LJFF.put(LJIILJJIL(element), element);
                LJIIJJI(LJIILJJIL(element), element.e.LIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIZILJ(boolean z) {
        ComponentBatchBaseLoadState componentBatchBaseLoadState;
        C06LR c06lrLIZIZ;
        Map<String, C06L8> map;
        if (z && (map = this.LJII) != null) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                this.LJI.put(entry.getKey(), entry.getValue());
            }
        }
        ((LinkedHashMap) this.LJII).clear();
        ComponentSchedulingManager componentSchedulingManager = this.LIZIZ;
        if (componentSchedulingManager != null && (componentBatchBaseLoadState = componentSchedulingManager.LJII) != null && (c06lrLIZIZ = componentBatchBaseLoadState.LIZIZ()) != null) {
            c06lrLIZIZ.LIZJ(this.LIZJ, BatchTogetherConditionManager.BatchLoadConditionType.END_BATCH_ONLOAD);
        }
    }

    public final LayerDescriptorList LJIIL(C06LT c06lt) {
        String simpleName;
        LayerDescriptorList layerDescriptorList = c06lt.LIZIZ;
        if (layerDescriptorList != null) {
            ComponentSchedulingManager componentSchedulingManager = this.LIZIZ;
            LayerDescriptorList layerDescriptorListLIZ = null;
            if (componentSchedulingManager == null || (layerDescriptorListLIZ = componentSchedulingManager.LIZ(layerDescriptorList)) == null || layerDescriptorListLIZ.size() != layerDescriptorList.size()) {
                ArrayList arrayList = new ArrayList();
                Iterator<LayerDescriptor<? extends LayerContext>> it = layerDescriptorList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    LayerDescriptor<? extends LayerContext> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    if (layerDescriptorListLIZ != null && !layerDescriptorListLIZ.contains((Object) next)) {
                        arrayList.add(next);
                        String str = this.LJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doubleCheck disable canload ");
                        sb.append(next.getClass().getName());
                        ALogger.i(str, StringBuilderCache.release(sb));
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Descriptor descriptor = (Descriptor) it2.next();
                    if ((descriptor instanceof LayerDescriptor) && descriptor != null) {
                        LayerContext layerContext = this.LJIIIZ;
                        if (layerContext != null) {
                            Intrinsics.checkNotNull(layerContext);
                            String tag = descriptor.LJIILLIIL(layerContext).getTag();
                            LayerContext layerContext2 = this.LJIIIZ;
                            Intrinsics.checkNotNull(layerContext2);
                            String str2 = descriptor.LJIILLIIL(layerContext2).LIZ;
                            if (TextUtils.isEmpty(tag) && TextUtils.isEmpty(str2)) {
                                simpleName = descriptor.getClass().getSimpleName();
                                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                            } else {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(tag);
                                sb2.append(str2);
                                simpleName = StringBuilderCache.release(sb2);
                                if (simpleName != null) {
                                }
                            }
                        } else {
                            simpleName = descriptor.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        }
                        if (this.LJII.remove(simpleName) != null) {
                            this.LIZLLL++;
                            String str3 = this.LJ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("doubleCheck disable canload ");
                            sb3.append(simpleName);
                            ALogger.i(str3, StringBuilderCache.release(sb3));
                        }
                    }
                }
            }
            return layerDescriptorListLIZ;
        }
        return layerDescriptorList;
    }

    public final void LJIIJJI(String str, String str2) {
        if (str != null) {
            this.LJII.remove(str);
            this.LIZLLL++;
            if (ComponentManagerABHelper.LIZIZ()) {
                String str3 = this.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("加载完成了");
                sb.append(this.LIZLLL);
                sb.append(" 个, 当前新加载的是 ");
                sb.append(str2);
                ALogger.i(str3, StringBuilderCache.release(sb));
            }
            if (this.LJII.size() == 0) {
                String str4 = this.LJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("需要被监听的批次是 ");
                sb2.append(this.LIZJ);
                sb2.append(" 该批次加载完成");
                ALogger.i(str4, StringBuilderCache.release(sb2));
                LJIIZILJ(false);
                Job job = this.LJIIIIZZ;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
            }
        }
    }
}
