package com.bytedance.android.live.core.tetris.template.loader;

import X.C067P;
import X.C068G;
import X.C06LG;
import X.C1621630sBy;
import X.C1636906Mi;
import X.C1909607Tf;
import X.InterfaceC1429805bx;
import X.InterfaceC1622506Gu;
import X.InterfaceC1634206Lh;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ContainerType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.tetris.template.IExtraInfo;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.tetris.template.TemplateLogger;
import com.bytedance.android.live.core.tetris.template.config.IElementConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class TemplateLoader<T extends LayerContext> implements InterfaceC1429805bx, IExtraInfo, ByteXGenericLifecycleObserver {
    public final ContainerType a;
    public List<Element<?>> b;
    public InterfaceC1622506Gu c;
    public T d;
    public InterfaceC1634206Lh e;
    public C068G f;
    public C067P g;
    public final C1636906Mi h;
    public ConstraintLayout i;
    public Map<String, String> j;
    public C06LG k;

    public abstract String LIZ(T t2);

    public abstract IElementConfig<T> getElementConfig(T t2);

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onStart();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final ContainerType getContainerType() {
        return this.a;
    }

    public final List<Element<?>> getElementList() {
        return this.b;
    }

    @Override // com.bytedance.android.live.core.tetris.template.IExtraInfo
    public Map<String, String> getExtraInfo() {
        return this.j;
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return this.h;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_START);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
    }

    public final ConstraintLayout getContainerView() {
        ConstraintLayout constraintLayout = this.i;
        if (constraintLayout != null) {
            return constraintLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("containerView");
        return null;
    }

    public final InterfaceC1622506Gu getElementFactory$tetris_release() {
        InterfaceC1622506Gu interfaceC1622506Gu = this.c;
        if (interfaceC1622506Gu != null) {
            return interfaceC1622506Gu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("elementFactory");
        return null;
    }

    public final InterfaceC1634206Lh getElementGroup$tetris_release() {
        InterfaceC1634206Lh interfaceC1634206Lh = this.e;
        if (interfaceC1634206Lh != null) {
            return interfaceC1634206Lh;
        }
        Intrinsics.throwUninitializedPropertyAccessException("elementGroup");
        return null;
    }

    public final T getLayerContext() {
        T t2 = this.d;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layerContext");
        return null;
    }

    public final C067P getProcessChains$tetris_release() {
        C067P c067p = this.g;
        if (c067p != null) {
            return c067p;
        }
        Intrinsics.throwUninitializedPropertyAccessException("processChains");
        return null;
    }

    public final C068G getVmProvider$tetris_release() {
        C068G c068g = this.f;
        if (c068g != null) {
            return c068g;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vmProvider");
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
        loadElement();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        this.h.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        this.j = null;
    }

    public final void detachElementFromLayer() {
        for (Element<?> element : this.b) {
            getElementGroup$tetris_release().LIZ(element);
            getLifecycle().removeObserver(element);
            element.LJ();
            C06LG c06lg = this.k;
            if (c06lg != null) {
                c06lg.LIZIZ(element);
            }
        }
        int i = C1909607Tf.LIZ[getLifecycle().getCurrentState().ordinal()];
        if (i != 3) {
            if (i != 4) {
                if (i == 5) {
                    onPause();
                    onStop();
                    onDestroy();
                }
            } else {
                onStop();
                onDestroy();
            }
        } else {
            onDestroy();
        }
        this.b.clear();
    }

    public final void loadElement() {
        String tag;
        ElementType elementType;
        ITemplateContext templateContext;
        IElementConfig<T> elementConfig = getElementConfig(getLayerContext());
        if (elementConfig == null || (((templateContext = getLayerContext().getTemplateContext()) != null && !templateContext.canTemplateElementLoad(elementConfig.elementType(getLayerContext()).getTag())) || !elementConfig.canLoad(getLayerContext()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config can not load, func_id = ");
            if (elementConfig == null || (elementType = elementConfig.elementType(getLayerContext())) == null || (tag = elementType.getTag()) == null) {
                tag = "null";
            }
            sb.append(tag);
            TemplateLogger.log(StringBuilderCache.release(sb));
            return;
        }
        attachElement(elementConfig, getContainerView());
    }

    public final void setContainerView(ConstraintLayout constraintLayout) {
        Intrinsics.checkNotNullParameter(constraintLayout, "<set-?>");
        this.i = constraintLayout;
    }

    public final void setElementFactory$tetris_release(InterfaceC1622506Gu interfaceC1622506Gu) {
        Intrinsics.checkNotNullParameter(interfaceC1622506Gu, "<set-?>");
        this.c = interfaceC1622506Gu;
    }

    public final void setElementGroup$tetris_release(InterfaceC1634206Lh interfaceC1634206Lh) {
        Intrinsics.checkNotNullParameter(interfaceC1634206Lh, "<set-?>");
        this.e = interfaceC1634206Lh;
    }

    public final void setElementList(List<Element<?>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.b = list;
    }

    public final void setLayerContext(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.d = t2;
    }

    public final void setProcessChains$tetris_release(C067P c067p) {
        Intrinsics.checkNotNullParameter(c067p, "<set-?>");
        this.g = c067p;
    }

    public final void setVmProvider$tetris_release(C068G c068g) {
        Intrinsics.checkNotNullParameter(c068g, "<set-?>");
        this.f = c068g;
    }

    /* JADX WARN: Incorrect return type in method signature: <T:Landroidx/lifecycle/ViewModel;>(Ljava/lang/Class<TT;>;)TT; */
    public ViewModel getViewModel(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return getVmProvider$tetris_release().getViewModel(clazz);
    }

    @Override // com.bytedance.android.live.core.tetris.template.IExtraInfo
    public void setExtraInfo(Map<String, String> map) {
        Map<String, String> map2 = this.j;
        if (map2 == null) {
            this.j = map;
        } else {
            if (map == null) {
                return;
            }
            map2.putAll(map);
        }
    }

    public TemplateLoader(ContainerType containerType) {
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        this.a = containerType;
        this.b = new ArrayList();
        this.h = new C1636906Mi(this);
    }

    public void detachElement(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        this.b.remove(element);
        getElementGroup$tetris_release().LIZ(element);
        element.LJ();
    }

    public final Element<?> attachElement(IElementConfig<T> config, ConstraintLayout rootView) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(rootView);
        Element<?> elementLIZ = getElementFactory$tetris_release().LIZ(config.elementType(getLayerContext()), config.getElementAttribute());
        ContainerType containerType = this.a;
        elementLIZ.getClass();
        Intrinsics.checkNotNullParameter(containerType, "<set-?>");
        elementLIZ.f = containerType;
        C06LG c06lg = this.k;
        if (c06lg != null) {
            c06lg.LIZ(elementLIZ);
        }
        this.b.add(elementLIZ);
        Map<String, String> extraInfo = config.getExtraInfo();
        if (extraInfo != null) {
            Map<String, String> extraInfo2 = elementLIZ.getExtraInfo();
            if (extraInfo2 == null) {
                extraInfo2 = new LinkedHashMap<>();
            }
            extraInfo2.putAll(extraInfo);
            elementLIZ.setExtraInfo(extraInfo2);
        }
        View viewLIZLLL = elementLIZ.LIZLLL(getLayerContext().LIZ, rootView);
        if (viewLIZLLL != null) {
            if (viewLIZLLL.getId() == -1) {
                viewLIZLLL.setId(ViewCompat.generateViewId());
                SceneContextHookUtil.setViewInvokePoint(viewLIZLLL, "com.bytedance.android.live.core.tetris.template.loader.TemplateLoader.attachMeasureView()");
            }
            rootView.addView(viewLIZLLL);
            elementLIZ.c = viewLIZLLL;
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(rootView);
            int id = viewLIZLLL.getId();
            ElementConstraint elementConstraintConstraintToContainer = config.constraintToContainer(getLayerContext());
            float f = elementConstraintConstraintToContainer.LIZ;
            if (f < 0.0f) {
                constraintSet.constrainWidth(id, (int) f);
            } else if (f > 0.0f) {
                constraintSet.constrainWidth(id, C1621630sBy.LIZJ(f));
            } else {
                constraintSet.constrainWidth(id, elementConstraintConstraintToContainer.LIZJ);
            }
            float f2 = elementConstraintConstraintToContainer.LIZIZ;
            if (f2 < 0.0f) {
                constraintSet.constrainHeight(id, (int) f2);
            } else if (f2 > 0.0f) {
                constraintSet.constrainHeight(id, C1621630sBy.LIZJ(f2));
            } else {
                constraintSet.constrainHeight(id, elementConstraintConstraintToContainer.LIZLLL);
            }
            for (ElementConstraint.Rule rule : elementConstraintConstraintToContainer.getRuleList()) {
                ElementConstraint.Anchor anchor = rule.getAnchor();
                if (anchor.isParent()) {
                    float f3 = rule.LIZLLL;
                    if (f3 == 0.0f) {
                        constraintSet.connect(id, rule.LIZ, 0, rule.LIZJ, rule.LJ);
                    } else {
                        constraintSet.connect(id, rule.LIZ, 0, rule.LIZJ, C1621630sBy.LIZJ(f3));
                    }
                } else if (anchor.isUnset()) {
                    constraintSet.connect(id, rule.LIZ, -1, rule.LIZJ);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("坑位内的布局只支持相对父View的布局,");
                    sb.append(config.elementType(getLayerContext()));
                    sb.append("的位置关系依赖了父View以外的View,请检查");
                    StringBuilderCache.release(sb);
                }
            }
            int i = elementConstraintConstraintToContainer.LJIIJ;
            if (i == -1) {
                constraintSet.LJIIZILJ(id, viewLIZLLL.getVisibility());
            } else {
                constraintSet.LJIIZILJ(id, i);
                elementConstraintConstraintToContainer.LJIIJ = -1;
            }
            viewLIZLLL.setPadding((int) elementConstraintConstraintToContainer.LJ, (int) elementConstraintConstraintToContainer.LJI, (int) elementConstraintConstraintToContainer.LJFF, (int) elementConstraintConstraintToContainer.LJII);
            try {
                if (elementConstraintConstraintToContainer.LJIIL != 0.0f) {
                    constraintSet.LJIILLIIL(C1621630sBy.LIZJ(r1), id);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.tet.tem.loa.tem7", "con40tra44", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (viewLIZLLL instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) viewLIZLLL;
                viewGroup.setClipChildren(elementConstraintConstraintToContainer.LJIIIIZZ);
                viewGroup.setClipToPadding(elementConstraintConstraintToContainer.LJIIIZ);
            }
            Integer num = 0;
            if (num.intValue() != 0) {
                viewLIZLLL.setBackgroundResource(num.intValue());
            }
            try {
                constraintSet.applyTo(rootView);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.tem.loa.tem7", "app1con40", "java/lang/ClassCastException", ProfileManager.VERSION);
            }
            C06LG c06lg2 = this.k;
            if (c06lg2 != null) {
                c06lg2.LJFF(elementLIZ);
            }
            getLifecycle().addObserver(elementLIZ);
            getElementGroup$tetris_release().LIZIZ(elementLIZ);
            TemplateLogger.log("template element added, func_id = " + elementLIZ.e.getTag());
            return elementLIZ;
        }
        throw new IllegalStateException("buildView here shouldn't be null.");
    }
}
