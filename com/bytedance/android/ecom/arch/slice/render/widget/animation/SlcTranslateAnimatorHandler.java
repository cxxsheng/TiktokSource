package com.bytedance.android.ecom.arch.slice.render.widget.animation;

import X.C0DZ5;
import X.C1895770zK8;
import X.C1895850zKG;
import X.InterfaceC1895710zK2;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.widget.css.SlcCssParser;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class SlcTranslateAnimatorHandler implements InterfaceC1895710zK2 {
    @Override // X.InterfaceC1895710zK2
    public final void LJ(BaseSlcViewManager<?> baseSlcViewManager) {
        baseSlcViewManager.setTranslateForAnimationFill$slice_render_release(baseSlcViewManager.getTranslateX$slice_render_release(), baseSlcViewManager.getTranslateY$slice_render_release());
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZ(BaseSlcViewManager<?> baseSlcViewManager, Object obj) {
        C0DZ5 c0dz5;
        C0DZ5 c0dz52 = null;
        if (!(obj instanceof List)) {
            obj = null;
        }
        List list = (List) obj;
        View view = baseSlcViewManager.getView();
        if (list != null) {
            c0dz5 = (C0DZ5) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            c0dz5 = null;
        }
        float fGenTranslateX$slice_render_release = baseSlcViewManager.genTranslateX$slice_render_release(c0dz5);
        if (list != null) {
            c0dz52 = (C0DZ5) CollectionsKt___CollectionsKt.getOrNull(list, 1);
        }
        float fGenTranslateY$slice_render_release = baseSlcViewManager.genTranslateY$slice_render_release(c0dz52);
        view.setTranslationX(fGenTranslateX$slice_render_release);
        view.setTranslationY(fGenTranslateY$slice_render_release);
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZIZ(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object obj;
        Object orNull;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZ;
        Object orNull2 = null;
        if (c1895850zKG != null && (mapLIZIZ = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ.get("translate");
        } else {
            obj = null;
        }
        if (!(obj instanceof List)) {
            obj = null;
        }
        List list = (List) obj;
        SlcTemplateContext templateContext = baseSlcViewManager.getTemplateContext();
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            orNull = null;
        }
        C0DZ5 c0dz5LIZJ = SlcCssParser.LIZJ(templateContext, orNull);
        if (c0dz5LIZJ == null) {
            c0dz5LIZJ = baseSlcViewManager.getTranslateX$slice_render_release();
        }
        SlcTemplateContext templateContext2 = baseSlcViewManager.getTemplateContext();
        if (list != null) {
            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
        }
        C0DZ5 c0dz5LIZJ2 = SlcCssParser.LIZJ(templateContext2, orNull2);
        if (c0dz5LIZJ2 == null) {
            c0dz5LIZJ2 = baseSlcViewManager.getTranslateY$slice_render_release();
        }
        baseSlcViewManager.setTranslateForAnimationFill$slice_render_release(c0dz5LIZJ, c0dz5LIZJ2);
    }

    @Override // X.InterfaceC1895710zK2
    public final void LJFF(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object obj;
        Object orNull;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZIZ;
        Object orNull2 = null;
        if (c1895850zKG != null && (mapLIZIZ = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ.get("translate");
        } else {
            obj = null;
        }
        if (!(obj instanceof List)) {
            obj = null;
        }
        List list = (List) obj;
        SlcTemplateContext templateContext = baseSlcViewManager.getTemplateContext();
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            orNull = null;
        }
        C0DZ5 c0dz5LIZJ = SlcCssParser.LIZJ(templateContext, orNull);
        if (c0dz5LIZJ == null) {
            c0dz5LIZJ = baseSlcViewManager.getTranslateX$slice_render_release();
        }
        SlcTemplateContext templateContext2 = baseSlcViewManager.getTemplateContext();
        if (list != null) {
            orNull2 = CollectionsKt___CollectionsKt.getOrNull(list, 1);
        }
        C0DZ5 c0dz5LIZJ2 = SlcCssParser.LIZJ(templateContext2, orNull2);
        if (c0dz5LIZJ2 == null) {
            c0dz5LIZJ2 = baseSlcViewManager.getTranslateY$slice_render_release();
        }
        baseSlcViewManager.setTranslateForAnimationFill$slice_render_release(c0dz5LIZJ, c0dz5LIZJ2);
    }

    @Override // X.InterfaceC1895710zK2
    public final boolean LIZJ(BaseSlcViewManager<?> baseSlcViewManager, ValueAnimator valueAnimator, Object obj) {
        C0DZ5 c0dz5;
        float translationX = baseSlcViewManager.getView().getTranslationX();
        float translationY = baseSlcViewManager.getView().getTranslationY();
        C0DZ5 c0dz52 = null;
        if (!(obj instanceof List)) {
            obj = null;
        }
        List list = (List) obj;
        if (list != null) {
            c0dz5 = (C0DZ5) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            c0dz5 = null;
        }
        float fGenTranslateX$slice_render_release = baseSlcViewManager.genTranslateX$slice_render_release(c0dz5);
        if (list != null) {
            c0dz52 = (C0DZ5) CollectionsKt___CollectionsKt.getOrNull(list, 1);
        }
        float fGenTranslateY$slice_render_release = baseSlcViewManager.genTranslateY$slice_render_release(c0dz52);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(translationX), Float.valueOf(translationY)});
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(fGenTranslateX$slice_render_release), Float.valueOf(fGenTranslateY$slice_render_release)});
        if (Intrinsics.areEqual(listListOf, listListOf2)) {
            return false;
        }
        valueAnimator.setObjectValues(listListOf, listListOf2);
        valueAnimator.setEvaluator(new TypeEvaluator<Object>() { // from class: X.0zJs
            /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
            @Override // android.animation.TypeEvaluator
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object evaluate(float r8, java.lang.Object r9, java.lang.Object r10) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof java.util.List
                    r1 = 0
                    if (r0 != 0) goto L6
                    r9 = r1
                L6:
                    java.util.List r9 = (java.util.List) r9
                    boolean r0 = r10 instanceof java.util.List
                    if (r0 != 0) goto Ld
                    r10 = r1
                Ld:
                    java.util.List r10 = (java.util.List) r10
                    r5 = 0
                    r6 = 0
                    if (r9 == 0) goto L72
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r9, r5)
                    java.lang.Float r0 = (java.lang.Float) r0
                    if (r0 == 0) goto L72
                    float r4 = r0.floatValue()
                L1f:
                    r3 = 1
                    if (r9 == 0) goto L70
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r9, r3)
                    java.lang.Float r0 = (java.lang.Float) r0
                    if (r0 == 0) goto L70
                    float r2 = r0.floatValue()
                L2e:
                    if (r10 == 0) goto L6c
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r10, r5)
                    java.lang.Float r0 = (java.lang.Float) r0
                    if (r0 == 0) goto L6c
                    float r1 = r0.floatValue()
                L3c:
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r10, r3)
                    java.lang.Float r0 = (java.lang.Float) r0
                    if (r0 == 0) goto L48
                    float r6 = r0.floatValue()
                L48:
                    int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r0 == 0) goto L4f
                    float r1 = r1 - r4
                    float r1 = r1 * r8
                    float r4 = r4 + r1
                L4f:
                    int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                    if (r0 == 0) goto L56
                    float r6 = r6 - r2
                    float r6 = r6 * r8
                    float r2 = r2 + r6
                L56:
                    r0 = 2
                    X.0DZ5[] r1 = new X.C0DZ5[r0]
                    X.0DZ5 r0 = new X.0DZ5
                    r0.<init>(r4, r3)
                    r1[r5] = r0
                    X.0DZ5 r0 = new X.0DZ5
                    r0.<init>(r2, r3)
                    r1[r3] = r0
                    java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                    return r0
                L6c:
                    r1 = 0
                    if (r10 == 0) goto L48
                    goto L3c
                L70:
                    r2 = 0
                    goto L2e
                L72:
                    r4 = 0
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1895610zJs.evaluate(float, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
        return true;
    }

    @Override // X.InterfaceC1895710zK2
    public final boolean LIZLLL(BaseSlcViewManager<?> baseSlcViewManager, ValueAnimator valueAnimator, C1895770zK8 c1895770zK8) {
        Object obj;
        float fGenTranslateX$slice_render_release;
        float fGenTranslateY$slice_render_release;
        Object obj2;
        float fGenTranslateX$slice_render_release2;
        Map<String, Object> mapLIZIZ;
        Map<String, Object> mapLIZIZ2;
        C1895850zKG c1895850zKG = c1895770zK8.LIZ;
        Object obj3 = null;
        if (c1895850zKG != null && (mapLIZIZ2 = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ2.get("translate");
        } else {
            obj = null;
        }
        if (!(obj instanceof List)) {
            obj = null;
        }
        List list = (List) obj;
        float fGenTranslateY$slice_render_release2 = 0.0f;
        if (list != null) {
            fGenTranslateX$slice_render_release = baseSlcViewManager.genTranslateX$slice_render_release(SlcCssParser.LIZJ(baseSlcViewManager.getTemplateContext(), CollectionsKt___CollectionsKt.getOrNull(list, 0)));
        } else {
            fGenTranslateX$slice_render_release = 0.0f;
        }
        if (list != null) {
            fGenTranslateY$slice_render_release = baseSlcViewManager.genTranslateY$slice_render_release(SlcCssParser.LIZJ(baseSlcViewManager.getTemplateContext(), CollectionsKt___CollectionsKt.getOrNull(list, 1)));
        } else {
            fGenTranslateY$slice_render_release = 0.0f;
        }
        C1895850zKG c1895850zKG2 = c1895770zK8.LIZIZ;
        if (c1895850zKG2 != null && (mapLIZIZ = c1895850zKG2.LIZIZ()) != null) {
            obj2 = mapLIZIZ.get("translate");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof List) {
            obj3 = obj2;
        }
        List list2 = (List) obj3;
        if (list2 != null) {
            fGenTranslateX$slice_render_release2 = baseSlcViewManager.genTranslateX$slice_render_release(SlcCssParser.LIZJ(baseSlcViewManager.getTemplateContext(), CollectionsKt___CollectionsKt.getOrNull(list2, 0)));
            fGenTranslateY$slice_render_release2 = baseSlcViewManager.genTranslateY$slice_render_release(SlcCssParser.LIZJ(baseSlcViewManager.getTemplateContext(), CollectionsKt___CollectionsKt.getOrNull(list2, 1)));
        } else {
            fGenTranslateX$slice_render_release2 = 0.0f;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(fGenTranslateX$slice_render_release), Float.valueOf(fGenTranslateY$slice_render_release)});
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(fGenTranslateX$slice_render_release2), Float.valueOf(fGenTranslateY$slice_render_release2)});
        valueAnimator.setObjectValues(listListOf, listListOf2);
        valueAnimator.setEvaluator(new TypeEvaluator<Object>() { // from class: X.0zJr
            /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
            @Override // android.animation.TypeEvaluator
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object evaluate(float r8, java.lang.Object r9, java.lang.Object r10) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof java.util.List
                    r1 = 0
                    if (r0 != 0) goto L6
                    r9 = r1
                L6:
                    java.util.List r9 = (java.util.List) r9
                    boolean r0 = r10 instanceof java.util.List
                    if (r0 != 0) goto Ld
                    r10 = r1
                Ld:
                    java.util.List r10 = (java.util.List) r10
                    r5 = 0
                    r6 = 0
                    if (r9 == 0) goto L72
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r9, r5)
                    java.lang.Float r0 = (java.lang.Float) r0
                    if (r0 == 0) goto L72
                    float r4 = r0.floatValue()
                L1f:
                    r3 = 1
                    if (r9 == 0) goto L70
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r9, r3)
                    java.lang.Float r0 = (java.lang.Float) r0
                    if (r0 == 0) goto L70
                    float r2 = r0.floatValue()
                L2e:
                    if (r10 == 0) goto L6c
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r10, r5)
                    java.lang.Float r0 = (java.lang.Float) r0
                    if (r0 == 0) goto L6c
                    float r1 = r0.floatValue()
                L3c:
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r10, r3)
                    java.lang.Float r0 = (java.lang.Float) r0
                    if (r0 == 0) goto L48
                    float r6 = r0.floatValue()
                L48:
                    int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
                    if (r0 == 0) goto L4f
                    float r1 = r1 - r4
                    float r1 = r1 * r8
                    float r4 = r4 + r1
                L4f:
                    int r0 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
                    if (r0 == 0) goto L56
                    float r6 = r6 - r2
                    float r6 = r6 * r8
                    float r2 = r2 + r6
                L56:
                    r0 = 2
                    X.0DZ5[] r1 = new X.C0DZ5[r0]
                    X.0DZ5 r0 = new X.0DZ5
                    r0.<init>(r4, r3)
                    r1[r5] = r0
                    X.0DZ5 r0 = new X.0DZ5
                    r0.<init>(r2, r3)
                    r1[r3] = r0
                    java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
                    return r0
                L6c:
                    r1 = 0
                    if (r10 == 0) goto L48
                    goto L3c
                L70:
                    r2 = 0
                    goto L2e
                L72:
                    r4 = 0
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1895600zJr.evaluate(float, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        });
        if (!Intrinsics.areEqual(listListOf, listListOf2)) {
            return true;
        }
        SlcLogUtil.INSTANCE.d(AFLambdaS395S0000000_37.get$arr$(8));
        return false;
    }
}
