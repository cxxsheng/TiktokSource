package com.bytedance.android.ecom.arch.slice.render.exposure;

import X.C1895830zKE;
import X.C1895840zKF;
import X.InterfaceC1895910zKM;
import X.ViewOnAttachStateChangeListenerC1895820zKD;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.exposure.SlcTemplateExposureMgr;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class SlcTemplateExposureMgr {
    public static final /* synthetic */ KProperty[] LJII;
    public boolean LIZLLL;
    public final SlcTemplateContext LJI;
    public final ArrayList<BaseSlcViewManager<?>> LIZ = new ArrayList<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS868S0100000_37(this, 22));
    public final C1895830zKE LIZJ = new InterfaceC1895910zKM() { // from class: X.0zKE
        @Override // X.InterfaceC1895910zKM
        public final void LIZ() {
            this.LIZ.LIZ();
        }
    };
    public final ViewOnAttachStateChangeListenerC1895820zKD LJ = new View.OnAttachStateChangeListener() { // from class: X.0zKD
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            SlcTemplateExposureMgr slcTemplateExposureMgr = this.a;
            if (!slcTemplateExposureMgr.LIZLLL) {
                slcTemplateExposureMgr.LIZLLL = true;
                Lazy lazy = slcTemplateExposureMgr.LIZIZ;
                KProperty[] kPropertyArr = SlcTemplateExposureMgr.LJII;
                ((C1896110zKg) lazy.getValue()).LIZ(slcTemplateExposureMgr.LIZJ);
                slcTemplateExposureMgr.LIZ();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            SlcTemplateExposureMgr slcTemplateExposureMgr = this.a;
            if (slcTemplateExposureMgr.LIZLLL) {
                Lazy lazy = slcTemplateExposureMgr.LIZIZ;
                KProperty[] kPropertyArr = SlcTemplateExposureMgr.LJII;
                ((C1896110zKg) lazy.getValue()).LIZIZ(this.a.LIZJ);
                this.a.LIZLLL = false;
            }
        }
    };
    public final Rect LJFF = new Rect();

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(SlcTemplateExposureMgr.class), "timer", "getTimer()Lcom/bytedance/android/ecom/arch/slice/render/widget/timer/SlcTimer;");
        Reflection.property1(propertyReference1Impl);
        LJII = new KProperty[]{propertyReference1Impl};
    }

    public final void LIZ() {
        boolean z;
        float exposureThreshold;
        Object next;
        String uniqueNodeId = this.LJI.getUniqueNodeId();
        if (uniqueNodeId != null && uniqueNodeId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryExposure,模版:");
            sb.append(this.LJI.getTemplateName());
            sb.append(",带有曝光事件需要bindData传入uniqueNodeId");
            SlcDebug.ensureNotReachHere(null, StringBuilderCache.release(sb));
            return;
        }
        Iterator<BaseSlcViewManager<?>> it = this.LIZ.iterator();
        while (it.hasNext()) {
            BaseSlcViewManager<?> next2 = it.next();
            String key = next2.getKey();
            if (key != null && key.length() != 0) {
                List<IAction> exposureActions$slice_render_release = next2.getExposureActions$slice_render_release();
                if (exposureActions$slice_render_release != null && !exposureActions$slice_render_release.isEmpty()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(next2.getTemplateContext().getUniqueNodeId());
                    sb2.append(':');
                    sb2.append(next2.getKey());
                    String strRelease = StringBuilderCache.release(sb2);
                    C1895840zKF c1895840zKF = this.LJI.getRenderContext().getExposureItems$slice_render_release().get(strRelease);
                    if (c1895840zKF == null) {
                        c1895840zKF = new C1895840zKF(0);
                        List<IAction> exposureActions$slice_render_release2 = next2.getExposureActions$slice_render_release();
                        if (exposureActions$slice_render_release2 != null) {
                            Iterator<T> it2 = exposureActions$slice_render_release2.iterator();
                            if (!it2.hasNext()) {
                                next = null;
                            } else {
                                next = it2.next();
                                if (it2.hasNext()) {
                                    float exposureThreshold2 = ((IAction) next).getExposureThreshold();
                                    do {
                                        Object next3 = it2.next();
                                        float exposureThreshold3 = ((IAction) next3).getExposureThreshold();
                                        if (Float.compare(exposureThreshold2, exposureThreshold3) < 0) {
                                            next = next3;
                                            exposureThreshold2 = exposureThreshold3;
                                        }
                                    } while (it2.hasNext());
                                }
                            }
                            IAction iAction = (IAction) next;
                            if (iAction != null) {
                                c1895840zKF.LIZIZ = iAction.getExposureThreshold();
                            }
                        }
                        this.LJI.getRenderContext().getExposureItems$slice_render_release().put(strRelease, c1895840zKF);
                    }
                    float f = c1895840zKF.LIZ;
                    float f2 = c1895840zKF.LIZIZ;
                    float fWidth = 0.0f;
                    if (f2 < 0.0f || f2 > f) {
                        View view = next2.getView();
                        if (!next2.getTemplateContext().getRenderContext().fixExposureVisibleCheck ? view.getVisibility() == 0 : view.isShown()) {
                            if (view.getGlobalVisibleRect(this.LJFF)) {
                                fWidth = (float) (((this.LJFF.width() * this.LJFF.height()) * 1.0d) / (view.getWidth() * view.getHeight()));
                            }
                        }
                        if (fWidth > 0 && fWidth > f) {
                            IAction iAction2 = null;
                            for (IAction iAction3 : exposureActions$slice_render_release) {
                                if (!iAction3.getDisable()) {
                                    float exposureThreshold4 = iAction3.getExposureThreshold();
                                    if (exposureThreshold4 > f && exposureThreshold4 <= fWidth) {
                                        if (iAction2 != null) {
                                            exposureThreshold = iAction2.getExposureThreshold();
                                        } else {
                                            exposureThreshold = -1.0f;
                                        }
                                        if (exposureThreshold4 > exposureThreshold) {
                                            iAction2 = iAction3;
                                        }
                                    }
                                }
                            }
                            if (iAction2 != null) {
                                this.LJI.dispatchAction(iAction2, next2.getView(), next2.getDataCtx(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("slc_exposure_ratio", Float.valueOf(fWidth))));
                                c1895840zKF.LIZ = iAction2.getExposureThreshold();
                            }
                        }
                    }
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("tryExposure,模版:");
                sb3.append(this.LJI.getTemplateName());
                sb3.append(",带有曝光事件的element需要配置slice-key");
                SlcDebug.ensureNotReachHere(null, StringBuilderCache.release(sb3));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0zKE] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0zKD] */
    public SlcTemplateExposureMgr(SlcTemplateContext slcTemplateContext) {
        this.LJI = slcTemplateContext;
    }
}
