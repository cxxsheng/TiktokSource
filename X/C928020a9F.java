package X;

import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.platformplayer.LivePlatformPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a9F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928020a9F {
    public static final C928020a9F LIZ = new C928020a9F();

    public final LivePlatformPlayer LIZ(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        return new LivePlatformPlayer(container, "homepage_square", "double_cover", 1, 1L, 3);
    }

    public final LivePlatformPlayer LIZIZ(FrameLayout container, String enterFromMerge, String enterMethod, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        return new LivePlatformPlayer(container, enterFromMerge, enterMethod, i, -1L, 0);
    }
}
