package X;

import com.bytedance.android.livesdk.config.LIVE_IM_STRATEGY_WS_FIRST;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_MAX_TOTAL_DISPATCH_TIME;
import com.bytedance.android.livesdk.config.LIVE_MESSAGE_SMOOTHLY_DISPATCH_INTERVAL;
import com.bytedance.android.livesdk.config.LIVE_ROOM_MESSAGE_FORCE_HTTP;
import com.bytedance.android.livesdk.config.LIVE_SAFE_DISPATCH_MESSAGES;
import com.bytedance.android.livesdk.config.LIVE_TRACE_DECODE_ERROR_MAX_COUNT;
import com.bytedance.android.livesdk.config.LIVE_WS_MESSAGE_PUSH_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_WS_PRIVATE_PROTOCOL_ENABLE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.message.LiveImMessageStrategyWsFirstConfig;
import com.bytedance.android.livesdk.utils.GzipUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.interfaces.IDispatchController;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611380rvR {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final LiveImMessageStrategyWsFirstConfig LJ() {
        LiveImMessageStrategyWsFirstConfig value = LIVE_IM_STRATEGY_WS_FIRST.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    @JvmStatic
    public static final List<String> LJIIJ() {
        List<String> list = (List) LIVE_SAFE_DISPATCH_MESSAGES.INSTANCE.getValue();
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OqX
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static final boolean LIZJ() {
        Boolean value = LIVE_WS_PRIVATE_PROTOCOL_ENABLE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    @JvmStatic
    public static final int LJFF() {
        Integer value = LIVE_TRACE_DECODE_ERROR_MAX_COUNT.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.intValue();
    }

    @JvmStatic
    public static final int LJII() {
        Integer value = new SSettingKey<Integer>() { // from class: X.04VI
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.intValue();
    }

    @JvmStatic
    public static final long LJIIIIZZ() {
        Long value = LIVE_MESSAGE_MAX_TOTAL_DISPATCH_TIME.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.longValue();
    }

    @JvmStatic
    public static final long LJIIIZ() {
        Long value = LIVE_MESSAGE_SMOOTHLY_DISPATCH_INTERVAL.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.longValue();
    }

    @JvmStatic
    public static final boolean LJIIL() {
        if (LIVE_WS_MESSAGE_PUSH_ENABLE.INSTANCE.getValue().booleanValue() && !LIVE_ROOM_MESSAGE_FORCE_HTTP.INSTANCE.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LJIIJJI(IMessageManager iMessageManager) {
        if (iMessageManager != null && (iMessageManager instanceof IDispatchController)) {
            Boolean value = C1414490mns.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((IDispatchController) iMessageManager).startDispatch(value.booleanValue());
        }
    }

    @JvmStatic
    public static final byte[] LIZ(PayloadItem payloadItem) throws IOException {
        if (payloadItem == null) {
            return new byte[1];
        }
        byte[] payload = payloadItem.getPayload();
        if (Intrinsics.areEqual(LIZLLL(payloadItem), "gzip")) {
            byte[] bArrDecompress = GzipUtils.decompress(payload);
            Intrinsics.checkNotNull(bArrDecompress);
            return bArrDecompress;
        }
        Intrinsics.checkNotNull(payload);
        return payload;
    }

    @JvmStatic
    public static final String LIZLLL(PayloadItem payloadItem) {
        List<C1603020rhx> headers;
        Object next;
        if (payloadItem == null || (headers = payloadItem.getHeaders()) == null) {
            return null;
        }
        Iterator<T> it = headers.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1603020rhx) next).LIZ, "compress_type")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1603020rhx c1603020rhx = (C1603020rhx) next;
        if (c1603020rhx == null) {
            return null;
        }
        return c1603020rhx.LIZIZ;
    }

    @JvmStatic
    public static final void LJI(IMessageManager messageManager, Map<String, String> customParams) {
        C1DLE c1dle;
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        if (messageManager instanceof IMessageManagerV2) {
            C1DHL messageConfig = ((IMessageManagerV2) messageManager).getMessageConfig();
            if ((messageConfig instanceof C1DLE) && (c1dle = (C1DLE) messageConfig) != null) {
                c1dle.LJIIIZ.putAll(customParams);
            }
        }
    }

    @JvmStatic
    public static final void LJIILIIL(IMessageManager messageManager, WRDSManager wrdsManager, long j, String str, boolean z) {
        C1DLE c1dle;
        List listFilterIsInstance;
        C1606410rnQ c1606410rnQ;
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(wrdsManager, "wrdsManager");
        if (messageManager instanceof IMessageManagerV2) {
            C1DHL messageConfig = ((IMessageManagerV2) messageManager).getMessageConfig();
            if ((messageConfig instanceof C1DLE) && (c1dle = (C1DLE) messageConfig) != null) {
                c1dle.LIZ = j;
                c1dle.LIZJ = str;
                c1dle.LJIIL = z;
                List<OnInterceptListener> list = c1dle.LJFF;
                if (list != null && (listFilterIsInstance = CollectionsKt___CollectionsJvmKt.filterIsInstance(list, C1606410rnQ.class)) != null && (c1606410rnQ = (C1606410rnQ) CollectionsKt___CollectionsKt.firstOrNull(listFilterIsInstance)) != null) {
                    c1606410rnQ.a = j;
                }
            }
            wrdsManager.setRoomId(j);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update room params, roomId: ");
            sb.append(j);
            sb.append(", roomTag: ");
            sb.append(str);
            sb.append(", isBlockWelcomeMessage: ");
            sb.append(z);
            C1DGN.LIZ(StringBuilderCache.release(sb));
        }
    }
}
