package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ngq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1448570ngq {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        ALogger.i("PSHighlightLogger", str);
    }

    @JvmStatic
    public static final String LIZIZ(DataCenter dataCenter) {
        LiveMode streamType;
        IRoom iRoomLJ;
        if (dataCenter != null && (iRoomLJ = C079C.LJ(dataCenter)) != null) {
            streamType = iRoomLJ.getStreamType();
        } else {
            streamType = null;
        }
        return C0C7G.LIZ(streamType);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0057  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.bytedance.ies.sdk.widgets.DataCenter r4) {
        /*
            r3 = 0
            if (r4 == 0) goto L42
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r1 = X.C079C.LJ(r4)
        L7:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            if (r0 == 0) goto L40
            int r0 = r0.getCurrentScene()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
        L19:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            if (r0 == 0) goto L2b
            int r0 = r0.getCurrentUiLayout()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L2b:
            if (r1 == 0) goto L44
            boolean r1 = r1.isLiveTypeAudio()
            r0 = 1
            if (r1 != r0) goto L44
            if (r2 == 0) goto L57
            int r1 = r2.intValue()
            r0 = 5
            if (r1 != r0) goto L51
            java.lang.String r0 = "voice"
            return r0
        L40:
            r2 = r3
            goto L19
        L42:
            r1 = r3
            goto L7
        L44:
            if (r2 == 0) goto L61
            int r1 = r2.intValue()
            r0 = 12
            if (r1 != r0) goto L61
            java.lang.String r0 = "video"
            return r0
        L51:
            int r0 = r2.intValue()
            if (r0 != 0) goto L64
        L57:
            if (r3 == 0) goto L79
            int r0 = r3.intValue()
            if (r0 == 0) goto L79
            if (r2 != 0) goto L64
        L61:
            java.lang.String r0 = ""
            return r0
        L64:
            int r1 = r2.intValue()
            r0 = 9
            if (r1 != r0) goto L61
            if (r3 == 0) goto L7c
            int r1 = r3.intValue()
            r0 = 61
            if (r1 != r0) goto L7c
            java.lang.String r0 = "chorus"
            return r0
        L79:
            java.lang.String r0 = "radio"
            return r0
        L7c:
            java.lang.String r0 = "ktv"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1448570ngq.LIZ(com.bytedance.ies.sdk.widgets.DataCenter):java.lang.String");
    }
}
