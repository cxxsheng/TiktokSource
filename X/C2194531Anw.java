package X;

import android.graphics.Paint;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.Quality;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.VideoQuality;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CollectStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.PlayBackgroundRightStatus;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetChorus;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMedia;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackHighlight;
import com.ss.android.ugc.aweme.miniluna.idl.media.PlayerInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackLyric;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable;
import com.ss.android.ugc.aweme.miniluna.util.state.playable.MediaCollectService;
import com.ss.android.ugc.aweme.miniluna.vip.TrackVipListener;
import com.ss.android.ugc.aweme.music.model.MusicPreviewInfoStruct;
import com.ss.android.ugc.aweme.musicdsp.MusicPermission;
import com.ss.ttvideoengine.model.VideoModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Anw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194531Anw {
    public static final String LJ(IPlayable iPlayable) {
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if (iPlayable instanceof TrackPlayable) {
            return "track";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static final boolean LJIJJ(IPlayable iPlayable) {
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if (iPlayable instanceof TrackPlayable) {
            Track track = ((TrackPlayable) iPlayable).getTrack();
            Intrinsics.checkNotNullParameter(track, "<this>");
            return C2194571Ao0.LJII(track);
        }
        return false;
    }

    public static final NetMedia LJIJJLI(IPlayable iPlayable) {
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        return new NetMedia(iPlayable.getOriginalID(), LJII(iPlayable));
    }

    public static final int LIZLLL(IPlayable iPlayable) {
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if (iPlayable instanceof TrackPlayable) {
            return ((TrackPlayable) iPlayable).getTrack().getCountComments();
        }
        if (iPlayable instanceof VideoPlayable) {
            return ((VideoPlayable) iPlayable).getVideo().getCountComment();
        }
        return 0;
    }

    public static final String LJI(IPlayable iPlayable) {
        TrackLyric trackLyric;
        NetLyricType type;
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if ((iPlayable instanceof TrackPlayable) && (trackLyric = ((TrackPlayable) iPlayable).getTrack().getTrackLyric()) != null && (type = trackLyric.getType()) != null) {
            return type.getValue();
        }
        return null;
    }

    public static final MusicPermission LJIIIIZZ(CopyrightStatus status) {
        boolean z;
        Intrinsics.checkNotNullParameter(status, "status");
        MusicPermission musicPermission = new MusicPermission();
        CopyrightStatus copyrightStatus = CopyrightStatus.DSP_STATUS_NORMAL;
        boolean z2 = true;
        if (status == copyrightStatus) {
            z = true;
        } else {
            z = false;
        }
        musicPermission.setShareEnable(Boolean.valueOf(z));
        musicPermission.setStoryEnable(Boolean.FALSE);
        if (status != copyrightStatus) {
            z2 = false;
        }
        musicPermission.setCollectAvailable(Boolean.valueOf(z2));
        return musicPermission;
    }

    public static final C2195451ApQ LJIIIZ(IPlayable iPlayable) {
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if (iPlayable instanceof TrackPlayable) {
            return C2194621Ao5.LIZ((TrackPlayable) iPlayable);
        }
        if (iPlayable instanceof VideoPlayable) {
            return new C2195451ApQ(C2199041AvD.LIZ(VideoQuality.H_720));
        }
        return new C2195451ApQ(Quality.UNKNOWN);
    }

    public static final PlayerInfo LJIIJJI(IPlayable iPlayable) {
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if (iPlayable instanceof TrackPlayable) {
            return ((TrackPlayable) iPlayable).getTrack().getPlayerInfo();
        }
        if (iPlayable instanceof VideoPlayable) {
            return ((VideoPlayable) iPlayable).getVideo().getPlayerInfo();
        }
        return null;
    }

    public static final Long LJIIL(IPlayable iPlayable) {
        PlayerInfo playerInfo;
        if (iPlayable instanceof TrackPlayable) {
            PlayerInfo playerInfo2 = ((TrackPlayable) iPlayable).getTrack().getPlayerInfo();
            if (playerInfo2 == null) {
                return null;
            }
            return Long.valueOf(playerInfo2.getExpireAt());
        }
        if (!(iPlayable instanceof VideoPlayable) || (playerInfo = ((VideoPlayable) iPlayable).getVideo().getPlayerInfo()) == null) {
            return null;
        }
        return Long.valueOf(playerInfo.getExpireAt());
    }

    public static final boolean LJIILIIL(IPlayable iPlayable) {
        PlayerInfo playerInfo;
        if (iPlayable instanceof TrackPlayable) {
            PlayerInfo playerInfo2 = ((TrackPlayable) iPlayable).getTrack().getPlayerInfo();
            if (playerInfo2 == null || playerInfo2.isExpired()) {
                return true;
            }
        } else if ((iPlayable instanceof VideoPlayable) && ((playerInfo = ((VideoPlayable) iPlayable).getVideo().getPlayerInfo()) == null || playerInfo.isExpired())) {
            return true;
        }
        return false;
    }

    public static final VideoModel LJIILJJIL(IPlayable iPlayable) {
        PlayerInfo playerInfo;
        if (LJIILIIL(iPlayable)) {
            return null;
        }
        if (iPlayable instanceof TrackPlayable) {
            PlayerInfo playerInfo2 = ((TrackPlayable) iPlayable).getTrack().getPlayerInfo();
            if (playerInfo2 == null) {
                return null;
            }
            return playerInfo2.getVideoModel();
        }
        if (!(iPlayable instanceof VideoPlayable) || (playerInfo = ((VideoPlayable) iPlayable).getVideo().getPlayerInfo()) == null) {
            return null;
        }
        return playerInfo.getVideoModel();
    }

    public static final boolean LJIIZILJ(IPlayable iPlayable) {
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if (iPlayable instanceof TrackPlayable) {
            Track track = ((TrackPlayable) iPlayable).getTrack();
            Intrinsics.checkNotNullParameter(track, "<this>");
            if (track.getStatus() != 20) {
                return false;
            }
        } else {
            if (!(iPlayable instanceof VideoPlayable)) {
                return true;
            }
            Video video = ((VideoPlayable) iPlayable).getVideo();
            Intrinsics.checkNotNullParameter(video, "<this>");
            if (video.getStatus() != 20) {
                return false;
            }
        }
        return true;
    }

    public static final boolean LJIJ(IPlayable iPlayable) {
        MediaResType mediaResType;
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if (!(iPlayable instanceof TrackPlayable)) {
            return false;
        }
        Track track = ((TrackPlayable) iPlayable).getTrack();
        Intrinsics.checkNotNullParameter(track, "<this>");
        PlayerInfo playerInfo = track.getPlayerInfo();
        if (playerInfo != null) {
            mediaResType = playerInfo.getMediaResType();
        } else {
            mediaResType = null;
        }
        if (mediaResType != MediaResType.FULL) {
            return false;
        }
        return true;
    }

    public static final C2198471AuI LIZJ(IPlayable iPlayable) {
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        Long start = null;
        if (!(iPlayable instanceof TrackPlayable)) {
            return null;
        }
        if (LJIJJ(iPlayable)) {
            return LJIILL(Long.valueOf(((TrackPlayable) iPlayable).getTrack().getPreview().getStart()), false);
        }
        boolean z = iPlayable instanceof TrackPlayable;
        if (z && ((TrackPlayable) iPlayable).isHighlightOnly()) {
            NetTrackHighlight highlight = ((TrackPlayable) iPlayable).getTrack().getHighlight();
            if (highlight != null) {
                start = Long.valueOf(highlight.getStart());
            }
            return LJIILL(start, false);
        }
        if (LJIJJ(iPlayable) || !z || ((TrackPlayable) iPlayable).getTrack().getChorus() == null) {
            return null;
        }
        NetChorus chorus = ((TrackPlayable) iPlayable).getTrack().getChorus();
        if (chorus != null) {
            start = chorus.getStart();
        }
        return LJIILL(start, true);
    }

    public static final Integer LJFF(IPlayable iPlayable) {
        int i;
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        Map<NetLyricsLanguage, TrackLyric> langTranslations = null;
        if (iPlayable instanceof TrackPlayable) {
            Track track = ((TrackPlayable) iPlayable).getTrack();
            Intrinsics.checkNotNullParameter(track, "<this>");
            if (track.getTrackLyric() == null) {
                i = -1;
            } else {
                TrackLyric trackLyric = track.getTrackLyric();
                if (trackLyric != null) {
                    langTranslations = trackLyric.getLangTranslations();
                }
                i = 0;
                if (langTranslations != null && !langTranslations.isEmpty()) {
                    i = 1;
                }
            }
            return Integer.valueOf(i);
        }
        if (iPlayable instanceof VideoPlayable) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not support playable type ");
        sb.append(iPlayable);
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        return null;
    }

    public static final NetMediaType LJII(IPlayable iPlayable) {
        NetMediaType type;
        NetMediaType mediaType;
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        if (iPlayable instanceof TrackPlayable) {
            Track track = ((TrackPlayable) iPlayable).getTrack();
            if (track == null || (mediaType = track.getMediaType()) == null) {
                return NetMediaType.TRACK;
            }
            return mediaType;
        }
        if (iPlayable instanceof VideoPlayable) {
            Video video = ((VideoPlayable) iPlayable).getVideo();
            NetMediaType netMediaType = NetMediaType.UGC_VIDEO;
            Intrinsics.checkNotNullParameter(netMediaType, "default");
            if (video != null && (type = video.getType()) != null) {
                return type;
            }
            return netMediaType;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unknown type: ");
        sb.append(iPlayable.getClass());
        EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
        return NetMediaType.TRACK;
    }

    public static int LJIIJ(TrackPlayable trackPlayable) {
        NetTrackHighlight highlight;
        long start;
        Intrinsics.checkNotNullParameter(trackPlayable, "<this>");
        if (Intrinsics.areEqual((Object) null, new AbstractC2197381AsX() { // from class: X.1AsW
        }) && trackPlayable.getDurationBeforeChange() != null) {
            Integer durationBeforeChange = trackPlayable.getDurationBeforeChange();
            if (durationBeforeChange != null) {
                return durationBeforeChange.intValue();
            }
            return 0;
        }
        Integer startPlaybackTime = trackPlayable.getStartPlaybackTime();
        if (startPlaybackTime != null && startPlaybackTime.intValue() > 0) {
            return startPlaybackTime.intValue();
        }
        if (LJIJJ(trackPlayable)) {
            start = trackPlayable.getTrack().getPreview().getStart();
        } else if (trackPlayable.isHighlightOnly() && (highlight = trackPlayable.getTrack().getHighlight()) != null) {
            start = highlight.getStart();
        } else {
            return 0;
        }
        return (int) start;
    }

    public static final C2198471AuI LJIILL(Long l, boolean z) {
        if (l == null) {
            return null;
        }
        l.longValue();
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(C1900440zRf.LIZ(R.color.__res_0x7f061589, null));
        paint.setAntiAlias(true);
        return new C2198471AuI(paint, l.longValue(), z);
    }

    public static final Map<String, String> LJIILLIIL(IPlayable iPlayable, MiniLunaPlayParams miniLunaPlayParams) {
        String playableId;
        String strLJ;
        String groupPaymentLevel;
        String requestId;
        Pair[] pairArr = new Pair[4];
        String str = "";
        if (iPlayable == null || (playableId = iPlayable.getPlayableId()) == null) {
            playableId = "";
        }
        pairArr[0] = TuplesKt.to("group_id", playableId);
        if (iPlayable == null) {
            strLJ = "";
        } else {
            strLJ = LJ(iPlayable);
        }
        pairArr[1] = TuplesKt.to("group_type", strLJ);
        if (iPlayable == null || (groupPaymentLevel = iPlayable.getGroupPaymentLevel()) == null) {
            groupPaymentLevel = "";
        }
        pairArr[2] = TuplesKt.to("group_payment_level", groupPaymentLevel);
        if (iPlayable != null && (requestId = iPlayable.getRequestId()) != null) {
            str = requestId;
        }
        pairArr[3] = TuplesKt.to("request_id", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (miniLunaPlayParams != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            MiniLunaLoggerUtil.LJFF(eventMapBuilderNewBuilder, miniLunaPlayParams);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        mapMutableMapOf.putAll(mapBuilder);
        return mapMutableMapOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIJI(com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus r6, java.lang.Integer r7, com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType r8) {
        /*
            r5 = 0
            r3 = 1
            if (r7 == 0) goto L4c
            int r0 = r7.intValue()
            if (r0 == r3) goto L4c
            int r1 = r7.intValue()
            r0 = 7
            if (r1 == r0) goto L4c
            r4 = 2
            if (r7 == 0) goto L4c
            int r1 = r7.intValue()
            r0 = 4
            if (r1 != r0) goto L28
            int[] r1 = X.C2188481AeB.LIZ
            int r0 = r8.ordinal()
            r0 = r1[r0]
            if (r0 == r3) goto L4c
            if (r0 == r4) goto L4c
        L27:
            return r5
        L28:
            int r0 = r7.intValue()
            r2 = 3
            if (r0 != r2) goto L3c
            int[] r1 = X.C2188481AeB.LIZ
            int r0 = r8.ordinal()
            r0 = r1[r0]
            if (r0 == r3) goto L4c
            if (r0 == r2) goto L4c
            return r5
        L3c:
            int r0 = r7.intValue()
            if (r0 != r4) goto L4c
            int[] r1 = X.C2188481AeB.LIZ
            int r0 = r8.ordinal()
            r0 = r1[r0]
            if (r0 != r3) goto L27
        L4c:
            boolean r0 = r6.canPlay()
            if (r0 == 0) goto L27
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194531Anw.LJIJI(com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.CopyrightStatus, java.lang.Integer, com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType):boolean");
    }

    public static final MDLunaDataSource LIZIZ(IPlayable iPlayable, C2189241AfP playlistType, Integer num) {
        CollectStatus collectStatus;
        String serverValue;
        CollectStatus collectStatus2;
        String serverValue2;
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        Intrinsics.checkNotNullParameter(playlistType, "playlistType");
        if (iPlayable instanceof TrackPlayable) {
            TrackPlayable trackPlayable = (TrackPlayable) iPlayable;
            Track track = trackPlayable.getTrack();
            if (track.getOnlyVipPlayable()) {
                TrackVipListener value = TrackVipListener.b.getValue();
                WeakReference<Track> track2 = track.getWeakReference();
                value.getClass();
                Intrinsics.checkNotNullParameter(track2, "track");
                synchronized (value.LIZIZ()) {
                    value.LIZIZ().add(track2);
                }
            }
            MDLunaDataSource mDLunaDataSource = new MDLunaDataSource(playlistType, track.getDuration(), iPlayable);
            mDLunaDataSource.LJFF = track.getId();
            mDLunaDataSource.LJI = null;
            mDLunaDataSource.LJIIJ = null;
            mDLunaDataSource.LJIIIZ = C2194571Ao0.LJFF(track);
            mDLunaDataSource.LJIILIIL = Long.valueOf(track.getDuration());
            C2195781Apx c2195781Apx = CollectStatus.Companion;
            boolean zIsCollected = track.isCollected();
            c2195781Apx.getClass();
            if (!zIsCollected) {
                collectStatus2 = CollectStatus.UNCOLLECTED;
            } else {
                collectStatus2 = CollectStatus.COLLECTED;
            }
            mDLunaDataSource.LJIILJJIL = collectStatus2;
            NetMediaType mediaType = track.getMediaType();
            if (mediaType == null || (serverValue2 = mediaType.getServerValue()) == null) {
                serverValue2 = "";
            }
            mDLunaDataSource.LIZLLL = serverValue2;
            CopyrightStatus copyrightStatusLIZ = C2195301ApB.LIZ(track.getStatus());
            mDLunaDataSource.LJIJ = copyrightStatusLIZ;
            C2195071Aoo c2195071Aoo = PlayBackgroundRightStatus.Companion;
            Boolean bool = Boolean.TRUE;
            c2195071Aoo.getClass();
            mDLunaDataSource.LJIJI = C2195071Aoo.LIZ(bool);
            MusicPermission musicPermissionLJIIIIZZ = LJIIIIZZ(copyrightStatusLIZ);
            musicPermissionLJIIIIZZ.setPlaylistAvailable(Boolean.valueOf(LJIJI(copyrightStatusLIZ, num, NetMediaType.TRACK)));
            musicPermissionLJIIIIZZ.setDownloadavailable(Boolean.valueOf(track.getOnlyVipDownload()));
            mDLunaDataSource.LJIJJ = musicPermissionLJIIIIZZ;
            mDLunaDataSource.LJII = C2194571Ao0.LJI(track).toString();
            String allArtistName = track.getAllArtistName("\u200b, ");
            mDLunaDataSource.LJIIIIZZ = allArtistName;
            mDLunaDataSource.LJIIJJI = mDLunaDataSource.LJII;
            mDLunaDataSource.LJIIL = allArtistName;
            MusicPreviewInfoStruct lunaPreviewInfoStruct = trackPlayable.getLunaPreviewInfoStruct();
            lunaPreviewInfoStruct.setStartMs(Long.valueOf(track.getPreview().getStart()));
            lunaPreviewInfoStruct.setDurationMs(Long.valueOf(track.getPreview().getDuration()));
            return mDLunaDataSource;
        }
        if (!(iPlayable instanceof VideoPlayable)) {
            return null;
        }
        Video video = ((VideoPlayable) iPlayable).getVideo();
        MDLunaDataSource mDLunaDataSource2 = new MDLunaDataSource(playlistType, video.getDuration(), iPlayable);
        mDLunaDataSource2.LJFF = video.getVideoId();
        mDLunaDataSource2.LJI = video.getVideoId();
        mDLunaDataSource2.LJIIJ = C2194701AoD.LIZ(video);
        mDLunaDataSource2.LJIIIZ = null;
        mDLunaDataSource2.LJIILIIL = Long.valueOf(video.getDuration());
        C2195781Apx c2195781Apx2 = CollectStatus.Companion;
        boolean zIsCollected2 = video.isCollected();
        c2195781Apx2.getClass();
        if (!zIsCollected2) {
            collectStatus = CollectStatus.UNCOLLECTED;
        } else {
            collectStatus = CollectStatus.COLLECTED;
        }
        mDLunaDataSource2.LJIILJJIL = collectStatus;
        NetMediaType type = video.getType();
        if (type == null || (serverValue = type.getServerValue()) == null) {
            serverValue = "";
        }
        mDLunaDataSource2.LIZLLL = serverValue;
        CopyrightStatus copyrightStatusLIZ2 = C2195301ApB.LIZ(video.getStatus());
        mDLunaDataSource2.LJIJ = copyrightStatusLIZ2;
        C2195071Aoo c2195071Aoo2 = PlayBackgroundRightStatus.Companion;
        Boolean bool2 = Boolean.TRUE;
        c2195071Aoo2.getClass();
        mDLunaDataSource2.LJIJI = C2195071Aoo.LIZ(bool2);
        MusicPermission musicPermissionLJIIIIZZ2 = LJIIIIZZ(copyrightStatusLIZ2);
        musicPermissionLJIIIIZZ2.setPlaylistAvailable(Boolean.valueOf(LJIJI(copyrightStatusLIZ2, num, NetMediaType.UGC_VIDEO)));
        mDLunaDataSource2.LJIJJ = musicPermissionLJIIIIZZ2;
        mDLunaDataSource2.LJII = video.getTitle();
        String strLIZ = C2194701AoD.LIZ(video);
        mDLunaDataSource2.LJIIIIZZ = strLIZ;
        mDLunaDataSource2.LJIIJJI = mDLunaDataSource2.LJII;
        mDLunaDataSource2.LJIIL = strLIZ;
        return mDLunaDataSource2;
    }

    public static void LIZ(IPlayable iPlayable, Function0 function0, final Function1 function1, int i) {
        if ((i & 16) != 0) {
            function0 = null;
        }
        if ((i & 32) != 0) {
            function1 = null;
        }
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
        if (mediaCollectServiceLIZ != null) {
            List<IPlayable> playableList = CollectionsKt__CollectionsJVMKt.listOf(iPlayable);
            final ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(function0, (Function0<Unit>) 844);
            final Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.miniluna.idl.media.IPlayableExtKt$collect$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable it = th;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Function1<Throwable, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(it);
                    }
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(playableList, "playableList");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(playableList, 10));
            for (IPlayable iPlayable2 : playableList) {
                arrayList.add(TuplesKt.to(new C2190601Ahb(LJIJJLI(iPlayable2), iPlayable2), C2193501AmH.LIZ(iPlayable2)));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : playableList) {
                if (true ^ C2193501AmH.LIZ((IPlayable) obj).LIZ) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                IPlayable iPlayable3 = (IPlayable) it.next();
                arrayList3.add(TuplesKt.to(new C2190601Ahb(LJIJJLI(iPlayable3), iPlayable3), new C20300014Ol(true, C2193501AmH.LIZ(iPlayable3).LIZIZ + 1)));
            }
            mediaCollectServiceLIZ.LJII(arrayList, arrayList3, new AbstractC553610Lgi() { // from class: X.0Lgg
                @Override // X.InterfaceC2193731Ame
                public final void onSuccess() {
                    Function0<Unit> function02 = aLambdaS877S0100000_46;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
                @Override // X.InterfaceC2193731Ame
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onFailed(java.lang.Throwable r5) throws android.content.res.Resources.NotFoundException {
                    /*
                        r4 = this;
                        java.lang.String r0 = "throwable"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                        java.lang.Throwable r2 = r5.getCause()
                        boolean r0 = r2 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                        r3 = 0
                        if (r0 == 0) goto L51
                        com.ss.android.ugc.aweme.base.api.exceptions.ApiException r2 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r2
                        if (r2 == 0) goto L51
                        int r1 = r2.getErrorCode()
                        r0 = 1000057(0xf4279, float:1.401378E-39)
                        if (r1 == r0) goto L49
                        int r1 = r2.getErrorCode()
                        r0 = 1000043(0xf426b, float:1.401359E-39)
                        if (r1 != r0) goto L51
                        java.lang.ref.WeakReference<android.widget.Toast> r0 = com.bytedance.dux.toast.DuxToast.lastShownToast
                        java.lang.Object r0 = r0.get()
                        android.widget.Toast r0 = (android.widget.Toast) r0
                        if (r0 == 0) goto L31
                        r0.cancel()
                    L31:
                        com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                        android.content.Context r2 = r0.getApplicationContext()
                        if (r2 == 0) goto L49
                        android.content.res.Resources r1 = r2.getResources()
                        if (r1 == 0) goto L46
                        r0 = 2131845231(0x7f11606f, float:1.9323877E38)
                        java.lang.String r3 = r1.getString(r0)
                    L46:
                        com.bytedance.dux.toast.DuxToast.showText(r2, r3)
                    L49:
                        kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r0 = r2
                        if (r0 == 0) goto L50
                        r0.invoke(r5)
                    L50:
                        return
                    L51:
                        java.lang.ref.WeakReference<android.widget.Toast> r0 = com.bytedance.dux.toast.DuxToast.lastShownToast
                        java.lang.Object r0 = r0.get()
                        android.widget.Toast r0 = (android.widget.Toast) r0
                        if (r0 == 0) goto L5e
                        r0.cancel()
                    L5e:
                        com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                        android.content.Context r2 = r0.getApplicationContext()
                        if (r2 == 0) goto L49
                        android.content.res.Resources r1 = r2.getResources()
                        if (r1 == 0) goto L73
                        r0 = 2131842873(0x7f115739, float:1.9319095E38)
                        java.lang.String r3 = r1.getString(r0)
                    L73:
                        com.bytedance.dux.toast.DuxToast.showText(r2, r3)
                        goto L49
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C553590Lgg.onFailed(java.lang.Throwable):void");
                }
            }, true, true);
        }
    }

    public static void LJIL(IPlayable iPlayable, Function0 function0, final Function1 function1, int i) {
        if ((i & 4) != 0) {
            function0 = null;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        Intrinsics.checkNotNullParameter(iPlayable, "<this>");
        MediaCollectService mediaCollectServiceLIZ = C2194091AnE.LIZ();
        if (mediaCollectServiceLIZ != null) {
            List<IPlayable> trackList = CollectionsKt__CollectionsJVMKt.listOf(iPlayable);
            final ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(function0, (Function0<Unit>) 845);
            final Function1<Throwable, Unit> function12 = new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.miniluna.idl.media.IPlayableExtKt$unCollect$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable it = th;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Function1<Throwable, Unit> function13 = function1;
                    if (function13 != null) {
                        function13.invoke(it);
                    }
                    return Unit.INSTANCE;
                }
            };
            Intrinsics.checkNotNullParameter(trackList, "trackList");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(trackList, 10));
            for (IPlayable iPlayable2 : trackList) {
                arrayList.add(TuplesKt.to(new C2190601Ahb(LJIJJLI(iPlayable2), iPlayable2), C2193501AmH.LIZ(iPlayable2)));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : trackList) {
                if (C2193501AmH.LIZ((IPlayable) obj).LIZ) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                IPlayable iPlayable3 = (IPlayable) it.next();
                arrayList3.add(TuplesKt.to(new C2190601Ahb(LJIJJLI(iPlayable3), iPlayable3), new C20300014Ol(false, C2193501AmH.LIZ(iPlayable3).LIZIZ - 1)));
            }
            mediaCollectServiceLIZ.LJII(arrayList, arrayList3, new AbstractC553610Lgi() { // from class: X.0Lgh
                @Override // X.InterfaceC2193731Ame
                public final void onSuccess() {
                    Function0<Unit> function02 = aLambdaS877S0100000_46;
                    if (function02 != null) {
                        function02.invoke();
                    }
                }

                @Override // X.InterfaceC2193731Ame
                public final void onFailed(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    Function1<Throwable, Unit> function13 = function12;
                    if (function13 != null) {
                        function13.invoke(throwable);
                    }
                }
            }, true, true);
        }
    }
}
