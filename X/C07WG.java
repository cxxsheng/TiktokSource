package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IVSCameraInfo;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07WG, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07WG {
    public static VSJumpCameraEvent LIZ(IVSCameraInfo cameraInfo, Bundle bundle, boolean z, String str) {
        Intrinsics.checkNotNullParameter(cameraInfo, "cameraInfo");
        VSJumpCameraEvent vSJumpCameraEvent = new VSJumpCameraEvent();
        vSJumpCameraEvent.setCameraId(cameraInfo.getCameraId());
        vSJumpCameraEvent.setStreamUrl(cameraInfo.getStreamUrl());
        vSJumpCameraEvent.setStyle(cameraInfo.getStyle());
        vSJumpCameraEvent.setMatchId(cameraInfo.getMatchId());
        if (bundle != null) {
            vSJumpCameraEvent.setExtra(bundle);
        }
        vSJumpCameraEvent.setShouldPushBackStack(z);
        if (str != null) {
            vSJumpCameraEvent.setBackSource(str);
        }
        return vSJumpCameraEvent;
    }
}
