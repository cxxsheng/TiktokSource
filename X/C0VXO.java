package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VXO, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VXO {
    public static final NextLiveData<C0VXN> LIZ = new NextLiveData<>();

    @JvmStatic
    public static final void LIZ(FragmentActivity fragmentActivity, Observer observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (fragmentActivity == null) {
            return;
        }
        LIZ.observe(fragmentActivity, observer);
    }
}
