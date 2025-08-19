package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.publish.event.VideoPublishEvent;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0x5r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810040x5r {
    public final Map<String, EventBusCallback> LIZ = new HashMap();

    @Subscribe
    public void onEvent(MpCommonEvent mpCommonEvent) {
        EventBusCallback eventBusCallback = (EventBusCallback) ((HashMap) this.LIZ).get(mpCommonEvent.getType());
        if (eventBusCallback != null) {
            eventBusCallback.onEvent(mpCommonEvent);
        }
    }

    @Subscribe
    public void onEvent(C1808540x3R c1808540x3R) {
        String str;
        if (c1808540x3R.LIZJ) {
            str = "video_publish_cancel";
        } else {
            str = "video_publish_final_result";
        }
        EventBusCallback eventBusCallback = (EventBusCallback) ((HashMap) this.LIZ).get(str);
        if (eventBusCallback != null) {
            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
            builder.success(c1808540x3R.LIZIZ);
            builder.type(str);
            MpCommonEvent.VideoPublishExtra videoPublishExtra = new MpCommonEvent.VideoPublishExtra();
            videoPublishExtra.setCreationId(c1808540x3R.LIZ);
            videoPublishExtra.setHasAnchorAttach(c1808540x3R.LIZLLL);
            if (!TextUtils.isEmpty(c1808540x3R.LJ)) {
                videoPublishExtra.setUsedStickerId(c1808540x3R.LJ);
            }
            if (!TextUtils.isEmpty(c1808540x3R.LJFF)) {
                videoPublishExtra.setShareBgmId(c1808540x3R.LJFF);
            }
            videoPublishExtra.setGroupId(c1808540x3R.LJIIIIZZ);
            videoPublishExtra.setShareBgmResultStatusCode(c1808540x3R.LJI);
            videoPublishExtra.setAnchorAppId(c1808540x3R.LJII);
            videoPublishExtra.setContentStyle(c1808540x3R.LJIIIZ);
            videoPublishExtra.setFromShortCutPublish(c1808540x3R.LJIIJ);
            builder.extra(videoPublishExtra);
            eventBusCallback.onEvent(builder.build());
        }
    }

    @Subscribe
    public void onEvent(VideoPublishEvent videoPublishEvent) {
        EventBusCallback eventBusCallback = (EventBusCallback) ((HashMap) this.LIZ).get("video_publish_start");
        if (eventBusCallback != null) {
            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
            builder.success(videoPublishEvent.isPublishSuccess());
            builder.type("video_publish_start");
            MpCommonEvent.VideoPublishExtra videoPublishExtra = new MpCommonEvent.VideoPublishExtra();
            videoPublishExtra.setCreationId(videoPublishEvent.getCreationId());
            videoPublishExtra.setHasAnchorAttach(videoPublishEvent.isHasAnchorAttach());
            if (!TextUtils.isEmpty(videoPublishEvent.getUsedStickerId())) {
                videoPublishExtra.setUsedStickerId(videoPublishEvent.getUsedStickerId());
            }
            if (!TextUtils.isEmpty(videoPublishEvent.getShareBgmMusicId())) {
                videoPublishExtra.setShareBgmId(videoPublishEvent.getShareBgmMusicId());
            }
            videoPublishExtra.setShareBgmResultStatusCode(videoPublishEvent.getShareBgmStatusCode());
            builder.extra(videoPublishExtra);
            eventBusCallback.onEvent(builder.build());
        }
    }
}
