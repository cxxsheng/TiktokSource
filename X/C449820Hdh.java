package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.android.statistics.supporter.model.DataType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C449820Hdh extends BaseJson implements InterfaceC449870Hdm {
    public final String a;
    public final String b;
    public final DataType c;
    public long d;
    public long e;
    public long f;
    public long g;
    public final C449760Hdb h;
    public int i;

    @Override // X.InterfaceC449870Hdm
    public final long LIZLLL() {
        return -1L;
    }

    @Override // X.InterfaceC449870Hdm
    public final DataType getDataType() {
        return this.c;
    }

    @Override // X.InterfaceC449870Hdm
    public final String LJIIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("alive_duration_");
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
        add(jSONObject, "fg_active_duration", this.d);
        add(jSONObject, "bg_active_duration", this.e);
        add(jSONObject, "fg_actual_active_duration", this.f);
        add(jSONObject, "bg_actual_active_duration", this.g);
        add(jSONObject, "date", this.i);
        add(jSONObject, "device_feature", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.h.LJJ("")));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // X.InterfaceC449870Hdm
    public final void LJIILJJIL(String str) {
        if (!TextUtils.isEmpty(str)) {
            C449820Hdh c449820Hdh = new C449820Hdh(str);
            this.i = c449820Hdh.i;
            this.d += c449820Hdh.d;
            this.e += c449820Hdh.e;
            this.f += c449820Hdh.f;
            this.g += c449820Hdh.g;
        }
    }

    public C449820Hdh(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optString("process_id");
            this.b = jSONObject.optString("process_name");
            this.c = DataType.parseDataType(jSONObject.optString("data_type"));
            this.d = jSONObject.optLong("fg_active_duration");
            this.e = jSONObject.optLong("bg_active_duration");
            this.f = jSONObject.optLong("fg_actual_active_duration");
            this.g = jSONObject.optLong("bg_actual_active_duration");
            this.i = jSONObject.optInt("date");
            this.h = new C449760Hdb(jSONObject.optString("device_feature"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.a.sta1.supporter.mo.AliveDataModel", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C449820Hdh(String str, String str2, DataType dataType, C449760Hdb c449760Hdb) {
        this.a = str;
        this.b = str2;
        this.c = dataType;
        this.h = c449760Hdb;
        Calendar calendar = Calendar.getInstance();
        this.i = (calendar.get(1) * 10000) + (calendar.get(2) * 100) + calendar.get(5);
    }
}
