package X;

import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.se.video.model.VideoExtraInfo;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishCallbackData;
import com.bytedance.bdp.app.miniapp.se.video.publish.model.VideoPublishInfo;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.business.media.cut.AbsClipManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807640x1z extends AbstractC1808180x2r<VideoPublishInfo, VideoPublishCallbackData> {
    public final InterfaceC1808190x2s<VideoPublishInfo, VideoPublishCallbackData> LIZIZ;
    public String LIZJ;
    public AbsClipManager.ClipTask LIZLLL;
    public BdpHandler LJ;
    public C1806450x04 LJFF;
    public final AtomicBoolean LJI;

    @Override // X.AbstractC1808180x2r
    public final String LIZ() {
        return "miniapp_video_process_VideoCutTemplateProcessor";
    }

    @Override // X.AbstractC1808180x2r
    public final Chain<VideoPublishInfo> LIZJ(VideoPublishInfo videoPublishInfo) {
        VideoPublishInfo params = videoPublishInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        return Chain.Companion.create().map(new ALambdaS611S0200000_35(params, this, 19));
    }

    @Override // X.AbstractC1808180x2r
    public final Chain<VideoPublishInfo> LIZLLL(VideoPublishInfo videoPublishInfo) {
        VideoPublishInfo params = videoPublishInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = VideoExtraInfo.optString$default(params.getExtraInfo(), "cutTemplateId", null, 2, null);
        return super.LIZLLL(params);
    }

    @Override // X.AbstractC1808180x2r
    public final boolean LIZIZ(VideoPublishInfo videoPublishInfo) {
        VideoPublishInfo params = videoPublishInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getExtraInfo().has("cutTemplateId") && !TextUtils.isEmpty(params.getVideoPath())) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1807640x1z(BdpAppContext context, InterfaceC1808190x2s<VideoPublishInfo, VideoPublishCallbackData> targetOwner) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetOwner, "targetOwner");
        this.LIZIZ = targetOwner;
        this.LIZJ = "";
        this.LJI = new AtomicBoolean(false);
    }

    public final void LJI(InterfaceC1806500x09 interfaceC1806500x09, int i, String str) {
        if (this.LJI.compareAndSet(false, true)) {
            AbsClipManager.ClipTask clipTask = this.LIZLLL;
            if (clipTask != null) {
                clipTask.cancelClip();
            }
            BdpLogger.i("miniapp_video_process_VideoCutTemplateProcessor", "mClipTask.cancelClip() failType:", Integer.valueOf(i));
            interfaceC1806500x09.LIZ(i, null, str);
        }
    }
}
