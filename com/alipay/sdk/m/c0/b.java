package com.alipay.sdk.m.c0;

import O.O;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class b {
    public File a;
    public com.alipay.sdk.m.g0.a b;

    public b(String str, com.alipay.sdk.m.g0.a aVar) {
        this.a = null;
        this.b = null;
        this.a = new File(str);
        this.b = aVar;
    }

    public static String a(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "id");
            jSONObject.put("error", str);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void b() {
        File file = this.a;
        if (file == null) {
            return;
        }
        if (file.exists() && this.a.isDirectory() && this.a.list().length != 0) {
            ArrayList arrayList = new ArrayList();
            for (String str : this.a.list()) {
                arrayList.add(str);
            }
            Collections.sort(arrayList);
            String str2 = (String) arrayList.get(arrayList.size() - 1);
            int size = arrayList.size();
            String str3 = new SimpleDateFormat("yyyyMMdd").format(Calendar.getInstance().getTime());
            new StringBuilder();
            if (str2.equals(O.C(str3, ".log"))) {
                if (arrayList.size() < 2) {
                    return;
                }
                str2 = (String) arrayList.get(arrayList.size() - 2);
                size--;
            }
            if (!this.b.logCollect(a(com.alipay.sdk.m.z.b.a(this.a.getAbsolutePath(), str2)))) {
                size--;
            }
            for (int i = 0; i < size; i++) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.a, (String) arrayList.get(i)));
            }
        }
    }

    public final void a() {
        ThreadMethodProxy.start(new TransmitThread(new c(this)));
    }
}
