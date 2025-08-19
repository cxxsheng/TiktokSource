package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930760aDf {
    public static final String LJ(AlbumItem albumItem) {
        Intrinsics.checkNotNullParameter(albumItem, "<this>");
        if (albumItem.type == 2) {
            IRoom iRoom = albumItem.room;
            if (iRoom != null) {
                return iRoom.getAnchorId();
            }
            return null;
        }
        Episode episode = albumItem.episode;
        if (episode != null) {
            return C1708206fl.LIZ(episode);
        }
        return null;
    }

    public static final Long LIZ(AlbumItem albumItem) {
        Intrinsics.checkNotNullParameter(albumItem, "<this>");
        if (albumItem.type == 2) {
            IRoom iRoom = albumItem.room;
            if (iRoom != null) {
                return Long.valueOf(iRoom.getId());
            }
            return null;
        }
        Episode episode = albumItem.episode;
        if (episode != null) {
            return Long.valueOf(episode.attachRoomId);
        }
        return null;
    }

    public static final EpisodeMod LIZIZ(AlbumItem albumItem) {
        IEpisodeExtraInfo episodeExtra;
        IEpisodeExtraInfo episodeExtra2;
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeExtraInfo episodeExtraInfo2;
        EpisodeMod episodeMod;
        Intrinsics.checkNotNullParameter(albumItem, "<this>");
        if (albumItem.type == 2) {
            IRoom iRoom = albumItem.room;
            if (iRoom != null) {
                episodeExtra = iRoom.getEpisodeExtra();
            } else {
                episodeExtra = null;
            }
            if ((episodeExtra instanceof EpisodeExtraInfo) && (episodeExtraInfo2 = (EpisodeExtraInfo) episodeExtra) != null && (episodeMod = episodeExtraInfo2.mod) != null) {
                return episodeMod;
            }
            IRoom iRoom2 = albumItem.room;
            if (iRoom2 != null) {
                episodeExtra2 = iRoom2.getEpisodeExtra();
            } else {
                episodeExtra2 = null;
            }
            if ((episodeExtra2 instanceof EpisodeExtraInfo) && (episodeExtraInfo = (EpisodeExtraInfo) episodeExtra2) != null) {
                return episodeExtraInfo.episodeMod;
            }
        } else {
            Episode episode = albumItem.episode;
            if (episode != null) {
                return episode.episodeMod;
            }
        }
        return null;
    }

    public static final Long LIZJ(AlbumItem albumItem) {
        IEpisodeExtraInfo episodeExtra;
        EpisodeExtraInfo episodeExtraInfo;
        Intrinsics.checkNotNullParameter(albumItem, "<this>");
        if (albumItem.type == 2) {
            IRoom iRoom = albumItem.room;
            if (iRoom != null) {
                episodeExtra = iRoom.getEpisodeExtra();
            } else {
                episodeExtra = null;
            }
            if (!(episodeExtra instanceof EpisodeExtraInfo) || (episodeExtraInfo = (EpisodeExtraInfo) episodeExtra) == null) {
                return null;
            }
            return Long.valueOf(episodeExtraInfo.id);
        }
        Episode episode = albumItem.episode;
        if (episode == null) {
            return null;
        }
        return Long.valueOf(episode.getIdExt());
    }

    public static final boolean LIZLLL(AlbumItem albumItem) {
        IEpisodeExtraInfo episodeExtra;
        EpisodeExtraInfo episodeExtraInfo;
        EpisodeExtraInfo episodeExtraInfo2;
        EpisodeMod episodeMod;
        EpisodeMod episodeMod2;
        Intrinsics.checkNotNullParameter(albumItem, "<this>");
        IRoom iRoom = albumItem.room;
        IEpisodeExtraInfo episodeExtra2 = null;
        if (iRoom != null) {
            episodeExtra = iRoom.getEpisodeExtra();
        } else {
            episodeExtra = null;
        }
        if (episodeExtra instanceof EpisodeExtraInfo) {
            episodeExtraInfo = (EpisodeExtraInfo) episodeExtra;
        } else {
            episodeExtraInfo = null;
        }
        if (episodeExtraInfo != null && (episodeMod2 = episodeExtraInfo.mod) != null && episodeMod2.episodeStage == 1) {
            return true;
        }
        IRoom iRoom2 = albumItem.room;
        if (iRoom2 != null) {
            episodeExtra2 = iRoom2.getEpisodeExtra();
        }
        if ((episodeExtra2 instanceof EpisodeExtraInfo) && (episodeExtraInfo2 = (EpisodeExtraInfo) episodeExtra2) != null && (episodeMod = episodeExtraInfo2.mod) != null && episodeMod.episodeStage == 2) {
            return true;
        }
        return false;
    }

    public static final VSCameraInfo LJFF(AlbumItem albumItem) {
        IEpisodeExtraInfo episodeExtra;
        EpisodeExtraInfo episodeExtraInfo;
        Intrinsics.checkNotNullParameter(albumItem, "<this>");
        if (albumItem.type == 2) {
            IRoom iRoom = albumItem.room;
            if (iRoom != null) {
                episodeExtra = iRoom.getEpisodeExtra();
            } else {
                episodeExtra = null;
            }
            if (!(episodeExtra instanceof EpisodeExtraInfo) || (episodeExtraInfo = (EpisodeExtraInfo) episodeExtra) == null) {
                return null;
            }
            return episodeExtraInfo.priorityCameraInfo;
        }
        Episode episode = albumItem.episode;
        if (episode == null) {
            return null;
        }
        return episode.priorityCameraInfo;
    }
}
