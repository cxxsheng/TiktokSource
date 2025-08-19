package X;

import com.luna.biz.playing.net.NetFeedItemEntity;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetFeedItem;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetFeedItemType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetTrack;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2191071AiM {
    public static final TrackPlayable LIZ(NetFeedItem netFeedItem, String requestId) {
        NetFeedItemEntity entity;
        NetTrack track;
        Intrinsics.checkNotNullParameter(netFeedItem, "<this>");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        C18Q6 c18q6 = NetFeedItemType.Companion;
        String type = netFeedItem.getType();
        c18q6.getClass();
        NetFeedItemType[] netFeedItemTypeArrValues = NetFeedItemType.values();
        int length = netFeedItemTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            NetFeedItemType netFeedItemType = netFeedItemTypeArrValues[i];
            if (Intrinsics.areEqual(netFeedItemType.getValue(), type)) {
                if (C18Q5.LIZ[netFeedItemType.ordinal()] == 1 && (entity = netFeedItem.getEntity()) != null && (track = entity.getTrack()) != null) {
                    netFeedItem.getDebugInfo();
                    netFeedItem.getSceneName();
                    netFeedItem.getSubSceneName();
                    Map<String, String> cardContext = netFeedItem.getCardContext();
                    Track track2 = new Track();
                    C2194561Anz.LIZ(track, track2, cardContext);
                    TrackPlayable trackPlayable = new TrackPlayable(track2, -1L);
                    trackPlayable.fillRequestInfo(requestId, "", null);
                    trackPlayable.setHighlightOnly(true);
                    return trackPlayable;
                }
            } else {
                i++;
            }
        }
        return null;
    }

    public static TrackPlayable LIZIZ(NetTrack netTrack, String str, String str2, int i) {
        Intrinsics.checkNotNullParameter(netTrack, "<this>");
        Track track = new Track();
        C2194561Anz.LIZ(netTrack, track, null);
        TrackPlayable trackPlayable = new TrackPlayable(track, -1L);
        trackPlayable.fillRequestInfo(str, null, null);
        trackPlayable.setHighlightOnly(true);
        return trackPlayable;
    }
}
