package X;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R8O, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R8O extends AbstractC695140R8j<Unit> {
    public final Activity LIZ;

    public C0R8O(FragmentActivity activity, Intent intent, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(intent, "intent");
        this.LIZ = activity;
    }
}
