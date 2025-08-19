package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.componentx.schedule.BatchTogetherConditionManager;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState;
import com.bytedance.android.live.core.tetris.componentx.schedule.ComponentLoadStrategyInfo;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06M9, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06M9 extends ComponentBatchBaseLoadState {
    public final LinkedHashMap<LayerType, LinkedHashMap<Integer, C06LT>> LIZIZ;
    public final ComponentLoadStrategyInfo LIZJ;
    public final C06MG LIZLLL;
    public final InterfaceC1634306Li LJ;
    public final String LJFF;
    public final LinkedHashMap<Integer, C06LT> LJI;
    public LayerType LJII;
    public int LJIIIIZZ;
    public final StateMachine<AbstractC2399041Ip1, C06ME, C06MD> LJIIIZ;

    @Override // com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState
    public final C06LR LIZIZ() {
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState
    public final void LIZJ(BatchTogetherConditionManager.BatchLoadConditionType batchLoadConditionType) {
    }

    @Override // com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState
    public final void LIZ() {
        super.LIZ();
        this.LJI.clear();
        this.LJIIIIZZ = 0;
    }

    @Override // com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState
    public final void LIZLLL() {
        this.LJIIIZ.transition(new C06MH(), null);
    }

    public final Integer LJ() {
        if (this.LJI.isEmpty()) {
            return null;
        }
        Set<Integer> setKeySet = this.LJI.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return (Integer) CollectionsKt___CollectionsKt.last(setKeySet);
    }

    public final void LJFF() {
        int size;
        int size2;
        LayerType layerType;
        C06LT c06lt;
        LinkedHashMap<Integer, C06LT> linkedHashMap;
        LinkedHashMap<Integer, C06LT> linkedHashMap2;
        C06LT c06lt2;
        LayerDescriptorList layerDescriptorList;
        String str = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("localCurrentLoadingLayerType = ");
        sb.append(this.LJII);
        sb.append(" getLoadingBatchKey = ");
        sb.append(this.LJIIIIZZ);
        sb.append(" size is ");
        LinkedHashMap<LayerType, LinkedHashMap<Integer, C06LT>> linkedHashMap3 = this.LIZIZ;
        int iIntValue = 0;
        if (linkedHashMap3 != null && (linkedHashMap2 = linkedHashMap3.get(this.LJII)) != null && (c06lt2 = linkedHashMap2.get(Integer.valueOf(this.LJIIIIZZ))) != null && (layerDescriptorList = c06lt2.LIZIZ) != null) {
            size = layerDescriptorList.size();
        } else {
            size = 0;
        }
        sb.append(size);
        ALogger.i(str, StringBuilderCache.release(sb));
        InterfaceC1634306Li interfaceC1634306Li = this.LJ;
        LayerType layerType2 = this.LJII;
        int i = this.LJIIIIZZ;
        LinkedHashMap<LayerType, LinkedHashMap<Integer, C06LT>> linkedHashMap4 = this.LIZIZ;
        C06LT c06lt3 = null;
        if (linkedHashMap4 != null && (linkedHashMap = linkedHashMap4.get(layerType2)) != null) {
            c06lt3 = linkedHashMap.get(Integer.valueOf(this.LJIIIIZZ));
        }
        interfaceC1634306Li.LIZ(layerType2, i, c06lt3);
        LinkedHashMap<Integer, C06LT> linkedHashMap5 = this.LIZIZ.get(this.LJII);
        if (linkedHashMap5 != null && (c06lt = linkedHashMap5.get(Integer.valueOf(this.LJIIIIZZ))) != null) {
            this.LJI.put(Integer.valueOf(this.LJIIIIZZ), c06lt);
        }
        LinkedHashMap<Integer, C06LT> linkedHashMap6 = this.LIZIZ.get(this.LJII);
        if (linkedHashMap6 != null) {
            size2 = linkedHashMap6.size();
        } else {
            size2 = 0;
        }
        if (size2 == this.LJI.size() && (layerType = this.LJII) != null) {
            Set<LayerType> setKeySet = this.LIZIZ.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            if (Intrinsics.areEqual(layerType, CollectionsKt___CollectionsKt.last(setKeySet))) {
                this.LJIIIZ.transition(new C06MI(), null);
                return;
            } else {
                this.LJII = (LayerType) C06MC.LIZ(layerType, this.LIZIZ);
                this.LJI.clear();
                this.LJIIIIZZ = 0;
            }
        }
        Integer numLJ = LJ();
        if (numLJ != null) {
            int iIntValue2 = numLJ.intValue();
            LinkedHashMap<Integer, C06LT> linkedHashMap7 = this.LIZIZ.get(this.LJII);
            if (linkedHashMap7 != null) {
                iIntValue = linkedHashMap7.size();
            }
            if (iIntValue2 < iIntValue) {
                iIntValue = numLJ.intValue() + 1;
            } else {
                iIntValue = UserPublishActiveness.INVALID_VALUE;
            }
        }
        this.LJIIIIZZ = iIntValue;
        this.LJIIIZ.transition(new C06MJ(), null);
    }

    public C06M9(LinkedHashMap componentSchedulingList, ComponentLoadStrategyInfo componentLoadStrategyInfo, C06MG c06mg, C06LA componentBatchLoadListener) {
        LayerType layerType;
        Intrinsics.checkNotNullParameter(componentSchedulingList, "componentSchedulingList");
        Intrinsics.checkNotNullParameter(componentBatchLoadListener, "componentBatchLoadListener");
        this.LIZIZ = componentSchedulingList;
        this.LIZJ = componentLoadStrategyInfo;
        this.LIZLLL = c06mg;
        this.LJ = componentBatchLoadListener;
        this.LJFF = "ComponentLoadState";
        this.LJI = new LinkedHashMap<>();
        Set setKeySet = componentSchedulingList.keySet();
        if (setKeySet != null) {
            layerType = (LayerType) CollectionsKt___CollectionsKt.first(setKeySet);
        } else {
            layerType = null;
        }
        this.LJII = layerType;
        this.LJIIIZ = C909600ZfX.LIZ(new ALambdaS937S0100000_53(this, 0));
    }
}
