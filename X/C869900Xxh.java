package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xxh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869900Xxh {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View... views) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(views, "views");
        for (View view : views) {
            if (view != null) {
                view.setBackgroundColor(0);
            }
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i));
                }
            }
        }
    }
}
