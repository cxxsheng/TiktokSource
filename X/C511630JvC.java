package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C511630JvC {
    public static final View LIZ(View view, Function1<? super View, Boolean> condition) {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(condition, "condition");
        if (condition.invoke(view).booleanValue()) {
            return view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (condition.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).booleanValue() && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (viewLIZ = LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, condition)) != null) {
                return viewLIZ;
            }
        }
        return null;
    }
}
