package X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;

/* renamed from: X.13Vh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20063013Vh {
    public static MediaCodecInfo LIZ(InterfaceC20062913Vg... interfaceC20062913VgArr) {
        try {
            int codecCount = MediaCodecList.getCodecCount();
            for (int i = 0; i < codecCount; i++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (codecInfoAt != null) {
                    codecInfoAt.getName();
                    codecInfoAt.getSupportedTypes();
                    boolean zLIZ = true;
                    for (InterfaceC20062913Vg interfaceC20062913Vg : interfaceC20062913VgArr) {
                        zLIZ = interfaceC20062913Vg.LIZ(codecInfoAt);
                        if (!zLIZ) {
                            break;
                        }
                    }
                    if (zLIZ) {
                        return codecInfoAt;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.uti.med17", "selcod1", "java/lang/Throwable", ProfileManager.VERSION);
            PlayerLog.LJ("PlayerLog", "selectCodec", th);
            return null;
        }
    }
}
