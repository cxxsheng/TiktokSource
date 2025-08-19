package X;

import android.media.MediaCodecInfo;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0OgK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629810OgK {
    public static final List<String> LIZ;
    public static final List<String> LIZIZ;
    public static final List<String> LIZJ;
    public static final List<String> LIZLLL;

    static {
        LinkedList linkedList = new LinkedList();
        LIZ = linkedList;
        linkedList.add("omx.qcom");
        linkedList.add("c2.qti");
        LinkedList linkedList2 = new LinkedList();
        LIZIZ = linkedList2;
        linkedList2.add("omx.hisi");
        linkedList2.add("c2.hisi");
        LinkedList linkedList3 = new LinkedList();
        LIZJ = linkedList3;
        linkedList3.add("omx.exynos");
        linkedList3.add("c2.exynos");
        LinkedList linkedList4 = new LinkedList();
        LIZLLL = linkedList4;
        linkedList4.add("omx.amlogic");
        linkedList4.add("c2.amlogic");
    }

    public static boolean LIZ(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            try {
                if (mediaCodecInfo.getCapabilitiesForType(str).isFeatureSupported("low-latency")) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.MediaCodecHelper", "decoderSupportsAndroidRLowLatency", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    public static boolean LIZIZ(String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (str.length() >= str2.length() && str.substring(0, str2.length()).equalsIgnoreCase(str2)) {
                return true;
            }
        }
        return false;
    }
}
