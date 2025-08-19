package X;

import Y.AComparatorS96S0000000_46;
import com.ss.android.ugc.aweme.miniluna.idl.album.NetAlbumLink;
import com.ss.android.ugc.aweme.miniluna.idl.artist.NetArtistLink;
import com.ss.android.ugc.aweme.miniluna.idl.media.BitRateInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLabelInfo;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaStats;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMyTrackState;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackAnchor;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrackPreview;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Anz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2194561Anz {
    public static final void LIZ(NetTrack netTrack, Track track, Map<String, String> map) {
        String id;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        boolean zBooleanValue;
        boolean zAreEqual;
        boolean zAreEqual2;
        String strLIZ;
        NetTrackAnchor netTrackAnchorLIZIZ;
        Boolean boolIsCollected;
        Intrinsics.checkNotNullParameter(netTrack, "<this>");
        Intrinsics.checkNotNullParameter(track, "track");
        String id2 = netTrack.getId();
        String str = "";
        if (id2 == null) {
            id2 = "";
        }
        track.setId(id2);
        String name = netTrack.getName();
        if (name == null) {
            name = "";
        }
        track.setName(name);
        track.setSubName(netTrack.getSubName());
        track.setDuration(netTrack.getDuration());
        track.setTimePublished(netTrack.getTimePublished());
        NetAlbumLink album = netTrack.getAlbum();
        List<String> qualityOnlyVipCanPlay = null;
        if (album == null || (id = album.getId()) == null) {
            id = "";
        }
        track.setAlbumId(id);
        NetMediaStats stats = netTrack.getStats();
        if (stats != null) {
            numValueOf = Integer.valueOf(stats.getCountComment());
        } else {
            numValueOf = null;
        }
        track.setCountComments(C0G0D.LJI(numValueOf));
        NetMediaStats stats2 = netTrack.getStats();
        if (stats2 != null) {
            numValueOf2 = Integer.valueOf(stats2.getCountPlayed());
        } else {
            numValueOf2 = null;
        }
        track.setCountPlayed(C0G0D.LJI(numValueOf2));
        NetMediaStats stats3 = netTrack.getStats();
        if (stats3 != null) {
            numValueOf3 = Integer.valueOf(stats3.getCountCollected());
        } else {
            numValueOf3 = null;
        }
        track.setCountCollected(C0G0D.LJI(numValueOf3));
        NetMediaStats stats4 = netTrack.getStats();
        if (stats4 != null) {
            numValueOf4 = Integer.valueOf(stats4.getCountShared());
        } else {
            numValueOf4 = null;
        }
        track.setCountShared(C0G0D.LJI(numValueOf4));
        track.setStatus(netTrack.getStatus());
        track.setShareStatus(netTrack.getShareStatus());
        track.setRequestId(netTrack.getRequestId());
        NetMyTrackState state = netTrack.getState();
        boolean zAreEqual3 = false;
        if (state != null && (boolIsCollected = state.isCollected()) != null) {
            zBooleanValue = boolIsCollected.booleanValue();
        } else {
            zBooleanValue = false;
        }
        track.setCollected(zBooleanValue);
        String vid = netTrack.getVid();
        if (vid != null) {
            str = vid;
        }
        track.setVid(str);
        ArrayList<NetArtistLink> artists = netTrack.getArtists();
        if (artists == null) {
            artists = new ArrayList<>();
        }
        track.setArtists(artists);
        NetAlbumLink album2 = netTrack.getAlbum();
        if (album2 != null) {
            track.getAlbum().update(album2);
        }
        NetTrackPreview preview = netTrack.getPreview();
        if (preview != null) {
            track.setPreview(preview);
        }
        track.setChorus(netTrack.getChorus());
        track.setHighlight(netTrack.getHighlight());
        track.setFromFeed(netTrack.getFromFeed());
        NetLabelInfo labelInfo = netTrack.getLabelInfo();
        if (labelInfo != null) {
            zAreEqual = Intrinsics.areEqual(labelInfo.getOnlyVipPlayable(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        track.setOnlyVipPlayable(zAreEqual);
        if (labelInfo != null) {
            zAreEqual2 = Intrinsics.areEqual(labelInfo.getOnlyVipDownload(), Boolean.TRUE);
        } else {
            zAreEqual2 = false;
        }
        track.setOnlyVipDownload(zAreEqual2);
        if (labelInfo != null) {
            qualityOnlyVipCanPlay = labelInfo.getQualityOnlyVipCanPlay();
        }
        track.setQualityOnlyVipCanPlay(qualityOnlyVipCanPlay);
        if (labelInfo != null) {
            zAreEqual3 = Intrinsics.areEqual(labelInfo.isOriginal(), Boolean.TRUE);
        }
        track.setOriginal(zAreEqual3);
        List<BitRateInfo> bitRates = netTrack.getBitRates();
        if (bitRates == null) {
            bitRates = CollectionsKt__CollectionsKt.emptyList();
        }
        track.setBitRates(CollectionsKt___CollectionsKt.sortedWith(bitRates, new AComparatorS96S0000000_46(1)));
        track.setSongMakerTeam(netTrack.getSongMakerTeam());
        C2188471AeA c2188471AeA = NetMediaType.Companion;
        String mediaType = netTrack.getMediaType();
        c2188471AeA.getClass();
        track.setMediaType(C2188471AeA.LIZ(mediaType));
        track.setRelationMedia(netTrack.getRelationMedia());
        track.setExplicit(netTrack.getExplicit());
        track.setDigitalTrackInfo(netTrack.getDigitalTrackInfo());
        track.setColors(netTrack.getColors());
        track.attachCardContext(map);
        track.setLimitedFreeInfo(netTrack.getLimitedFreeInfo());
        C2195151Aow miniLunaFeature = netTrack.getMiniLunaFeature();
        if (miniLunaFeature != null && (netTrackAnchorLIZIZ = miniLunaFeature.LIZIZ()) != null) {
            track.setMiniLunaAnchor(netTrackAnchorLIZIZ);
        }
        C2195151Aow miniLunaFeature2 = netTrack.getMiniLunaFeature();
        if (miniLunaFeature2 != null && (strLIZ = miniLunaFeature2.LIZ()) != null) {
            track.setMiniLunaStatus(strLIZ);
        }
        C2195151Aow miniLunaFeature3 = netTrack.getMiniLunaFeature();
        if (miniLunaFeature3 != null) {
            track.setPreview(miniLunaFeature3.LIZJ());
        }
        String sourceQueue = netTrack.getSourceQueue();
        if (sourceQueue != null) {
            track.setSourceQueue(sourceQueue);
        }
    }
}
