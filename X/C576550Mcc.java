package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;

/* renamed from: X.0Mcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576550Mcc {
    public static C576540Mcb LIZ(Context context) {
        FragmentActivity fragmentActivity;
        C576560Mcd c576560Mcd;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            if (ImEnterChatFragmentExp.LIZIZ()) {
                c576560Mcd = (C576560Mcd) C1727890uxM.LIZ(fragmentActivity).get(C576560Mcd.class);
            } else {
                c576560Mcd = (C576560Mcd) ViewModelProviders.of(fragmentActivity).get(C576560Mcd.class);
            }
            return c576560Mcd.a;
        }
        return new C576540Mcb();
    }
}
