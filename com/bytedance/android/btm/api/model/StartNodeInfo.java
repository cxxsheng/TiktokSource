package com.bytedance.android.btm.api.model;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.cache.ISavable;
import com.bytedance.android.btm.api.depend.IAppLaunchDepend;
import com.bytedance.android.btm.api.inner.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class StartNodeInfo implements ISavable<StartNodeInfo> {
    public static final Companion Companion = new Companion();
    public String launchMode;
    public String type = "";
    public JSONObject extraInfo = new JSONObject();
    public String targetBtm = "";
    public boolean expire = true;

    public static final class Companion {
    }

    public final boolean getExpire() {
        return this.expire;
    }

    public final JSONObject getExtraInfo() {
        return this.extraInfo;
    }

    public final String getLaunchMode() {
        return this.launchMode;
    }

    public final String getTargetBtm() {
        return this.targetBtm;
    }

    public final String getType() {
        return this.type;
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public String save() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("launch_mode", this.launchMode);
        jSONObject.put("type", this.type);
        jSONObject.put("extra_info", this.extraInfo);
        jSONObject.put("target_btm", this.targetBtm);
        jSONObject.put("expire", this.expire);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …ire)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public StartNodeInfo() throws JSONException {
        String referrer;
        String str = "";
        this.launchMode = "";
        if (TextUtils.isEmpty(this.launchMode)) {
            this.launchMode = BtmSDK.INSTANCE.getLaunchApi().getLaunchMode();
        }
        if (TextUtils.isEmpty(this.extraInfo.optString("referrer")) && StringsKt__StringsJVMKt.equals$default(this.type, "deep_link", false, 2, null)) {
            IAppLaunchDepend appLaunchDepend = BtmHostDependManager.INSTANCE.getAppLaunchDepend();
            if (appLaunchDepend != null && (referrer = appLaunchDepend.getReferrer()) != null) {
                str = referrer;
            }
            this.extraInfo.putOpt("referrer", str);
        }
    }

    public final void setExpire(boolean z) {
        this.expire = z;
    }

    public final void setExtraInfo(JSONObject jSONObject) {
        this.extraInfo = jSONObject;
    }

    public final void setLaunchMode(String str) {
        this.launchMode = str;
    }

    public final void setTargetBtm(String str) {
        this.targetBtm = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    @Override // com.bytedance.android.btm.api.cache.ISavable
    public /* bridge */ /* synthetic */ StartNodeInfo parse(String str) {
        parse(str);
        return this;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.android.btm.api.cache.ISavable
    public StartNodeInfo parse(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.launchMode = jSONObject.optString("launch_mode");
            this.type = jSONObject.optString("type");
            this.targetBtm = jSONObject.optString("target_btm");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra_info");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            this.extraInfo = jSONObjectOptJSONObject;
            this.expire = jSONObject.optBoolean("expire", true);
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.api.mo.StartNodeInfo", "pa", "java/lang/Exception", ProfileManager.VERSION);
            Logger.INSTANCE.e("btm_error", new ALambdaS858S0100000_27(e, 2));
            return this;
        }
    }
}
