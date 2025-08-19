package X;

import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackLyric;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Atd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198061Atd {
    public static final /* synthetic */ int LIZ = 0;

    public static TrackLyric LIZ(Track track, NetLyricsLanguage translationLanguage) {
        Map<NetLyricsLanguage, TrackLyric> langTranslations;
        Intrinsics.checkNotNullParameter(track, "<this>");
        Intrinsics.checkNotNullParameter(translationLanguage, "translationLanguage");
        TrackLyric trackLyric = track.getTrackLyric();
        if (trackLyric != null && (langTranslations = trackLyric.getLangTranslations()) != null) {
            return langTranslations.get(translationLanguage);
        }
        return null;
    }
}
