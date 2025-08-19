package X;

import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0teD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1677580teD {
    public static WeakReference<VideoSurfaceHolder> LIZ;
    public static Runnable LIZIZ;

    @JvmStatic
    public static final void LIZ(VideoSurfaceHolder videoSurfaceHolder, boolean z) {
        ISimplifyPlayer iSimplifyPlayer;
        if (videoSurfaceHolder != null) {
            LIZ = new WeakReference<>(videoSurfaceHolder);
            return;
        }
        if (z) {
            LIZ = null;
        }
        WeakReference<ISimplifyPlayer> weakReference = C20059413Tx.LJIILJJIL;
        if (weakReference != null && (iSimplifyPlayer = weakReference.get()) != null) {
            iSimplifyPlayer.execCommand(C1298360jmZ.c);
        }
        Runnable runnable = LIZIZ;
        if (runnable != null) {
            runnable.run();
        }
        LIZIZ = null;
    }
}
