package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0AuX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281900AuX {
    public static final View LIZ(int i, View view) {
        if (view == null) {
            return null;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent instanceof ViewGroup) {
                View view2 = (View) parent;
                if (view2.getId() == R.id.css) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i) == null) {
                        return null;
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, i);
                }
            }
        }
        return null;
    }
}
