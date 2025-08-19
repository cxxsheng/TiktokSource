package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;

/* renamed from: X.0Mbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576000Mbj {
    public static C576010Mbk LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            if (ImEnterChatFragmentExp.LIZIZ()) {
                return (C576010Mbk) C1727890uxM.LIZ(fragmentActivity).get(C576010Mbk.class);
            }
            return (C576010Mbk) ViewModelProviders.of(fragmentActivity).get(C576010Mbk.class);
        }
        return new C576010Mbk();
    }
}
