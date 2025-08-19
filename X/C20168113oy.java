package X;

import com.bytedance.lighten.core.Lighten;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13oy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20168113oy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(final List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty()) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.04HA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Video video;
                    for (Aweme aweme : list) {
                        if (aweme != null && (video = aweme.getVideo()) != null) {
                            Lighten.load(C2227308hI.LIZ(video.getOriginCover())).LIZIZ();
                        }
                    }
                }
            });
        }
    }

    public static void LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Aweme aweme = (Aweme) it.next();
                if (C20167913ow.LIZ.LIZIZ() != null && aweme != null && !aweme.isLive()) {
                    C13S7.LJIIJ(819200, aweme);
                }
            }
        }
    }
}
