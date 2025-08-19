package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707030uPi {
    public static C778050UXg LIZ(Context context) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        if (ImEnterChatFragmentExp.LIZIZ()) {
            return (C778050UXg) C1727890uxM.LIZ(fragmentActivity).get(C778050UXg.class);
        }
        return (C778050UXg) ViewModelProviders.of(fragmentActivity).get(C778050UXg.class);
    }
}
