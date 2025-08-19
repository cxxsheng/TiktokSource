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

/* renamed from: X.0Hdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449840Hdj extends BaseJson implements InterfaceC449870Hdm {
    public final String a;
    public final String b;
    public final DataType c;
    public long d;
    public final C449760Hdb e;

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
        StringBuilder sb = StringBuilderCache.get();
        sb.append("un_kill_duration_");
        sb.append(this.a);
        sb.append("_");
        sb.append(this.c.name());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC449870Hdm
    public final String LJIJJ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        add(jSONObject, "process_id", this.a);
        add(jSONObject, "process_name", this.b);
        add(jSONObject, "data_type", this.c.name());
        add(jSONObject, "alive_duration", this.d);
        add(jSONObject, "be_killed_device_feature", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.e.LJJ("")));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // X.InterfaceC449870Hdm
    public final void LJIILJJIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            long j = new C449840Hdj(str).d;
            if (j != 1) {
                this.d += j;
            }
        }
    }

    public C449840Hdj(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optString("process_id");
            this.b = jSONObject.optString("process_name");
            this.c = DataType.parseDataType(jSONObject.optString("data_type"));
            this.d = jSONObject.optLong("alive_duration");
            this.e = new C449760Hdb(jSONObject.optString("be_killed_device_feature"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.a.sta1.supporter.mo.KillProcessDataModel", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C449840Hdj(String str, String str2, DataType dataType, C449760Hdb c449760Hdb) {
        this.a = str;
        this.b = str2;
        this.c = dataType;
        this.e = c449760Hdb;
        this.d = 1L;
    }
}
