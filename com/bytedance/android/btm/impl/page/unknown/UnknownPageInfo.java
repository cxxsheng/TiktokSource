package com.bytedance.android.btm.impl.page.unknown;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class UnknownPageInfo extends UnionData {
    public BufferBtm bufferBtm;
    public List<String> mountBtmIds = new ArrayList();
    public String schema;

    public final BufferBtm getBufferBtm() {
        return this.bufferBtm;
    }

    public final List<String> getMountBtmIds() {
        return this.mountBtmIds;
    }

    public final String getSchema() {
        return this.schema;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, getClassName());
            jSONObject.put("page_btm", getPageBtm());
            jSONObject.put("union_pre", getUnionPre());
            jSONObject.put("union_step", getUnionStep());
            jSONObject.put("page_id", getPageId());
            jSONObject.put("buffer_btm", this.bufferBtm);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.unknown.UnknownPageInfo", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…Btm)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setBufferBtm(BufferBtm bufferBtm) {
        this.bufferBtm = bufferBtm;
    }

    public final void setMountBtmIds(List<String> list) {
        this.mountBtmIds = list;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }
}
