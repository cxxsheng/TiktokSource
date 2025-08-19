package X;

import Y.AObjectS117S0300000_3;
import Y.AObjectS65S0200000_3;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeDefinitionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.075K, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C075K {
    public final DataCenter LIZ;
    public final Context LIZIZ;
    public EpisodeDefinitionInfo LIZJ;
    public VideoResolutionItem LIZLLL;
    public VideoResolutionItem LJ;
    public Observer<KVData> LJFF;
    public Observer<KVData> LJI;

    public final boolean LIZJ() {
        EpisodeDefinitionInfo episodeDefinitionInfo = this.LIZJ;
        if (episodeDefinitionInfo == null || episodeDefinitionInfo.disable != 0) {
            return false;
        }
        return true;
    }

    public final String LIZLLL() {
        VideoResolutionItem videoResolutionItem = this.LIZLLL;
        if (videoResolutionItem != null) {
            return videoResolutionItem.getName();
        }
        return null;
    }

    public final void LJ(C075M c075m) {
        VideoResolutionItem videoResolutionItem = this.LJ;
        if (videoResolutionItem != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("returnToOriginResolution origin videoResolutionItem = ");
            sb.append(videoResolutionItem.getName());
            C075L.LIZ(StringBuilderCache.release(sb));
            this.LIZ.removeObserver(this.LJFF);
            this.LIZ.removeObserver(this.LJI);
            AObjectS117S0300000_3 aObjectS117S0300000_3 = new AObjectS117S0300000_3(this, c075m, videoResolutionItem, 0);
            this.LJFF = aObjectS117S0300000_3;
            this.LJI = new AObjectS65S0200000_3(this, c075m, 7);
            this.LIZ.observe("replay_switch_resolution_success", aObjectS117S0300000_3);
            this.LIZ.observe("cmd_switch_resolution_fail", this.LJI);
            this.LIZ.lambda$put$1("data_replay_target_resolution_quietly", videoResolutionItem);
            return;
        }
        C075L.LIZ("returnToOriginResolution error origin videoResolutionItem = null");
    }

    public final void LIZ(C075H c075h) {
        VideoStateInquirer videoStateInquirer;
        Resolution resolution;
        String string;
        VideoContext videoContext = VideoContext.getVideoContext(this.LIZIZ);
        if (videoContext != null && (videoStateInquirer = videoContext.getVideoStateInquirer()) != null && (resolution = videoStateInquirer.getResolution()) != null && (string = resolution.toString(VideoRef.TYPE_VIDEO)) != null) {
            VideoResolutionItem videoResolutionItemLIZIZ = C907870Zck.LIZIZ(string);
            if (Intrinsics.areEqual(videoResolutionItemLIZIZ, this.LIZLLL)) {
                C075L.LIZ("changeToPaidResolution current is paid resolution ignore");
                return;
            }
            this.LJ = videoResolutionItemLIZIZ;
            VideoResolutionItem videoResolutionItem = this.LIZLLL;
            if (videoResolutionItem != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeToPaidResolution paid videoResolutionItem = ");
                sb.append(videoResolutionItem.getName());
                C075L.LIZ(StringBuilderCache.release(sb));
                this.LIZ.removeObserver(this.LJFF);
                this.LIZ.removeObserver(this.LJI);
                AObjectS65S0200000_3 aObjectS65S0200000_3 = new AObjectS65S0200000_3(c075h, this, 5);
                this.LJFF = aObjectS65S0200000_3;
                this.LJI = new AObjectS65S0200000_3(c075h, this, 6);
                this.LIZ.observe("replay_switch_resolution_success", aObjectS65S0200000_3);
                this.LIZ.observe("cmd_switch_resolution_fail", this.LJI);
                this.LIZ.lambda$put$1("data_replay_target_resolution_quietly", videoResolutionItem);
                return;
            }
            C075L.LIZ("changeToPaidResolution error paid videoResolutionItem = null");
            return;
        }
        C075L.LIZ("changeToPaidResolution current resolution  = null");
    }

    public C075K(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = context;
    }

    public final void LIZIZ(String definition, Episode episode) {
        VideoResolutionItem videoResolutionItemLIZIZ;
        Object next;
        String str;
        Intrinsics.checkNotNullParameter(definition, "definition");
        Intrinsics.checkNotNullParameter(episode, "episode");
        List<EpisodeDefinitionInfo> videoDefinitionInfoList = episode.video.videoDefinitionInfoList;
        Intrinsics.checkNotNullExpressionValue(videoDefinitionInfoList, "videoDefinitionInfoList");
        Iterator<T> it = videoDefinitionInfoList.iterator();
        while (true) {
            videoResolutionItemLIZIZ = null;
            if (it.hasNext()) {
                next = it.next();
                EpisodeDefinitionInfo episodeDefinitionInfo = (EpisodeDefinitionInfo) next;
                if (Intrinsics.areEqual(episodeDefinitionInfo.definition, definition)) {
                    break;
                }
                String definition2 = episodeDefinitionInfo.definition;
                Intrinsics.checkNotNullExpressionValue(definition2, "definition");
                if (StringsKt__StringsJVMKt.startsWith(definition2, definition, true)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        EpisodeDefinitionInfo episodeDefinitionInfo2 = (EpisodeDefinitionInfo) next;
        this.LIZJ = episodeDefinitionInfo2;
        if (episodeDefinitionInfo2 != null && (str = episodeDefinitionInfo2.definition) != null) {
            videoResolutionItemLIZIZ = C907870Zck.LIZIZ(str);
        }
        this.LIZLLL = videoResolutionItemLIZIZ;
    }
}
