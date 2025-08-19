package com.alibaba.a.a.c;

import com.GlobalProxyLancet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class e extends JSONObject implements b {
    @Override // com.alibaba.a.a.c.b
    public void a(Object... objArr) {
    }

    @Override // com.alibaba.a.a.c.b
    public void d() throws JSONException {
        Iterator<String> itKeys = keys();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                try {
                    Object obj = get(itKeys.next());
                    if (obj != null && (obj instanceof b)) {
                        a.a().a((a) obj);
                    }
                } catch (JSONException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }
}
