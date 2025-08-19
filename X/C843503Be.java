package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.03Be, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C843503Be {
    public static C1181600gkF LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        try {
            return (C1181600gkF) ViewModelProviders.of(fragmentActivity).get(C1181600gkF.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.selects.ShopSelectStatusViewModel$Companion", "g", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
