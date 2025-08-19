package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;

/* renamed from: X.15Bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20521915Bu {
    public static final void LIZ(View view) {
        ViewGroup viewGroup;
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }
}
