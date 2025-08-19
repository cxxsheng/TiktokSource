package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ly5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564380Ly5 {
    public final HashMap<View, Integer> LIZ = new HashMap<>();

    public final void LIZIZ() {
        for (Map.Entry<View, Integer> entry : this.LIZ.entrySet()) {
            entry.getKey().setImportantForAccessibility(entry.getValue().intValue());
        }
        this.LIZ.clear();
    }

    public final void LIZ(int i, ViewGroup viewGroup) {
        this.LIZ.clear();
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() != i) {
                    this.LIZ.put(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getImportantForAccessibility()));
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setImportantForAccessibility(4);
                }
            }
        }
    }
}
