package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.miniapp_api.listener.EventBusCallback;
import com.ss.android.ugc.aweme.miniapp_api.model.event.MpCommonEvent;
import com.ss.android.ugc.aweme.publish.event.VideoPublishEvent;
import java.util.HashMap;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0x5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1810050x5s {
    public final Map<String, EventBusCallback> LIZ = new HashMap();

    @Subscribe
    public void onEvent(MpCommonEvent mpCommonEvent) {
        EventBusCallback eventBusCallback = (EventBusCallback) ((HashMap) this.LIZ).get(mpCommonEvent.getType());
        if (eventBusCallback != null) {
            eventBusCallback.onEvent(mpCommonEvent);
        }
    }

    @Subscribe
    public void onEvent(VideoPublishEvent videoPublishEvent) {
        EventBusCallback eventBusCallback = (EventBusCallback) ((HashMap) this.LIZ).get("video_publish");
        if (eventBusCallback != null) {
            MpCommonEvent.Builder builder = new MpCommonEvent.Builder();
            builder.success(videoPublishEvent.isPublishSuccess());
            builder.type("video_publish");
            MpCommonEvent.VideoPublishExtra videoPublishExtra = new MpCommonEvent.VideoPublishExtra();
            if (!TextUtils.isEmpty(videoPublishEvent.getUsedStickerId())) {
                videoPublishExtra.setUsedStickerId(videoPublishEvent.getUsedStickerId());
            }
            if (!TextUtils.isEmpty(videoPublishEvent.getShareBgmMusicId())) {
                videoPublishExtra.setShareBgmId(videoPublishEvent.getShareBgmMusicId());
            }
            videoPublishExtra.setShareBgmResultStatusCode(videoPublishEvent.getShareBgmStatusCode());
            videoPublishExtra.setIsPrivateShare(videoPublishEvent.getIsPrivateShare());
            videoPublishExtra.setCreationId(videoPublishEvent.getCreationId());
            videoPublishExtra.setHasAnchorAttach(videoPublishEvent.isHasAnchorAttach());
            builder.extra(videoPublishExtra);
            eventBusCallback.onEvent(builder.build());
        }
    }
}
