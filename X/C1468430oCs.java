package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oCs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1468430oCs {
    public final String LIZ;
    public final LiveTracingMonitor.EventType LIZIZ;
    public final int LIZJ;
    public final JSONObject LIZLLL;
    public final JSONObject LJ;
    public final JSONObject LJFF;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1468430oCs) {
            return CheckNpe.checkEqual(((C1468430oCs) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPlatformMonitorEvent:%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n Service: ");
        sb.append(this.LIZ);
        sb.append(" statusCode: ");
        sb.append(this.LIZJ);
        sb.append(" \n Category: ");
        sb.append(this.LIZLLL);
        sb.append(" \n Metric: ");
        sb.append(this.LJ);
        sb.append("  \n Extra: ");
        sb.append(this.LJFF);
        ALogger.d("OpenPlatformMonitorV2", StringBuilderCache.release(sb));
        LiveTracingMonitor.LIZLLL(this.LIZ, LiveTracingMonitor.EventModule.OPEN_PLATFORM, this.LIZIZ, this.LIZLLL, this.LJ, this.LJFF);
    }

    public final void LIZ(Function1<? super JSONObject, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.LIZLLL);
    }

    public final void LIZJ(Function1<? super JSONObject, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(this.LJ);
    }

    public C1468430oCs(String service, LiveTracingMonitor.EventType eventType, int i) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ = service;
        this.LIZIZ = eventType;
        this.LIZJ = i;
        this.LIZLLL = jSONObject;
        this.LJ = jSONObject2;
        this.LJFF = jSONObject3;
    }
}
