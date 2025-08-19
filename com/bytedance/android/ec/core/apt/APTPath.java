package com.bytedance.android.ec.core.apt;

import X.C0CPT;
import X.C326770Cki;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.PdpMonitorSetting;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class APTPath implements Serializable {
    public static final C0CPT Companion = new Object() { // from class: X.0CPT
    };
    public static final long serialVersionUID = -10;

    @SerializedName("enter_timestamp")
    public final Long enterTimeStamp;

    @SerializedName("nodes")
    public volatile List<JSONObject> nodes;

    @SerializedName("path_id")
    public final String pathId;

    @SerializedName("path_info")
    public JSONObject pathInfo;

    @SerializedName("quit_timestamp")
    public Long quitTimeStamp;

    public final Long getEnterTimeStamp() {
        return this.enterTimeStamp;
    }

    public final List<JSONObject> getNodes() {
        return this.nodes;
    }

    public final String getPathId() {
        return this.pathId;
    }

    public final JSONObject getPathInfo() {
        return this.pathInfo;
    }

    public final Long getQuitTimeStamp() {
        return this.quitTimeStamp;
    }

    public APTPath() {
        this(new ArrayList(), "", 0L, 0L);
    }

    public final boolean invalid() {
        int iIntValue;
        Integer invalidMinute;
        if (this.enterTimeStamp == null) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.enterTimeStamp.longValue();
        ECProcessMonitor.LIZ.getClass();
        if (ECProcessMonitor.LIZLLL == null) {
            ECProcessMonitor.LIZLLL = ECProcessMonitor.LJI();
        }
        PdpMonitorSetting pdpMonitorSetting = ECProcessMonitor.LIZLLL;
        if (pdpMonitorSetting != null && (invalidMinute = pdpMonitorSetting.getInvalidMinute()) != null) {
            iIntValue = invalidMinute.intValue();
        } else {
            iIntValue = 10;
        }
        if (jCurrentTimeMillis > iIntValue * 60 * 1000) {
            return true;
        }
        return false;
    }

    public final void setNodes(List<JSONObject> list) {
        this.nodes = list;
    }

    public final void setPathInfo(JSONObject jSONObject) {
        this.pathInfo = jSONObject;
    }

    public final void setQuitTimeStamp(Long l) {
        this.quitTimeStamp = l;
    }

    public final void savePathInfo(C326770Cki node) throws JSONException {
        String strOptString;
        Intrinsics.checkNotNullParameter(node, "node");
        JSONObject jSONObject = this.pathInfo;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        JSONObject jSONObject2 = node.LIZIZ;
        String strOptString2 = null;
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString("promotion_id");
        } else {
            strOptString = null;
        }
        jSONObject.put("promotion_id", strOptString);
        JSONObject jSONObject3 = node.LIZIZ;
        if (jSONObject3 != null) {
            strOptString2 = jSONObject3.optString("product_id");
        }
        jSONObject.put("product_id", strOptString2);
        this.pathInfo = jSONObject;
    }

    public APTPath(List<JSONObject> list, String pathId, Long l, Long l2) {
        Intrinsics.checkNotNullParameter(pathId, "pathId");
        this.nodes = list;
        this.pathId = pathId;
        this.enterTimeStamp = l;
        this.quitTimeStamp = l2;
    }
}
