package X;

import android.util.LongSparseArray;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.group.api.model.AckRequest;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xGO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816570xGO {
    public static final LongSparseArray<HashMap<String, Integer>> LIZ = new LongSparseArray<>();

    public static boolean LIZ(long j, final String secID) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(secID, "secID");
        if (Intrinsics.areEqual(secID, "")) {
            XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check ack ");
            sb.append(j);
            sb.append(',');
            sb.append(secID);
            sb.append(",not validate secID");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "ShareEyePushMsgChecker", StringBuilderCache.release(sb), 1);
            return false;
        }
        LongSparseArray<HashMap<String, Integer>> longSparseArray = LIZ;
        final HashMap<String, Integer> map = longSparseArray.get(j);
        if (map == null) {
            map = new HashMap<>();
            longSparseArray.put(j, map);
        }
        Integer num = map.get(secID);
        if (num == null || ((iIntValue = num.intValue()) != 0 && iIntValue != 1)) {
            XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("request ack ");
            sb2.append(j);
            sb2.append(',');
            sb2.append(secID);
            C1822560xQ3.LIZLLL(xrRtcLogger2, null, "ShareEyePushMsgChecker", StringBuilderCache.release(sb2), 1);
            map.put(secID, 1);
            AbstractC1816510xGI<ResultData<Object>> abstractC1816510xGI = new AbstractC1816510xGI<ResultData<Object>>() { // from class: X.0xGM
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(false);
                }

                @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) {
                    Intrinsics.checkNotNullParameter(errorData, "errorData");
                    super.onError(errorData, list);
                    XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestAck onError ");
                    sb3.append(errorData);
                    C1822560xQ3.LIZLLL(xrRtcLogger3, null, "ShareEyePushMsgChecker", StringBuilderCache.release(sb3), 1);
                    map.remove(secID);
                }

                @Override // X.AbstractC1816510xGI, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onSuccess(Object obj, List list) {
                    XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("requestAck onSuccess ");
                    sb3.append(obj);
                    C1822560xQ3.LIZLLL(xrRtcLogger3, null, "ShareEyePushMsgChecker", StringBuilderCache.release(sb3), 1);
                    map.put(secID, 0);
                }
            };
            AckRequest ackRequest = new AckRequest(secID);
            Lazy lazy = XQNetworkUtils.LIZ;
            XQNetworkUtils.LJFF(RtcConfig.LJIIL, "/maya/message_bus/message/ack/", new ArrayList(), ackRequest, abstractC1816510xGI, new TypeToken<ResultData<AckRequest>>() { // from class: X.0xFE
            }.getType(), false, 192);
            return true;
        }
        XrRtcLogger xrRtcLogger3 = XrRtcLogger.LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(j);
        sb3.append(',');
        sb3.append(secID);
        sb3.append(" ignore ");
        sb3.append(iIntValue);
        C1822560xQ3.LIZLLL(xrRtcLogger3, null, "ShareEyePushMsgChecker", StringBuilderCache.release(sb3), 1);
        return false;
    }
}
