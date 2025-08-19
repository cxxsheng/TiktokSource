package com.bytedance.android.ecom.arch.slice.render.elements;

import X.AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR;
import X.C0DZ4;
import X.C0DZ5;
import X.C0E3S;
import X.C1870860yfx;
import X.C1885230z38;
import X.C1895560zJn;
import X.C1895570zJo;
import X.C1895640zJv;
import X.C1895690zK0;
import X.C1896230zKs;
import X.InterfaceC1895710zK2;
import X.InterfaceC1897190zMQ;
import X.RunnableC359420DwH;
import X.ViewOnAttachStateChangeListenerC1895760zK7;
import X.ViewOnTouchListenerC325380CiT;
import X.ViewTreeObserverOnPreDrawListenerC836680WlD;
import Y.ATListenerS643S0100000_37;
import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Toast;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.ISlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.bindinfo.SlcBindInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.exposure.SlcTemplateExposureMgr;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.touch_delegate.SlcTouchDelegateHelper;
import com.bytedance.android.ecom.arch.slice.render.widget.SlcRootView;
import com.bytedance.android.ecom.arch.slice.render.widget.animation.SlcAnimationHelper;
import com.bytedance.android.ecom.arch.slice.render.widget.css.SlcCssParser;
import com.bytedance.android.ecom.arch.slice.render.widget.css.gradient.BgGradientInputInfo;
import com.bytedance.android.ecom.arch.slice.render.widget.drawchild.ISlcDrawChild;
import com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcItemView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaDisplay;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaMeasureMode;
import com.facebook.yoga.YogaMeasureOutput;
import com.facebook.yoga.YogaNode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class BaseSlcViewManager<VType extends View> implements ISlcViewManager {
    public Object A;
    public boolean A4;
    public Object B;
    public boolean B4;
    public Object C;
    public Object C1;
    public IAction C2;
    public C0DZ5 C3;
    public Object C4;
    public Object D;
    public int D4;
    public Object E;
    public ArrayList<Integer> E4;
    public Object F;
    public VType F4;
    public Object G;
    public IAction G2;
    public boolean G3;
    public ViewOnAttachStateChangeListenerC1895760zK7 G4;
    public Object H;
    public Object H0;
    public Object H1;
    public Map<String, ? extends Object> H2;
    public List<String> H3;

    /* renamed from: J, reason: collision with root package name */
    public Object f5341J;
    public Object K;
    public Object L;
    public Object L0;
    public Object L1;
    public Object M;
    public Object N;

    /* renamed from: O, reason: collision with root package name */
    public Object f5342O;
    public Object P;
    public Object P0;
    public Object P1;
    public List<? extends IAction> P2;
    public List<Float> P3;
    public Object Q;
    public Object R;
    public Object S;
    public Object T;
    public ViewOnTouchListenerC325380CiT T1;
    public Object U;
    public Object V;
    public Object V0;
    public ArrayList<Runnable> V1;
    public WeakHashMap<View, SlcTouchDelegateHelper> V2;
    public List<Float> V3;
    public Object W;

    /* renamed from: X, reason: collision with root package name */
    public Object f5343X;

    /* renamed from: Y, reason: collision with root package name */
    public Object f5344Y;
    public Object Z;
    public SlcTemplateContext a;
    public Map<String, ? extends Object> b;
    public Object b1;
    public boolean b2;
    public List<String> b4;
    public Map<String, ? extends Object> c;
    public BaseSlcViewGroupManager<?> d;
    public SlcElement e;
    public C1895570zJo g;
    public Object g1;
    public Map<String, ? extends Object> g2;
    public boolean h;
    public Object i;
    public Object j;
    public Object k;
    public Map<String, Object> k4;
    public boolean l;
    public C1895640zJv l4;

    /* renamed from: m, reason: collision with root package name */
    public Object f5345m;
    public boolean m4;
    public Object n;
    public String n4;
    public C0DZ5 o3;
    public String o4;
    public Object p;
    public Object p1;
    public boolean p2;
    public float p4;
    public Object q;
    public float q4;
    public Object r;
    public String r4;
    public Object s;
    public String s4;

    /* renamed from: t, reason: collision with root package name */
    public Object f5346t;
    public Object t4;
    public Object u;
    public Object u1;
    public boolean u2;
    public String u4;
    public Object v;
    public Map<String, ? extends Object> v1;
    public SlcAnimationHelper v4;
    public Object w;
    public boolean w4;
    public Object x;
    public Object x1;
    public boolean x2;
    public boolean x4;
    public Object y;
    public Object y1;
    public Object y2;
    public boolean y4;
    public Object z;
    public boolean z4;
    public boolean o = true;
    public Object I = Float.valueOf(1.0f);
    public boolean v2 = true;
    public List<Float> T2 = CollectionsKt__CollectionsKt.emptyList();
    public final YogaNode f = onCreateYogaNode();

    public String LJI() {
        return null;
    }

    public void onAfterBindData(Map<String, ? extends Object> map) {
    }

    public void onAfterBindSelf(Map<String, ? extends Object> map) {
    }

    public void onAfterCreateView(VType vtype) {
    }

    public void onAfterInitView(SlcElement slcElement) {
    }

    public Map<String, Object> onBeforeBindData(Map<String, ? extends Object> map) {
        return map;
    }

    public abstract VType onCreateView(Context context);

    public void onUpdateAction(Map<String, ? extends Object> map) {
    }

    public void onUpdateActiveStyle(Map<String, ? extends Object> map) {
    }

    public abstract void onUpdateProp(Map<String, ? extends Object> map);

    public void onUpdateStyle(Map<String, ? extends Object> map) {
    }

    public void setFocusState$slice_render_release(boolean z) {
    }

    public final float getAnimationDelay$slice_render_release() {
        return this.q4;
    }

    public final String getAnimationDirection$slice_render_release() {
        return this.r4;
    }

    public final float getAnimationDuration$slice_render_release() {
        return this.p4;
    }

    public final String getAnimationFillMode$slice_render_release() {
        return this.u4;
    }

    public final Object getAnimationIterationCount$slice_render_release() {
        return this.t4;
    }

    public final String getAnimationTimingFunction$slice_render_release() {
        return this.s4;
    }

    public final boolean getAutoBindExposure() {
        return this.v2;
    }

    public final IAction getClickAction$slice_render_release() {
        return this.C2;
    }

    public final boolean getDisableBindDataOnce() {
        return this.z4;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager
    public final SlcElement getElement() {
        return this.e;
    }

    public final boolean getEnableAfterBindData() {
        return this.y4;
    }

    public final boolean getEnableBeforeBindData() {
        return this.x4;
    }

    public final boolean getEnableMeasureOnLayout() {
        return this.w4;
    }

    public final List<IAction> getExposureActions$slice_render_release() {
        return this.P2;
    }

    public final IAction getLongClickAction$slice_render_release() {
        return this.G2;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager
    public final BaseSlcViewGroupManager<?> getParent() {
        return this.d;
    }

    public final Object getSlcHeightCache$slice_render_release() {
        return this.q;
    }

    public final Object getSlcWidthCache$slice_render_release() {
        return this.p;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager
    public final SlcTemplateContext getTemplateContext() {
        return this.a;
    }

    public final List<Float> getTransitionDelay$slice_render_release() {
        return this.V3;
    }

    public final List<Float> getTransitionDuration$slice_render_release() {
        return this.P3;
    }

    public final List<String> getTransitionProps$slice_render_release() {
        return this.H3;
    }

    public final List<String> getTransitionTimingFunction$slice_render_release() {
        return this.b4;
    }

    public final C0DZ5 getTranslateX$slice_render_release() {
        return this.o3;
    }

    public final C0DZ5 getTranslateY$slice_render_release() {
        return this.C3;
    }

    public final boolean isInit() {
        return this.p2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    private final void updateStyle(Map<String, ? extends Object> map) {
        C0DZ5 c0dz5LIZJ;
        int size;
        if (map == null || map.isEmpty()) {
            return;
        }
        if (!map.isEmpty()) {
            SlcDisplayMetrics templateDisplayMetrics = getTemplateContext().getTemplateDisplayMetrics();
            View view = getView();
            Iterator<Map.Entry<String, ? extends Object>> it = map.entrySet().iterator();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            while (true) {
                List<String> listListOf = null;
                c0dz5LIZJ = null;
                C0DZ5 c0dz5LIZJ2 = null;
                List<String> listListOf2 = null;
                List<Float> listListOf3 = null;
                List<Float> listListOf4 = null;
                if (it.hasNext()) {
                    Map.Entry<String, ? extends Object> next = it.next();
                    String key = next.getKey();
                    Object value = next.getValue();
                    switch (key.hashCode()) {
                        case -1990508226:
                            if (!key.equals("transition_duration") || !(!Intrinsics.areEqual(this.V0, value))) {
                                break;
                            } else {
                                this.V0 = value;
                                if (value != null) {
                                    if (value instanceof List) {
                                        listListOf4 = C0DZ4.LIZLLL(value);
                                    } else {
                                        listListOf4 = CollectionsKt__CollectionsJVMKt.listOf(Float.valueOf(C0DZ4.LIZJ(0.0f, value)));
                                    }
                                }
                                setTransitionDuration$slice_render_release(listListOf4);
                                break;
                            }
                            break;
                        case -1926331128:
                            if (!key.equals("animation_delay") || !(!Intrinsics.areEqual(this.p1, value))) {
                                break;
                            } else {
                                this.p1 = value;
                                setAnimationDelay$slice_render_release(C0DZ4.LIZJ(0.0f, value));
                                break;
                            }
                            break;
                        case -1756800871:
                            if (!key.equals("flex_grow") || !(!Intrinsics.areEqual(this.H, value))) {
                                break;
                            } else {
                                this.H = value;
                                this.f.setFlexGrow(C0DZ4.LIZJ(0.0f, value));
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                        case -1756324656:
                            if (!key.equals("flex_wrap") || !(!Intrinsics.areEqual(this.P, value))) {
                                break;
                            } else {
                                this.P = value;
                                C1870860yfx.LJIIJJI(this.f, (String) (value instanceof String ? value : null));
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                            break;
                        case -1517039783:
                            if (!key.equals("transform_origin") || !(!Intrinsics.areEqual(this.H0, value))) {
                                break;
                            } else {
                                this.H0 = value;
                                List list = (List) (value instanceof List ? value : null);
                                if (list != null && !list.isEmpty() && list.size() >= 2) {
                                    C0DZ5 c0dz5LIZJ3 = SlcCssParser.LIZJ(getTemplateContext(), list.get(0));
                                    if (c0dz5LIZJ3 == null) {
                                        c0dz5LIZJ3 = new C0DZ5(50.0f, 2);
                                    }
                                    C0DZ5 c0dz5LIZJ4 = SlcCssParser.LIZJ(getTemplateContext(), list.get(1));
                                    if (c0dz5LIZJ4 == null) {
                                        c0dz5LIZJ4 = new C0DZ5(50.0f, 2);
                                    }
                                    LJIILIIL(c0dz5LIZJ3, c0dz5LIZJ4);
                                    break;
                                } else {
                                    LJIIJJI();
                                    break;
                                }
                            }
                        case -1447318938:
                            if (!key.equals("animation_name") || !(!Intrinsics.areEqual(this.n4, value))) {
                                break;
                            } else {
                                Object obj = value instanceof String ? value : null;
                                this.o4 = this.n4;
                                this.n4 = (String) obj;
                                this.m4 = true;
                                break;
                            }
                            break;
                        case -1391253303:
                            if (!key.equals("bg_img") || !(!Intrinsics.areEqual(this.A, value))) {
                                break;
                            } else {
                                this.A = value;
                                SlcViewExtensionsKt.LJIILL(ensureBgDrawable$slice_render_release(), (String) (value instanceof String ? value : null));
                                break;
                            }
                        case -1383228885:
                            if (!key.equals("bottom") || !(!Intrinsics.areEqual(this.U, value))) {
                                break;
                            } else {
                                this.U = value;
                                C1870860yfx.LJIILL(this.f, getTemplateContext().getTemplateDisplayMetrics(), YogaEdge.BOTTOM, value);
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                        case -1267206133:
                            if (!key.equals("opacity") || !(!Intrinsics.areEqual(this.V, value))) {
                                break;
                            } else {
                                this.V = value;
                                Float fLJ = C0DZ4.LJ(value);
                                if (!checkNeedAnimationAndAddPendingProp("opacity", fLJ)) {
                                    getView().setAlpha(fLJ != null ? fLJ.floatValue() : 1.0f);
                                }
                                z3 = true;
                                break;
                            }
                            break;
                        case -1265068311:
                            if (!key.equals("bg_color") || !(!Intrinsics.areEqual(this.z, value))) {
                                break;
                            } else {
                                this.z = value;
                                ensureBgDrawable$slice_render_release().LJIIIIZZ((String) (value instanceof String ? value : null));
                                break;
                            }
                            break;
                        case -1246710908:
                            if (!key.equals("shadow_color") || !(!Intrinsics.areEqual(this.L1, value))) {
                                break;
                            } else {
                                this.L1 = value;
                                C1895570zJo c1895570zJoEnsureBgDrawable$slice_render_release = ensureBgDrawable$slice_render_release();
                                Integer numLJI = C0DZ4.LJI((String) (value instanceof String ? value : null));
                                c1895570zJoEnsureBgDrawable$slice_render_release.LJIILJJIL(numLJI != null ? numLJI.intValue() : 0);
                                break;
                            }
                            break;
                        case -1221029593:
                            if (!key.equals("height") || !(!Intrinsics.areEqual(this.q, value))) {
                                break;
                            } else {
                                this.q = value;
                                SlcViewExtensionsKt.LJIIJJI(this, value);
                                break;
                            }
                            break;
                        case -1081309778:
                            if (!key.equals("margin") || !(!Intrinsics.areEqual(this.v, value))) {
                                break;
                            } else {
                                this.v = value;
                                SlcViewExtensionsKt.LJIILIIL(this, (List) (value instanceof List ? value : null));
                                break;
                            }
                        case -1066109415:
                            if (!key.equals("transition_delay") || !(!Intrinsics.areEqual(this.g1, value))) {
                                break;
                            } else {
                                this.g1 = value;
                                if (value != null) {
                                    if (value instanceof List) {
                                        listListOf3 = C0DZ4.LIZLLL(value);
                                    } else {
                                        listListOf3 = CollectionsKt__CollectionsJVMKt.listOf(Float.valueOf(C0DZ4.LIZJ(0.0f, value)));
                                    }
                                }
                                setTransitionDelay$slice_render_release(listListOf3);
                                break;
                            }
                            break;
                        case -1042969530:
                            if (!key.equals("align_self") || !(!Intrinsics.areEqual(this.f5341J, value))) {
                                break;
                            } else {
                                this.f5341J = value;
                                this.f.setAlignSelf(C1870860yfx.LJFF((String) (value instanceof String ? value : null), YogaAlign.AUTO));
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                            break;
                        case -991637121:
                            if (!key.equals("transition_property") || !(!Intrinsics.areEqual(this.P0, value))) {
                                break;
                            } else {
                                this.P0 = value;
                                if (value != null) {
                                    if (value instanceof List) {
                                        listListOf2 = C0DZ4.LJIILLIIL(value);
                                    } else {
                                        listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(value.toString());
                                    }
                                }
                                setTransitionProps$slice_render_release(listListOf2);
                                break;
                            }
                        case -938578798:
                            if (!key.equals("radius") || !(!Intrinsics.areEqual(this.x, value))) {
                                break;
                            } else {
                                this.x = value;
                                z3 = true;
                                break;
                            }
                        case -925180581:
                            if (!key.equals("rotate") || !(!Intrinsics.areEqual(this.Z, value))) {
                                break;
                            } else {
                                this.Z = value;
                                setRotate$slice_render_release(C0DZ4.LIZJ(0.0f, value));
                                break;
                            }
                            break;
                        case -887656757:
                            if (!key.equals("shadow_blur_radius") || !(!Intrinsics.areEqual(this.C1, value))) {
                                break;
                            } else {
                                this.C1 = value;
                                C1895570zJo c1895570zJoEnsureBgDrawable$slice_render_release2 = ensureBgDrawable$slice_render_release();
                                Float fLJ2 = C0DZ4.LJ(value);
                                float fSlcDpFloat = fLJ2 != null ? SlcDimensExtensionsKt.slcDpFloat(fLJ2, getTemplateContext().getTemplateDisplayMetrics()) : 0.0f;
                                c1895570zJoEnsureBgDrawable$slice_render_release2.LIZIZ().LIZ();
                                if (fSlcDpFloat <= 0.0f) {
                                    c1895570zJoEnsureBgDrawable$slice_render_release2.LJII().setMaskFilter(null);
                                } else {
                                    c1895570zJoEnsureBgDrawable$slice_render_release2.LJII().setMaskFilter(new BlurMaskFilter(fSlcDpFloat, BlurMaskFilter.Blur.NORMAL));
                                }
                                c1895570zJoEnsureBgDrawable$slice_render_release2.invalidateSelf();
                                break;
                            }
                        case -826243148:
                            if (!key.equals("min_height") || !(!Intrinsics.areEqual(this.u, value))) {
                                break;
                            } else {
                                this.u = value;
                                YogaNode yogaNode = this.f;
                                SlcDisplayMetrics templateDisplayMetrics2 = getTemplateContext().getTemplateDisplayMetrics();
                                if (value == null) {
                                    try {
                                        yogaNode.setMinHeight(Float.NaN);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaNodeHelper", "setSlcMinHeight$slice_render_release", "java/lang/Throwable", ProfileManager.VERSION);
                                        yogaNode.setMinHeight(Float.NaN);
                                    }
                                } else if (value instanceof Number) {
                                    yogaNode.setMinHeight(SlcDimensExtensionsKt.slcDp((Number) value, templateDisplayMetrics2));
                                } else if (!(value instanceof String)) {
                                    yogaNode.setMinHeight(Float.NaN);
                                } else {
                                    int length = ((String) value).length();
                                    if (length > 0 && ((String) value).charAt(length - 1) == '%') {
                                        yogaNode.setMinHeightPercent(Float.parseFloat(((String) value).substring(0, ((String) value).length() - 1)));
                                    } else {
                                        yogaNode.setMinHeight(SlcDimensExtensionsKt.slcDp(Float.valueOf(Float.parseFloat((String) value)), templateDisplayMetrics2));
                                    }
                                }
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                        case -806339567:
                            if (!key.equals("padding") || !(!Intrinsics.areEqual(this.w, value))) {
                                break;
                            } else {
                                this.w = value;
                                z2 = true;
                                break;
                            }
                            break;
                        case -785704977:
                            if (!key.equals("animation_duration") || !(!Intrinsics.areEqual(this.u1, value))) {
                                break;
                            } else {
                                this.u1 = value;
                                setAnimationDuration$slice_render_release(C0DZ4.LIZJ(0.0f, value));
                                break;
                            }
                            break;
                        case -680775054:
                            if (!key.equals("animation_iteration_count") || !(!Intrinsics.areEqual(getAnimationIterationCount$slice_render_release(), value))) {
                                break;
                            } else {
                                setAnimationIterationCount$slice_render_release(value);
                                break;
                            }
                            break;
                        case -573585203:
                            if (!key.equals("z_index") || !(!Intrinsics.areEqual(this.W, value))) {
                                break;
                            } else {
                                this.W = value;
                                int iLJFF = C0DZ4.LJFF(value, 0);
                                ViewParent parent = getView().getParent();
                                if (!(parent instanceof ISlcDrawChild.ISlcDrawChildProvider)) {
                                    break;
                                } else {
                                    ISlcDrawChild slcDrawChild = ((ISlcDrawChild.ISlcDrawChildProvider) parent).getSlcDrawChild();
                                    if (slcDrawChild != null) {
                                        slcDrawChild.LIZIZ(iLJFF, getView());
                                        slcDrawChild.LIZ();
                                    }
                                    if (!(parent instanceof SlcRootView)) {
                                        break;
                                    } else {
                                        ((View) parent).setTranslationZ(iLJFF);
                                        break;
                                    }
                                }
                            }
                            break;
                        case -540008775:
                            if (!key.equals("flex_direction") || !(!Intrinsics.areEqual(this.L, value))) {
                                break;
                            } else {
                                this.L = value;
                                C1870860yfx.LJIIJ(this.f, (String) (value instanceof String ? value : null));
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                        case -230974677:
                            if (!key.equals("max_width") || !(!Intrinsics.areEqual(this.r, value))) {
                                break;
                            } else {
                                this.r = value;
                                C1870860yfx.LJIILIIL(this.f, getTemplateContext().getTemplateDisplayMetrics(), value);
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                            break;
                        case -199136998:
                            if (!key.equals("background_position") || !(!Intrinsics.areEqual(this.F, value))) {
                                break;
                            } else {
                                this.F = value;
                                ensureBgDrawable$slice_render_release().LJIIIZ((String) (value instanceof String ? value : null));
                                break;
                            }
                            break;
                        case -115006108:
                            if (!key.equals("aspect_ratio") || !(!Intrinsics.areEqual(this.L0, value))) {
                                break;
                            } else {
                                this.L0 = value;
                                setAspectRatio$slice_render_release(C0DZ4.LIZJ(0.0f, value));
                                break;
                            }
                        case -29095665:
                            if (!key.equals("flex_shrink") || !(!Intrinsics.areEqual(this.I, value))) {
                                break;
                            } else {
                                this.I = value;
                                this.f.setFlexShrink(C0DZ4.LIZJ(0.0f, value));
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                        case 115029:
                            if (!key.equals("top") || !(!Intrinsics.areEqual(this.S, value))) {
                                break;
                            } else {
                                this.S = value;
                                C1870860yfx.LJIILL(this.f, getTemplateContext().getTemplateDisplayMetrics(), YogaEdge.TOP, value);
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                        case 3317767:
                            if (!key.equals("left") || !(!Intrinsics.areEqual(this.R, value))) {
                                break;
                            } else {
                                this.R = value;
                                C1870860yfx.LJIILL(this.f, getTemplateContext().getTemplateDisplayMetrics(), YogaEdge.LEFT, value);
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                            break;
                        case 108511772:
                            if (!key.equals("right") || !(!Intrinsics.areEqual(this.T, value))) {
                                break;
                            } else {
                                this.T = value;
                                C1870860yfx.LJIILL(this.f, getTemplateContext().getTemplateDisplayMetrics(), YogaEdge.RIGHT, value);
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                            break;
                        case 109250890:
                            if (!key.equals("scale") || !(!Intrinsics.areEqual(this.f5344Y, value))) {
                                break;
                            } else {
                                this.f5344Y = value;
                                List list2 = (List) (value instanceof List ? value : null);
                                setScale$slice_render_release(SlcCssParser.LIZLLL(list2), SlcCssParser.LJ(1.0f, list2));
                                break;
                            }
                            break;
                        case 113126854:
                            if (!key.equals("width") || !(!Intrinsics.areEqual(this.p, value))) {
                                break;
                            } else {
                                this.p = value;
                                SlcViewExtensionsKt.LJIILJJIL(this, value);
                                break;
                            }
                        case 529642498:
                            if (!key.equals("overflow") || !(!Intrinsics.areEqual(this.y, value))) {
                                break;
                            } else {
                                this.y = value;
                                this.A4 = true;
                                z3 = true;
                                break;
                            }
                        case 541503897:
                            if (!key.equals("min_width") || !(!Intrinsics.areEqual(this.f5346t, value))) {
                                break;
                            } else {
                                this.f5346t = value;
                                C1870860yfx.LJIILJJIL(this.f, getTemplateContext().getTemplateDisplayMetrics(), value);
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                            break;
                        case 747804969:
                            if (!key.equals("position") || !(!Intrinsics.areEqual(this.Q, value))) {
                                break;
                            } else {
                                this.Q = value;
                                C1870860yfx.LJIILLIIL(this.f, (String) (value instanceof String ? value : null));
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                            break;
                        case 996724834:
                            if (!key.equals("max_height") || !(!Intrinsics.areEqual(this.s, value))) {
                                break;
                            } else {
                                this.s = value;
                                C1870860yfx.LJIIL(this.f, getTemplateContext().getTemplateDisplayMetrics(), value);
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                            break;
                        case 1052832078:
                            if (!key.equals("translate") || !(!Intrinsics.areEqual(this.f5343X, value))) {
                                break;
                            } else {
                                this.f5343X = value;
                                if (!(value instanceof List)) {
                                    value = null;
                                }
                                List list3 = (List) value;
                                if (list3 == null || (size = list3.size()) <= 0) {
                                    c0dz5LIZJ = null;
                                } else {
                                    c0dz5LIZJ = SlcCssParser.LIZJ(getTemplateContext(), list3 != null ? CollectionsKt___CollectionsKt.getOrNull(list3, 0) : null);
                                    if (size > 1) {
                                        c0dz5LIZJ2 = SlcCssParser.LIZJ(getTemplateContext(), list3 != null ? CollectionsKt___CollectionsKt.getOrNull(list3, 1) : null);
                                    }
                                }
                                LJIILJJIL(c0dz5LIZJ, c0dz5LIZJ2);
                                break;
                            }
                            break;
                        case 1088020803:
                            if (!key.equals("transition_timing_function") || !(!Intrinsics.areEqual(this.b1, value))) {
                                break;
                            } else {
                                this.b1 = value;
                                if (value != null) {
                                    if (value instanceof List) {
                                        listListOf = C0DZ4.LJIILLIIL(value);
                                    } else {
                                        listListOf = CollectionsKt__CollectionsJVMKt.listOf(value.toString());
                                    }
                                }
                                setTransitionTimingFunction$slice_render_release(listListOf);
                                break;
                            }
                        case 1313099890:
                            if (!key.equals("background_size") || !(!Intrinsics.areEqual(this.G, value))) {
                                break;
                            } else {
                                this.G = value;
                                ensureBgDrawable$slice_render_release().LJIIJ(templateDisplayMetrics, (String) (value instanceof String ? value : null));
                                break;
                            }
                        case 1363260874:
                            if (!key.equals("justify_content") || !(!Intrinsics.areEqual(this.f5342O, value))) {
                                break;
                            } else {
                                this.f5342O = value;
                                setSlcJustifyContent$slice_render_release((String) (value instanceof String ? value : null));
                                break;
                            }
                            break;
                        case 1368627320:
                            if (!key.equals("flex_basis") || !(!Intrinsics.areEqual(this.K, value))) {
                                break;
                            } else {
                                this.K = value;
                                C1870860yfx.LJIIIZ(this.f, getTemplateContext().getTemplateDisplayMetrics(), value);
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                        case 1406540266:
                            if (!key.equals("bg_gradient") || !(!Intrinsics.areEqual(this.E, value))) {
                                break;
                            } else {
                                this.E = value;
                                BgGradientInputInfo bgGradientInputInfoConvertGradientData = SlcCssParser.convertGradientData((Map) (value instanceof Map ? value : null));
                                C1895570zJo c1895570zJoEnsureBgDrawable$slice_render_release3 = ensureBgDrawable$slice_render_release();
                                c1895570zJoEnsureBgDrawable$slice_render_release3.LJFF = bgGradientInputInfoConvertGradientData;
                                c1895570zJoEnsureBgDrawable$slice_render_release3.LJIILIIL();
                                c1895570zJoEnsureBgDrawable$slice_render_release3.invalidateSelf();
                                break;
                            }
                            break;
                        case 1507808255:
                            if (!key.equals("shadow_spread_radius") || !(!Intrinsics.areEqual(this.H1, value))) {
                                break;
                            } else {
                                this.H1 = value;
                                C1895570zJo c1895570zJoEnsureBgDrawable$slice_render_release4 = ensureBgDrawable$slice_render_release();
                                Float fLJ3 = C0DZ4.LJ(value);
                                c1895570zJoEnsureBgDrawable$slice_render_release4.LJIIZILJ(fLJ3 != null ? SlcDimensExtensionsKt.slcDpFloat(fLJ3, getTemplateContext().getTemplateDisplayMetrics()) : 0.0f);
                                break;
                            }
                        case 1671764162:
                            if (!key.equals("display") || !(!Intrinsics.areEqual(this.n, value))) {
                                break;
                            } else {
                                this.n = value;
                                z = true;
                                break;
                            }
                        case 1723544976:
                            if (!key.equals("border_color") || !(!Intrinsics.areEqual(this.B, value))) {
                                break;
                            } else {
                                this.B = value;
                                Object obj2 = value instanceof String ? value : null;
                                C1895570zJo c1895570zJoEnsureBgDrawable$slice_render_release5 = ensureBgDrawable$slice_render_release();
                                Integer numLJI2 = C0DZ4.LJI((String) obj2);
                                c1895570zJoEnsureBgDrawable$slice_render_release5.LJIIL(numLJI2 != null ? numLJI2.intValue() : 0);
                                break;
                            }
                        case 1738482654:
                            if (!key.equals("border_style") || !(!Intrinsics.areEqual(this.D, value))) {
                                break;
                            } else {
                                this.D = value;
                                SlcViewExtensionsKt.LJIIIZ(this, templateDisplayMetrics, (String) (value instanceof String ? value : null));
                                break;
                            }
                            break;
                        case 1741829107:
                            if (!key.equals("border_width") || !(!Intrinsics.areEqual(this.C, value))) {
                                break;
                            } else {
                                this.C = value;
                                float fSlcDpFloat2 = SlcDimensExtensionsKt.slcDpFloat(Float.valueOf(C0DZ4.LIZJ(0.0f, value)), templateDisplayMetrics);
                                C1895570zJo c1895570zJoEnsureBgDrawable$slice_render_release6 = ensureBgDrawable$slice_render_release();
                                C1895560zJn c1895560zJnLIZIZ = c1895570zJoEnsureBgDrawable$slice_render_release6.LIZIZ();
                                c1895560zJnLIZIZ.LJIIIZ = fSlcDpFloat2;
                                c1895570zJoEnsureBgDrawable$slice_render_release6.LJFF().setStrokeWidth(fSlcDpFloat2);
                                if (!c1895570zJoEnsureBgDrawable$slice_render_release6.getBounds().isEmpty()) {
                                    c1895560zJnLIZIZ.LJIJI = true;
                                }
                                c1895570zJoEnsureBgDrawable$slice_render_release6.invalidateSelf();
                                z2 = true;
                                break;
                            }
                        case 1885163890:
                            if (!key.equals("animation_timing_function") || !(!Intrinsics.areEqual(getAnimationTimingFunction$slice_render_release(), value))) {
                                break;
                            } else {
                                setAnimationTimingFunction$slice_render_release((String) (value instanceof String ? value : null));
                                break;
                            }
                            break;
                        case 1919711204:
                            if (!key.equals("animation_fill_mode") || !(!Intrinsics.areEqual(getAnimationFillMode$slice_render_release(), value))) {
                                break;
                            } else {
                                setAnimationFillMode$slice_render_release((String) (value instanceof String ? value : null));
                                break;
                            }
                        case 1941332754:
                            if (!key.equals("visibility") || !(!Intrinsics.areEqual(this.f5345m, value))) {
                                break;
                            } else {
                                this.f5345m = value;
                                z = true;
                                break;
                            }
                        case 1956617535:
                            if (!key.equals("align_content") || !(!Intrinsics.areEqual(this.M, value))) {
                                break;
                            } else {
                                this.M = value;
                                C1870860yfx.LJIIIIZZ(this.f, (String) (value instanceof String ? value : null));
                                SlcViewExtensionsKt.LJII(this);
                                break;
                            }
                        case 1985451019:
                            if (!key.equals("shadow_offset_x") || !(!Intrinsics.areEqual(this.x1, value))) {
                                break;
                            } else {
                                this.x1 = value;
                                C1895570zJo c1895570zJoEnsureBgDrawable$slice_render_release7 = ensureBgDrawable$slice_render_release();
                                Float fLJ4 = C0DZ4.LJ(value);
                                c1895570zJoEnsureBgDrawable$slice_render_release7.LJIILL(fLJ4 != null ? SlcDimensExtensionsKt.slcDpFloat(fLJ4, getTemplateContext().getTemplateDisplayMetrics()) : 0.0f);
                                break;
                            }
                            break;
                        case 1985451020:
                            if (!key.equals("shadow_offset_y") || !(!Intrinsics.areEqual(this.y1, value))) {
                                break;
                            } else {
                                this.y1 = value;
                                C1895570zJo c1895570zJoEnsureBgDrawable$slice_render_release8 = ensureBgDrawable$slice_render_release();
                                Float fLJ5 = C0DZ4.LJ(value);
                                c1895570zJoEnsureBgDrawable$slice_render_release8.LJIILLIIL(fLJ5 != null ? SlcDimensExtensionsKt.slcDpFloat(fLJ5, getTemplateContext().getTemplateDisplayMetrics()) : 0.0f);
                                break;
                            }
                        case 2018888198:
                            if (!key.equals("align_items") || !(!Intrinsics.areEqual(this.N, value))) {
                                break;
                            } else {
                                this.N = value;
                                setSlcAlignItems$slice_render_release((String) (value instanceof String ? value : null));
                                break;
                            }
                        case 2073200772:
                            if (!key.equals("animation_direction") || !(!Intrinsics.areEqual(getAnimationDirection$slice_render_release(), value))) {
                                break;
                            } else {
                                setAnimationDirection$slice_render_release((String) (value instanceof String ? value : null));
                                break;
                            }
                    }
                } else {
                    if (z) {
                        LJIILL();
                    }
                    if (z2) {
                        Object obj3 = this.w;
                        if (!(obj3 instanceof List)) {
                            obj3 = null;
                        }
                        setSlcPaddingAndBorder$slice_render_release((List) obj3, C0DZ4.LIZJ(0.0f, this.C));
                    }
                    if (z3) {
                        Object obj4 = this.x;
                        List<?> list4 = (List) (obj4 instanceof List ? obj4 : null);
                        String strLJIILL = C0DZ4.LJIILL(this.y);
                        float alpha = view.getAlpha();
                        setSlcRadius$slice_render_release(list4, !(strLJIILL != null && "visible".equals(strLJIILL)));
                        if (this.A4) {
                            LJIIL(strLJIILL, alpha < 1.0f);
                        }
                    }
                }
            }
        }
        onUpdateStyle(map);
    }

    public String LJFF() {
        return LJ();
    }

    public final Context getContext() {
        return this.a.getContext();
    }

    public final float getSlcRotateCache$slice_render_release() {
        return C0DZ4.LIZJ(0.0f, this.Z);
    }

    public YogaNode onCreateYogaNode() {
        return C1870860yfx.LJ(this, true);
    }

    public View onGetMeasureView() {
        return getView();
    }

    private final SlcAnimationHelper getAnimationHelper() {
        SlcAnimationHelper slcAnimationHelper = this.v4;
        if (slcAnimationHelper == null) {
            SlcAnimationHelper slcAnimationHelper2 = new SlcAnimationHelper(this);
            this.v4 = slcAnimationHelper2;
            return slcAnimationHelper2;
        }
        return slcAnimationHelper;
    }

    public final void doAnimationOnDetach() {
        if (this.n4 != null) {
            getAnimationHelper().LIZ(true);
        }
    }

    public final C1895570zJo ensureBgDrawable$slice_render_release() {
        C1895570zJo c1895570zJo = this.g;
        if (c1895570zJo == null) {
            C1895570zJo c1895570zJo2 = new C1895570zJo();
            this.g = c1895570zJo2;
            this.h = true;
            return c1895570zJo2;
        }
        return c1895570zJo;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager
    public final Map<String, Object> getDataCtx() {
        Map<String, ? extends Object> map = this.b;
        if (map == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return map;
    }

    public final int getLayoutHeight() {
        return Math.round(this.f.getLayoutHeight());
    }

    public final int getLayoutWidth() {
        return Math.round(this.f.getLayoutWidth());
    }

    public final int getLayoutX() {
        return Math.round(this.f.getLayoutX());
    }

    public final int getLayoutY() {
        return Math.round(this.f.getLayoutY());
    }

    public final SlcRenderContext getRenderContext() {
        return getTemplateContext().getRenderContext();
    }

    public final float getSlcOpacityCache$slice_render_release() {
        return C0DZ4.LIZJ(1.0f, this.V);
    }

    public final List<?> getSlcScaleCache$slice_render_release() {
        Object obj = this.f5344Y;
        if (!(obj instanceof List)) {
            obj = null;
        }
        return (List) obj;
    }

    public final C1895640zJv getTransitionHelper() {
        C1895640zJv c1895640zJv = this.l4;
        if (c1895640zJv == null) {
            C1895640zJv c1895640zJv2 = new C1895640zJv(this);
            this.l4 = c1895640zJv2;
            return c1895640zJv2;
        }
        return c1895640zJv;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager
    public final VType getView() {
        VType vtype = this.F4;
        if (vtype == null) {
            VType vtype2 = (VType) createView(getContext());
            this.F4 = vtype2;
            return vtype2;
        }
        return vtype;
    }

    public final String LIZLLL() {
        String uniqueNodeId = this.a.getUniqueNodeId();
        String key = getKey();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uniqueNodeId);
        sb.append('_');
        sb.append(key);
        return StringBuilderCache.release(sb);
    }

    public String LJ() {
        if (!this.l) {
            LIZJ();
        }
        String strLJIILL = C0DZ4.LJIILL(this.k);
        if (strLJIILL == null) {
            return "";
        }
        return strLJIILL;
    }

    public final Boolean LJIIJ() {
        if (!this.l) {
            LIZJ();
        }
        Object obj = this.j;
        if (obj == null) {
            return null;
        }
        return Boolean.valueOf(C0DZ4.LIZ(obj));
    }

    public final void LJIIJJI() {
        if (Build.VERSION.SDK_INT >= 28) {
            getView().resetPivot();
        } else {
            C0DZ5 c0dz5 = new C0DZ5(50.0f, 2);
            LJIILIIL(c0dz5, c0dz5);
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager
    public final String getKey() {
        Object obj;
        Map<String, ? extends Object> map = this.c;
        if (map != null) {
            obj = map.get("slice_key");
        } else {
            obj = null;
        }
        return C0DZ4.LJIILL(obj);
    }

    public final boolean isHidden() {
        Object obj;
        if (!this.o || ((obj = this.n) != null && "none".equals(obj))) {
            return true;
        }
        return false;
    }

    public final void unregisterExposure() {
        if (this.x2) {
            this.x2 = false;
            this.a.getExposureMgr$slice_render_release().LIZ.remove(this);
        }
    }

    public final void applyPendingAnimProps() {
        Map<String, Object> map = this.k4;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                applyPendingAnimProp$slice_render_release(entry.getKey(), entry.getValue());
            }
        }
    }

    public final void doAnimationOnAttach() {
        String str;
        if (!isHidden() && (str = this.n4) != null && !(!getAnimationHelper().LIZ.isEmpty())) {
            if (Intrinsics.areEqual(this.t4, "infinite")) {
                getAnimationHelper().LIZLLL(str);
            } else {
                getAnimationHelper().LIZIZ(str);
            }
        }
    }

    public final void LIZJ() {
        Map<String, String> map;
        SlcBindInfo slcBindInfo;
        SlcElement element = getElement();
        if (element != null && (slcBindInfo = element.bindInfo) != null) {
            map = slcBindInfo.LJIIJJI;
        } else {
            map = null;
        }
        if (map != null && !map.isEmpty()) {
            Map<String, ? extends Object> dataCtx = getDataCtx();
            String str = map.get("aria_hidden");
            if (str != null) {
                SlcTemplateContext slcTemplateContext = this.a;
                this.j = slcTemplateContext.getRenderContext().getExprContext().evaluate(str, dataCtx, slcTemplateContext.exprFailCallback);
            }
            String str2 = map.get("aria_label");
            if (str2 != null) {
                SlcTemplateContext slcTemplateContext2 = this.a;
                this.k = slcTemplateContext2.getRenderContext().getExprContext().evaluate(str2, dataCtx, slcTemplateContext2.exprFailCallback);
            }
            String str3 = map.get("role");
            if (str3 != null) {
                SlcTemplateContext slcTemplateContext3 = this.a;
                this.i = slcTemplateContext3.getRenderContext().getExprContext().evaluate(str3, dataCtx, slcTemplateContext3.exprFailCallback);
            }
        }
        this.l = true;
    }

    public final boolean LJII() {
        IAction iAction;
        if (!Intrinsics.areEqual(LJIIJ(), Boolean.FALSE)) {
            if (!Intrinsics.areEqual(LJIIJ(), Boolean.TRUE)) {
                if ((this.C2 == null || !(!this.a.getEvalAction(r2, null, null).getDisable())) && (((iAction = this.G2) == null || !(!this.a.getEvalAction(iAction, null, null).getDisable())) && LJ().length() <= 0)) {
                    return false;
                }
            } else {
                return false;
            }
        }
        return true;
    }

    public final void LJIILL() {
        int i;
        if (isHidden()) {
            getView().setVisibility(8);
            this.f.setDisplay(YogaDisplay.NONE);
            return;
        }
        Object obj = this.f5345m;
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null && str.hashCode() == -1217487446 && str.equals("hidden")) {
            i = 4;
        } else {
            i = 0;
        }
        this.f.setDisplay(YogaDisplay.FLEX);
        getView().setVisibility(i);
    }

    public final void dispatchDetachFromParent$slice_render_release() {
        this.p2 = false;
        this.d = null;
        unregisterExposure();
        WeakHashMap<View, SlcTouchDelegateHelper> weakHashMap = this.V2;
        if (weakHashMap != null && !weakHashMap.isEmpty()) {
            Iterator<Map.Entry<View, SlcTouchDelegateHelper>> it = weakHashMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().LIZIZ();
            }
            weakHashMap.clear();
        }
        this.D4 = 0;
        SlcDebug.LIZ(!getView().isAttachedToWindow(), null, null);
    }

    public final void doBindExposure() {
        List<IAction> actions;
        if (this.y2 != null && !isHidden()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            IAction iActionAsSlcAction = IActionKt.asSlcAction(this.y2);
            if (iActionAsSlcAction != null && (actions = iActionAsSlcAction.getActions()) != null && !actions.isEmpty()) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(actions, 10));
                Iterator<T> it = actions.iterator();
                while (it.hasNext()) {
                    arrayList.add(this.a.getEvalAction((IAction) it.next(), this.b, null));
                }
                this.P2 = arrayList;
                if (!this.x2) {
                    registerExposure();
                }
            } else {
                unregisterExposure();
                this.P2 = null;
            }
            long jElapsedRealtime2 = (SystemClock.elapsedRealtime() - jElapsedRealtime) + 0;
            if (jElapsedRealtime2 > 0) {
                this.a._perfManager.LIZIZ.LJFF += jElapsedRealtime2;
                return;
            }
            return;
        }
        if (this.x2) {
            unregisterExposure();
        }
        this.P2 = null;
    }

    public final void registerExposure() {
        boolean z;
        if (!this.x2) {
            SlcTemplateExposureMgr exposureMgr$slice_render_release = this.a.getExposureMgr$slice_render_release();
            exposureMgr$slice_render_release.getClass();
            SlcTemplateContext templateContext = getTemplateContext();
            String uniqueNodeId = templateContext.getUniqueNodeId();
            boolean z2 = false;
            if (uniqueNodeId != null && uniqueNodeId.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("模版:");
                sb.append(templateContext.getTemplateName());
                sb.append(",带有精准曝光需要bindData传入uniqueNodeId");
                C1896230zKs.LIZ(new C1896230zKs("PARAMS_INVALID", "exposure_missing_params", StringBuilderCache.release(sb), null, null, null, 56), templateContext, null, false, 6);
            } else {
                String key = getKey();
                if (key != null && key.length() != 0) {
                    if (!exposureMgr$slice_render_release.LIZ.contains(this)) {
                        exposureMgr$slice_render_release.LIZ.add(this);
                    }
                    z2 = true;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("模版:");
                    sb2.append(templateContext.getTemplateName());
                    sb2.append(",带有精准曝光的element需要配置slice-key");
                    C1896230zKs.LIZ(new C1896230zKs("PARAMS_INVALID", "exposure_missing_params", StringBuilderCache.release(sb2), null, null, null, 56), templateContext, null, false, 6);
                }
            }
            this.x2 = z2;
        }
    }

    private final void setAttr(Map<String, ? extends Object> map) {
        this.c = map;
    }

    private final void setDataCtx(Map<String, ? extends Object> map) {
        this.b = map;
    }

    public void resetTemplateContext(SlcTemplateContext slcTemplateContext) {
        this.a = slcTemplateContext;
    }

    public final void setAnimationDelay$slice_render_release(float f) {
        this.q4 = f;
    }

    public final void setAnimationDirection$slice_render_release(String str) {
        this.r4 = str;
    }

    public final void setAnimationDuration$slice_render_release(float f) {
        this.p4 = f;
    }

    public final void setAnimationFillMode$slice_render_release(String str) {
        this.u4 = str;
    }

    public final void setAnimationIterationCount$slice_render_release(Object obj) {
        this.t4 = obj;
    }

    public final void setAnimationTimingFunction$slice_render_release(String str) {
        this.s4 = str;
    }

    public final void setAutoBindExposure(boolean z) {
        this.v2 = z;
    }

    public final void setDisableBindDataOnce(boolean z) {
        this.z4 = z;
    }

    public final void setEnableAfterBindData(boolean z) {
        this.y4 = z;
    }

    public final void setEnableBeforeBindData(boolean z) {
        this.x4 = z;
    }

    public final void setEnableMeasureOnLayout(boolean z) {
        this.w4 = z;
    }

    public final void setParent$slice_render_release(BaseSlcViewGroupManager<?> baseSlcViewGroupManager) {
        this.d = baseSlcViewGroupManager;
    }

    public final void setTransitionDelay$slice_render_release(List<Float> list) {
        this.V3 = list;
    }

    public final void setTransitionDuration$slice_render_release(List<Float> list) {
        this.P3 = list;
    }

    public final void setTransitionProps$slice_render_release(List<String> list) {
        this.H3 = list;
    }

    public final void setTransitionTimingFunction$slice_render_release(List<String> list) {
        this.b4 = list;
    }

    private final VType createView(Context context) {
        VType vtype = (VType) onCreateView(context);
        onAfterCreateView(vtype);
        return vtype;
    }

    public final void setRotate$slice_render_release(float f) {
        getView().setRotation(f);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager
    public final Object LIZ(String str) {
        Map<String, ? extends Object> map = this.c;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public C1885230z38 LIZIZ(MotionEvent motionEvent) {
        if (LJII()) {
            return new C1885230z38(this, false);
        }
        return null;
    }

    public final Object getAction$slice_render_release(String str) {
        Map<String, ? extends Object> map = this.H2;
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public void setSlcAlignItems$slice_render_release(String str) {
        this.f.setAlignItems(C1870860yfx.LJFF(str, YogaAlign.STRETCH));
        SlcViewExtensionsKt.LJII(this);
    }

    public final void setVisible(boolean z) {
        if (this.o != z) {
            this.o = z;
            LJIILL();
        }
    }

    public BaseSlcViewManager(SlcTemplateContext slcTemplateContext) {
        this.a = slcTemplateContext;
    }

    private final void updateActiveStyle(Map<String, ? extends Object> map) {
        if (!map.isEmpty() && (!Intrinsics.areEqual(this.v1, map))) {
            this.v1 = map;
            onUpdateActiveStyle(map);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseSlcViewManager<?> findViewManagerBySliceKey$slice_render_release(String str) {
        String key = getKey();
        if (key != null) {
            if (str != null) {
                if (str.equals(key)) {
                    return this;
                }
                return null;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.Object");
        }
        return null;
    }

    public final float genTranslateX$slice_render_release(C0DZ5 c0dz5) {
        if (c0dz5 == null) {
            return 0.0f;
        }
        int i = c0dz5.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                return 0.0f;
            }
            return getView().getWidth() * (c0dz5.LIZ / 100);
        }
        return c0dz5.LIZ;
    }

    public final float genTranslateY$slice_render_release(C0DZ5 c0dz5) {
        if (c0dz5 == null) {
            return 0.0f;
        }
        int i = c0dz5.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                return 0.0f;
            }
            return getView().getHeight() * (c0dz5.LIZ / 100);
        }
        return c0dz5.LIZ;
    }

    public void setAspectRatio$slice_render_release(float f) {
        if (f <= 0) {
            f = FloatCompanionObject.INSTANCE.getNaN();
        }
        this.f.setAspectRatio(f);
        SlcViewExtensionsKt.LJII(this);
    }

    private final void updateAction(Map<String, ? extends Object> map) {
        this.H2 = map;
        if (map.isEmpty()) {
            return;
        }
        this.y2 = map.get("on_exposure");
        if (getTemplateContext().getRenderContext().getEnableTouchEvent() && (map.get("on_touchdown") != null || map.get("on_touchup") != null)) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getView(), new ATListenerS643S0100000_37(this, 0));
        }
        onUpdateAction(map);
    }

    public final float genTransformOriginX(C0DZ5 c0dz5) {
        int i = c0dz5.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                return (getView().getWidth() * 1.0f) / 2;
            }
            return (c0dz5.LIZ / 100) * getView().getWidth();
        }
        return c0dz5.LIZ;
    }

    public final float genTransformOriginY(C0DZ5 c0dz5) {
        int i = c0dz5.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                return (getView().getHeight() * 1.0f) / 2;
            }
            return (c0dz5.LIZ / 100) * getView().getHeight();
        }
        return c0dz5.LIZ;
    }

    public final int genHeight$slice_render_release(C0DZ5 c0dz5) {
        if (c0dz5 != null) {
            int i = c0dz5.LIZIZ;
            if (i != 1) {
                if (i != 2) {
                    return getView().getHeight();
                }
                Object parent = getView().getParent();
                if (!(parent instanceof View)) {
                    parent = null;
                }
                if (((View) parent) != null) {
                    return Math.round((c0dz5.LIZ / 100) * r2.getHeight());
                }
                return getView().getHeight();
            }
            return Math.round(c0dz5.LIZ);
        }
        return getView().getHeight();
    }

    public final int genWidth$slice_render_release(C0DZ5 c0dz5) {
        if (c0dz5 != null) {
            int i = c0dz5.LIZIZ;
            if (i != 1) {
                if (i != 2) {
                    return getView().getWidth();
                }
                Object parent = getView().getParent();
                if (!(parent instanceof View)) {
                    parent = null;
                }
                if (((View) parent) != null) {
                    return Math.round((c0dz5.LIZ / 100) * r2.getWidth());
                }
                return getView().getWidth();
            }
            return Math.round(c0dz5.LIZ);
        }
        return getView().getWidth();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setSlcJustifyContent$slice_render_release(java.lang.String r3) {
        /*
            r2 = this;
            com.facebook.yoga.YogaNode r1 = r2.f
            if (r3 == 0) goto Lb
            int r0 = r3.hashCode()
            switch(r0) {
                case -1364013995: goto L14;
                case -46581362: goto L1f;
                case 441309761: goto L2a;
                case 1742952711: goto L35;
                case 1937124468: goto L40;
                case 2055030478: goto L4b;
                default: goto Lb;
            }
        Lb:
            com.facebook.yoga.YogaJustify r0 = com.facebook.yoga.YogaJustify.FLEX_START
        Ld:
            r1.setJustifyContent(r0)
            com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt.LJII(r2)
            return
        L14:
            java.lang.String r0 = "center"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            com.facebook.yoga.YogaJustify r0 = com.facebook.yoga.YogaJustify.CENTER
            goto Ld
        L1f:
            java.lang.String r0 = "flex-start"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            com.facebook.yoga.YogaJustify r0 = com.facebook.yoga.YogaJustify.FLEX_START
            goto Ld
        L2a:
            java.lang.String r0 = "space-between"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            com.facebook.yoga.YogaJustify r0 = com.facebook.yoga.YogaJustify.SPACE_BETWEEN
            goto Ld
        L35:
            java.lang.String r0 = "flex-end"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            com.facebook.yoga.YogaJustify r0 = com.facebook.yoga.YogaJustify.FLEX_END
            goto Ld
        L40:
            java.lang.String r0 = "space-around"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            com.facebook.yoga.YogaJustify r0 = com.facebook.yoga.YogaJustify.SPACE_AROUND
            goto Ld
        L4b:
            java.lang.String r0 = "space-evenly"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            com.facebook.yoga.YogaJustify r0 = com.facebook.yoga.YogaJustify.SPACE_EVENLY
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager.setSlcJustifyContent$slice_render_release(java.lang.String):void");
    }

    public void dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent != null && this.B4) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked != 1 && actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked != 6) {
                            return;
                        }
                    }
                }
                if (this.D4 == 0) {
                    return;
                }
                ArrayList<Integer> arrayList = this.E4;
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.E4 = arrayList;
                }
                if (!arrayList.remove(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())))) {
                    return;
                }
                ArrayList<Integer> arrayList2 = this.E4;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>(1);
                    this.E4 = arrayList2;
                }
                if (!arrayList2.isEmpty()) {
                    return;
                }
                this.D4 = 0;
                doActiveStyle(false);
                return;
            }
            ArrayList<Integer> arrayList3 = this.E4;
            if (arrayList3 == null) {
                arrayList3 = new ArrayList<>(1);
                this.E4 = arrayList3;
            }
            arrayList3.add(Integer.valueOf(motionEvent.getPointerId(motionEvent.getActionIndex())));
            if (this.D4 != 0) {
                return;
            }
            long jLJIIJ = C0DZ4.LJIIJ(0L, this.C4);
            if (jLJIIJ > 0) {
                this.D4 = 1;
                SlcOsUtils.LIZ.postDelayed(new RunnableC359420DwH(new ALambdaS868S0100000_37(this, 10)), jLJIIJ);
            } else {
                this.D4 = 2;
                doActiveStyle(true);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void doActiveStyle(boolean z) {
        float fFloatValue;
        Map<String, ? extends Object> map = this.v1;
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    Object obj = null;
                    switch (key.hashCode()) {
                        case -1391253303:
                            if (key.equals("bg_img")) {
                                if (!z) {
                                    value = this.A;
                                }
                                if (value instanceof String) {
                                    obj = value;
                                }
                                SlcViewExtensionsKt.LJIILL(ensureBgDrawable$slice_render_release(), (String) obj);
                                break;
                            } else {
                                break;
                            }
                        case -1267206133:
                            if (key.equals("opacity")) {
                                if (!z) {
                                    value = this.V;
                                }
                                View view = getView();
                                Float fLJ = C0DZ4.LJ(value);
                                if (fLJ != null) {
                                    fFloatValue = fLJ.floatValue();
                                } else {
                                    fFloatValue = 1.0f;
                                }
                                view.setAlpha(fFloatValue);
                                break;
                            } else {
                                break;
                            }
                        case -1265068311:
                            if (key.equals("bg_color")) {
                                if (!z) {
                                    value = this.z;
                                }
                                if (value instanceof String) {
                                    obj = value;
                                }
                                ensureBgDrawable$slice_render_release().LJIIIIZZ((String) obj);
                                break;
                            } else {
                                break;
                            }
                        case 1406540266:
                            if (key.equals("bg_gradient")) {
                                if (!z) {
                                    value = this.E;
                                }
                                if (value instanceof Map) {
                                    obj = value;
                                }
                                BgGradientInputInfo bgGradientInputInfoConvertGradientData = SlcCssParser.convertGradientData((Map) obj);
                                C1895570zJo c1895570zJoEnsureBgDrawable$slice_render_release = ensureBgDrawable$slice_render_release();
                                c1895570zJoEnsureBgDrawable$slice_render_release.LJFF = bgGradientInputInfoConvertGradientData;
                                c1895570zJoEnsureBgDrawable$slice_render_release.LJIILIIL();
                                c1895570zJoEnsureBgDrawable$slice_render_release.invalidateSelf();
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        }
    }

    public final void initView$slice_render_release(SlcElement slcElement) {
        Map<String, Object> mapEmptyMap;
        Map<String, IAction> mapEmptyMap2;
        Map<String, Object> mapEmptyMap3;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        Map<String, String> map4;
        if (slcElement == null) {
            return;
        }
        this.e = slcElement;
        if (this.p2) {
            return;
        }
        this.p2 = true;
        IAction clickAction = slcElement.getClickAction();
        if (clickAction != null) {
            this.C2 = clickAction;
            SlcViewExtensionsKt.LJIIJ(this, clickAction);
        }
        IAction longClickAction = slcElement.getLongClickAction();
        if (longClickAction != null) {
            this.G2 = longClickAction;
            SlcViewExtensionsKt.LJIIL(this, longClickAction);
        }
        if (getView().getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), new ViewGroup.MarginLayoutParams(-2, -2));
        }
        BaseSlcViewGroupManager<?> baseSlcViewGroupManager = this.d;
        if (baseSlcViewGroupManager != null) {
            baseSlcViewGroupManager.LJIJI(this);
        }
        SlcBindInfo slcBindInfo = slcElement.bindInfo;
        Map<String, Object> style = null;
        if (slcBindInfo == null || (map4 = slcBindInfo.LIZIZ) == null || map4.isEmpty() || this.a.isPreloading) {
            ISlcElement iSlcElement = this.e;
            if (iSlcElement != null) {
                style = iSlcElement.getStyle();
            }
            updateStyle(style);
            this.u2 = true;
        }
        if (slcBindInfo == null || (map3 = slcBindInfo.LIZJ) == null || map3.isEmpty()) {
            ISlcElement iSlcElement2 = this.e;
            if (iSlcElement2 == null || (mapEmptyMap = iSlcElement2.getActiveStyle()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            updateActiveStyle(mapEmptyMap);
        }
        if (slcBindInfo == null || (map2 = slcBindInfo.LJI) == null || map2.isEmpty()) {
            SlcElement slcElement2 = this.e;
            if (slcElement2 == null || (mapEmptyMap2 = slcElement2.getAction()) == null) {
                mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            }
            updateAction(mapEmptyMap2);
        }
        if (slcBindInfo == null || (map = slcBindInfo.LIZ) == null || map.isEmpty()) {
            ISlcElement iSlcElement3 = this.e;
            if (iSlcElement3 == null || (mapEmptyMap3 = iSlcElement3.getAttr()) == null) {
                mapEmptyMap3 = MapsKt__MapsKt.emptyMap();
            }
            updateProp(mapEmptyMap3);
        }
        onAfterInitView(slcElement);
    }

    public void setSlcPadding(List<Float> list) {
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            if (size != 1) {
                if (size != 2) {
                    if (size != 3) {
                        int iSlcDp = SlcDimensExtensionsKt.slcDp(list.get(0), this.a.getTemplateDisplayMetrics());
                        int iSlcDp2 = SlcDimensExtensionsKt.slcDp(list.get(1), this.a.getTemplateDisplayMetrics());
                        int iSlcDp3 = SlcDimensExtensionsKt.slcDp(list.get(2), this.a.getTemplateDisplayMetrics());
                        getView().setPadding(SlcDimensExtensionsKt.slcDp(list.get(3), this.a.getTemplateDisplayMetrics()), iSlcDp, iSlcDp2, iSlcDp3);
                        return;
                    }
                    int iSlcDp4 = SlcDimensExtensionsKt.slcDp(list.get(0), this.a.getTemplateDisplayMetrics());
                    int iSlcDp5 = SlcDimensExtensionsKt.slcDp(list.get(1), this.a.getTemplateDisplayMetrics());
                    getView().setPadding(iSlcDp5, iSlcDp4, iSlcDp5, SlcDimensExtensionsKt.slcDp(list.get(2), this.a.getTemplateDisplayMetrics()));
                    return;
                }
                int iSlcDp6 = SlcDimensExtensionsKt.slcDp(list.get(0), this.a.getTemplateDisplayMetrics());
                int iSlcDp7 = SlcDimensExtensionsKt.slcDp(list.get(1), this.a.getTemplateDisplayMetrics());
                getView().setPadding(iSlcDp7, iSlcDp6, iSlcDp7, iSlcDp6);
                return;
            }
            int iSlcDp8 = SlcDimensExtensionsKt.slcDp(list.get(0), this.a.getTemplateDisplayMetrics());
            getView().setPadding(iSlcDp8, iSlcDp8, iSlcDp8, iSlcDp8);
            return;
        }
        getView().setPadding(0, 0, 0, 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0zMP] */
    private final void updateProp(Map<String, ? extends Object> map) {
        setAttr(map);
        if (map.isEmpty()) {
            return;
        }
        if (!map.isEmpty()) {
            final boolean z = false;
            boolean z2 = false;
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                switch (key.hashCode()) {
                    case -1320463578:
                        if (!key.equals("hit_slop")) {
                            continue;
                        } else if (true ^ Intrinsics.areEqual((Object) null, value)) {
                            List<Float> listLIZLLL = C0DZ4.LIZLLL(value);
                            if (listLIZLLL == null) {
                                listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
                            }
                            this.T2 = listLIZLLL;
                        }
                    case -1197589088:
                        if (key.equals("aria_hidden") && (!Intrinsics.areEqual(this.j, value))) {
                            this.j = value;
                            break;
                        }
                        break;
                    case -450820034:
                        if (key.equals("aria_label") && (!Intrinsics.areEqual(this.k, value))) {
                            this.k = value;
                            break;
                        }
                        break;
                    case 3506294:
                        if (key.equals("role") && (!Intrinsics.areEqual(this.i, value))) {
                            this.i = value;
                            break;
                        }
                        break;
                    case 41213021:
                        if (!key.equals("check_virtual_click")) {
                            continue;
                        } else if (true ^ Intrinsics.areEqual(this.P1, value)) {
                            this.P1 = value;
                            if (C0DZ4.LIZ(value)) {
                                this.T1 = new ViewOnTouchListenerC325380CiT();
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getView(), this.T1);
                            } else {
                                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(getView(), null);
                            }
                        }
                    case 1640291426:
                        if (!key.equals("a11y_id")) {
                            continue;
                        } else if (true ^ Intrinsics.areEqual((Object) null, value)) {
                            View view = getView();
                            view.setId(C0DZ4.LJFF(value, -1));
                            SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager.updateProp()");
                        }
                    case 1999391600:
                        if (!key.equals("active_style_delay_time")) {
                            continue;
                        } else if (true ^ Intrinsics.areEqual(this.C4, value)) {
                            this.C4 = value;
                        }
                }
                z2 = true;
            }
            if (z2 && !SliceRender.INSTANCE.getEnableCustomA11yProcess$slice_render_release()) {
                if (C0DZ4.LIZ(this.j)) {
                    AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR.LIZ(getView(), false);
                } else {
                    AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR.LIZ(getView(), true);
                    getView().setContentDescription(C0DZ4.LJIILL(this.k));
                    final String strLIZIZ = AccessibilityManagerAccessibilityStateChangeListenerC1897200zMR.LIZIZ(C0DZ4.LJIILL(this.i));
                    if (strLIZIZ != null && strLIZIZ.length() != 0) {
                        View view2 = getView();
                        final ?? r1 = new InterfaceC1897190zMQ() { // from class: X.0zMP
                            @Override // X.InterfaceC1897190zMQ
                            public final void LIZ(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                                if (!z && accessibilityNodeInfoCompat != null) {
                                    accessibilityNodeInfoCompat.setClassName(strLIZIZ);
                                }
                            }
                        };
                        if (view2 != null) {
                            ViewCompat.setAccessibilityDelegate(view2, new AccessibilityDelegateCompat() { // from class: X.0zMO
                                @Override // androidx.core.view.AccessibilityDelegateCompat
                                public final void onInitializeAccessibilityNodeInfo(View view3, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                                    super.onInitializeAccessibilityNodeInfo(view3, accessibilityNodeInfoCompat);
                                    InterfaceC1897190zMQ interfaceC1897190zMQ = r1;
                                    if (interfaceC1897190zMQ != null) {
                                        interfaceC1897190zMQ.LIZ(accessibilityNodeInfoCompat);
                                    }
                                }
                            });
                        }
                    }
                }
            }
        }
        onUpdateProp(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c4  */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.0zK7] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindData(java.util.Map<java.lang.String, ? extends java.lang.Object> r20) {
        /*
            Method dump skipped, instructions count: 827
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager.bindData(java.util.Map):void");
    }

    public final void setScale$slice_render_release(float f, float f2) {
        getView().setScaleX(f);
        getView().setScaleY(f2);
    }

    public final boolean applyPendingAnimProp$slice_render_release(String str, Object obj) {
        C1895640zJv.LJ.getClass();
        InterfaceC1895710zK2 interfaceC1895710zK2 = C1895640zJv.LIZLLL.get(str);
        if (interfaceC1895710zK2 != null) {
            interfaceC1895710zK2.LIZ(this, obj);
            return true;
        }
        return false;
    }

    public final void doSetTranslate(C0DZ5 c0dz5, C0DZ5 c0dz52) {
        View view = getView();
        float fGenTranslateX$slice_render_release = genTranslateX$slice_render_release(c0dz5);
        float fGenTranslateY$slice_render_release = genTranslateY$slice_render_release(c0dz52);
        view.setTranslationX(fGenTranslateX$slice_render_release);
        view.setTranslationY(fGenTranslateY$slice_render_release);
    }

    public void setSlcRadius$slice_render_release(List<?> list, boolean z) {
        SlcViewExtensionsKt.LJIILLIIL(getView(), ensureBgDrawable$slice_render_release(), this.a.getTemplateDisplayMetrics(), list, z);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0zK3] */
    public final void LJIILIIL(final C0DZ5 c0dz5, final C0DZ5 c0dz52) {
        if (c0dz5.LIZIZ == 1 && c0dz52.LIZIZ == 1) {
            getView().setPivotX(c0dz5.LIZ);
            getView().setPivotY(c0dz52.LIZ);
            return;
        }
        final View view = getView();
        ?? r0 = new Runnable() { // from class: X.0zK3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setPivotX(this.a.genTransformOriginX(c0dz5));
                view.setPivotY(this.a.genTransformOriginY(c0dz52));
            }
        };
        if (view != null) {
            ViewTreeObserverOnPreDrawListenerC836680WlD viewTreeObserverOnPreDrawListenerC836680WlD = new ViewTreeObserverOnPreDrawListenerC836680WlD(view, r0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(view.getViewTreeObserver(), viewTreeObserverOnPreDrawListenerC836680WlD);
            view.addOnAttachStateChangeListener(viewTreeObserverOnPreDrawListenerC836680WlD);
            return;
        }
        throw new NullPointerException("view == null");
    }

    public final void LJIILJJIL(C0DZ5 c0dz5, C0DZ5 c0dz52) {
        boolean z;
        this.o3 = c0dz5;
        this.C3 = c0dz52;
        boolean z2 = false;
        if ((c0dz5 != null && c0dz5.LIZIZ == 2) || (c0dz52 != null && c0dz52.LIZIZ == 2)) {
            z = true;
        } else {
            z = false;
        }
        boolean zCheckNeedAnimationAndAddPendingProp = checkNeedAnimationAndAddPendingProp("translate", CollectionsKt__CollectionsKt.listOf((Object[]) new C0DZ5[]{c0dz5, c0dz52}));
        if (z && !zCheckNeedAnimationAndAddPendingProp) {
            z2 = true;
        }
        this.G3 = z2;
        if (!zCheckNeedAnimationAndAddPendingProp) {
            if (!z || getView().isAttachedToWindow()) {
                doSetTranslate(c0dz5, c0dz52);
            }
        }
    }

    public void setSlcPaddingAndBorder$slice_render_release(List<?> list, float f) {
        ArrayList arrayList;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(Float.valueOf(C0DZ4.LIZJ(0.0f, list.get(i)) + f));
            }
        } else {
            arrayList = new ArrayList(1);
            arrayList.add(Float.valueOf(f));
        }
        setSlcPadding(arrayList);
    }

    public final void setTranslateForAnimationFill$slice_render_release(final C0DZ5 c0dz5, final C0DZ5 c0dz52) {
        Runnable runnable = new Runnable() { // from class: X.0zK6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.doSetTranslate(c0dz5, c0dz52);
            }
        };
        if (getView().isAttachedToWindow() && getView().isLaidOut()) {
            runnable.run();
            return;
        }
        ArrayList<Runnable> arrayList = this.V1;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.V1 = arrayList;
        }
        if (arrayList.contains(runnable)) {
            return;
        }
        arrayList.add(runnable);
    }

    public final void LJIIL(String str, boolean z) {
        boolean z2;
        View view = getView();
        if (view instanceof ViewGroup) {
            if (str != null && "visible".equals(str)) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean z3 = !z2;
            ViewGroup viewGroup = (ViewGroup) view;
            viewGroup.setClipChildren(z3);
            ViewParent parent = viewGroup.getParent();
            if ((parent instanceof SlcRootView) || (parent instanceof SlcItemView)) {
                ((ViewGroup) parent).setClipChildren(z3);
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (!z3 && z) {
                    view.forceHasOverlappingRendering(false);
                } else {
                    view.forceHasOverlappingRendering(true);
                }
            }
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager
    public void collectStorageWithKey(String str, ArrayList<Object> arrayList) {
        SlcBindInfo slcBindInfo;
        Map<String, String> map;
        Object obj;
        Map<String, ? extends Object> map2;
        SlcElement slcElement = this.e;
        if (slcElement != null && (slcBindInfo = slcElement.bindInfo) != null && (map = slcBindInfo.LJII) != null && !map.isEmpty()) {
            if ((this.b2 && ((map2 = this.g2) == null || map2.isEmpty())) || isHidden() || getView().getVisibility() == 8) {
                return;
            }
            if (!this.b2) {
                this.b2 = true;
                Map<String, Object> storage = slcElement.getStorage();
                if ((storage == null || storage.isEmpty()) && (map == null || map.isEmpty())) {
                    this.g2 = null;
                    return;
                }
                this.g2 = C0DZ4.LJIJJ(storage, this.a.evalExprMap$slice_render_release(map, getDataCtx()));
            }
            Map<String, ? extends Object> map3 = this.g2;
            if (map3 == null || (obj = map3.get(str)) == null) {
                return;
            }
            arrayList.add(obj);
        }
    }

    public final boolean checkNeedAnimationAndAddPendingProp(String str, Object obj) {
        boolean z;
        List<String> list = this.H3;
        if (list == null || !list.contains(str)) {
            return false;
        }
        C1895640zJv.LJ.getClass();
        String strLIZIZ = C1895690zK0.LIZIZ(this, str);
        if (!getTemplateContext().getRenderContext().getAnimPropValues$slice_render_release().containsKey(strLIZIZ)) {
            getTemplateContext().getRenderContext().getAnimPropValues$slice_render_release().put(strLIZIZ, null);
            return false;
        }
        if (SlcDebug.isDebug()) {
            String key = getKey();
            if (key != null && key.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                Context context = getContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("动画不生效，属性");
                sb.append(str);
                sb.append("：没有配置slice_key");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, StringBuilderCache.release(sb), 0));
            } else {
                String uniqueNodeId = this.a.getUniqueNodeId();
                if (uniqueNodeId == null || uniqueNodeId.length() == 0) {
                    Context context2 = getContext();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("动画不生效，属性");
                    sb2.append(str);
                    sb2.append("：bindData没有设置nodeId参数");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, StringBuilderCache.release(sb2), 0));
                }
            }
        }
        if (!C1895690zK0.LIZ(this) || Intrinsics.areEqual(getTemplateContext().getRenderContext().getAnimPropValues$slice_render_release().get(C1895690zK0.LIZIZ(this, str)), obj)) {
            return false;
        }
        Map map = this.k4;
        if (map == null) {
            map = new HashMap();
            this.k4 = map;
        }
        map.put(str, obj);
        return true;
    }

    public long measure(float f, YogaMeasureMode yogaMeasureMode, float f2, YogaMeasureMode yogaMeasureMode2) {
        int i;
        int iRound = Math.round(f);
        int[] iArr = C0E3S.LIZ;
        int i2 = iArr[yogaMeasureMode.ordinal()];
        int i3 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                i = 0;
            } else {
                i = 1073741824;
            }
        } else {
            i = Integer.MIN_VALUE;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, i);
        int iRound2 = Math.round(f2);
        int i4 = iArr[yogaMeasureMode2.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                i3 = 1073741824;
            }
        } else {
            i3 = Integer.MIN_VALUE;
        }
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, i3);
        View viewOnGetMeasureView = onGetMeasureView();
        viewOnGetMeasureView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        return YogaMeasureOutput.make(viewOnGetMeasureView.getMeasuredWidth(), viewOnGetMeasureView.getMeasuredHeight());
    }

    public void onSelfLayout(int i, int i2, int i3, int i4) {
        int i5 = i3 - i;
        int i6 = i4 - i2;
        SlcTemplateContext slcTemplateContext = this.a;
        slcTemplateContext.setMeasureCount$slice_render_release(slcTemplateContext.getMeasureCount$slice_render_release() + 1);
        if (this.a.getRenderContext().getEnableMeasureTwiceOpt() && !this.w4 && getView().getMeasuredWidth() == i5 && getView().getMeasuredHeight() == i6) {
            SlcTemplateContext slcTemplateContext2 = this.a;
            slcTemplateContext2.setMeasureOptCount$slice_render_release(slcTemplateContext2.getMeasureOptCount$slice_render_release() + 1);
        } else {
            getView().measure(View.MeasureSpec.makeMeasureSpec(i5, 1073741824), View.MeasureSpec.makeMeasureSpec(i6, 1073741824));
        }
        getView().layout(i, i2, i3, i4);
    }

    public void applyLayout(int i, int i2, int i3, int i4) {
        boolean z;
        SlcTouchDelegateHelper slcTouchDelegateHelperRemove;
        onSelfLayout(i, i2, i3, i4);
        ArrayList<Runnable> arrayList = this.V1;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ArrayList<Runnable> arrayList2 = this.V1;
            if (arrayList2 != null) {
                Iterator<Runnable> it = arrayList2.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
            }
            this.V1 = null;
        }
        if (this.G3) {
            doSetTranslate(this.o3, this.C3);
        }
        if (this.T2.isEmpty()) {
            WeakHashMap<View, SlcTouchDelegateHelper> weakHashMap = this.V2;
            if (weakHashMap != null && !weakHashMap.isEmpty()) {
                View view = getView();
                WeakHashMap<View, SlcTouchDelegateHelper> weakHashMap2 = this.V2;
                if (weakHashMap2 != null && (slcTouchDelegateHelperRemove = weakHashMap2.remove(view)) != null) {
                    slcTouchDelegateHelperRemove.LIZIZ();
                    return;
                }
                return;
            }
            return;
        }
        slcHandleHitSlopDelegate(getView(), SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LJIIIZ(this.T2)), this.a.getTemplateDisplayMetrics()), SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LJIIZILJ(this.T2)), this.a.getTemplateDisplayMetrics()), SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LJIILJJIL(this.T2)), this.a.getTemplateDisplayMetrics()), SlcDimensExtensionsKt.slcDp(Float.valueOf(C0DZ4.LIZIZ(this.T2)), this.a.getTemplateDisplayMetrics()));
    }

    public final void slcHandleHitSlopDelegate(View view, int i, int i2, int i3, int i4) {
        boolean z;
        SlcTouchDelegateHelper slcTouchDelegateHelperRemove;
        SlcTouchDelegateHelper slcTouchDelegateHelperRemove2;
        SlcTouchDelegateHelper.LIZLLL.getClass();
        if (!getTemplateContext().getRenderContext().getEnableHitSlop() || i < 0 || i2 < 0 || i3 < 0 || i4 < 0 || ((i == 0 && i2 == 0 && i3 == 0 && i4 == 0) || !view.isAttachedToWindow() || ((!view.isClickable() && !view.isLongClickable()) || view.getWidth() <= 0 || view.getHeight() <= 0))) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            WeakHashMap<View, SlcTouchDelegateHelper> weakHashMap = this.V2;
            if (weakHashMap != null && (slcTouchDelegateHelperRemove2 = weakHashMap.remove(view)) != null) {
                slcTouchDelegateHelperRemove2.LIZIZ();
            }
            View viewLIZ = SlcTouchDelegateHelper.Companion.LIZ(view, i, i2, i3, i4);
            if (viewLIZ != null) {
                SlcTouchDelegateHelper slcTouchDelegateHelper = new SlcTouchDelegateHelper(view, new WeakReference(viewLIZ));
                WeakHashMap<View, SlcTouchDelegateHelper> weakHashMap2 = this.V2;
                if (weakHashMap2 == null) {
                    weakHashMap2 = new WeakHashMap<>();
                    this.V2 = weakHashMap2;
                }
                SlcTouchDelegateHelper slcTouchDelegateHelper2 = weakHashMap2.get(view);
                if (slcTouchDelegateHelper2 != null) {
                    slcTouchDelegateHelper2.LIZIZ();
                }
                weakHashMap2.put(view, slcTouchDelegateHelper);
                slcTouchDelegateHelper.LIZ(i, i2, i3, i4);
                return;
            }
            return;
        }
        WeakHashMap<View, SlcTouchDelegateHelper> weakHashMap3 = this.V2;
        if (weakHashMap3 == null || (slcTouchDelegateHelperRemove = weakHashMap3.remove(view)) == null) {
            return;
        }
        slcTouchDelegateHelperRemove.LIZIZ();
    }
}
