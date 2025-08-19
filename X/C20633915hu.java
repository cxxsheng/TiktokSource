package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20633915hu {
    @JvmStatic
    public static final void LIZ(List showedList, ViewGroup parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(showedList, "showedList");
        int childCount = parentView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(parentView, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof CommonItemView)) {
                Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
                if (tag == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                } else if (tag instanceof String) {
                    String str = (String) tag;
                    if (!TextUtils.isEmpty(str) && !showedList.contains(str)) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                    }
                } else if (tag instanceof C20635015i5) {
                    String str2 = ((C20635015i5) tag).LIZ;
                    if (!TextUtils.isEmpty(str2) && !showedList.contains(str2)) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                    }
                }
            }
        }
    }
}
