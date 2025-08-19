package com.bytedance.android.live.core.tetris.layer.core.element.container;

import X.C067P;
import X.C068G;
import X.InterfaceC1622506Gu;
import X.InterfaceC1631406Kf;
import X.InterfaceC1634206Lh;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerElementAttribute;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.template.IExtraInfo;
import com.bytedance.android.live.core.tetris.template.delegate.BaseTemplateDelegate;
import com.bytedance.android.live.core.tetris.template.delegate.ITemplateDelagateHolder;
import com.bytedance.android.live.core.tetris.template.loader.TemplateLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ContainerElement extends Element<TemplateLoader<? extends LayerContext>> implements InterfaceC1634206Lh {
    public final ContainerElementAttribute l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC1622506Gu f5744m;
    public final ITemplateDelagateHolder n;
    public final C067P o;
    public final C068G p;
    public final Lazy q;
    public final List<Element<?>> r;

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final TemplateLoader<? extends LayerContext> LJIIIIZZ() {
        return LJIIJJI();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final Lifecycle LJI() {
        return LJIIJJI().getLifecycle();
    }

    public final TemplateLoader<LayerContext> LJIIJJI() {
        return (TemplateLoader) this.q.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final InterfaceC1631406Kf LJIIIZ() {
        if (LJIIJJI() instanceof InterfaceC1631406Kf) {
            IExtraInfo iExtraInfoLJIIJJI = LJIIJJI();
            Intrinsics.checkNotNull(iExtraInfoLJIIJJI, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.event.ElementEventResolver");
            return (InterfaceC1631406Kf) iExtraInfoLJIIJJI;
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void LJIIJ() {
        LJIIJJI().detachElementFromLayer();
        ((ArrayList) this.r).clear();
        getLifecycleCompat().removeObserver(LJIIJJI());
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void onViewCreated(View view) {
        getLifecycleCompat().addObserver(LJIIJJI());
    }

    @Override // X.InterfaceC1634206Lh
    public final void LIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        ((ArrayList) this.r).remove(element);
        LJIIL(element, false);
    }

    @Override // X.InterfaceC1634206Lh
    public final void LIZIZ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        if (!((ArrayList) this.r).contains(element)) {
            ((ArrayList) this.r).add(element);
            LJIIL(element, true);
        }
    }

    public final void LJIIL(Element element, boolean z) {
        List<BaseTemplateDelegate<? extends LayerContext>> allDelagete;
        ITemplateDelagateHolder iTemplateDelagateHolder = this.n;
        if (iTemplateDelagateHolder != null && (allDelagete = iTemplateDelagateHolder.getAllDelagete()) != null) {
            Iterator<T> it = allDelagete.iterator();
            while (it.hasNext()) {
                BaseTemplateDelegate baseTemplateDelegate = (BaseTemplateDelegate) it.next();
                if (z) {
                    baseTemplateDelegate.appendElement$tetris_release(element);
                } else {
                    baseTemplateDelegate.removeElement$tetris_release(element.e);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final View LIZLLL(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        ConstraintLayout constraintLayoutCustomizeContainerView = this.l.customizeContainerView(context);
        if (constraintLayoutCustomizeContainerView == null) {
            constraintLayoutCustomizeContainerView = new ConstraintLayout(this.a.LIZ);
        }
        if (this.l.customizeContainerId() > 0) {
            constraintLayoutCustomizeContainerView.setId(this.l.customizeContainerId());
            SceneContextHookUtil.setViewInvokePoint(constraintLayoutCustomizeContainerView, "com.bytedance.android.live.core.tetris.layer.core.element.container.ContainerElement.createView()");
        }
        try {
            View view = new View(this.a.LIZ);
            view.setVisibility(8);
            view.setId(ViewCompat.generateViewId());
            SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.live.core.tetris.layer.core.element.container.ContainerElement.attachMeasureView()");
            constraintLayoutCustomizeContainerView.addView(view, new ConstraintLayout.LayoutParams(1, 1));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.tet.lay1.co.el.con.con94", "attmeav", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJIIJJI().setContainerView(constraintLayoutCustomizeContainerView);
        return constraintLayoutCustomizeContainerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContainerElement(ContainerElementAttribute containerAttribute, InterfaceC1622506Gu elementFactory, LayerContext context, ITemplateDelagateHolder iTemplateDelagateHolder, C067P processChains, C068G vmProvider) {
        super(context);
        Intrinsics.checkNotNullParameter(containerAttribute, "containerAttribute");
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(processChains, "processChains");
        Intrinsics.checkNotNullParameter(vmProvider, "vmProvider");
        this.l = containerAttribute;
        this.f5744m = elementFactory;
        this.n = iTemplateDelagateHolder;
        this.o = processChains;
        this.p = vmProvider;
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 30));
        this.r = new ArrayList();
    }
}
