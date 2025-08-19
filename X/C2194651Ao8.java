package X;

import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ao8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194651Ao8 extends C2194581Ao1 {
    public static final /* synthetic */ int LJIILL = 0;
    public final String LIZ;
    public String LIZIZ;
    public List<String> LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final long LJII;
    public final Map<String, String> LJIIIIZZ;
    public final HashMap<String, String> LJIIIZ;
    public final Long LJIIJ;
    public final MusicPreviewInfoStruct LJIIJJI;
    public final MusicDiversion LJIIL;
    public final boolean LJIILIIL;
    public final long LJIILJJIL;

    @Override // X.C2194581Ao1
    public final String getAlbumName() {
        return this.LJI;
    }

    @Override // X.C2194581Ao1
    public final String getArtistName() {
        return this.LJFF;
    }

    @Override // X.C2194581Ao1
    public final String getCoverUrl() {
        return this.LIZLLL;
    }

    @Override // X.C2194581Ao1
    public final Long getDspStatus() {
        return this.LJIIJ;
    }

    @Override // X.C2194581Ao1
    public final long getDuration() {
        return this.LJII;
    }

    @Override // X.C2194581Ao1
    public final Map<String, String> getExtras() {
        return this.LJIIIIZZ;
    }

    @Override // X.C2194581Ao1
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.C2194581Ao1
    public final HashMap<String, String> getLoggerExtras() {
        return this.LJIIIZ;
    }

    @Override // X.C2194581Ao1
    public final MusicDiversion getMusicDiversion() {
        return this.LJIIL;
    }

    @Override // X.C2194581Ao1
    public final long getPlayDuration() {
        return this.LJIILJJIL;
    }

    @Override // X.C2194581Ao1
    public final String getPlayUri() {
        return this.LIZIZ;
    }

    @Override // X.C2194581Ao1
    public final List<String> getPlayUrl() {
        return this.LIZJ;
    }

    @Override // X.C2194581Ao1
    public final MusicPreviewInfoStruct getPreviewInfoStruct() {
        return this.LJIIJJI;
    }

    @Override // X.C2194581Ao1
    public final String getSongName() {
        return this.LJ;
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    @Override // X.C2194581Ao1
    public final void setPlayUrl(List<String> list) {
        this.LIZJ = list;
    }

    @Override // X.C2194581Ao1
    public final void setPlayUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C2194651Ao8.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.musiclist.player.base.MusicDataSource");
        C2194651Ao8 c2194651Ao8 = (C2194651Ao8) obj;
        if (Intrinsics.areEqual(this.LIZ, c2194651Ao8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2194651Ao8.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C2194651Ao8(Music mOriginData, String id, String playUri, List<String> list, String coverUrl, String songName, String artistName, String albumName, long j, Map<String, String> extras, HashMap<String, String> loggerExtras, Long l, MusicPreviewInfoStruct musicPreviewInfoStruct, MusicDiversion musicDiversion, boolean z, long j2) {
        Intrinsics.checkNotNullParameter(mOriginData, "mOriginData");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(playUri, "playUri");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(songName, "songName");
        Intrinsics.checkNotNullParameter(artistName, "artistName");
        Intrinsics.checkNotNullParameter(albumName, "albumName");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(loggerExtras, "loggerExtras");
        this.LIZ = id;
        this.LIZIZ = playUri;
        this.LIZJ = list;
        this.LIZLLL = coverUrl;
        this.LJ = songName;
        this.LJFF = artistName;
        this.LJI = albumName;
        this.LJII = j;
        this.LJIIIIZZ = extras;
        this.LJIIIZ = loggerExtras;
        this.LJIIJ = l;
        this.LJIIJJI = musicPreviewInfoStruct;
        this.LJIIL = musicDiversion;
        this.LJIILIIL = z;
        this.LJIILJJIL = j2;
    }
}
