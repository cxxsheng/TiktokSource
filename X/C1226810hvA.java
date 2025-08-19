package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.aweme.hangout.bridge.HangoutPageBridge;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0hvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1226810hvA {
    public static HangoutPageBridge LIZ() {
        FragmentActivity fragmentActivity;
        Activity mainActivity = ActivityStack.getMainActivity();
        if (!(mainActivity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) mainActivity) == null) {
            return null;
        }
        return (HangoutPageBridge) ViewModelProviders.of(fragmentActivity).get(HangoutPageBridge.class);
    }
}
