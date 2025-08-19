package X;

import android.content.Context;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1288530jWi {
    public static final C1288530jWi LIZ = new C1288530jWi();
    public static final C1288540jWj LIZIZ = C1288540jWj.LIZ;

    public final void onAdEvent(String str, String str2, String str3, long j, long j2, JSONObject jSONObject) throws JSONException {
        Context applicationContext;
        IHostContextDepend iHostContextDepend = C1544500qBZ.LIZLLL;
        if (iHostContextDepend != null && (applicationContext = iHostContextDepend.getApplicationContext()) != null) {
            C1288500jWf.LIZJ.onAdEvent(applicationContext, str, str2, str3, j, j2, jSONObject);
        }
    }
}
