package com.bytedance.android.btm.impl.page.unknown;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class UnionBufferBtm implements Serializable {
    public final String btm;
    public final BufferBtm bufferBtm;
    public final String pageId;
    public final int unionStep;

    public final String getBtm() {
        return this.btm;
    }

    public final BufferBtm getBufferBtm() {
        return this.bufferBtm;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final int getUnionStep() {
        return this.unionStep;
    }

    public final UnionBufferBtm copy() {
        return new UnionBufferBtm(this.btm, this.unionStep, this.pageId, this.bufferBtm);
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("btm", this.btm);
            jSONObject.put("union_step", this.unionStep);
            jSONObject.put("page_id", this.pageId);
            jSONObject.put("buffer_btm", this.bufferBtm);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.unknown.UnionBufferBtm", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…Btm)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public UnionBufferBtm(String str, int i, String str2, BufferBtm bufferBtm) {
        this.btm = str;
        this.unionStep = i;
        this.pageId = str2;
        this.bufferBtm = bufferBtm;
    }
}
