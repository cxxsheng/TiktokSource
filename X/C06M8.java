package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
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

/* renamed from: X.06M8, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06M8 extends ComponentBatchBaseLoadState {
    public final LinkedHashMap<Integer, C06LT> LIZIZ;
    public final ComponentLoadStrategyInfo LIZJ;
    public final C06MG LIZLLL;
    public final InterfaceC1634306Li LJ;
    public final String LJFF;
    public final LinkedHashMap<Integer, C06LT> LJI;
    public int LJII;
    public final StateMachine<AbstractC2399041Ip1, C06ME, C06MD> LJIIIIZZ;
    public final C06M7 LJIIIZ;
    public BatchTogetherConditionManager LJIIJ;

    @Override // com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState
    public final void LIZ() {
        super.LIZ();
        this.LJI.clear();
        this.LJII = 0;
    }

    @Override // com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState
    public final void LIZLLL() {
        this.LJIIIIZZ.transition(new C06MH(), null);
    }

    @Override // com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState
    public final C06LR LIZIZ() {
        if (this.LJIIJ == null) {
            this.LJIIJ = new BatchTogetherConditionManager(this.LJIIIZ, this.LIZIZ);
        }
        return this.LJIIJ;
    }

    public final Integer LJ() {
        if (this.LJI.isEmpty()) {
            return null;
        }
        Set<Integer> setKeySet = this.LJI.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        return (Integer) CollectionsKt___CollectionsKt.last(setKeySet);
    }

    @Override // com.bytedance.android.live.core.tetris.componentx.schedule.ComponentBatchBaseLoadState
    public final void LIZJ(BatchTogetherConditionManager.BatchLoadConditionType batchLoadConditionType) {
        C06LR c06lrLIZIZ;
        if (batchLoadConditionType != null && (c06lrLIZIZ = LIZIZ()) != null) {
            c06lrLIZIZ.LIZIZ(1, batchLoadConditionType);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.06M7] */
    public C06M8(LinkedHashMap componentSchedulingList, ComponentLoadStrategyInfo componentLoadStrategyInfo, C06MG c06mg, C06L9 componentBatchLoadListener) {
        Intrinsics.checkNotNullParameter(componentSchedulingList, "componentSchedulingList");
        Intrinsics.checkNotNullParameter(componentBatchLoadListener, "componentBatchLoadListener");
        this.LIZIZ = componentSchedulingList;
        this.LIZJ = componentLoadStrategyInfo;
        this.LIZLLL = c06mg;
        this.LJ = componentBatchLoadListener;
        this.LJFF = "ComponentBatchTogetherLoadState";
        this.LJI = new LinkedHashMap<>();
        this.LJIIIIZZ = C909600ZfX.LIZ(new ALambdaS937S0100000_53(this, 1));
        this.LJIIIZ = new C06M5() { // from class: X.06M7
            @Override // X.C06M5
            public final void LIZ(int i) {
                boolean z;
                int size;
                C06LT c06lt;
                Integer num;
                C06LT c06lt2;
                C06LT c06lt3;
                LayerDescriptorList layerDescriptorList;
                C06MG c06mg2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConditionsMet ");
                sb.append(i);
                ALogger.i("ComponentX_Batch_Condition", StringBuilderCache.release(sb));
                C06M8 c06m8 = this.LIZ;
                c06m8.getClass();
                int iIntValue = 0;
                if (ComponentManagerABHelper.LIZLLL() && ComponentManagerABHelper.LJ().LJ()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && (c06mg2 = c06m8.LIZLLL) != null) {
                    c06mg2.LJ(null, String.valueOf(c06m8.LJII));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getLoadingBatchKey = ");
                sb2.append(c06m8.LJII);
                sb2.append(" size is ");
                LinkedHashMap<Integer, C06LT> linkedHashMap = c06m8.LIZIZ;
                if (linkedHashMap != null && (c06lt3 = linkedHashMap.get(Integer.valueOf(c06m8.LJII))) != null && (layerDescriptorList = c06lt3.LIZIZ) != null) {
                    size = layerDescriptorList.size();
                } else {
                    size = 0;
                }
                sb2.append(size);
                ALogger.i("ComponentX_Batch_Condition", StringBuilderCache.release(sb2));
                InterfaceC1634306Li interfaceC1634306Li = c06m8.LJ;
                int i2 = c06m8.LJII;
                LinkedHashMap<Integer, C06LT> linkedHashMap2 = c06m8.LIZIZ;
                if (linkedHashMap2 != null) {
                    c06lt = linkedHashMap2.get(Integer.valueOf(i2));
                } else {
                    c06lt = null;
                }
                interfaceC1634306Li.LIZ(null, i2, c06lt);
                C06MG c06mg3 = c06m8.LIZLLL;
                if (c06mg3 != null) {
                    c06mg3.LIZIZ(null, String.valueOf(c06m8.LJII));
                }
                LinkedHashMap<Integer, C06LT> linkedHashMap3 = c06m8.LIZIZ;
                if (linkedHashMap3 != null && (c06lt2 = linkedHashMap3.get(Integer.valueOf(c06m8.LJII))) != null) {
                    c06m8.LJI.put(Integer.valueOf(c06m8.LJII), c06lt2);
                }
                Integer numLJ = c06m8.LJ();
                if (numLJ != null) {
                    int iIntValue2 = numLJ.intValue();
                    Set<Integer> setKeySet = c06m8.LIZIZ.keySet();
                    Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                    if (iIntValue2 < ((Number) CollectionsKt___CollectionsKt.last(setKeySet)).intValue() && (num = (Integer) C06MC.LIZ(numLJ, c06m8.LIZIZ)) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = UserPublishActiveness.INVALID_VALUE;
                    }
                }
                c06m8.LJII = iIntValue;
                String str = c06m8.LJFF;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("localLoadingBatch = ");
                sb3.append(c06m8.LJII);
                ALogger.i(str, StringBuilderCache.release(sb3));
                if (Integer.MAX_VALUE == c06m8.LJII) {
                    c06m8.LJIIIIZZ.transition(new C06MI(), null);
                } else {
                    c06m8.LJIIIIZZ.transition(new C06MJ(), null);
                }
            }
        };
    }
}
