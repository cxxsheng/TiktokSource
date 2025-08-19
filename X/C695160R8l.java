package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695160R8l extends AbstractC695140R8j<Unit> {
    public final Activity LIZ;
    public final C0R5C LIZIZ;
    public final ShortVideoContext LIZJ;
    public final int LIZLLL;

    public C695160R8l(FragmentActivity activity, C0R5C recordComponentModel, ShortVideoContext shortVideoContext, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recordComponentModel, "recordComponentModel");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = activity;
        this.LIZIZ = recordComponentModel;
        this.LIZJ = shortVideoContext;
        this.LIZLLL = i;
    }
}
