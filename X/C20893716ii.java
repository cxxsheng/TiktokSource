package X;

import com.bytedance.android.livesdk.interactivity.medialink.contract.MediaMultiAnchorLinkContext;
import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import kotlin.jvm.JvmStatic;

/* renamed from: X.16ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20893716ii {
    @JvmStatic
    public static MediaMultiAnchorLinkContext LIZIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(MediaMultiAnchorLinkContext.class);
        if (!(c1627510sLSLJFF instanceof MediaMultiAnchorLinkContext)) {
            c1627510sLSLJFF = null;
        }
        return (MediaMultiAnchorLinkContext) c1627510sLSLJFF;
    }

    public static long LIZ() {
        InterfaceC1162204Zt<Long> channelId;
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContextLIZIZ = LIZIZ();
        if (mediaMultiAnchorLinkContextLIZIZ != null && (channelId = mediaMultiAnchorLinkContextLIZIZ.getChannelId()) != null) {
            return channelId.getValue().longValue();
        }
        return 0L;
    }

    public static String LIZJ() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContextLIZIZ = LIZIZ();
        if (mediaMultiAnchorLinkContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) mediaMultiAnchorLinkContextLIZIZ.h.LIZ(mediaMultiAnchorLinkContextLIZIZ, MediaMultiAnchorLinkContext.p[6])) != null) {
            return (String) interfaceC1162304Zu.getValue();
        }
        return null;
    }

    public static MultiChannelInfo LIZLLL() {
        InterfaceC1162704Zy<MultiChannelInfo> multiChannelInfo;
        MediaMultiAnchorLinkContext mediaMultiAnchorLinkContextLIZIZ = LIZIZ();
        if (mediaMultiAnchorLinkContextLIZIZ != null && (multiChannelInfo = mediaMultiAnchorLinkContextLIZIZ.getMultiChannelInfo()) != null) {
            return multiChannelInfo.getValue();
        }
        return null;
    }
}
