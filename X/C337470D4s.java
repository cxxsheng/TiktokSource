package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0D4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337470D4s {
    public static final void LJ(RecyclerView recyclerView) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            Integer numValueOf = Integer.valueOf(adapter.getItemCount());
            if (numValueOf.intValue() > 0 && 1 != 0) {
                numValueOf.intValue();
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    linearLayoutManager.scrollToPositionWithOffset(0, 0);
                } else {
                    recyclerView.scrollToPosition(0);
                }
            }
        }
    }

    public static void LJIIIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().cancel();
        view.setVisibility(0);
        view.animate().alpha(1.0f).setListener(null).setDuration(200L).start();
    }

    public static final void LJIIIIZZ(int i, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextSize(1, i);
    }

    public static final View LIZIZ(ViewGroup viewGroup, Function1 predict) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(predict, "predict");
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Intrinsics.checkNotNull(childAt);
            if (((Boolean) predict.invoke(childAt)).booleanValue()) {
                return childAt;
            }
        }
        return null;
    }

    public static final boolean LIZLLL(View view, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (motionEvent == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i;
        int measuredHeight = view.getMeasuredHeight() + i2;
        int rawX = (int) motionEvent.getRawX();
        int rawY = (int) motionEvent.getRawY();
        if ((i == 0 && i2 == 0) || i2 > rawY || rawY > measuredHeight || rawX < i || rawX > measuredWidth) {
            return false;
        }
        return true;
    }

    public static final View LJIIJ(ViewGroup viewGroup, String refId) {
        ViewGroup viewGroup2;
        View viewLJIIJ;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(refId, "refId");
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            View view = (View) it2.next();
            if (Intrinsics.areEqual(view.getTag(), refId)) {
                return view;
            }
            if ((view instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view) != null && (viewLJIIJ = LJIIJ(viewGroup2, refId)) != null) {
                return viewLJIIJ;
            }
        }
        return null;
    }

    public static final View LIZ(final float f, final float f2, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        return LIZIZ(viewGroup, new Function1<View, Boolean>() { // from class: com.bytedance.android.shopping.extensions.ViewExtensionsKt$findChildUnder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(View view) {
                View it = view;
                Intrinsics.checkNotNullParameter(it, "it");
                float f3 = f;
                float f4 = f2;
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(it, iArr);
                boolean z = false;
                int i = iArr[0];
                int width = it.getWidth() + i;
                int i2 = (int) f3;
                if (i <= i2 && i2 <= width) {
                    int i3 = iArr[1];
                    int height = it.getHeight() + i3;
                    int i4 = (int) f4;
                    if (i3 <= i4 && i4 <= height) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
        });
    }

    public static void LIZJ(int i, final View view, final boolean z) {
        long j;
        if ((i & 1) != 0) {
            j = 200;
        } else {
            j = 0;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.animate().cancel();
        view.animate().alpha(0.0f).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: X.04X7
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    view.setVisibility(4);
                }
            }
        }).start();
    }

    public static final void LJFF(TextView textView, Paint paint, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (i >= 0 && i <= 1000 && Build.VERSION.SDK_INT >= 28 && paint != null) {
            Typeface typeface = paint.getTypeface();
            Typeface typeface2 = paint.getTypeface();
            if (typeface2 != null && typeface2.getStyle() == 2) {
                z = true;
            } else {
                z = false;
            }
            paint.setTypeface(Typeface.create(typeface, i, z));
        }
    }

    public static final void LJI(View view, boolean z, float f, float f2, float f3, float f4) {
        final float dpFloat = f4;
        final float dpFloat2 = f3;
        final float dpFloat3 = f2;
        final float dpFloat4 = f;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (z) {
            dpFloat4 = DimensUtilKt.getDpFloat(Float.valueOf(dpFloat4));
        }
        if (z) {
            dpFloat3 = DimensUtilKt.getDpFloat(Float.valueOf(dpFloat3));
        }
        if (z) {
            dpFloat2 = DimensUtilKt.getDpFloat(Float.valueOf(dpFloat2));
        }
        if (z) {
            dpFloat = DimensUtilKt.getDpFloat(Float.valueOf(dpFloat));
        }
        Float fMaxOrNull = ArraysKt___ArraysKt.maxOrNull(new float[]{dpFloat4, dpFloat3, dpFloat2, dpFloat});
        if (fMaxOrNull != null) {
            final float fFloatValue = fMaxOrNull.floatValue();
            if (fFloatValue > 0.0f) {
                view.setClipToOutline(true);
                view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0468
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view2, Outline outline) {
                        int i;
                        int i2;
                        int width;
                        int height;
                        Intrinsics.checkNotNullParameter(view2, "view");
                        Intrinsics.checkNotNullParameter(outline, "outline");
                        float fMin = Math.min(Math.min(view2.getWidth(), view2.getHeight()) / 2, fFloatValue);
                        float f5 = dpFloat4;
                        if (f5 <= 0.0f && dpFloat <= 0.0f) {
                            i = -((int) fMin);
                        } else {
                            i = 0;
                        }
                        if (f5 <= 0.0f && dpFloat3 <= 0.0f) {
                            i2 = -((int) fMin);
                        } else {
                            i2 = 0;
                        }
                        if (dpFloat3 <= 0.0f && dpFloat2 <= 0.0f) {
                            width = view2.getWidth() + ((int) fMin);
                        } else {
                            width = view2.getWidth();
                        }
                        if (dpFloat <= 0.0f && dpFloat2 <= 0.0f) {
                            height = view2.getHeight() + ((int) fMin);
                        } else {
                            height = view2.getHeight();
                        }
                        outline.setRoundRect(i, i2, width, height, fMin);
                    }
                });
                return;
            }
        }
        view.setClipToOutline(false);
        view.setOutlineProvider(null);
    }
}
