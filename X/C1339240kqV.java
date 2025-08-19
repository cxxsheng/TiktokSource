package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.music.model.Music;

/* renamed from: X.0kqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339240kqV {
    public final Aweme LIZ;
    public final String LIZIZ;
    public final Music LIZJ;
    public final Boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final VideoItemParams LJIIIIZZ;

    public C1339240kqV(Aweme aweme, VideoItemParams videoItemParams, String str) {
        Music music;
        Boolean boolValueOf;
        String aid;
        boolean zBooleanValue;
        Boolean bool;
        Boolean bool2;
        this.LIZ = aweme;
        this.LIZIZ = str;
        if (aweme != null) {
            music = aweme.getMusic();
        } else {
            music = null;
        }
        this.LIZJ = music;
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(aweme.isAd());
        } else {
            boolValueOf = null;
        }
        this.LIZLLL = boolValueOf;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        this.LJ = aid;
        this.LJFF = aweme != null ? aweme.getAuthorUid() : null;
        boolean zBooleanValue2 = false;
        if (aweme != null && (bool2 = aweme.isKaraoke) != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.LJI = zBooleanValue;
        if (aweme != null && (bool = aweme.isDuetSing) != null) {
            zBooleanValue2 = bool.booleanValue();
        }
        this.LJII = zBooleanValue2;
        this.LJIIIIZZ = videoItemParams;
    }

    public C1339240kqV(Music music, Boolean bool, String str, String str2, String str3) {
        this.LIZJ = music;
        this.LIZLLL = bool;
        this.LJ = str;
        this.LJFF = str2;
        this.LIZIZ = str3;
        this.LJI = false;
        this.LJII = false;
    }
}
