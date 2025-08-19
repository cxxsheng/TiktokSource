package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.07rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2036407rb {
    public static C2036507rc LIZ(Fragment fragment, String str) {
        FragmentActivity activity;
        if (fragment == null || str == null || !fragment.isAdded() || (activity = fragment.getActivity()) == null) {
            return null;
        }
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(activity);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sdc-");
        sb.append(activity.getClass().getSimpleName());
        sb.append('-');
        sb.append(str);
        return (C2036507rc) viewModelProviderOf.get(StringBuilderCache.release(sb), C2036507rc.class);
    }
}
