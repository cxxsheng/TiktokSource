package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DxC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359990DxC extends AbstractC360950Dyk implements InterfaceC357650DtQ {
    public final C360930Dyi LIZIZ;
    public final boolean LIZJ;
    public final C360000DxD LIZLLL;
    public final AtomicLong LJ;

    public final long LJIILIIL() {
        long jAddAndGet = this.LJ.addAndGet(1L);
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("cart MultiUpdateImpl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNextVersion res: ");
        sb.append(jAddAndGet);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        return jAddAndGet;
    }

    public final boolean LJIIL() {
        boolean zBooleanValue;
        Boolean bool;
        YaTaInstance yaTaInstanceInvoke = this.LIZIZ.LIZIZ.LIZ.invoke();
        Object objLJIIIIZZ = null;
        if (yaTaInstanceInvoke != null) {
            objLJIIIIZZ = yaTaInstanceInvoke.LJIIIIZZ("hit_client_selected");
        }
        if ((objLJIIIIZZ instanceof Boolean) && (bool = (Boolean) objLJIIIIZZ) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("cart MultiUpdateImpl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkHitClientSelected: res: ");
        sb.append(zBooleanValue);
        sb.append(", enable: ");
        sb.append(this.LIZJ);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        return zBooleanValue;
    }

    public final void LJIILL() {
        DownLinkDataResponse second;
        ECLogService eCLogService = ECLogService.INSTANCE;
        eCLogService.tag("cart MultiUpdateImpl").i("do rollBack");
        C360000DxD c360000DxD = this.LIZLLL;
        c360000DxD.getClass();
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("RollBackImpl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rollBack: ");
        sb.append(c360000DxD.LIZIZ.get().getFirst().longValue());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        YataProtocol yataProtocol = c360000DxD.LIZJ.get();
        if (yataProtocol != null) {
            c360000DxD.LIZ.LIZIZ.LIZ.invoke().LJIJJLI(yataProtocol, Strategy.Adjust.INSTANCE, null, null);
        }
        Pair<Long, DownLinkDataResponse> pair = c360000DxD.LIZIZ.get();
        if (pair != null && (second = pair.getSecond()) != null) {
            c360000DxD.LIZ.LIZIZ.LIZ.invoke().LJIJJLI(second.getYataData(), C0E6E.LIZIZ, null, second.getLogId());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C359990DxC(C360930Dyi objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.LIZIZ = objectContainer;
        this.LIZJ = ECSettingKeys.INSTANCE.getCART_MULTI_UPDATE_ENABLE();
        this.LIZLLL = new C360000DxD(objectContainer);
        this.LJ = new AtomicLong(0L);
    }

    @Override // X.InterfaceC357650DtQ
    public final C353200DmF LIZIZ(C356890DsC info) {
        Object obj;
        Object obj2;
        Intrinsics.checkNotNullParameter(info, "info");
        C353250DmK c353250DmK = info.LIZIZ;
        DownLinkDataResponse downLinkDataResponse = info.LIZJ;
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("cart MultiUpdateImpl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResponse: nowVersion:  ");
        Map<String, Object> map = c353250DmK.LIZIZ;
        if (map != null) {
            obj = map.get("uplink_version");
        } else {
            obj = null;
        }
        sb.append(C0DZ4.LJIIJ(Long.MIN_VALUE, obj));
        sb.append(", trigger: ");
        sb.append(info.LIZ.LJIJ());
        sb.append("，enable: ");
        sb.append(this.LIZJ);
        sb.append(", hitClick: ");
        sb.append(LJIIL());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        boolean z = true;
        if (!this.LIZJ) {
            return new C353200DmF(true);
        }
        if (!LJIIL()) {
            return new C353200DmF(true);
        }
        Map<String, Object> map2 = c353250DmK.LIZIZ;
        if (map2 != null) {
            obj2 = map2.get("uplink_version");
        } else {
            obj2 = null;
        }
        long jLJIIJ = C0DZ4.LJIIJ(Long.MIN_VALUE, obj2);
        if (jLJIIJ != this.LJ.get()) {
            z = false;
        }
        if (downLinkDataResponse == null) {
            downLinkDataResponse = null;
        }
        LJIILLIIL(jLJIIJ, downLinkDataResponse);
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("cart MultiUpdateImpl");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleResponse res: isValid: ");
        sb2.append(z);
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
        return new C353200DmF(z);
    }

    public final boolean LJIILJJIL(long j, DownLinkDataResponse downLinkDataResponse) {
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("cart MultiUpdateImpl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleQueryResponse version: ");
        sb.append(j);
        sb.append("，enable: ");
        sb.append(this.LIZJ);
        sb.append(", hitClick: ");
        sb.append(LJIIL());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        boolean z = true;
        if (!this.LIZJ || !LJIIL()) {
            return true;
        }
        if (j != this.LJ.get()) {
            z = false;
        }
        LJIILLIIL(j, downLinkDataResponse);
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("cart MultiUpdateImpl");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleQueryResponse res: valid: ");
        sb2.append(z);
        sb2.append(", version: ");
        sb2.append(j);
        sb2.append("，enable: ");
        sb2.append(this.LIZJ);
        sb2.append(", hitClick: ");
        sb2.append(LJIIL());
        eCLoggerTag2.i(StringBuilderCache.release(sb2));
        return z;
    }

    public final void LJIILLIIL(long j, DownLinkDataResponse resp) {
        Boolean boolValueOf;
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("cart MultiUpdateImpl");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeResponseIfVersionNewer: version: ");
        sb.append(j);
        sb.append("，enable: ");
        sb.append(this.LIZJ);
        sb.append(", success: ");
        if (resp != null) {
            boolValueOf = Boolean.valueOf(resp.isSuccess());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (resp != null && resp.isSuccess()) {
            C360000DxD c360000DxD = this.LIZLLL;
            c360000DxD.getClass();
            Intrinsics.checkNotNullParameter(resp, "resp");
            ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("RollBackImpl");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onReceiveResponse: ");
            sb2.append(j);
            sb2.append(", ");
            sb2.append(c360000DxD.LIZ());
            sb2.append(", ");
            sb2.append(resp.isSuccess());
            eCLoggerTag2.i(StringBuilderCache.release(sb2));
            if (j > c360000DxD.LIZ() && resp.isSuccess()) {
                c360000DxD.LIZIZ.getAndSet(new Pair<>(Long.valueOf(j), resp));
            }
        }
    }
}
