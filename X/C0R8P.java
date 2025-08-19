package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.common.ShareContext;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R8P, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R8P extends AbstractC695140R8j<Unit> {
    public final Activity LIZ;
    public final ShareContext LIZIZ;

    public C0R8P(ShareContext shareContext, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        this.LIZ = activity;
        this.LIZIZ = shareContext;
    }
}
