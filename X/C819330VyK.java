package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819330VyK {
    @JvmStatic
    public static C819580Vyj LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return new C819580Vyj();
        }
        Activity activity = ViewUtils.getActivity(fragmentActivity);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C819580Vyj value = ((C819320VyJ) ViewModelProviders.of((FragmentActivity) activity).get(C819320VyJ.class)).a.getValue();
        if (value == null) {
            return new C819580Vyj();
        }
        return value;
    }
}
