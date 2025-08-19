package X;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.dsp.common.arch.MDBaseFragment;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AuF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198441AuF {
    public static final LongLyricsTheme LIZ(MDBaseFragment mDBaseFragment) {
        Bundle arguments;
        LongLyricsTheme longLyricsTheme;
        LongLyricsTheme longLyricsTheme2;
        Intrinsics.checkNotNullParameter(mDBaseFragment, "<this>");
        Bundle arguments2 = mDBaseFragment.getArguments();
        if (arguments2 == null || (longLyricsTheme2 = (LongLyricsTheme) arguments2.getParcelable("key_long_lyrics_data")) == null) {
            Fragment parentFragment = mDBaseFragment.getParentFragment();
            if (parentFragment == null || (arguments = parentFragment.getArguments()) == null || (longLyricsTheme = (LongLyricsTheme) arguments.getParcelable("key_long_lyrics_data")) == null) {
                Parcelable.Creator<LongLyricsTheme> creator = LongLyricsTheme.CREATOR;
                return LongLyricsTheme.f11286J;
            }
            return longLyricsTheme;
        }
        return longLyricsTheme2;
    }
}
