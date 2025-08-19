package com.bytedance.android.live.core.tetris.layer.core.layout;

import X.C06L1;
import X.C06L6;
import X.C06LZ;
import X.C1632506Kq;
import androidx.constraintlayout.widget.ConstraintSet;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LayoutManager {
    public final C06L6 LIZ;
    public final Map<LayerType, Map<ElementType, C06L1>> LIZIZ;
    public final Map<Integer, ElementConstraint> LIZJ;

    public LayoutManager(C06LZ globalElementCenter) {
        Intrinsics.checkNotNullParameter(globalElementCenter, "globalElementCenter");
        this.LIZ = globalElementCenter;
        this.LIZIZ = new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        this.LIZJ = new LinkedHashMap();
    }

    public final void LIZJ(C1632506Kq layer, LayerContext layerContext) {
        ElementConstraint elementConstraintLJIJI;
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        for (Descriptor descriptor : layer.getDescriptorSet()) {
            LayerType layerTypeV2 = layer.getLayerTypeV2();
            LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZIZ;
            Object linkedHashMap2 = linkedHashMap.get(layerTypeV2);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                linkedHashMap.put(layerTypeV2, linkedHashMap2);
            }
            ElementType elementTypeLJIILLIIL = descriptor.LJIILLIIL(layerContext);
            ElementType elementType = descriptor.LJIILLIIL(layerContext);
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            ((Map) linkedHashMap2).put(elementTypeLJIILLIIL, new C06L1(layer.f.findElementIdByType$tetris_release(elementType), layer.getLayerIndex()));
        }
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(layer);
        Iterator<T> it = layer.getDescriptorSet().iterator();
        while (it.hasNext()) {
            LayerDescriptor layerDescriptor = (LayerDescriptor) it.next();
            ElementType elementType2 = layerDescriptor.LJIILLIIL(layerContext);
            Intrinsics.checkNotNullParameter(elementType2, "elementType");
            int iFindElementIdByType$tetris_release = layer.f.findElementIdByType$tetris_release(elementType2);
            if (iFindElementIdByType$tetris_release != -1) {
                if (this.LIZJ.containsKey(Integer.valueOf(iFindElementIdByType$tetris_release))) {
                    Object obj = ((LinkedHashMap) this.LIZJ).get(Integer.valueOf(iFindElementIdByType$tetris_release));
                    Intrinsics.checkNotNull(obj);
                    elementConstraintLJIJI = (ElementConstraint) obj;
                } else {
                    elementConstraintLJIJI = layerDescriptor.LJIJI(layerContext);
                }
                LIZ(layerDescriptor.LJIILLIIL(layerContext), elementConstraintLJIJI, layer, constraintSet, layerContext);
            }
        }
        try {
            constraintSet.applyTo(layer);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.lay1.co.lay.lay5", "renlay1", "java/lang/ClassCastException", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(ElementType startType, ElementConstraint elementConstraint, C1632506Kq layer, LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(startType, "startType");
        Intrinsics.checkNotNullParameter(elementConstraint, "elementConstraint");
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        try {
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(layer);
            LIZ(startType, elementConstraint, layer, constraintSet, layerContext);
            constraintSet.applyTo(layer);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.tet.lay1.co.lay.lay5", "app1widcon40", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x022c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType r30, com.bytedance.android.live.core.tetris.layer.view.ElementConstraint r31, X.C1632506Kq r32, androidx.constraintlayout.widget.ConstraintSet r33, com.bytedance.android.live.core.tetris.layer.LayerContext r34) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.tetris.layer.core.layout.LayoutManager.LIZ(com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType, com.bytedance.android.live.core.tetris.layer.view.ElementConstraint, X.06Kq, androidx.constraintlayout.widget.ConstraintSet, com.bytedance.android.live.core.tetris.layer.LayerContext):void");
    }
}
