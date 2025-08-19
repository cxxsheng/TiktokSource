package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1191080gzX {
    public final FragmentActivity LIZ;
    public final Object LIZIZ;
    public final int[] LIZJ;
    public final boolean LIZLLL;
    public final C1201090hFg LJ;

    public C1191080gzX(FragmentActivity activity, VideoItemParams videoItemParams, int[] containerSize, C1201090hFg mobParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(containerSize, "containerSize");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = activity;
        this.LIZIZ = videoItemParams;
        this.LIZJ = containerSize;
        this.LIZLLL = true;
        this.LJ = mobParams;
    }
}
