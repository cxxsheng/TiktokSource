package com.bytedance.android.ec.live.api.commerce.livereplay;

import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.playback.ReplayCards;
import com.bytedance.android.ec.model.playback.ReplayParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IECLiveReplayParams {

    public static final class DefaultImpls {
        public static Map<String, String> getClickProductEventParams(IECLiveReplayParams iECLiveReplayParams) {
            return null;
        }

        public static ExplainPlaybackRequest getCommentaryV2QuestParams(IECLiveReplayParams iECLiveReplayParams) {
            return null;
        }

        public static ReplayCards getInitialReplayCards(IECLiveReplayParams iECLiveReplayParams) {
            return null;
        }

        public static long getInitialReplayCardsServerTime(IECLiveReplayParams iECLiveReplayParams) {
            return 0L;
        }

        public static ReplayParams getReplayExtraParams(IECLiveReplayParams iECLiveReplayParams) {
            return null;
        }

        public static String getReplayType(IECLiveReplayParams iECLiveReplayParams) {
            return null;
        }

        public static Map<String, String> getShowProductEventParams(IECLiveReplayParams iECLiveReplayParams) {
            return null;
        }

        public static void onChangeFold(IECLiveReplayParams iECLiveReplayParams, boolean z) {
        }

        public static void seekReplayVideo(IECLiveReplayParams iECLiveReplayParams, ECUIPromotion eCUIPromotion, ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, List<ExplainReplaySubTitle> list) {
        }
    }

    void LIZ(int i, ECUIPromotion eCUIPromotion);

    void addReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> function2);

    Map<String, String> getClickProductEventParams();

    ExplainPlaybackRequest getCommentaryV2QuestParams();

    JSONObject getEcomLiveParams();

    String getEnterFrom();

    ReplayCards getInitialReplayCards();

    long getInitialReplayCardsServerTime();

    ReplayParams getReplayExtraParams();

    long getReplayProgress();

    String getReplayType();

    Map<String, String> getShowProductEventParams();

    void onChangeFold(boolean z);

    void removeReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> function2);

    Map<String, String> reportParams();

    void seekReplayProgress(long j);

    void seekReplayVideo(ECUIPromotion eCUIPromotion, ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, List<ExplainReplaySubTitle> list);
}
