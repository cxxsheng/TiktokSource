package X;

import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;

/* renamed from: X.0YNY, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNY {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(int i, int i2, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewStub viewStub;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStub) && (viewStub = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            viewStub.setLayoutResource(i2);
            View viewInflate = viewStub.inflate();
            if (viewInflate != null) {
                return viewInflate;
            }
        }
        return null;
    }
}
