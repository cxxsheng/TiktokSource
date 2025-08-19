package com.bytedance.android.btm.api.model;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BtmIdNode {
    public String btmId;
    public String btmShowId;
    public BtmIdNode preNode;

    public final BtmIdNode copy(String str, BtmIdNode btmIdNode, String str2) {
        return new BtmIdNode(str, btmIdNode, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BtmIdNode)) {
            return false;
        }
        BtmIdNode btmIdNode = (BtmIdNode) obj;
        return Intrinsics.areEqual(this.btmShowId, btmIdNode.btmShowId) && Intrinsics.areEqual(this.preNode, btmIdNode.preNode) && Intrinsics.areEqual(this.btmId, btmIdNode.btmId);
    }

    public int hashCode() {
        String str = this.btmShowId;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        BtmIdNode btmIdNode = this.preNode;
        int iHashCode2 = (iHashCode + (btmIdNode != null ? btmIdNode.hashCode() : 0)) * 31;
        String str2 = this.btmId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String getBtmId() {
        return this.btmId;
    }

    public final String getBtmShowId() {
        return this.btmShowId;
    }

    public final BtmIdNode getPreNode() {
        return this.preNode;
    }

    public BtmIdNode() {
        this(null, null, null);
    }

    public String toString() throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("btm_show_id", this.btmShowId);
        jSONObject.put("btm_id", this.btmId);
        BtmIdNode btmIdNode = this.preNode;
        if (btmIdNode != null) {
            str = btmIdNode.btmId;
        } else {
            str = null;
        }
        jSONObject.put("pre_btm_id", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …mId)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setBtmId(String str) {
        this.btmId = str;
    }

    public final void setBtmShowId(String str) {
        this.btmShowId = str;
    }

    public final void setPreNode(BtmIdNode btmIdNode) {
        this.preNode = btmIdNode;
    }

    public BtmIdNode(String str, BtmIdNode btmIdNode, String str2) {
        this.btmShowId = str;
        this.preNode = btmIdNode;
        this.btmId = str2;
    }
}
