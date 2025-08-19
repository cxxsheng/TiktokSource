package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.AwemeSplashMask;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.animatorkit.animator.RangeFloatAnimator;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lW9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1365060lW9 {
    public static final /* synthetic */ int LIZ = 0;

    public static C1356440lIF LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new C1356440lIF(view, view.getAlpha(), 0.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0019, code lost:
    
        r1 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int[] LIZ(android.view.View r6, android.view.View r7) {
        /*
            java.lang.String r0 = "child"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 2
            int[] r3 = new int[r0]
            android.view.ViewParent r1 = r6.getParent()
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L42
            android.view.View r1 = (android.view.View) r1
        L17:
            r5 = r6
            r6 = r1
        L19:
            r4 = 1
            r2 = 0
            if (r6 == 0) goto L44
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r0 != 0) goto L44
            r1 = r3[r2]
            int r0 = r5.getLeft()
            int r1 = r1 + r0
            r3[r2] = r1
            r1 = r3[r4]
            int r0 = r5.getTop()
            int r1 = r1 + r0
            r3[r4] = r1
            android.view.ViewParent r1 = r6.getParent()
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L42
            android.view.View r1 = (android.view.View) r1
            r5 = r6
            r6 = r1
            goto L19
        L42:
            r1 = 0
            goto L17
        L44:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r0 == 0) goto L5c
            r1 = r3[r2]
            int r0 = r5.getLeft()
            int r1 = r1 + r0
            r3[r2] = r1
            r1 = r3[r4]
            int r0 = r5.getTop()
            int r1 = r1 + r0
            r3[r4] = r1
        L5c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1365060lW9.LIZ(android.view.View, android.view.View):int[]");
    }

    public static RangeFloatAnimator LIZLLL(Rect targetRect, final View sourceView, View rootView) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(targetRect, "targetRect");
        ViewParent parent = sourceView.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
        }
        ViewParent parent2 = sourceView.getParent().getParent();
        if ((parent2 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent2) != null) {
            viewGroup3.setClipChildren(false);
        }
        if ((rootView instanceof ViewGroup) && (viewGroup2 = (ViewGroup) rootView) != null) {
            viewGroup2.setClipChildren(false);
        }
        int[] iArrLIZ = LIZ(sourceView, rootView);
        int i = iArrLIZ[0];
        int i2 = iArrLIZ[1];
        Rect rect = new Rect(i, i2, sourceView.getWidth() + i, sourceView.getHeight() + i2);
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTransScaleAnimator2 sourceRect = ");
        sb.append(rect);
        sb.append(" targetRect = ");
        sb.append(targetRect);
        splashAdLogger.i("TopViewTransitAnimeUtils", StringBuilderCache.release(sb));
        final int iHeight = rect.height();
        final int iWidth = rect.width();
        ViewGroup.LayoutParams layoutParams = sourceView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        final int i3 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        ViewGroup.LayoutParams layoutParams2 = sourceView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        final int i4 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
        final int i5 = targetRect.left - rect.left;
        final int i6 = targetRect.top - rect.top;
        final int iWidth2 = targetRect.width() - iWidth;
        final int iHeight2 = targetRect.height() - iHeight;
        return new RangeFloatAnimator(new float[]{0.0f, 1.0f}, new Function1<Float, Unit>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewTransitAnimeUtils$getTransScaleRelayoutAnimator$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                float fFloatValue = f.floatValue();
                ViewGroup.LayoutParams layoutParams3 = sourceView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = i3 + ((int) (i5 * fFloatValue));
                ViewGroup.LayoutParams layoutParams4 = sourceView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = i4 + ((int) (i6 * fFloatValue));
                sourceView.getLayoutParams().width = iWidth + ((int) (iWidth2 * fFloatValue));
                sourceView.getLayoutParams().height = iHeight + ((int) (fFloatValue * iHeight2));
                sourceView.requestLayout();
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.util.ArrayList] */
    public static RangeFloatAnimator LIZJ(Rect targetRect, final View sourceView, AwemeSplashMask rootView) {
        ViewGroup viewGroup;
        final ?? EmptyList;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        Intrinsics.checkNotNullParameter(sourceView, "sourceView");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(targetRect, "targetRect");
        ViewParent parent = sourceView.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
        }
        ViewParent parent2 = sourceView.getParent().getParent();
        if ((parent2 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) parent2) != null) {
            viewGroup3.setClipChildren(false);
        }
        if (rootView instanceof ViewGroup) {
            rootView.setClipChildren(false);
        }
        int[] iArrLIZ = LIZ(sourceView, rootView);
        int i = iArrLIZ[0];
        int i2 = iArrLIZ[1];
        Rect rect = new Rect(i, i2, sourceView.getWidth() + i, sourceView.getHeight() + i2);
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getTransScaleAnimator2 sourceRect = ");
        sb.append(rect);
        sb.append(" targetRect = ");
        sb.append(targetRect);
        splashAdLogger.i("TopViewTransitAnimeUtils", StringBuilderCache.release(sb));
        int iHeight = rect.height();
        int iWidth = rect.width();
        final int iCenterX = targetRect.centerX() - rect.centerX();
        final int iCenterY = targetRect.centerY() - rect.centerY();
        float f = iWidth;
        final float fWidth = (targetRect.width() / f) - 1.0f;
        final float fHeight = (targetRect.height() / iHeight) - 1.0f;
        if ((sourceView instanceof ViewGroup) && (viewGroup2 = (ViewGroup) sourceView) != null) {
            EmptyList = new ArrayList();
            int childCount = viewGroup2.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup2.getChildAt(i3);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                EmptyList.add(childAt);
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        targetRect.height();
        float fWidth2 = targetRect.width() / f;
        final ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(EmptyList, 10));
        for (View view : EmptyList) {
            arrayList.add(Float.valueOf(((view.getLeft() + view.getRight()) / 2) * (fWidth2 - 1)));
        }
        return new RangeFloatAnimator(new float[]{0.0f, 1.0f}, new Function1<Float, Unit>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.TopViewTransitAnimeUtils$getTransScaleAnimator$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Float f2) {
                float fFloatValue = f2.floatValue();
                sourceView.setTranslationX(iCenterX * fFloatValue);
                sourceView.setTranslationY(iCenterY * fFloatValue);
                sourceView.setScaleX((fWidth * fFloatValue) + 1.0f);
                sourceView.setScaleY((fHeight * fFloatValue) + 1.0f);
                List<View> list = EmptyList;
                View view2 = sourceView;
                float f3 = fHeight;
                List<Float> list2 = arrayList;
                int i4 = 0;
                for (Object obj : list) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View view3 = (View) obj;
                    float f4 = (f3 * fFloatValue) + 1.0f;
                    view3.setScaleX((1.0f / view2.getScaleX()) * f4);
                    view3.setScaleY((1.0f / view2.getScaleY()) * f4);
                    view3.setTranslationX(list2.get(i4).floatValue() * fFloatValue);
                    i4 = i5;
                }
                return Unit.INSTANCE;
            }
        });
    }
}
