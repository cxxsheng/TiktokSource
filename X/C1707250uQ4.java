package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;

/* renamed from: X.0uQ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707250uQ4 {
    public static C0G8G LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        if (ImEnterChatFragmentExp.LIZIZ()) {
            return (C0G8G) C1727890uxM.LIZ(fragmentActivity).get(C0G8G.class);
        }
        return (C0G8G) ViewModelProviders.of(fragmentActivity).get(C0G8G.class);
    }
}
