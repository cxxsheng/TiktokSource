package X;

import com.bytedance.android.livesdk.chatroom.model.interact.IVideoPositionRtcInfo;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IVideoPositionLiveCoreInfoBridge;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0AOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266130AOi {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        IMultiLiveCoreInfoBridge iMultiLiveCoreInfoBridge;
        IVideoPositionLiveCoreInfoBridge videoPositionLiveCoreInfo;
        Map<Long, String> liveCoreInfoMap;
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        String str = null;
        if (c0c58LJIIL != null) {
            str = c0c58LJIIL.LJIIL;
        }
        C0C58 c0c58LJIIL2 = C0C58.LJIIL();
        if (c0c58LJIIL2 != null && (iMultiLiveCoreInfoBridge = c0c58LJIIL2.LJIIZILJ) != null && (videoPositionLiveCoreInfo = iMultiLiveCoreInfoBridge.getVideoPositionLiveCoreInfo()) != null && (liveCoreInfoMap = videoPositionLiveCoreInfo.getLiveCoreInfoMap()) != null) {
            Iterator<T> it = liveCoreInfoMap.keySet().iterator();
            long j = -1;
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                if (i >= jLongValue && jLongValue > j) {
                    j = jLongValue;
                }
            }
            if (j > -1) {
                str = liveCoreInfoMap.get(Long.valueOf(j));
            }
        }
        return str;
    }

    public static String LIZIZ(int i) {
        IMultiRtcInfoBridge iMultiRtcInfoBridge;
        IVideoPositionRtcInfo videoPositionRtcInfo;
        Map<Long, String> rtcInfoMap;
        C0C58 c0c58LJIIL = C0C58.LJIIL();
        String str = null;
        if (c0c58LJIIL != null) {
            str = c0c58LJIIL.LJIIJ;
        }
        C0C58 c0c58LJIIL2 = C0C58.LJIIL();
        if (c0c58LJIIL2 != null && (iMultiRtcInfoBridge = c0c58LJIIL2.LJIILIIL) != null && (videoPositionRtcInfo = iMultiRtcInfoBridge.getVideoPositionRtcInfo()) != null && (rtcInfoMap = videoPositionRtcInfo.getRtcInfoMap()) != null) {
            Iterator<T> it = rtcInfoMap.keySet().iterator();
            long j = -1;
            while (it.hasNext()) {
                long jLongValue = ((Number) it.next()).longValue();
                if (i >= jLongValue && jLongValue > j) {
                    j = jLongValue;
                }
            }
            if (j > -1) {
                str = rtcInfoMap.get(Long.valueOf(j));
            }
        }
        return str;
    }
}
