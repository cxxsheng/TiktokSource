package X;

import Y.AObjectS117S0300000_3;
import Y.AObjectS65S0200000_3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeDefinitionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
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

/* renamed from: X.07NL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07NL implements C07U1 {
    public final IPaidSceneScope a;
    public EpisodeDefinitionInfo b;
    public VideoResolutionItem c;
    public VideoResolutionItem d;
    public Observer<KVData> e;
    public Observer<KVData> f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07U1
    public final String AX0() {
        VideoResolutionItem videoResolutionItem = this.c;
        if (videoResolutionItem != null) {
            return videoResolutionItem.getName();
        }
        return null;
    }

    @Override // X.C07U1
    public final String Ma() {
        VideoResolutionItem videoResolutionItem = this.c;
        if (videoResolutionItem != null) {
            return videoResolutionItem.getKey();
        }
        return null;
    }

    @Override // X.C07U1
    public final boolean ed1() {
        EpisodeDefinitionInfo episodeDefinitionInfo = this.b;
        if (episodeDefinitionInfo == null || episodeDefinitionInfo.disable != 0) {
            return false;
        }
        return true;
    }

    public final DataCenter getDataCenter() {
        return this.a.getPaidScopeDataProvider().getDataCenter();
    }

    public C07NL(IPaidSceneScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidScene[");
        sb.append(this.a.getSceneEnum().name());
        sb.append("](");
        sb.append(hashCode());
        sb.append(')');
        ALogger.i(StringBuilderCache.release(sb), msg);
    }

    @Override // X.C07U1
    public final void N90(C07NM c07nm) {
        VideoResolutionItem videoResolutionItem = this.d;
        if (videoResolutionItem != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("returnToOriginResolution origin videoResolutionItem = ");
            sb.append(videoResolutionItem.getName());
            LIZ(StringBuilderCache.release(sb));
            getDataCenter().removeObserver(this.e);
            getDataCenter().removeObserver(this.f);
            this.e = new AObjectS117S0300000_3(this, c07nm, videoResolutionItem, 1);
            this.f = new AObjectS65S0200000_3(c07nm, this, 16);
            getDataCenter().observe("replay_switch_resolution_success", this.e);
            getDataCenter().observe("cmd_switch_resolution_fail", this.f);
            getDataCenter().lambda$put$1("data_replay_target_resolution_quietly", videoResolutionItem);
            return;
        }
        LIZ("returnToOriginResolution error origin videoResolutionItem = null");
    }

    @Override // X.C07U1
    public final void init(String definition) {
        EpisodeDefinitionInfo episodeDefinitionInfo;
        String str;
        EpisodeVideo episodeVideo;
        List<EpisodeDefinitionInfo> list;
        Object next;
        Intrinsics.checkNotNullParameter(definition, "definition");
        Episode episodeInvoke = this.a.getPaidScopeDataProvider().getEpisode().invoke();
        VideoResolutionItem videoResolutionItemLIZIZ = null;
        if (episodeInvoke != null && (episodeVideo = episodeInvoke.video) != null && (list = episodeVideo.videoDefinitionInfoList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    EpisodeDefinitionInfo episodeDefinitionInfo2 = (EpisodeDefinitionInfo) next;
                    if (Intrinsics.areEqual(episodeDefinitionInfo2.definition, definition)) {
                        break;
                    }
                    String definition2 = episodeDefinitionInfo2.definition;
                    Intrinsics.checkNotNullExpressionValue(definition2, "definition");
                    if (StringsKt__StringsJVMKt.startsWith(definition2, definition, true)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            episodeDefinitionInfo = (EpisodeDefinitionInfo) next;
        } else {
            episodeDefinitionInfo = null;
        }
        this.b = episodeDefinitionInfo;
        if (episodeDefinitionInfo != null && (str = episodeDefinitionInfo.definition) != null) {
            videoResolutionItemLIZIZ = C907870Zck.LIZIZ(str);
        }
        this.c = videoResolutionItemLIZIZ;
    }

    @Override // X.C07U1
    public final void E90(boolean z, C07NM c07nm) {
        VideoStateInquirer videoStateInquirer;
        Resolution resolution;
        String string;
        VideoContext videoContext = this.a.getPaidScopeDataProvider().getVideoContext();
        if (videoContext != null && (videoStateInquirer = videoContext.getVideoStateInquirer()) != null && (resolution = videoStateInquirer.getResolution()) != null && (string = resolution.toString(VideoRef.TYPE_VIDEO)) != null) {
            VideoResolutionItem videoResolutionItemLIZIZ = C907870Zck.LIZIZ(string);
            if (Intrinsics.areEqual(videoResolutionItemLIZIZ, this.c)) {
                LIZ("changeToPaidResolution current is paid resolution ignore");
                return;
            }
            this.d = videoResolutionItemLIZIZ;
            VideoResolutionItem videoResolutionItem = this.c;
            if (videoResolutionItem != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeToPaidResolution paid videoResolutionItem = ");
                sb.append(videoResolutionItem.getName());
                LIZ(StringBuilderCache.release(sb));
                getDataCenter().removeObserver(this.e);
                getDataCenter().removeObserver(this.f);
                this.e = new AObjectS65S0200000_3(c07nm, this, 14);
                this.f = new AObjectS65S0200000_3(c07nm, this, 15);
                getDataCenter().observe("replay_switch_resolution_success", this.e);
                getDataCenter().observe("cmd_switch_resolution_fail", this.f);
                getDataCenter().lambda$put$1("data_replay_target_resolution_quietly", videoResolutionItem);
                return;
            }
            LIZ("changeToPaidResolution error paid videoResolutionItem = null");
            return;
        }
        LIZ("changeToPaidResolution current resolution  = null");
    }
}
