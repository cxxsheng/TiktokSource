package X;

import com.bytedance.android.live.liveinteract.videolink.VideoTalkGuestContext;

/* renamed from: X.0C7v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312800C7v {
    public static final /* synthetic */ C312800C7v LIZ = new C312800C7v();

    public static InterfaceC309940Byf LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("guest_video_talk");
        if (!(c1627510sLSLJFF instanceof VideoTalkGuestContext)) {
            c1627510sLSLJFF = null;
        }
        VideoTalkGuestContext videoTalkGuestContext = (VideoTalkGuestContext) c1627510sLSLJFF;
        if (videoTalkGuestContext == null || (interfaceC1702506eq = (InterfaceC1702506eq) videoTalkGuestContext.b.LIZ(videoTalkGuestContext, VideoTalkGuestContext.c[0])) == null) {
            return null;
        }
        return (InterfaceC309940Byf) interfaceC1702506eq.getValue();
    }
}
