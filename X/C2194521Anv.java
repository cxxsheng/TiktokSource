package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.PlayBackgroundRightStatus;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.music.model.MusicDiversion;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.musicdsp.MusicPermission;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Anv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2194521Anv extends C2194581Ao1 {
    public static final /* synthetic */ int LJJI = 0;
    public final MDMediaStruct LIZ;
    public final C2189241AfP LIZIZ;
    public final long LIZJ;
    public String LIZLLL;
    public int LJ;
    public String LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public Long LJIILIIL;
    public CollectStatus LJIILJJIL;
    public boolean LJIILL;
    public UrlModel LJIILLIIL;
    public ArrayList<UrlModel> LJIIZILJ;
    public CopyrightStatus LJIJ;
    public PlayBackgroundRightStatus LJIJI;
    public MusicPermission LJIJJ;
    public final HashMap<String, String> LJIJJLI;
    public String LJIL;
    public List<String> LJJ;

    @Override // X.C2194581Ao1
    public final long getPlayDuration() {
        return this.LIZJ;
    }

    @Override // X.C2194581Ao1
    public final String getPlayUri() {
        return this.LJIL;
    }

    @Override // X.C2194581Ao1
    public final List<String> getPlayUrl() {
        return this.LJJ;
    }

    @Override // X.C2194581Ao1
    public final String getArtistName() {
        String str = this.LJIIIIZZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C2194581Ao1
    public String getId() {
        String str = this.LJFF;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.C2194581Ao1
    public final String getSongName() {
        String str = this.LJII;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean LIZ() {
        CollectStatus collectStatus = this.LJIILJJIL;
        if (collectStatus == null || !collectStatus.isCollected()) {
            return false;
        }
        return true;
    }

    @Override // X.C2194581Ao1
    public final long getDuration() {
        Long l = this.LJIILIIL;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // X.C2194581Ao1
    public final MusicDiversion getMusicDiversion() {
        MDMusic music;
        MusicDiversion musicDiversion;
        MDMediaStruct mDMediaStruct = this.LIZ;
        if (mDMediaStruct == null || (music = mDMediaStruct.getMusic()) == null || (musicDiversion = music.musicDiversion) == null) {
            return null;
        }
        return musicDiversion;
    }

    @Override // X.C2194581Ao1
    public String getSourceQueue() {
        MDMediaStruct mDMediaStruct = this.LIZ;
        if (mDMediaStruct != null) {
            return mDMediaStruct.getSourceQueue();
        }
        return null;
    }

    @Override // X.C2194581Ao1
    public boolean isInPlaylist() {
        MDMediaStruct mDMediaStruct = this.LIZ;
        if (mDMediaStruct == null || !mDMediaStruct.isInPlaylist()) {
            return false;
        }
        return true;
    }

    @Override // X.C2194581Ao1
    public final String getAlbumName() {
        MDMusic music;
        String album;
        MDMediaStruct mDMediaStruct = this.LIZ;
        if (mDMediaStruct == null || (music = mDMediaStruct.getMusic()) == null || (album = music.getAlbum()) == null) {
            return "";
        }
        return album;
    }

    @Override // X.C2194581Ao1
    public Long getDspStatus() {
        MDMusic music;
        MDMediaStruct mDMediaStruct = this.LIZ;
        if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
            return music.getDspStatus();
        }
        return null;
    }

    @Override // X.C2194581Ao1
    public MusicPreviewInfoStruct getPreviewInfoStruct() {
        MDMusic music;
        MDMediaStruct mDMediaStruct = this.LIZ;
        if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
            return music.getPreviewInfo();
        }
        return null;
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZLLL;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LJFF;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.ArrayList] */
    public final ArrayList<String> LIZJ() {
        ?? EmptyList;
        Object objFirstOrNull;
        ArrayList<UrlModel> arrayList = this.LJIIZILJ;
        if (arrayList != null) {
            EmptyList = new ArrayList();
            Iterator<UrlModel> it = arrayList.iterator();
            while (it.hasNext()) {
                List<String> urlList = it.next().getUrlList();
                if (urlList != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) != null) {
                    EmptyList.add(objFirstOrNull);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNull(EmptyList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        return (ArrayList) EmptyList;
    }

    @Override // X.C2194581Ao1
    public String getOriginMusicId() {
        MDMusic music;
        String mid;
        Long originalMusicId;
        String string;
        MDMediaStruct mDMediaStruct = this.LIZ;
        if (mDMediaStruct == null || (originalMusicId = mDMediaStruct.getOriginalMusicId()) == null || (string = originalMusicId.toString()) == null) {
            MDMediaStruct mDMediaStruct2 = this.LIZ;
            if (mDMediaStruct2 == null || (music = mDMediaStruct2.getMusic()) == null || (mid = music.getMid()) == null) {
                return "";
            }
            return mid;
        }
        return string;
    }

    @Override // X.C2194581Ao1
    public final String getCoverUrl() {
        String str;
        String str2;
        MDMusic music;
        UrlModel coverLarge;
        List<String> urlList;
        String str3;
        MDMusic music2;
        UrlModel coverMedium;
        List<String> urlList2;
        UrlModel coverThumb;
        List<String> urlList3;
        Intrinsics.checkNotNullParameter(this, "<this>");
        String str4 = "";
        if (this instanceof MDLunaDataSource) {
            String strFetchCoverUrl = ((MDLunaDataSource) this).getLunaOriginData().fetchCoverUrl(0, 0);
            if (strFetchCoverUrl == null) {
                EnsureManager.ensureNotReachHere("Src is luna, but luna src is null");
            } else {
                return strFetchCoverUrl;
            }
        } else {
            MDMediaStruct mDMediaStruct = this.LIZ;
            if (mDMediaStruct != null) {
                MDMusic music3 = mDMediaStruct.getMusic();
                if (music3 == null || (coverThumb = music3.getCoverThumb()) == null || (urlList3 = coverThumb.getUrlList()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList3)) == null) {
                    str = "";
                }
                MDMediaStruct mDMediaStruct2 = this.LIZ;
                if (mDMediaStruct2 == null || (music2 = mDMediaStruct2.getMusic()) == null || (coverMedium = music2.getCoverMedium()) == null || (urlList2 = coverMedium.getUrlList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) == null) {
                    str2 = "";
                }
                MDMediaStruct mDMediaStruct3 = this.LIZ;
                if (mDMediaStruct3 != null && (music = mDMediaStruct3.getMusic()) != null && (coverLarge = music.getCoverLarge()) != null && (urlList = coverLarge.getUrlList()) != null && (str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                    str4 = str3;
                }
                if (str2.length() > 0) {
                    return str2;
                }
                if (str4.length() > 0) {
                    return str4;
                }
                return str;
            }
            if (getReallyPlayable()) {
                EnsureManager.ensureNotReachHere("Src is Dsp, but Dsp original src is null");
                return "";
            }
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0119  */
    @Override // X.C2194581Ao1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> getLoggerExtras() {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194521Anv.getLoggerExtras():java.util.HashMap");
    }

    @Override // X.C2194581Ao1
    public final void setPlayUrl(List<String> list) {
        this.LJJ = list;
    }

    @Override // X.C2194581Ao1
    public void setInPlaylist(boolean z) {
        MDMediaStruct mDMediaStruct = this.LIZ;
        if (mDMediaStruct != null) {
            mDMediaStruct.setInPlaylist(z);
        }
    }

    @Override // X.C2194581Ao1
    public final void setPlayUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIL = str;
    }

    @Override // X.C2194581Ao1
    public void setSourceQueue(String str) {
        MDMediaStruct mDMediaStruct = this.LIZ;
        if (mDMediaStruct != null) {
            mDMediaStruct.setSourceQueue(str);
        }
    }

    public final void LIZIZ(CollectStatus collectStatus) {
        MDMusic music;
        Intrinsics.checkNotNullParameter(collectStatus, "collectStatus");
        this.LJIILJJIL = collectStatus;
        MDMediaStruct mDMediaStruct = this.LIZ;
        if (mDMediaStruct != null && (music = mDMediaStruct.getMusic()) != null) {
            music.setCollectStatus(collectStatus.getStatusValue());
        }
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDDataSource");
        C2194521Anv c2194521Anv = (C2194521Anv) obj;
        if (Intrinsics.areEqual(this.LIZLLL, c2194521Anv.LIZLLL) && Intrinsics.areEqual(this.LJFF, c2194521Anv.LJFF)) {
            return true;
        }
        return false;
    }

    public C2194521Anv(MDMediaStruct mDMediaStruct, C2189241AfP playlistType, long j) {
        Intrinsics.checkNotNullParameter(playlistType, "playlistType");
        this.LIZ = mDMediaStruct;
        this.LIZIZ = playlistType;
        this.LIZJ = j;
        this.LIZLLL = "";
        this.LJ = 1;
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = "";
        this.LJIIL = "";
        this.LJIILIIL = 0L;
        this.LJIJJLI = new HashMap<>();
        this.LJIL = "";
        this.LJJ = new ArrayList();
    }
}
