package X;

import com.ss.android.ugc.aweme.feedliveshare.lifecycle.FeedShareActionManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Lo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19273310Lo {
    public final FeedShareActionManager LIZ() {
        if (FeedShareActionManager.LJ == null) {
            synchronized (this) {
                if (FeedShareActionManager.LJ == null) {
                    FeedShareActionManager.LJ = new FeedShareActionManager();
                }
            }
        }
        FeedShareActionManager feedShareActionManager = FeedShareActionManager.LJ;
        Intrinsics.checkNotNull(feedShareActionManager);
        return feedShareActionManager;
    }
}
