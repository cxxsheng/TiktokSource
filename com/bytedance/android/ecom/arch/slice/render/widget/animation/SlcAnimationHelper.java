package com.bytedance.android.ecom.arch.slice.render.widget.animation;

import X.C0DZ4;
import X.C1895660zJx;
import X.C1895680zJz;
import X.C1895770zK8;
import X.C1895780zK9;
import X.InterfaceC1895710zK2;
import android.animation.ValueAnimator;
import android.content.Context;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class SlcAnimationHelper {
    public final HashMap<String, ValueAnimator> LIZ = new HashMap<>();
    public final int LIZIZ;
    public final BaseSlcViewManager<?> LIZJ;
    public static final C1895780zK9 LJ = new Object() { // from class: X.0zK9
    };
    public static final HashMap<String, InterfaceC1895710zK2> LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("opacity", new C1895660zJx()), TuplesKt.to("translate", new SlcTranslateAnimatorHandler()), TuplesKt.to("rotate", new C1895680zJz()), TuplesKt.to("scale", new SlcScaleAnimatorHandler()), TuplesKt.to("width", new SlcWidthAnimatorHandler()), TuplesKt.to("height", new SlcHeightAnimatorHandler()));

    public SlcAnimationHelper(BaseSlcViewManager<?> baseSlcViewManager) {
        this.LIZJ = baseSlcViewManager;
        this.LIZIZ = baseSlcViewManager.getView().getLayerType();
    }

    public final Map<String, Object> LIZJ(String str) {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("slc_animation_name", str), TuplesKt.to("slice_key", this.LIZJ.getKey()));
    }

    public final void LIZ(boolean z) {
        if (z) {
            Iterator<Map.Entry<String, ValueAnimator>> it = this.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                InterfaceC1895710zK2 interfaceC1895710zK2 = LIZLLL.get(it.next().getKey());
                if (interfaceC1895710zK2 != null) {
                    interfaceC1895710zK2.LJ(this.LIZJ);
                }
            }
        }
        Iterator it2 = MapsKt__MapsKt.toMap(this.LIZ).entrySet().iterator();
        while (it2.hasNext()) {
            ((ValueAnimator) ((Map.Entry) it2.next()).getValue()).cancel();
        }
        this.LIZ.clear();
        if (this.LIZJ.getView().getLayerType() != this.LIZIZ) {
            this.LIZJ.getView().setLayerType(this.LIZIZ, null);
        }
    }

    public final void LIZIZ(String str) {
        int iLJFF;
        C1895770zK8 animationData$slice_render_release = this.LIZJ.getTemplateContext().getAnimationData$slice_render_release(str);
        if (animationData$slice_render_release == null) {
            Context context = this.LIZJ.getContext();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("模版:");
            sb.append(this.LIZJ.getTemplateContext().getTemplateName());
            sb.append(",找不到animation:");
            sb.append(str);
            SlcDebug.LIZJ(context, StringBuilderCache.release(sb));
            return;
        }
        C1895780zK9 c1895780zK9 = LJ;
        BaseSlcViewManager<?> baseSlcViewManager = this.LIZJ;
        c1895780zK9.getClass();
        if (Intrinsics.areEqual(baseSlcViewManager.getAnimationIterationCount$slice_render_release(), "infinite")) {
            iLJFF = -1;
        } else {
            iLJFF = C0DZ4.LJFF(baseSlcViewManager.getAnimationIterationCount$slice_render_release(), 1);
            if (iLJFF > 0) {
                iLJFF--;
            }
        }
        Iterator<T> it = animationData$slice_render_release.LIZJ.iterator();
        while (it.hasNext()) {
            LJ((String) it.next(), animationData$slice_render_release, iLJFF);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 546
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.widget.animation.SlcAnimationHelper.LIZLLL(java.lang.String):void");
    }

    public final void LJ(String str, C1895770zK8 c1895770zK8, int i) {
        InterfaceC1895710zK2 interfaceC1895710zK2;
        if (!Intrinsics.areEqual(this.LIZJ.getAnimationFillMode$slice_render_release(), "both") && !Intrinsics.areEqual(this.LIZJ.getAnimationFillMode$slice_render_release(), "forwards")) {
            InterfaceC1895710zK2 interfaceC1895710zK22 = LIZLLL.get(str);
            if (interfaceC1895710zK22 != null) {
                interfaceC1895710zK22.LJ(this.LIZJ);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(this.LIZJ.getAnimationDirection$slice_render_release(), "alternate") && i % 2 == 1) {
            InterfaceC1895710zK2 interfaceC1895710zK23 = LIZLLL.get(str);
            if (interfaceC1895710zK23 == null) {
                return;
            }
            interfaceC1895710zK23.LIZIZ(this.LIZJ, c1895770zK8);
            return;
        }
        if (i == -1 || (interfaceC1895710zK2 = LIZLLL.get(str)) == null) {
            return;
        }
        interfaceC1895710zK2.LJFF(this.LIZJ, c1895770zK8);
    }
}
