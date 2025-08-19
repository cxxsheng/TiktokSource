package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1362890lSe {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(C1362470lRy lyricsConfig, String str) {
        Intrinsics.checkNotNullParameter(lyricsConfig, "lyricsConfig");
        if (str == null) {
            return 0;
        }
        TextView textView = new TextView(AppContextManager.INSTANCE.getApplicationContext());
        textView.setText(str);
        textView.setTextSize(lyricsConfig.LJII());
        textView.setMaxWidth(lyricsConfig.LJIIJ() - (lyricsConfig.LJFF() * 2));
        textView.measure(View.MeasureSpec.makeMeasureSpec(lyricsConfig.LJIIJ(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        return textView.getMeasuredHeight() + (lyricsConfig.LJI() * 2);
    }

    public static AbstractC2194381Anh LIZIZ(C2192911AlK c2192911AlK, C2192731Al2 c2192731Al2) {
        PlaybackState playbackStateLIZ;
        if (c2192911AlK != null && (c2192911AlK.LJIJJLI() || Intrinsics.areEqual(c2192911AlK.LJIJJ(), Boolean.TRUE))) {
            return c2192911AlK;
        }
        if (c2192731Al2 != null && (c2192731Al2.LJIJJLI() || Intrinsics.areEqual(c2192731Al2.LJIJJ(), Boolean.TRUE))) {
            return c2192731Al2;
        }
        PlaybackState playbackStateLIZ2 = null;
        if (c2192731Al2 != null) {
            playbackStateLIZ = c2192731Al2.LIZ();
        } else {
            playbackStateLIZ = null;
        }
        PlaybackState playbackState = PlaybackState.PLAYBACK_STATE_STOPPED;
        if (playbackStateLIZ != playbackState) {
            return c2192731Al2;
        }
        if (c2192911AlK != null) {
            playbackStateLIZ2 = c2192911AlK.LIZ();
        }
        if (playbackStateLIZ2 == playbackState) {
            return c2192731Al2;
        }
        return c2192911AlK;
    }
}
