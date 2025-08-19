package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14MQ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14MQ {
    public final Context LIZ;
    public final FeedScene LIZIZ;
    public final Aweme LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final View LJI;
    public final View LJII;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C14MQ(Context context, FeedScene feedScene, Aweme aweme, int i, View view, int i2) {
        long j;
        View view2 = view;
        if ((i2 & 64) != 0) {
            j = -1;
        } else {
            j = 0;
        }
        this(context, feedScene, aweme, i, false, j, null, (i2 & 256) != 0 ? null : view2);
    }

    public C14MQ(Context context, FeedScene scene, Aweme aweme, int i, boolean z, long j, View view, View view2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = context;
        this.LIZIZ = scene;
        this.LIZJ = aweme;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = j;
        this.LJI = view;
        this.LJII = view2;
    }
}
