package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.helper.ambient.ScrollHeadBgHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893100Yu1 {
    @JvmStatic
    public static ScrollHeadBgHelper LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return (ScrollHeadBgHelper) C893080Ytz.LIZIZ(fragmentActivity, true).get(ScrollHeadBgHelper.class);
    }
}
