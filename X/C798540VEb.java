package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VEb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798540VEb {
    public static final NextLiveData<C0V3D> LIZ = new NextLiveData<>();

    @JvmStatic
    public static final void LIZ(FragmentActivity fragmentActivity, Observer observer, boolean z) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (z) {
            LIZ.observeForever(observer, false);
        } else {
            if (fragmentActivity == null) {
                return;
            }
            LIZ.observe(fragmentActivity, observer);
        }
    }
}
