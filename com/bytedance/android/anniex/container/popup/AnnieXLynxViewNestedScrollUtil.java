package com.bytedance.android.anniex.container.popup;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.lynx.tasm.LynxView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AnnieXLynxViewNestedScrollUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(LynxView lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        final View viewLIZ = LIZ(lynxView, AFLambdaS358S0000000_6.get$arr$(6));
        if (viewLIZ instanceof ViewPager) {
            final ArrayList arrayList = new ArrayList();
            ViewPager viewPager = (ViewPager) viewLIZ;
            if (viewPager != null) {
                viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.bytedance.android.anniex.container.popup.AnnieXLynxViewNestedScrollUtil$handleNestedScrollWithVp$1
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                        boolean z;
                        if (arrayList.size() != ((ViewGroup) viewLIZ).getChildCount()) {
                            arrayList.clear();
                            int childCount = ((ViewGroup) viewLIZ).getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                List<RecyclerView> list = arrayList;
                                View childAt = ((ViewGroup) viewLIZ).getChildAt(i2);
                                Intrinsics.checkNotNullExpressionValue(childAt, "vp.getChildAt(i)");
                                View viewLIZ2 = AnnieXLynxViewNestedScrollUtil.LIZ(childAt, AFLambdaS358S0000000_6.get$arr$(5));
                                if (!(viewLIZ2 instanceof RecyclerView)) {
                                    viewLIZ2 = null;
                                }
                                list.add(viewLIZ2);
                            }
                        }
                        int i3 = 0;
                        for (Object obj : arrayList) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            RecyclerView recyclerView = (RecyclerView) obj;
                            if (recyclerView != null) {
                                if (i3 == i) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                recyclerView.setNestedScrollingEnabled(z);
                            }
                            i3 = i4;
                        }
                    }
                });
            }
        }
    }

    public static View LIZ(View v, Function1 predicate) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        if (((Boolean) predicate.invoke(v)).booleanValue()) {
            return v;
        }
        if (!(v instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) v;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            Intrinsics.checkNotNullExpressionValue(childAt, "v.getChildAt(i)");
            View viewLIZ = LIZ(childAt, predicate);
            if (viewLIZ != null) {
                return viewLIZ;
            }
        }
        return null;
    }
}
