package X;

import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20982116wy {
    public int LIZ;
    public long LIZIZ;
    public long LIZJ;
    public C20954716sY LIZLLL;
    public boolean LJ;

    public final void LIZ(Map<String, String> logMap) {
        boolean z;
        IBattleAttachedInfo iBattleAttachedInfo;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        Long lValueOf = Long.valueOf(this.LIZIZ);
        if (lValueOf.longValue() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            lValueOf = null;
        }
        if (lValueOf != null) {
            lValueOf.longValue();
            logMap.put("match_time", String.valueOf((System.currentTimeMillis() - this.LIZIZ) / 1000));
        }
        Long lValueOf2 = Long.valueOf(this.LIZJ);
        if (lValueOf2.longValue() != 0) {
            lValueOf2.longValue();
            logMap.put("speedup_time", String.valueOf((System.currentTimeMillis() - this.LIZJ) / 1000));
        }
        long j = this.LIZJ;
        String str = ProfileManager.VERSION;
        if (j != 0) {
            logMap.put("speedup_status", "2");
        } else {
            logMap.put("speedup_status", ProfileManager.VERSION);
        }
        logMap.put("pk_automatch_type", String.valueOf(this.LIZ));
        if (!this.LJ) {
            str = "0";
        }
        logMap.put("if_strategy_invite", str);
        C20954716sY c20954716sY = this.LIZLLL;
        if (c20954716sY != null && (iBattleAttachedInfo = c20954716sY.LIZ) != null) {
            String traceID = iBattleAttachedInfo.getTraceID();
            if (traceID == null) {
                traceID = "";
            }
            logMap.put("request_id", traceID);
        }
    }
}
