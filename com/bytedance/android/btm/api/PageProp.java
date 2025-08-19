package com.bytedance.android.btm.api;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.cache.ISavable;
import com.bytedance.android.btm.api.inner.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class PageProp implements Serializable, ISavable<PageProp> {
    public static final Companion Companion = new Companion();
    public static final long serialVersionUID = 20220104;
    public boolean auto;
    public String btm;
    public boolean reuse;
    public boolean singleton;
    public String sourceBtmToken;

    public static final class Companion {
    }

    private Object[] getObjects() {
        return new Object[]{this.btm, Boolean.valueOf(this.auto), Boolean.valueOf(this.singleton), Boolean.valueOf(this.reuse), this.sourceBtmToken};
    }

    public final PageProp copy(String str, boolean z, boolean z2, boolean z3, String str2) {
        return new PageProp(str, z, z2, z3, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PageProp) {
            return CheckNpe.checkEqual(((PageProp) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PageProp:%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getAuto() {
        return this.auto;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final boolean getReuse() {
        return this.reuse;
    }

    public final boolean getSingleton() {
        return this.singleton;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public PageProp() {
        this("", true, false, false, null);
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public String save() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("btm", this.btm);
            jSONObject.putOpt("auto", Boolean.valueOf(this.auto));
            jSONObject.putOpt("singleton", Boolean.valueOf(this.singleton));
            jSONObject.putOpt("reuse", Boolean.valueOf(this.reuse));
            jSONObject.putOpt("source_btm_token", this.sourceBtmToken);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.api.PageProp", "sa", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…ken)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setAuto(boolean z) {
        this.auto = z;
    }

    public final void setBtm(String str) {
        this.btm = str;
    }

    public final void setReuse(boolean z) {
        this.reuse = z;
    }

    public final void setSingleton(boolean z) {
        this.singleton = z;
    }

    public final void setSourceBtmToken(String str) {
        this.sourceBtmToken = str;
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public /* bridge */ /* synthetic */ PageProp parse(String str) {
        parse(str);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.btm.api.cache.ISavable
    public PageProp parse(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("btm");
            Intrinsics.checkExpressionValueIsNotNull(strOptString, "jsonObject.optString(\"btm\")");
            this.btm = strOptString;
            this.auto = jSONObject.optBoolean("auto");
            this.singleton = jSONObject.optBoolean("singleton");
            this.reuse = jSONObject.optBoolean("reuse");
            this.sourceBtmToken = jSONObject.optString("source_btm_token");
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.api.PageProp", "pa", "java/lang/Exception", ProfileManager.VERSION);
            Logger.INSTANCE.e("btm_error", new ALambdaS858S0100000_27(e, 1));
            return this;
        }
    }

    public PageProp(String str, boolean z, boolean z2, boolean z3, String str2) {
        this.btm = str;
        this.auto = z;
        this.singleton = z2;
        this.reuse = z3;
        this.sourceBtmToken = str2;
    }
}
