package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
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
import com.bytedance.android.live.core.tetris.layer.core.element.tetris.RecyclableTetrisElement;
import com.bytedance.android.live.core.tetris.layer.core.layout.LayoutManager;
import com.bytedance.android.live.core.tetris.utils.TetrisOptABHelper;
import com.bytedance.android.live.core.utils.GlobalHandler;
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
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1632606Kr {
    public final InterfaceC1634606Ll LIZ;
    public final LayoutManager LIZIZ;
    public final InterfaceC1622506Gu LIZJ;
    public final C06LG LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public static int LIZIZ(ViewGroup viewGroup, C1632506Kq c1632506Kq) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof C1632506Kq) && childAt != null && ((C1632506Kq) childAt).getLayerIndex().compareTo(c1632506Kq.getLayerIndex()) > 0) {
                return i;
            }
        }
        return viewGroup.getChildCount();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Element<?> LIZ(C1632506Kq c1632506Kq, LayerDescriptor<LayerContext> layerDescriptor, LayerContext layerContext) {
        InterfaceC1622506Gu interfaceC1622506Gu = this.LIZJ;
        ElementType elementTypeLJIILLIIL = layerDescriptor.LJIILLIIL(layerContext);
        Intrinsics.checkNotNull(layerDescriptor, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementAttribute");
        Element<?> elementLIZ = interfaceC1622506Gu.LIZ(elementTypeLJIILLIIL, (InterfaceC16002068f) layerDescriptor);
        C06LG c06lg = this.LIZLLL;
        if (c06lg != null) {
            c06lg.LIZ(elementLIZ);
        }
        Context context = c1632506Kq.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewLIZLLL = elementLIZ.LIZLLL(context, null);
        if (viewLIZLLL != null && viewLIZLLL.getId() == -1) {
            viewLIZLLL.setId(ViewCompat.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(viewLIZLLL, "com.bytedance.android.live.core.tetris.layer.core.engine.ViewLayerEngineV2.buildElement()");
        }
        elementLIZ.c = viewLIZLLL;
        Map<String, String> extraInfo = elementLIZ.getExtraInfo();
        if (extraInfo == null) {
            extraInfo = new LinkedHashMap<>();
        }
        extraInfo.put("widget_level", C1635006Lp.LIZ(layerDescriptor.audiencePortraitPriority(layerContext)));
        elementLIZ.setExtraInfo(extraInfo);
        return elementLIZ;
    }

    public final void LIZJ(final C1632506Kq layer, LayerContext layerContext, boolean z) {
        View view;
        Object parent;
        Intrinsics.checkNotNullParameter(layer, "layer");
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ViewGroup viewGroupLIZ = this.LIZ.LIZ(layer.getLayerTypeV2());
        if (viewGroupLIZ.indexOfChild(layer) == -1) {
            viewGroupLIZ.addView(layer, LIZIZ(viewGroupLIZ, layer), new FrameLayout.LayoutParams(-1, -1));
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
        while (true) {
            ViewGroup viewGroup = null;
            if (!it.hasNext()) {
                break;
            }
            LayerDescriptor layerDescriptor2 = (LayerDescriptor) it.next();
            Element<?> elementWg = layer.Wg(layerDescriptor2.LJIILLIIL(layerContext));
            if (elementWg != null && (view = elementWg.c) != null) {
                if (view.getParent() == null) {
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                    if (((Boolean) this.LJFF.getValue()).booleanValue()) {
                        layer.addView(elementWg.c, layoutParams);
                    } else if (layerDescriptor2.LIZ <= layer.getChildCount()) {
                        layer.addView(elementWg.c, layerDescriptor2.LIZ, layoutParams);
                    }
                } else if (TetrisOptABHelper.INSTANCE.enableRecyclable() && (elementWg instanceof RecyclableTetrisElement)) {
                    View view2 = elementWg.c;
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
                        if (((Boolean) this.LJFF.getValue()).booleanValue()) {
                            layer.addView(elementWg.c, layoutParams2);
                        } else if (layerDescriptor2.LIZ <= layer.getChildCount()) {
                            layer.addView(elementWg.c, layerDescriptor2.LIZ, layoutParams2);
                        }
                    }
                }
            }
        }
        this.LIZIZ.LIZJ(layer, layerContext);
        Iterator it2 = linkedHashSet.iterator();
        while (it2.hasNext()) {
            final Element<?> element = (Element) it2.next();
            if (((Boolean) this.LJ.getValue()).booleanValue() && z) {
                GlobalHandler.insertFrontQueue(CMCIdentifyGen.genRoomIdentify(null), new Runnable() { // from class: X.06L5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C06LG c06lg = this.a.LIZLLL;
                        if (c06lg != null) {
                            c06lg.LJFF(element);
                        }
                        layer.E1(element);
                    }
                });
            } else {
                C06LG c06lg = this.LIZLLL;
                if (c06lg != null) {
                    c06lg.LJFF(element);
                }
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

    public C1632606Kr(InterfaceC1634606Ll layerFactory, LayoutManager layoutManager, C1621806Gn elementFactory, C06LG c06lg) {
        Intrinsics.checkNotNullParameter(layerFactory, "layerFactory");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        this.LIZ = layerFactory;
        this.LIZIZ = layoutManager;
        this.LIZJ = elementFactory;
        this.LIZLLL = c06lg;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(21));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(22));
    }
}
