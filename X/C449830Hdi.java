package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.android.statistics.supporter.model.DataType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hdi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449830Hdi extends BaseJson implements InterfaceC449870Hdm {
    public final String a;
    public final String b;
    public final DataType c;
    public long d;
    public boolean e;
    public final C449760Hdb f;
    public C449760Hdb g;

    @Override // X.InterfaceC449870Hdm
    public final long LIZLLL() {
        return this.d;
    }

    @Override // X.InterfaceC449870Hdm
    public final DataType getDataType() {
        return this.c;
    }

    @Override // X.InterfaceC449870Hdm
    public final String LJIIJ() {
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("un_doze_duration_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC449870Hdm
    public final String LJIJJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "session_id", this.a);
        add(jSONObject, "process_name", this.b);
        add(jSONObject, "data_type", this.c.name());
        add(jSONObject, "alive_duration", this.d);
        add(jSONObject, "is_valid_doze_data", this.e);
        add(jSONObject, "un_doze_device_feature", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.g.LJJ("")));
        add(jSONObject, "be_dozed_device_feature", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.f.LJJ("")));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // X.InterfaceC449870Hdm
    public final void LJIILJJIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.d += new C449830Hdi(str).d;
        }
    }

    public C449830Hdi(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optString("session_id");
            this.b = jSONObject.optString("process_name");
            this.e = jSONObject.optBoolean("is_valid_doze_data");
            this.c = DataType.parseDataType(jSONObject.optString("data_type"));
            this.d = jSONObject.optLong("alive_duration");
            this.g = new C449760Hdb(jSONObject.optString("un_doze_device_feature"));
            this.f = new C449760Hdb(jSONObject.optString("be_dozed_device_feature"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.a.sta1.supporter.mo.DozeDataModel", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C449830Hdi(String str, String str2, DataType dataType, C449760Hdb c449760Hdb) {
        this.a = str;
        this.b = str2;
        this.c = dataType;
        this.g = new C449760Hdb();
        this.f = c449760Hdb;
    }
}
