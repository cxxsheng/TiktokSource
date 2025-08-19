package com.bytedance.android.live.core.tetris.layer.core.engine;

import X.C1621906Go;
import X.C1632506Kq;
import X.C1635006Lp;
import X.InterfaceC16002068f;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.LayerLog;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.ElementBuilderMap;
import com.bytedance.android.live.core.tetris.layer.core.element.tetris.RecyclableTetrisElement;
import com.bytedance.android.live.core.tetris.layer.core.layout.LayoutManager;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import com.bytedance.android.live.core.tetris.utils.TetrisOptABHelper;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ViewLayerEngine {
    public final LayoutManager LIZ;
    public final ElementBuilderMap LIZIZ;
    public final ViewGroup LIZJ;
    public final LayerContext LIZLLL;
    public final LayerConfig LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public DataCenter LJIIIIZZ;

    public final int LIZIZ(C1632506Kq c1632506Kq) {
        int childCount = this.LIZJ.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.LIZJ.getChildAt(i);
            if ((childAt instanceof C1632506Kq) && childAt != null && ((C1632506Kq) childAt).getLayerIndex().compareTo(c1632506Kq.getLayerIndex()) > 0) {
                return i;
            }
        }
        return this.LIZJ.getChildCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Element<?> LIZ(C1632506Kq layer, LayerDescriptor<LayerContext> descriptor, LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        ElementType elementTypeLJIILLIIL = descriptor.LJIILLIIL(layerContext);
        Element<?> elementLIZ = ((C1621906Go) this.LJFF.getValue()).LIZ(elementTypeLJIILLIIL, (InterfaceC16002068f) descriptor);
        Intrinsics.checkNotNullParameter(elementTypeLJIILLIIL, "<set-?>");
        elementLIZ.e = elementTypeLJIILLIIL;
        Context context = layer.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewLIZLLL = elementLIZ.LIZLLL(context, null);
        if (viewLIZLLL != null && viewLIZLLL.getId() == -1) {
            viewLIZLLL.setId(ViewCompat.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(viewLIZLLL, "com.bytedance.android.live.core.tetris.layer.core.engine.ViewLayerEngine.buildElement()");
        }
        elementLIZ.c = viewLIZLLL;
        Map<String, String> extraInfo = elementLIZ.getExtraInfo();
        if (extraInfo == null) {
            extraInfo = new LinkedHashMap<>();
        }
        extraInfo.put("widget_level", C1635006Lp.LIZ(descriptor.audiencePortraitPriority(layerContext)));
        elementLIZ.setExtraInfo(extraInfo);
        return elementLIZ;
    }

    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public final void LIZJ(final C1632506Kq layer, LayerContext layerContext, boolean z) {
        View view;
        ViewParent parent;
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZJ.indexOfChild(layer) == -1) {
            this.LIZJ.addView(layer, LIZIZ(layer), new FrameLayout.LayoutParams(-1, -1));
        }
        LayerLog layerLog = LayerLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ViewLayerEngine] start load layer");
        sb.append(layer.getLayerIndex());
        sb.append('.');
        StringBuilderCache.release(sb);
        layerLog.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (LayerDescriptor<LayerContext> layerDescriptor : layer.getDescriptorSet()) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (layer.Wg(layerDescriptor.LJIILLIIL(layerContext)) == null) {
                Element<?> elementLIZ = LIZ(layer, layerDescriptor, layerContext);
                linkedHashSet.add(elementLIZ);
                layer.D1(elementLIZ);
            }
            LayerLog layerLog2 = LayerLog.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("\t[ViewLayerEngine] load ");
            sb2.append(layerDescriptor.LJIILLIIL(layerContext));
            sb2.append(" takes ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis2);
            sb2.append("ms");
            StringBuilderCache.release(sb2);
            layerLog2.getClass();
        }
        Iterator it = ((ArrayList) layer.H1(layerContext)).iterator();
        while (it.hasNext()) {
            LayerDescriptor layerDescriptor2 = (LayerDescriptor) it.next();
            Element<?> elementWg = layer.Wg(layerDescriptor2.LJIILLIIL(layerContext));
            if (elementWg != null && (view = elementWg.c) != null) {
                if (view.getParent() == null) {
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                    if (((Boolean) this.LJII.getValue()).booleanValue()) {
                        layer.addView(elementWg.c, layoutParams);
                    } else if (layerDescriptor2.LIZ <= layer.getChildCount()) {
                        layer.addView(elementWg.c, layerDescriptor2.LIZ, layoutParams);
                    }
                } else if (TetrisOptABHelper.INSTANCE.enableRecyclable() && (elementWg instanceof RecyclableTetrisElement)) {
                    View view2 = elementWg.c;
                    ViewGroup viewGroup = null;
                    if (view2 != null) {
                        parent = view2.getParent();
                    } else {
                        parent = null;
                    }
                    if (parent instanceof ViewGroup) {
                        viewGroup = (ViewGroup) parent;
                    }
                    if (!Intrinsics.areEqual(viewGroup, layer)) {
                        if (viewGroup != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, elementWg.c);
                        }
                        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
                        if (((Boolean) this.LJII.getValue()).booleanValue()) {
                            layer.addView(elementWg.c, layoutParams2);
                        } else if (layerDescriptor2.LIZ <= layer.getChildCount()) {
                            layer.addView(elementWg.c, layerDescriptor2.LIZ, layoutParams2);
                        }
                    }
                }
            }
        }
        this.LIZ.LIZJ(layer, this.LJ.LJ());
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            final Element<?> element = (Element) it2.next();
            if (((Boolean) this.LJI.getValue()).booleanValue() && z) {
                GlobalHandler.insertFrontQueue(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), new Runnable() { // from class: X.06LF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        layer.E1(element);
                    }
                });
            } else {
                layer.E1(element);
            }
        }
        LayerLog layerLog3 = LayerLog.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[ViewLayerEngine] load layer");
        sb3.append(layer.getLayerIndex());
        sb3.append(" takes ");
        sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb3.append("ms.");
        StringBuilderCache.release(sb3);
        layerLog3.getClass();
    }

    public ViewLayerEngine(LayoutManager layoutManager, ElementBuilderMap elementBuilderMap, ViewGroup layerMasterView, LayerContext layerContext, LayerConfig layerConfig) {
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(elementBuilderMap, "elementBuilderMap");
        Intrinsics.checkNotNullParameter(layerMasterView, "layerMasterView");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(layerConfig, "layerConfig");
        this.LIZ = layoutManager;
        this.LIZIZ = elementBuilderMap;
        this.LIZJ = layerMasterView;
        this.LIZLLL = layerContext;
        this.LJ = layerConfig;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 36));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(19));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(20));
    }
}
