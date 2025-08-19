package X;

import android.database.Cursor;
import com.GlobalProxyLancet;
import com.bytedance.common.push.BaseJson;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONObject;

/* renamed from: X.0HLq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443790HLq extends BaseJson {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{id=");
        sb.append(this.a);
        sb.append(", serviceName='");
        sb.append(this.b);
        sb.append('\'');
        sb.append(", category='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", metric='");
        sb.append(this.d);
        sb.append('\'');
        sb.append(", extra='");
        sb.append(this.e);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C443790HLq(Cursor cursor) {
        this.a = cursor.getLong(0);
        this.b = cursor.getString(1);
        this.c = cursor.getString(2);
        this.d = cursor.getString(3);
        this.e = cursor.getString(4);
    }

    public C443790HLq(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        this.b = str;
        if (jSONObject != null) {
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        if (jSONObject2 != null) {
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        }
        if (jSONObject3 != null) {
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        }
    }
}
