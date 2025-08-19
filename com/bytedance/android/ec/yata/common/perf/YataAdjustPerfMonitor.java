package com.bytedance.android.ec.yata.common.perf;

import X.C0E62;
import X.C0E6Y;
import X.C363060E5d;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes53.dex */
public final class YataAdjustPerfMonitor extends AbsPerfMonitor {

    @SerializedName("node_name")
    public String nodeName;

    @SerializedName("trigger_type")
    public String triggerType;

    @Override // com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor
    public String getLogTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YataPerfMonitor_Adjust_");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor
    public Map<String, Object> getOtherEventData() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("node_name", this.nodeName), TuplesKt.to("trigger_type", this.triggerType));
    }

    public YataAdjustPerfMonitor(long j) {
        super(j, PerfTriggerSource.ADJUST);
    }

    @Override // com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor
    public void updateEventInfo(C0E62 c0e62) {
        String strLJIJ;
        String strLJIJ2;
        C363060E5d c363060E5dLJJI;
        C0E6Y c0e6yLJIJI;
        super.updateEventInfo(c0e62);
        String strLJIIJ = null;
        if (c0e62 != null && (c0e6yLJIJI = c0e62.LJIJI()) != null) {
            strLJIJ = c0e6yLJIJI.LJIJ();
        } else {
            strLJIJ = null;
        }
        this.nodeName = strLJIJ;
        if (c0e62 != null) {
            strLJIJ2 = c0e62.LJIJ();
        } else {
            strLJIJ2 = null;
        }
        this.triggerType = strLJIJ2;
        if (c0e62 != null && (c363060E5dLJJI = c0e62.LJJI()) != null) {
            strLJIIJ = c363060E5dLJJI.LJIIJ();
        }
        if (strLJIIJ != null) {
            int iHashCode = strLJIIJ.hashCode();
            if (iHashCode != -1422313585) {
                if (iHashCode == 1975911972 && strLJIIJ.equals("adjustExpr")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("adjust_expr_");
                    sb.append(this.nodeName);
                    sb.append('_');
                    sb.append(this.triggerType);
                    setScene(StringBuilderCache.release(sb));
                    return;
                }
            } else if (strLJIIJ.equals("adjust")) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("adjust_");
                sb2.append(this.nodeName);
                sb2.append('_');
                sb2.append(this.triggerType);
                setScene(StringBuilderCache.release(sb2));
                return;
            }
        }
        setScene("adjust_unknown_" + this.nodeName + '_' + this.triggerType);
    }
}
