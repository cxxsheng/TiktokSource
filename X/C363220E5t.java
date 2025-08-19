package X;

import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.store.core.YataState;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363220E5t {
    public IYaTaInstance LIZ;
    public final AtomicLong LIZIZ;
    public long LIZJ;
    public final C0E6O<String> LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    public final Map<String, Object> LIZ() {
        YataProtocol yataProtocolLIZIZ;
        YataState yataStateLJIJJ;
        this.LIZIZ.addAndGet(1L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJFF);
        sb.append('#');
        sb.append(this.LIZIZ.get());
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enable_frontier", Boolean.valueOf(this.LJ)), TuplesKt.to("yata_session_id", this.LJFF), TuplesKt.to("protocol_id", StringBuilderCache.release(sb)));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        IYaTaInstance iYaTaInstance = this.LIZ;
        if (iYaTaInstance != null && (yataStateLJIJJ = iYaTaInstance.LJIJJ()) != null) {
            yataProtocolLIZIZ = yataStateLJIJJ.LIZIZ();
        } else {
            yataProtocolLIZIZ = null;
        }
        String strJoinToString$default = "EMPTY";
        if (yataProtocolLIZIZ == null) {
            linkedHashMap.put("base_protocol_id", null);
            linkedHashMap.put("change_node_list", "EMPTY");
        } else {
            linkedHashMap.put("base_protocol_id", yataProtocolLIZIZ.LJIIIIZZ());
            C0E6O<String> c0e6o = this.LIZLLL;
            c0e6o.LIZ.lock();
            Set set = CollectionsKt___CollectionsKt.toSet(c0e6o.LIZJ);
            c0e6o.LIZ.unlock();
            if (!set.isEmpty()) {
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(set, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            linkedHashMap.put("change_node_list", strJoinToString$default);
        }
        mapMutableMapOf.put("protocol_extra", linkedHashMap);
        return mapMutableMapOf;
    }

    public C363220E5t(boolean z, String str) {
        this.LJ = z;
        this.LJFF = str;
        this.LIZIZ = new AtomicLong(1L);
        this.LIZJ = System.currentTimeMillis();
        this.LIZLLL = new C0E6O<>();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C363220E5t(boolean z, int i) {
        String string;
        z = (i & 1) != 0 ? false : z;
        if ((i & 2) != 0) {
            string = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        } else {
            string = null;
        }
        this(z, string);
    }
}
