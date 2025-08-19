package com.bytedance.android.ec.yata.common.perf;

import X.C0E62;
import X.C0E6Y;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class YataUplinkPerfMonitor extends AbsPerfMonitor {

    @SerializedName("is_request_success")
    public Boolean isRequestSuccess;

    @SerializedName("node_name")
    public String nodeName;

    @SerializedName("operator_type")
    public String operatorType;

    @SerializedName("trigger_type")
    public String triggerType;

    public final String getOperatorType() {
        return this.operatorType;
    }

    @Override // com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor
    public String getLogTag() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("YataPerfMonitor_Uplink_");
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor
    public Map<String, Object> getOtherEventData() {
        String str;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("node_name", this.nodeName);
        pairArr[1] = TuplesKt.to("trigger_type", this.triggerType);
        pairArr[2] = TuplesKt.to("operator_type", this.operatorType);
        if (Intrinsics.areEqual(this.isRequestSuccess, Boolean.FALSE)) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("net_request_status", str);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void setOperatorType(String str) {
        this.operatorType = str;
    }

    public YataUplinkPerfMonitor(long j) {
        super(j, PerfTriggerSource.UPLINK);
    }

    @Override // com.bytedance.android.ec.yata.common.perf.AbsPerfMonitor
    public void updateEventInfo(C0E62 c0e62) {
        String strLJIJ;
        C0E6Y c0e6yLJIJI;
        super.updateEventInfo(c0e62);
        String strLJIJ2 = null;
        if (c0e62 != null && (c0e6yLJIJI = c0e62.LJIJI()) != null) {
            strLJIJ = c0e6yLJIJI.LJIJ();
        } else {
            strLJIJ = null;
        }
        this.nodeName = strLJIJ;
        if (c0e62 != null) {
            strLJIJ2 = c0e62.LJIJ();
        }
        this.triggerType = strLJIJ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uplink_");
        sb.append(this.nodeName);
        sb.append('_');
        sb.append(this.triggerType);
        setScene(StringBuilderCache.release(sb));
    }

    public final void setRequestStatus(IYaTaInstance iYaTaInstance, boolean z) {
        this.isRequestSuccess = Boolean.valueOf(z);
        if (!z) {
            report(iYaTaInstance);
        }
    }
}
