package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.helper.PhotoSearchGuideHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yy6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895630Yy6 {
    @JvmStatic
    public static PhotoSearchGuideHelper LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return ((C895640Yy7) ViewModelProviders.of(activity).get(C895640Yy7.class)).a;
    }
}
