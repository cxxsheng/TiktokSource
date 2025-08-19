package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.lang.ref.WeakReference;

/* renamed from: X.13bH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20083213bH {
    public static String LIZ;
    public static WeakReference<InterfaceC1690710tzO> LIZIZ;
    public static WeakReference<Aweme> LIZJ;

    public static void LIZ(Video video) {
        if (video == null || video.getPlayAddr() == null) {
            return;
        }
        LIZ = video.getPlayAddr().getSourceId();
    }
}
