package X;

import com.ss.android.ugc.aweme.longervideo.landscape.common.ConstantsKt;
import com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.099w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23689099w {
    public static final /* synthetic */ int LIZ = 0;

    public static PlaybackMode LIZ(boolean z, PlaybackMode defaultValue) {
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        int i = ConstantsKt.LIZ().getInt("landscape_playback_mode", defaultValue.getIndex());
        if (z) {
            PlaybackMode.Companion.getClass();
            return C23688099v.LIZIZ(i);
        }
        if (i == PlaybackMode.AUTO_NEXT.getIndex()) {
            return PlaybackMode.REPEAT_CURRENT;
        }
        PlaybackMode.Companion.getClass();
        return C23688099v.LIZIZ(i);
    }
}
