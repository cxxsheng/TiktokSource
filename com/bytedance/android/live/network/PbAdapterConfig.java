package com.bytedance.android.live.network;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PbAdapterConfig {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PbAdapterConfig)) {
            return false;
        }
        PbAdapterConfig pbAdapterConfig = (PbAdapterConfig) obj;
        return Intrinsics.areEqual(this.LIZ, pbAdapterConfig.LIZ) && this.LIZIZ == pbAdapterConfig.LIZIZ && this.LIZJ == pbAdapterConfig.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PbAdapterConfig(pbRequestSwitches=");
        sb.append(this.LIZ);
        sb.append(", enterSwitches=");
        sb.append(this.LIZIZ);
        sb.append(", strategySwitch=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ PbAdapterConfig() {
        this("", 1, false);
    }

    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObjectPut;
        int i = this.LIZIZ;
        if (i != 1) {
            if (i != 2) {
                jSONObjectPut = new JSONObject(this.LIZ);
            } else {
                jSONObjectPut = new JSONObject(this.LIZ).put("room", true);
            }
        } else {
            jSONObjectPut = new JSONObject(this.LIZ).put("room", false);
        }
        jSONObjectPut.put("rank_list", false);
        jSONObjectPut.put("popular", false);
        jSONObjectPut.put("report", false);
        jSONObjectPut.put("dynamic_strategy", this.LIZJ);
        ALogger.i("PbAdapterConfig", "response-format proto override setting to closed cause aggressive fuse");
        return jSONObjectPut;
    }

    public PbAdapterConfig(String str, int i, boolean z) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
