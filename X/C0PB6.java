package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PB6, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PB6 {
    public static C641890Ozo LIZIZ(String str) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        if (listSplit$default.size() < 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid record key ");
            sb.append(str);
            ALogger.e("MultiLinkSRUtils", StringBuilderCache.release(sb));
            return null;
        }
        return new C641890Ozo((String) listSplit$default.get(0), (String) listSplit$default.get(1), Client.RTCStreamIndex.STREAM_INDEX_MAIN);
    }

    public static void LIZJ(C641890Ozo c641890Ozo, int i, C0C8C c0c8c) {
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        ILinkMediaManager iLinkMediaManagerLIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteVideoSuperResolution streamInfo ");
        sb.append(c641890Ozo);
        sb.append(" srMode ");
        sb.append(i);
        ALogger.i("MultiLinkSRUtils", StringBuilderCache.release(sb));
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null && (iLinkMediaManagerLIZ = interfaceC313400CAdMw.LIZ()) != null) {
            iLinkMediaManagerLIZ.LLIIJI(c641890Ozo, i);
        }
    }

    public static void LIZ(String source, String str, C0C8C c0c8c) {
        String str2;
        Intrinsics.checkNotNullParameter(source, "source");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C0PB7.LIZIZ;
        if (!concurrentHashMap.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clear SR from [");
            sb.append(source);
            sb.append("] for ");
            if (str == null) {
                str2 = "all";
            } else {
                str2 = str;
            }
            sb.append(str2);
            ALogger.i("MultiLinkSRUtils", StringBuilderCache.release(sb));
            if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                String strValueOf = String.valueOf(C309430Bxq.LJJJJZ());
                int iValue = Client.RTCStreamIndex.STREAM_INDEX_MAIN.value();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strValueOf);
                sb2.append(':');
                sb2.append(str);
                sb2.append(':');
                sb2.append(iValue);
                String strRelease = StringBuilderCache.release(sb2);
                C641890Ozo c641890OzoLIZIZ = LIZIZ(strRelease);
                if (c641890OzoLIZIZ != null) {
                    LIZJ(c641890OzoLIZIZ, 0, c0c8c);
                }
                concurrentHashMap.remove(strRelease);
            } else {
                for (Object obj : concurrentHashMap.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(obj, "next(...)");
                    String str3 = (String) obj;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("clear SR for ");
                    sb3.append(str3);
                    sb3.append(" from ");
                    sb3.append(source);
                    ALogger.i("MultiLinkSRUtils", StringBuilderCache.release(sb3));
                    C641890Ozo c641890OzoLIZIZ2 = LIZIZ(str3);
                    if (c641890OzoLIZIZ2 != null) {
                        LIZJ(c641890OzoLIZIZ2, 0, c0c8c);
                    }
                }
                ((ConcurrentHashMap) C0PB7.LIZIZ).clear();
            }
        }
        C0PB7.LIZJ = 0L;
    }
}
