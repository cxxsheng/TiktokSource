package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.RecallReasonStruct;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0txJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689420txJ {
    @JvmStatic
    public static final String LIZJ(Aweme aweme) {
        ChanFeedVideoStruct chanFeedVideoStruct;
        RecallReasonStruct recallReasonStruct;
        String str;
        if (aweme == null || (chanFeedVideoStruct = aweme.chanFeedVideo) == null || (recallReasonStruct = chanFeedVideoStruct.recallReason) == null || (str = recallReasonStruct.type) == null) {
            return "";
        }
        return str;
    }

    @JvmStatic
    public static final boolean LIZLLL(Aweme aweme) {
        String str;
        ChanFeedVideoStruct chanFeedVideoStruct;
        if (aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
            str = chanFeedVideoStruct.type;
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    @JvmStatic
    public static final String LIZ(Aweme aweme) {
        int iIntValue;
        Integer height;
        Integer width;
        if (aweme == null) {
            return "";
        }
        if (C2384211IEu.LIZIZ.LJIJI() && !IPadUIService.LIZ.getInstance().LJ().LJ()) {
            String str = (String) aweme.getOtherParam("pad_card_type");
            if (str == null) {
                return "unknown";
            }
            return str;
        }
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        if (chanFeedVideoStruct == null || Intrinsics.areEqual(aweme.getOtherParam("reset_card_type"), Boolean.TRUE)) {
            return "";
        }
        if ((MLChannelNewArchExp.LIZ() && Intrinsics.areEqual(C1702050uHg.LIZIZ(aweme), ProfileManager.VERSION)) || Intrinsics.areEqual(chanFeedVideoStruct.type, ProfileManager.VERSION)) {
            return "large";
        }
        UrlModel urlModel = chanFeedVideoStruct.smallCardUrl;
        int iIntValue2 = 0;
        if (urlModel != null && (width = urlModel.getWidth()) != null) {
            iIntValue = width.intValue();
        } else {
            iIntValue = 0;
        }
        UrlModel urlModel2 = chanFeedVideoStruct.smallCardUrl;
        if (urlModel2 != null && (height = urlModel2.getHeight()) != null) {
            iIntValue2 = height.intValue();
        }
        if (iIntValue > iIntValue2) {
            return "small";
        }
        return "medium";
    }

    @JvmStatic
    public static final Pair<String, String> LIZIZ(Aweme aweme) {
        AlbumInfoStruct albumInfoStruct;
        List<Integer> list;
        EpisodeInfoStructNew episodeInfoStructNew;
        AlbumInfoStruct albumInfoStruct2;
        AlbumInfoStruct albumInfoStruct3;
        List<Integer> list2;
        Integer num;
        EpisodeInfoStructNew episodeInfoStructNew2;
        String str = null;
        if (aweme == null) {
            return null;
        }
        if (aweme.seriesInfo != null) {
            return new Pair<>("series_episode", aweme.getAid());
        }
        LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (list = albumInfoStruct.typeList) != null && CollectionsKt___CollectionsKt.firstOrNull((List) list) != null) {
            LVideoBriefStruct lVideoBriefStruct2 = aweme.lvideoBrief;
            if (lVideoBriefStruct2 != null && (albumInfoStruct3 = lVideoBriefStruct2.albumInfo) != null && (list2 = albumInfoStruct3.typeList) != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null && num.intValue() == 1) {
                LVideoBriefStruct lVideoBriefStruct3 = aweme.lvideoBrief;
                if (lVideoBriefStruct3 != null && (episodeInfoStructNew2 = lVideoBriefStruct3.episodeInfo) != null) {
                    str = episodeInfoStructNew2.episodeId;
                }
                return new Pair<>("movie", str);
            }
            if (C1695730u7U.LJJIIJZLJL(aweme)) {
                LVideoBriefStruct lVideoBriefStruct4 = aweme.lvideoBrief;
                if (lVideoBriefStruct4 != null && (albumInfoStruct2 = lVideoBriefStruct4.albumInfo) != null) {
                    str = albumInfoStruct2.albumId;
                }
                return new Pair<>("tv_album", str);
            }
            LVideoBriefStruct lVideoBriefStruct5 = aweme.lvideoBrief;
            if (lVideoBriefStruct5 != null && (episodeInfoStructNew = lVideoBriefStruct5.episodeInfo) != null) {
                str = episodeInfoStructNew.episodeId;
            }
            return new Pair<>("tv_episode", str);
        }
        if (C1699130uCy.LJ(aweme) && CompilationDistributionStyleExperiment.LIZ()) {
            return new Pair<>("compilation_album", aweme.getAid());
        }
        return new Pair<>(UGCMonitor.TYPE_VIDEO, aweme.getAid());
    }
}
