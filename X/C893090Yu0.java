package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.helper.AmbientBackgroundHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893090Yu0 {
    @JvmStatic
    public static AmbientBackgroundHelper LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return (AmbientBackgroundHelper) C893080Ytz.LIZIZ(fragmentActivity, true).get(AmbientBackgroundHelper.class);
    }
}
