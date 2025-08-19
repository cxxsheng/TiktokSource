package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.MusicAnchorType;
import com.ss.android.ugc.aweme.music.model.Music;

/* renamed from: X.0kqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339290kqa {
    public static MusicAnchorType LIZIZ(Aweme aweme, String str) {
        Music music;
        Boolean boolValueOf;
        Boolean bool;
        Boolean bool2 = null;
        if (aweme != null) {
            music = aweme.getMusic();
            boolValueOf = Boolean.valueOf(aweme.isAd());
            bool = aweme.isKaraoke;
            bool2 = aweme.isDuetSing;
        } else {
            music = null;
            boolValueOf = null;
            bool = null;
        }
        return LIZ(aweme, music, boolValueOf, str, bool, bool2);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.MusicAnchorType LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r13, com.ss.android.ugc.aweme.music.model.Music r14, java.lang.Boolean r15, java.lang.String r16, java.lang.Boolean r17, java.lang.Boolean r18) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1339290kqa.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.music.model.Music, java.lang.Boolean, java.lang.String, java.lang.Boolean, java.lang.Boolean):com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.MusicAnchorType");
    }
}
