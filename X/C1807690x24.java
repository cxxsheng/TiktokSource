package X;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.video.anchor.AnchorType;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.event.Event;
import kotlin.jvm.internal.ALambdaS350S0300000_35;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x24, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807690x24 extends AbstractC1808180x2r<VideoPublishInfo, VideoPublishCallbackData> {
    public final /* synthetic */ C488430Iys LIZIZ;

    @Override // X.AbstractC1808180x2r
    public final String LIZ() {
        return "miniapp_video_process_VideoAnchorProcessor";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1807690x24(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = new C488430Iys();
    }

    @Override // X.AbstractC1808180x2r
    public final Chain<VideoPublishInfo> LIZLLL(VideoPublishInfo videoPublishInfo) {
        VideoPublishInfo params = videoPublishInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        return Chain.Companion.create().map(new ALambdaS611S0200000_35(params, this, 17));
    }

    @Override // X.AbstractC1808180x2r
    public final Chain<VideoPublishInfo> LIZJ(VideoPublishInfo videoPublishInfo) {
        VideoPublishInfo params = videoPublishInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        return Chain.Companion.create().map(new ALambdaS611S0200000_35(params, this, 16)).map(new ALambdaS972S0100000_35(this, 10));
    }

    public final VideoPublishInfo LJI(VideoPublishInfo videoPublishInfo) {
        boolean z;
        boolean z2;
        boolean zLIZ = C490050J3o.LIZ(videoPublishInfo.getFrom(), videoPublishInfo.getAppInfo().getAppId());
        if (videoPublishInfo.getExtraInfo().getAnchorType() != AnchorType.POI && videoPublishInfo.getExtraInfo().getAnchorType() != AnchorType.APP) {
            z = false;
        } else {
            z = true;
        }
        if (!videoPublishInfo.getExtraInfo().hasTalentTasks()) {
            BdpAppContext bdpAppContext = this.LIZ;
            String appId = bdpAppContext.getAppInfo().getAppId();
            String from = videoPublishInfo.getFrom();
            Event.Builder builder = Event.builder("mp_shoot_dy_no_permit_result", bdpAppContext, null, null);
            builder.lazyParamsBuilder(new C482670Ipa(appId, from));
            builder.flush();
        }
        if (z && zLIZ && !videoPublishInfo.getExtraInfo().hasTalentTasks()) {
            z2 = true;
        } else {
            z2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isHideMicroAppAnchorEntrance: ");
        sb.append(z2);
        BdpLogger.i("miniapp_video_process_VideoAnchorProcessor", StringBuilderCache.release(sb));
        return videoPublishInfo.copy(videoPublishInfo.appInfo, videoPublishInfo.from, videoPublishInfo.title, videoPublishInfo.videoPath, videoPublishInfo.taskIds, videoPublishInfo.videoDuration, videoPublishInfo.textStickers, videoPublishInfo.hashtagStickers, videoPublishInfo.mentionStickers, videoPublishInfo.customStickers, videoPublishInfo.mentionTitleMarkers, videoPublishInfo.hashtagTitleMarkers, videoPublishInfo.getExtraInfo().setHideMicroAppAnchorEntrance(z2).toString());
    }

    @Override // X.AbstractC1808180x2r
    public final Chain<VideoPublishInfo> LJFF(VideoPublishInfo videoPublishInfo, C479190Ijy videoMessageModel) {
        VideoPublishInfo params = videoPublishInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(videoMessageModel, "videoMessageModel");
        return Chain.Companion.create().map(new ALambdaS350S0300000_35(videoMessageModel, params, this, 4)).map(new ALambdaS972S0100000_35(params, 11)).map(new ALambdaS611S0200000_35(videoMessageModel, this, 18));
    }

    @Override // X.AbstractC1808180x2r
    public final VideoPublishCallbackData LJ(VideoPublishInfo videoPublishInfo, VideoPublishCallbackData videoPublishCallbackData) {
        String str;
        VideoPublishInfo params = videoPublishInfo;
        VideoPublishCallbackData callbackData = videoPublishCallbackData;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callbackData, "callbackData");
        if (callbackData.getAnchorAttach() && !TextUtils.isEmpty(callbackData.getPublishMpId())) {
            str = "success";
        } else if (VideoExtraInfo.optBoolean$default(params.getExtraInfo(), "hide_micro_app_anchor_entrance", false, 2, null)) {
            str = "no_permit";
        } else {
            str = "not_mp";
        }
        BdpAppContext bdpAppContext = this.LIZ;
        String from = params.getFrom();
        String appId = this.LIZ.getAppInfo().getAppId();
        String publishMpId = callbackData.getPublishMpId();
        Event.Builder builder = Event.builder("mp_shoot_dy_publish_result", bdpAppContext, null, null);
        builder.lazyParamsBuilder(new C482680Ipb(appId, publishMpId, from, str));
        builder.flush();
        return callbackData;
    }
}
