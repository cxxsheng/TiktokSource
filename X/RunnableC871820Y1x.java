package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.anchor.NormalAnchorMobEvent;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class RunnableC871820Y1x implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC871810Y1w a;

    public RunnableC871820Y1x(AbstractC871810Y1w abstractC871810Y1w) {
        this.a = abstractC871810Y1w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Aweme aweme;
        SearchExtraStruct searchExtraStruct;
        NormalAnchorInfo normalAnchorInfo;
        NormalAnchorInfo.AnchorStatus anchorStatus;
        Integer numIsNormalTrack;
        Aweme aweme2;
        SearchExtraStruct searchExtraStruct2;
        NormalAnchorInfo normalAnchorInfo2;
        NormalAnchorInfo.TrackInfo trackInfo;
        NormalAnchorInfo.TrackEventInfo[] showEventInfo;
        Aweme aweme3;
        ItemMobParam itemMobParam;
        String btm;
        C871780Y1t c871780Y1t = this.a.b;
        if (c871780Y1t != null && (aweme = c871780Y1t.a) != null && (searchExtraStruct = aweme.getSearchExtraStruct()) != null && (normalAnchorInfo = searchExtraStruct.getNormalAnchorInfo()) != null && (anchorStatus = normalAnchorInfo.getAnchorStatus()) != null && (numIsNormalTrack = anchorStatus.isNormalTrack()) != null && numIsNormalTrack.intValue() == 1) {
            C871780Y1t c871780Y1t2 = this.a.b;
            if (c871780Y1t2 != null && (aweme2 = c871780Y1t2.a) != null && (searchExtraStruct2 = aweme2.getSearchExtraStruct()) != null && (normalAnchorInfo2 = searchExtraStruct2.getNormalAnchorInfo()) != null && (trackInfo = normalAnchorInfo2.getTrackInfo()) != null && (showEventInfo = trackInfo.getShowEventInfo()) != null) {
                AbstractC871810Y1w abstractC871810Y1w = this.a;
                for (NormalAnchorInfo.TrackEventInfo trackEventInfo : showEventInfo) {
                    String trackName = trackEventInfo.getTrackName();
                    if (trackName != null) {
                        NormalAnchorMobEvent normalAnchorMobEvent = new NormalAnchorMobEvent(trackName);
                        C871780Y1t c871780Y1t3 = abstractC871810Y1w.b;
                        if (c871780Y1t3 != null) {
                            aweme3 = c871780Y1t3.a;
                            itemMobParam = c871780Y1t3.b;
                        } else {
                            aweme3 = null;
                            itemMobParam = null;
                        }
                        normalAnchorMobEvent.LJLJLLL(aweme3, itemMobParam, trackInfo, trackEventInfo.getTrackDict());
                        HashMap<String, Object> trackDict = trackEventInfo.getTrackDict();
                        if (trackDict != null) {
                            for (Map.Entry<String, Object> entry : trackDict.entrySet()) {
                                if (!entry.getValue().getClass().isPrimitive() && !(entry.getValue() instanceof String)) {
                                    normalAnchorMobEvent.LIZLLL(entry.getKey(), FormatExtensionKtKt.toJSONString(entry.getValue()));
                                } else {
                                    normalAnchorMobEvent.LIZLLL(entry.getKey(), entry.getValue().toString());
                                }
                            }
                        }
                        if (abstractC871810Y1w.W() && (btm = trackInfo.getBtm()) != null) {
                            BtmSDK btmSDK = BtmSDK.INSTANCE;
                            PageFinder pageFinderVia = PageFinder.via(abstractC871810Y1w.getView());
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(btm, pageFinderVia);
                            if (mapCreateReportParams != null) {
                                for (Map.Entry<String, Object> entry2 : mapCreateReportParams.entrySet()) {
                                    normalAnchorMobEvent.LJJI(entry2.getKey(), String.valueOf(entry2.getValue()));
                                }
                            }
                        }
                        normalAnchorMobEvent.post();
                    }
                }
                return;
            }
            return;
        }
        this.a.getClass();
    }
}
