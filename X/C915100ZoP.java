package X;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0ZoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C915100ZoP {
    public static volatile int LIZ = -1;

    public static int LIZIZ() {
        if (LIZ != -1) {
            return LIZ;
        }
        if (!((PlayerMonitorConfig) LivePlayerService.INSTANCE.getConfig(PlayerMonitorConfig.class)).getReportVideoCodec2()) {
            return -2;
        }
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            return LIZ;
        }
        try {
            SystemClock.uptimeMillis();
            int codecCount = MediaCodecList.getCodecCount();
            int[] iArr = {0};
            for (int i = 0; i < codecCount; i++) {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                if (!codecInfoAt.isEncoder()) {
                    Iterator it = ArrayIteratorKt.iterator(codecInfoAt.getSupportedTypes());
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (StringsKt__StringsJVMKt.equals(str, "video/hevc", true)) {
                            Intrinsics.checkNotNull(codecInfoAt);
                            LIZ(codecInfoAt, iArr, 0);
                        } else if (StringsKt__StringsJVMKt.equals(str, "video/avc", true)) {
                            Intrinsics.checkNotNull(codecInfoAt);
                            LIZ(codecInfoAt, iArr, 2);
                        }
                    }
                }
            }
            LIZ = iArr[0];
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.mon.har10", "issupvicod7", "java/lang/Exception", ProfileManager.VERSION);
        }
        return LIZ;
    }

    public static void LIZ(MediaCodecInfo mediaCodecInfo, int[] iArr, int i) {
        String name = mediaCodecInfo.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (StringsKt__StringsJVMKt.startsWith$default(name, "c2", false, 2, null)) {
            if (!StringsKt__StringsJVMKt.startsWith$default(name, "c2.android", false, 2, null)) {
                iArr[0] = iArr[0] | (1 << i);
            }
        } else {
            if (Build.VERSION.SDK_INT < 29 || !mediaCodecInfo.isAlias()) {
                return;
            }
            String canonicalName = mediaCodecInfo.getCanonicalName();
            Intrinsics.checkNotNullExpressionValue(canonicalName, "getCanonicalName(...)");
            if (!StringsKt__StringsJVMKt.startsWith$default(canonicalName, "c2", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(canonicalName, "c2.android", false, 2, null)) {
                return;
            }
            iArr[0] = iArr[0] | (2 << i);
        }
    }
}
