package com.bytedance.android.ecom.arch.slice.render.widget.animation;

import X.C0DZ4;
import X.C1895770zK8;
import X.C1895850zKG;
import X.InterfaceC1895710zK2;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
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
public final class SlcScaleAnimatorHandler implements InterfaceC1895710zK2 {
    @Override // X.InterfaceC1895710zK2
    public final void LJ(BaseSlcViewManager<?> baseSlcViewManager) {
        List<?> slcScaleCache$slice_render_release = baseSlcViewManager.getSlcScaleCache$slice_render_release();
        baseSlcViewManager.setScale$slice_render_release(SlcCssParser.LIZLLL(slcScaleCache$slice_render_release), SlcCssParser.LJ(1.0f, slcScaleCache$slice_render_release));
    }

    public static float LJII(BaseSlcViewManager baseSlcViewManager, List list) {
        return SlcCssParser.LJ(baseSlcViewManager.getView().getScaleY(), list);
    }

    public static float LJI(BaseSlcViewManager baseSlcViewManager, List list) {
        Object orNull;
        float scaleX = baseSlcViewManager.getView().getScaleX();
        if (list != null) {
            orNull = CollectionsKt___CollectionsKt.getOrNull(list, 0);
        } else {
            orNull = null;
        }
        return SlcCssParser.LIZ(C0DZ4.LIZJ(scaleX, orNull), scaleX);
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZ(BaseSlcViewManager<?> baseSlcViewManager, Object obj) {
        if (!(obj instanceof List)) {
            obj = null;
        }
        List list = (List) obj;
        baseSlcViewManager.setScale$slice_render_release(LJI(baseSlcViewManager, list), LJII(baseSlcViewManager, list));
    }

    @Override // X.InterfaceC1895710zK2
    public final void LIZIZ(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object obj;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZ;
        Object obj2 = null;
        if (c1895850zKG != null && (mapLIZIZ = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ.get("scale");
        } else {
            obj = null;
        }
        if (obj instanceof List) {
            obj2 = obj;
        }
        List list = (List) obj2;
        baseSlcViewManager.setScale$slice_render_release(LJI(baseSlcViewManager, list), LJII(baseSlcViewManager, list));
    }

    @Override // X.InterfaceC1895710zK2
    public final void LJFF(BaseSlcViewManager<?> baseSlcViewManager, C1895770zK8 c1895770zK8) {
        Object obj;
        Map<String, Object> mapLIZIZ;
        C1895850zKG c1895850zKG = c1895770zK8.LIZIZ;
        Object obj2 = null;
        if (c1895850zKG != null && (mapLIZIZ = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ.get("scale");
        } else {
            obj = null;
        }
        if (obj instanceof List) {
            obj2 = obj;
        }
        List list = (List) obj2;
        baseSlcViewManager.setScale$slice_render_release(LJI(baseSlcViewManager, list), LJII(baseSlcViewManager, list));
    }

    @Override // X.InterfaceC1895710zK2
    public final boolean LIZJ(BaseSlcViewManager<?> baseSlcViewManager, ValueAnimator valueAnimator, Object obj) {
        float scaleX = baseSlcViewManager.getView().getScaleX();
        float scaleY = baseSlcViewManager.getView().getScaleY();
        if (!(obj instanceof List)) {
            obj = null;
        }
        List list = (List) obj;
        float fLJI = LJI(baseSlcViewManager, list);
        float fLJII = LJII(baseSlcViewManager, list);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(scaleX), Float.valueOf(scaleY)});
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(fLJI), Float.valueOf(fLJII)});
        valueAnimator.setObjectValues(listListOf, listListOf2);
        valueAnimator.setEvaluator(new TypeEvaluator<Object>() { // from class: X.0zJu
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f, Object obj2, Object obj3) {
                if (!(obj2 instanceof List)) {
                    obj2 = null;
                }
                List list2 = (List) obj2;
                if (!(obj3 instanceof List)) {
                    obj3 = null;
                }
                List list3 = (List) obj3;
                float fLIZLLL = SlcCssParser.LIZLLL(list2);
                float fLJ = SlcCssParser.LJ(1.0f, list2);
                float fLIZLLL2 = SlcCssParser.LIZLLL(list3);
                float fLJ2 = SlcCssParser.LJ(1.0f, list3);
                if (fLIZLLL != fLIZLLL2) {
                    fLIZLLL += (fLIZLLL2 - fLIZLLL) * f;
                }
                if (fLJ != fLJ2) {
                    fLJ += (fLJ2 - fLJ) * f;
                }
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(fLIZLLL), Float.valueOf(fLJ)});
            }
        });
        if (!Intrinsics.areEqual(listListOf, listListOf2)) {
            return true;
        }
        SlcLogUtil.INSTANCE.d(AFLambdaS395S0000000_37.get$arr$(7));
        return false;
    }

    @Override // X.InterfaceC1895710zK2
    public final boolean LIZLLL(BaseSlcViewManager<?> baseSlcViewManager, ValueAnimator valueAnimator, C1895770zK8 c1895770zK8) {
        Object obj;
        Object obj2;
        Map<String, Object> mapLIZIZ;
        Map<String, Object> mapLIZIZ2;
        C1895850zKG c1895850zKG = c1895770zK8.LIZ;
        Object obj3 = null;
        if (c1895850zKG != null && (mapLIZIZ2 = c1895850zKG.LIZIZ()) != null) {
            obj = mapLIZIZ2.get("scale");
        } else {
            obj = null;
        }
        if (!(obj instanceof List)) {
            obj = null;
        }
        List list = (List) obj;
        float fLJI = LJI(baseSlcViewManager, list);
        float fLJII = LJII(baseSlcViewManager, list);
        C1895850zKG c1895850zKG2 = c1895770zK8.LIZIZ;
        if (c1895850zKG2 != null && (mapLIZIZ = c1895850zKG2.LIZIZ()) != null) {
            obj2 = mapLIZIZ.get("scale");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof List) {
            obj3 = obj2;
        }
        List list2 = (List) obj3;
        float fLJI2 = LJI(baseSlcViewManager, list2);
        float fLJII2 = LJII(baseSlcViewManager, list2);
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(fLJI), Float.valueOf(fLJII)});
        List listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(fLJI2), Float.valueOf(fLJII2)});
        valueAnimator.setObjectValues(listListOf, listListOf2);
        valueAnimator.setEvaluator(new TypeEvaluator<Object>() { // from class: X.0zJt
            @Override // android.animation.TypeEvaluator
            public final Object evaluate(float f, Object obj4, Object obj5) {
                if (!(obj4 instanceof List)) {
                    obj4 = null;
                }
                List list3 = (List) obj4;
                if (!(obj5 instanceof List)) {
                    obj5 = null;
                }
                List list4 = (List) obj5;
                float fLIZLLL = SlcCssParser.LIZLLL(list3);
                float fLJ = SlcCssParser.LJ(1.0f, list3);
                float fLIZLLL2 = SlcCssParser.LIZLLL(list4);
                float fLJ2 = SlcCssParser.LJ(1.0f, list4);
                if (fLIZLLL != fLIZLLL2) {
                    fLIZLLL += (fLIZLLL2 - fLIZLLL) * f;
                }
                if (fLJ != fLJ2) {
                    fLJ += (fLJ2 - fLJ) * f;
                }
                return CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(fLIZLLL), Float.valueOf(fLJ)});
            }
        });
        if (!Intrinsics.areEqual(listListOf, listListOf2)) {
            return true;
        }
        SlcLogUtil.INSTANCE.d(AFLambdaS395S0000000_37.get$arr$(6));
        return false;
    }
}
