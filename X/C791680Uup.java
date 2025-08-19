package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.commentv3.data.SliceHeight;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791680Uup {
    public static final void LIZ(AnonymousClass0499 anonymousClass0499, int i, Function1<? super Integer, Integer> toSlcDp) {
        Intrinsics.checkNotNullParameter(anonymousClass0499, "<this>");
        Intrinsics.checkNotNullParameter(toSlcDp, "toSlcDp");
        if (i == SliceHeight.MATCH_PARENT.getHeight()) {
            anonymousClass0499.getLayoutParams().height = -1;
            return;
        }
        if (i == SliceHeight.WRAP_CONTENT.getHeight()) {
            anonymousClass0499.getLayoutParams().height = -2;
        } else {
            if (i <= 0) {
                return;
            }
            anonymousClass0499.getLayoutParams().height = toSlcDp.invoke(Integer.valueOf(i)).intValue();
        }
    }

    public static final void LIZIZ(View view, Object obj, Function1<? super Integer, Integer> toSlcDp) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(toSlcDp, "toSlcDp");
        int iIntValue4 = 0;
        if (obj != null && (obj instanceof List)) {
            List<Integer> listLJFF = C621002Np.LJFF((List) obj);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
            Iterator<Integer> it = listLJFF.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(toSlcDp.invoke(Integer.valueOf(it.next().intValue())).intValue()));
            }
            int size = arrayList.size();
            if (size != 1) {
                if (size != 4) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams4.topMargin = 0;
                        marginLayoutParams4.rightMargin = 0;
                        marginLayoutParams4.bottomMargin = 0;
                        marginLayoutParams4.leftMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams4);
                        return;
                    }
                    return;
                }
                Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer num3 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2);
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                Integer num4 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 3);
                if (num4 != null) {
                    iIntValue4 = num4.intValue();
                }
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
                    return;
                }
                marginLayoutParams3.topMargin = iIntValue;
                marginLayoutParams3.rightMargin = iIntValue2;
                marginLayoutParams3.bottomMargin = iIntValue3;
                marginLayoutParams3.leftMargin = iIntValue4;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams3);
                return;
            }
            Integer num5 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
            if (num5 != null) {
                iIntValue4 = num5.intValue();
            }
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
                return;
            }
            marginLayoutParams2.topMargin = iIntValue4;
            marginLayoutParams2.rightMargin = iIntValue4;
            marginLayoutParams2.bottomMargin = iIntValue4;
            marginLayoutParams2.leftMargin = iIntValue4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            marginLayoutParams.leftMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    public static final void LIZJ(View view, Object obj, Function1<? super Integer, Integer> toSlcDp) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(toSlcDp, "toSlcDp");
        int iIntValue4 = 0;
        if (obj != null && (obj instanceof List)) {
            List<Integer> listLJFF = C621002Np.LJFF((List) obj);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
            Iterator it = ((ArrayList) listLJFF).iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(toSlcDp.invoke(Integer.valueOf(((Number) it.next()).intValue())).intValue()));
            }
            int size = arrayList.size();
            if (size != 1) {
                if (size != 4) {
                    view.setPadding(0, 0, 0, 0);
                    return;
                }
                Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1);
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Integer num3 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2);
                if (num3 != null) {
                    iIntValue3 = num3.intValue();
                } else {
                    iIntValue3 = 0;
                }
                Integer num4 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 3);
                if (num4 != null) {
                    iIntValue4 = num4.intValue();
                }
                view.setPadding(iIntValue4, iIntValue, iIntValue2, iIntValue3);
                return;
            }
            Integer num5 = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
            if (num5 != null) {
                iIntValue4 = num5.intValue();
            }
            view.setPadding(iIntValue4, iIntValue4, iIntValue4, iIntValue4);
            return;
        }
        view.setPadding(0, 0, 0, 0);
    }
}
