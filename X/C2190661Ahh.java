package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.collect.MixCollectionInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicCollectListResponse;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaEntity;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetVideo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.FlatMixedItemInfo;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetCreatedPlaylistsResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.GetMixCollectionResponse;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.NetPlaylist;
import com.ss.android.ugc.aweme.miniluna.idl.playlist.PlaylistDetailResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ahh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190661Ahh {
    public static final long LIZ(String str) {
        long j = 0;
        if (str != null) {
            try {
                j = Long.parseLong(str);
                return j;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.min4.api.idl6", "gloncur", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return j;
    }

    public static final MusicCollectListResponse LIZLLL(PlaylistDetailResponse playlistDetailResponse) {
        Intrinsics.checkNotNullParameter(playlistDetailResponse, "<this>");
        MusicCollectListResponse musicCollectListResponse = new MusicCollectListResponse();
        musicCollectListResponse.status_code = playlistDetailResponse.status_code;
        musicCollectListResponse.message = playlistDetailResponse.message;
        musicCollectListResponse.setHasMore(Boolean.valueOf(playlistDetailResponse.getHasMore()));
        musicCollectListResponse.setNextCursor(playlistDetailResponse.getNextCursor());
        musicCollectListResponse.setTotalCount(Long.valueOf(playlistDetailResponse.LJJLIIIJLLLLLLLZ().getCountTracks()));
        musicCollectListResponse.setMediaResources(playlistDetailResponse.LJJLIIIJLJLI());
        musicCollectListResponse.setStatusInfo(playlistDetailResponse.getStatusInfo());
        return musicCollectListResponse;
    }

    public static final MusicMixedCollectionsResponse LJ(GetCreatedPlaylistsResponse getCreatedPlaylistsResponse) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(getCreatedPlaylistsResponse, "<this>");
        List<NetPlaylist> listLJJLIIIJLJLI = getCreatedPlaylistsResponse.LJJLIIIJLJLI();
        ArrayList<MixCollectionInfo> arrayList2 = null;
        if (listLJJLIIIJLJLI != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIJLJLI, 10));
            Iterator<T> it = listLJJLIIIJLJLI.iterator();
            while (it.hasNext()) {
                arrayList.add(new MixCollectionInfo("playlist", null, LJII((NetPlaylist) it.next())));
            }
        } else {
            arrayList = null;
        }
        MusicMixedCollectionsResponse musicMixedCollectionsResponse = new MusicMixedCollectionsResponse();
        musicMixedCollectionsResponse.status_code = getCreatedPlaylistsResponse.status_code;
        musicMixedCollectionsResponse.message = getCreatedPlaylistsResponse.message;
        if (arrayList != null) {
            arrayList2 = new ArrayList<>(arrayList);
        }
        musicMixedCollectionsResponse.setCreatedList(arrayList2);
        musicMixedCollectionsResponse.setCreatedHasMore(Boolean.valueOf(getCreatedPlaylistsResponse.getHasMore()));
        musicMixedCollectionsResponse.setCreatedCursor(Long.valueOf(LIZ(getCreatedPlaylistsResponse.getNextCursor())));
        musicMixedCollectionsResponse.setCreatedTotalCount(Long.valueOf(getCreatedPlaylistsResponse.getTotalNum()));
        return musicMixedCollectionsResponse;
    }

    public static final MusicPlaylistDetailResponse LJI(PlaylistDetailResponse playlistDetailResponse) {
        Intrinsics.checkNotNullParameter(playlistDetailResponse, "<this>");
        MusicPlaylistDetailResponse musicPlaylistDetailResponse = new MusicPlaylistDetailResponse();
        musicPlaylistDetailResponse.status_code = playlistDetailResponse.status_code;
        musicPlaylistDetailResponse.message = playlistDetailResponse.message;
        musicPlaylistDetailResponse.setPlaylistInfo(LJII(playlistDetailResponse.LJJLIIIJLLLLLLLZ()));
        musicPlaylistDetailResponse.setHasMore(Boolean.valueOf(playlistDetailResponse.getHasMore()));
        musicPlaylistDetailResponse.setCursor(LIZ(playlistDetailResponse.getNextCursor()));
        musicPlaylistDetailResponse.setMediaResources(playlistDetailResponse.LJJLIIIJLJLI());
        musicPlaylistDetailResponse.setStatusInfo(playlistDetailResponse.getStatusInfo());
        return musicPlaylistDetailResponse;
    }

    public static final MusicMixedCollectionsResponse LJFF(GetMixCollectionResponse getMixCollectionResponse) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(getMixCollectionResponse, "<this>");
        List<FlatMixedItemInfo> listLJJLIIIJLJLI = getMixCollectionResponse.LJJLIIIJLJLI();
        ArrayList<MixCollectionInfo> arrayList2 = null;
        if (listLJJLIIIJLJLI != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : listLJJLIIIJLJLI) {
                FlatMixedItemInfo flatMixedItemInfo = (FlatMixedItemInfo) obj;
                if (Intrinsics.areEqual(flatMixedItemInfo.getItemType(), "playlist") && flatMixedItemInfo.getPlaylist() != null) {
                    arrayList3.add(obj);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                NetPlaylist playlist = ((FlatMixedItemInfo) it.next()).getPlaylist();
                Intrinsics.checkNotNull(playlist);
                arrayList.add(new MixCollectionInfo("playlist", null, LJII(playlist)));
            }
        } else {
            arrayList = null;
        }
        MusicMixedCollectionsResponse musicMixedCollectionsResponse = new MusicMixedCollectionsResponse();
        musicMixedCollectionsResponse.status_code = getMixCollectionResponse.status_code;
        musicMixedCollectionsResponse.message = getMixCollectionResponse.message;
        if (arrayList != null) {
            arrayList2 = new ArrayList<>(arrayList);
        }
        musicMixedCollectionsResponse.setCollectedList(arrayList2);
        musicMixedCollectionsResponse.setCollectedHasMore(Boolean.valueOf(getMixCollectionResponse.getHasMore()));
        musicMixedCollectionsResponse.setCollectedCursor(Long.valueOf(LIZ(getMixCollectionResponse.getNextCursor())));
        musicMixedCollectionsResponse.setCollectedTotalCount(Long.valueOf(getMixCollectionResponse.getTotalNum()));
        return musicMixedCollectionsResponse;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01b9 A[PHI: r12
      0x01b9: PHI (r12v2 boolean) = (r12v1 boolean), (r12v8 boolean) binds: [B:53:0x01b6, B:26:0x014a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01bd A[PHI: r12 r13
      0x01bd: PHI (r12v3 boolean) = (r12v2 boolean), (r12v7 boolean) binds: [B:56:0x01ba, B:29:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x01bd: PHI (r13v2 boolean) = (r13v1 boolean), (r13v6 boolean) binds: [B:56:0x01ba, B:29:0x0151] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01cd A[PHI: r12 r13 r14 r15
      0x01cd: PHI (r12v4 boolean) = (r12v3 boolean), (r12v6 boolean), (r12v6 boolean), (r12v6 boolean), (r12v6 boolean) binds: [B:64:0x01cc, B:32:0x0155, B:34:0x015b, B:36:0x0161, B:38:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x01cd: PHI (r13v3 boolean) = (r13v2 boolean), (r13v5 boolean), (r13v5 boolean), (r13v5 boolean), (r13v5 boolean) binds: [B:64:0x01cc, B:32:0x0155, B:34:0x015b, B:36:0x0161, B:38:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x01cd: PHI (r14v2 boolean) = (r14v1 boolean), (r14v4 boolean), (r14v4 boolean), (r14v4 boolean), (r14v4 boolean) binds: [B:64:0x01cc, B:32:0x0155, B:34:0x015b, B:36:0x0161, B:38:0x0167] A[DONT_GENERATE, DONT_INLINE]
      0x01cd: PHI (r15v2 boolean) = (r15v1 boolean), (r15v4 boolean), (r15v4 boolean), (r15v4 boolean), (r15v4 boolean) binds: [B:64:0x01cc, B:32:0x0155, B:34:0x015b, B:36:0x0161, B:38:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.apibean.SongListInfo LJII(com.ss.android.ugc.aweme.miniluna.idl.playlist.NetPlaylist r34) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2190661Ahh.LJII(com.ss.android.ugc.aweme.miniluna.idl.playlist.NetPlaylist):com.ss.android.ugc.aweme.apibean.SongListInfo");
    }

    public static final void LIZIZ(NetMediaResource netMediaResource, String sourceQueue) {
        NetMediaEntity entity;
        NetVideo video;
        NetTrack track;
        Intrinsics.checkNotNullParameter(netMediaResource, "<this>");
        Intrinsics.checkNotNullParameter(sourceQueue, "sourceQueue");
        C2190701Ahl c2190701Ahl = MediaResourceType.Companion;
        String type = netMediaResource.getType();
        c2190701Ahl.getClass();
        if (C2190701Ahl.LIZ(type) == MediaResourceType.TRACK) {
            NetMediaEntity entity2 = netMediaResource.getEntity();
            if (entity2 != null && (track = entity2.getTrack()) != null) {
                track.setSourceQueue(sourceQueue);
                return;
            }
            return;
        }
        if (C2190701Ahl.LIZ(netMediaResource.getType()) != MediaResourceType.VIDEO || (entity = netMediaResource.getEntity()) == null || (video = entity.getVideo()) == null) {
            return;
        }
        video.setSourceQueue(sourceQueue);
    }

    public static final MDLunaDataSource LIZJ(NetMediaResource netMediaResource, C2189241AfP playlistType, Integer num, String logId) {
        NetTrack track;
        NetMediaEntity entity;
        NetVideo video;
        Intrinsics.checkNotNullParameter(netMediaResource, "<this>");
        Intrinsics.checkNotNullParameter(playlistType, "playlistType");
        Intrinsics.checkNotNullParameter(logId, "logId");
        C2190701Ahl c2190701Ahl = MediaResourceType.Companion;
        String type = netMediaResource.getType();
        c2190701Ahl.getClass();
        MediaResourceType mediaResourceTypeLIZ = C2190701Ahl.LIZ(type);
        if (mediaResourceTypeLIZ == null) {
            return null;
        }
        int i = C2190671Ahi.LIZ[mediaResourceTypeLIZ.ordinal()];
        if (i != 1) {
            if (i != 2 || (entity = netMediaResource.getEntity()) == null || (video = entity.getVideo()) == null) {
                return null;
            }
            Video video2 = new Video();
            C2194601Ao3.LIZ(video, video2);
            VideoPlayable videoPlayable = new VideoPlayable(video2, -1L);
            videoPlayable.fillRequestInfo(logId, "", null);
            return C2194531Anw.LIZIZ(videoPlayable, playlistType, num);
        }
        NetMediaEntity entity2 = netMediaResource.getEntity();
        if (entity2 == null || (track = entity2.getTrack()) == null) {
            return null;
        }
        return C2194531Anw.LIZIZ(C2191071AiM.LIZIZ(track, logId, null, 62), playlistType, num);
    }
}
