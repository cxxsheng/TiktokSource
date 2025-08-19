package X;

import com.ss.android.ugc.aweme.dsp.playlist.dispatch.MusicPlaylistChangeDispatcher;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188081AdX {
    public static void LIZ(InterfaceC2190111Ago listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
        MusicPlaylistChangeDispatcher.LIZLLL().LIZ(listener);
    }

    public static void LIZIZ(InterfaceC2190111Ago listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Lazy lazy = MusicPlaylistChangeDispatcher.LIZ;
        MusicPlaylistChangeDispatcher.LIZLLL().LIZ.remove(listener);
    }
}
