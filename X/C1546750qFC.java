package X;

import com.bytedance.android.monitorV2.entity.UnifyErrorDomain;
import com.bytedance.ies.bullet.core.LoadStage;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qFC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1546750qFC {
    public final String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public final JSONObject LIZLLL;
    public JSONObject LJ;
    public LoadStage LJFF;
    public String LJI;
    public String LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;
    public C1224980hsD LJIIJJI;

    public C1546750qFC() {
        this(0);
    }

    public /* synthetic */ C1546750qFC(int i) {
        this("");
    }

    public C1546750qFC(String monitorId) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        this.LIZ = monitorId;
        this.LIZLLL = new JSONObject();
        this.LJ = new JSONObject();
        this.LJFF = LoadStage.BEGIN;
        this.LJI = "begin";
        this.LJII = "unknown";
        this.LJIIIIZZ = UnifyErrorDomain.AnnieXUnifyErrorDomainReserved.getErrorDomain();
        this.LJIIJ = "default_bid";
    }

    public final boolean LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tracert inject, monitorId ");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(jSONObject);
        sb.append(", ");
        sb.append(jSONObject2);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
        if (!this.LIZJ) {
            return false;
        }
        if (jSONObject != null) {
            C0WAU.LIZ(this.LIZLLL, jSONObject);
        }
        if (jSONObject2 != null) {
            C0WAU.LIZ(this.LJ, jSONObject2);
            return true;
        }
        return true;
    }

    public final void LIZ(Long l, String tracertId, String sdkType) throws JSONException {
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(tracertId, "tracertId");
        Intrinsics.checkNotNullParameter(sdkType, "sdkType");
        BulletLogger bulletLogger = BulletLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tracert init, monitorId ");
        sb.append(this.LIZ);
        bulletLogger.printLog(StringBuilderCache.release(sb), LogLevel.I, "");
        JSONObject jSONObject = new JSONObject();
        this.LJ = jSONObject;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        jSONObject.put("entry_start_timestamp", jCurrentTimeMillis);
        this.LIZLLL.put("tracert_id", tracertId);
        this.LIZLLL.put("sdk_type", sdkType);
        this.LIZJ = true;
    }
}
