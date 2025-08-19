package X;

import android.util.Base64;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.prefetchv2.PrefetchResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import java.io.ByteArrayOutputStream;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KTS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KTS {
    public static final C0KTS LIZ = new C0KTS();

    public final synchronized int LIZ(String sessionId, int i, IBDXBridgeContext bridgeContext, PrefetchResult prefetchResult) {
        int length;
        ByteArrayOutputStream byteArrayOutputStream;
        int iIntValue;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        int iIntValue2 = 0;
        if (prefetchResult == null || (byteArrayOutputStream = prefetchResult.LJIIIIZZ) == null) {
            length = 0;
            if (prefetchResult != null) {
            }
        } else {
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "_byteArrayOutputStream.toByteArray()");
            length = byteArray.length;
            if (length > i) {
                String strEncodeToString = Base64.encodeToString(byteArray, i, byteArray.length - i, 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(\n        …e64.NO_WRAP\n            )");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("streamLoadType", 1);
                linkedHashMap.put("data", strEncodeToString);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bytes=");
                sb.append(i);
                sb.append('-');
                sb.append(length);
                linkedHashMap.put("content-range", StringBuilderCache.release(sb));
                linkedHashMap.put("length", Integer.valueOf(strEncodeToString.length()));
                linkedHashMap.put("streamSessionId", sessionId);
                linkedHashMap.put("stage", "inProgress");
                linkedHashMap.put("dataType", "base64");
                linkedHashMap.put("clientCode", 0);
                Integer num = prefetchResult.LIZ;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                linkedHashMap.put("httpCode", Integer.valueOf(iIntValue));
                bridgeContext.sendEvent("x.requestChunkData", linkedHashMap);
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("发送流式 Prefetch 部分缓存数据 index = ");
                sb2.append(i);
                sb2.append(", length = ");
                sb2.append(length);
                hybridLogger.i("XPrefetch", StringBuilderCache.release(sb2), null, null);
            }
        }
        if (prefetchResult.LJIIIZ) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("streamLoadType", 1);
            linkedHashMap2.put("stage", "complete");
            linkedHashMap2.put("streamSessionId", sessionId);
            linkedHashMap2.put("dataType", "base64");
            prefetchResult.getClass();
            linkedHashMap2.put("clientCode", 0);
            Integer num2 = prefetchResult.LIZ;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            linkedHashMap2.put("httpCode", Integer.valueOf(iIntValue2));
            bridgeContext.sendEvent("x.requestChunkData", linkedHashMap2);
        }
        return length;
    }
}
