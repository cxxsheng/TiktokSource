package cn.com.chinatelecom.account.a;

import android.content.Context;
import android.text.TextUtils;
import cn.com.chinatelecom.account.api.Helper;
import cn.com.chinatelecom.account.api.e.g;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c extends cn.com.chinatelecom.account.api.d.a {
    public static final String b = "c";

    public static void a(Context context, int i) {
        try {
            cn.com.chinatelecom.account.api.e.c.a(context, "key_c_l_l_v", i);
        } catch (Exception e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void a(Context context, String str) {
        str.getClass();
        int i = 0;
        switch (str.hashCode()) {
            case 64897:
                if (!str.equals("ALL")) {
                }
                break;
            case 78159:
                if (str.equals("OFF")) {
                    i = -2;
                    break;
                }
                break;
            case 66247144:
                if (str.equals("ERROR")) {
                    i = -1;
                    break;
                }
                break;
        }
        a(context, i);
    }

    public static void a(Context context, List<String> list) {
        int iB = b(context);
        if (iB == -2) {
            return;
        }
        b(context, list, iB);
    }

    public static int b(Context context) {
        int iB = 0;
        try {
            iB = cn.com.chinatelecom.account.api.e.c.b(context, "key_c_l_l_v", 0);
            return iB;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return iB;
        }
    }

    public static String b(Context context, String str) {
        return a.a(context, g.c(), str);
    }

    public static String b(Context context, Queue<String> queue) throws UnsupportedEncodingException {
        JSONArray jSONArray = new JSONArray();
        String string = jSONArray.toString();
        if (!queue.isEmpty()) {
            Iterator<String> it = queue.iterator();
            while (it.hasNext()) {
                try {
                    jSONArray.put(new JSONObject(it.next()));
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        if (jSONArray.length() <= 0) {
            return "";
        }
        String string2 = jSONArray.toString();
        if (!TextUtils.isEmpty(string2)) {
            try {
                string = URLEncoder.encode(Helper.guulam(context, string2), "UTF-8");
            } catch (Exception e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return b(context, string);
    }

    public static void b(final Context context, final List<String> list, final int i) {
        cn.com.chinatelecom.account.api.d.a.a(new Runnable() { // from class: cn.com.chinatelecom.account.a.c.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:15:0x0035 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:2:0x0000, B:4:0x0010, B:5:0x0018, B:7:0x001e, B:8:0x0023, B:15:0x0035, B:12:0x002e, B:17:0x003e), top: B:26:0x0000 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void run() {
                /*
                    r6 = this;
                    android.content.Context r2 = r1     // Catch: java.lang.Throwable -> L46
                    java.util.List r1 = r2     // Catch: java.lang.Throwable -> L46
                    int r0 = r3     // Catch: java.lang.Throwable -> L46
                    java.util.Queue r5 = cn.com.chinatelecom.account.a.c.a(r2, r1, r0)     // Catch: java.lang.Throwable -> L46
                    boolean r0 = r5.isEmpty()     // Catch: java.lang.Throwable -> L46
                    if (r0 != 0) goto L4a
                    android.content.Context r0 = r1     // Catch: java.lang.Throwable -> L46
                    java.lang.String r4 = cn.com.chinatelecom.account.a.c.a(r0, r5)     // Catch: java.lang.Throwable -> L46
                    r3 = 0
                    r1 = -1
                    boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L46
                    if (r0 != 0) goto L3e
                    org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L46
                    r2.<init>(r4)     // Catch: java.lang.Exception -> L2d java.lang.Throwable -> L46
                    java.lang.String r0 = "code"
                    int r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r2, r0)     // Catch: java.lang.Exception -> L2a java.lang.Throwable -> L46
                    goto L33
                L2a:
                    r0 = move-exception
                    r3 = r2
                    goto L2e
                L2d:
                    r0 = move-exception
                L2e:
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L46
                    if (r3 == 0) goto L3e
                L33:
                    if (r1 != 0) goto L3e
                    android.content.Context r0 = r1     // Catch: java.lang.Throwable -> L46
                    cn.com.chinatelecom.account.a.c.a(r0)     // Catch: java.lang.Throwable -> L46
                    r5.clear()     // Catch: java.lang.Throwable -> L46
                    return
                L3e:
                    android.content.Context r1 = r1     // Catch: java.lang.Throwable -> L46
                    int r0 = r3     // Catch: java.lang.Throwable -> L46
                    cn.com.chinatelecom.account.a.c.a(r1, r5, r0)     // Catch: java.lang.Throwable -> L46
                    return
                L46:
                    r0 = move-exception
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
                L4a:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: cn.com.chinatelecom.account.a.c.AnonymousClass1.run():void");
            }
        });
    }

    public static void b(Context context, Queue<String> queue, int i) {
        String strEneulret;
        JSONObject jSONObject;
        JSONArray jSONArray = new JSONArray();
        if (queue != null && !queue.isEmpty()) {
            Iterator<String> it = queue.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                try {
                    jSONObject = new JSONObject(it.next());
                } catch (Exception e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (i != -1 || JSONObjectProtectorUtils.getInt(jSONObject, "rt") != 0) {
                    jSONArray.put(jSONObject);
                    i2++;
                    if (i2 > 10) {
                        break;
                    }
                }
            }
        }
        if (jSONArray.length() > 0) {
            try {
                strEneulret = Helper.eneulret(jSONArray.toString());
            } catch (Exception e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                strEneulret = null;
            }
        } else {
            strEneulret = "";
        }
        if (TextUtils.isEmpty(strEneulret)) {
            return;
        }
        b.a(context, strEneulret);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c A[Catch: all -> 0x0084, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0014, B:7:0x0021, B:10:0x002f, B:12:0x0035, B:13:0x003c, B:14:0x003f, B:16:0x0046, B:19:0x004c, B:20:0x0050, B:22:0x0056, B:23:0x005c, B:25:0x006a, B:27:0x006f, B:30:0x0078, B:32:0x007e, B:29:0x0075), top: B:40:0x0003, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007e A[Catch: all -> 0x0084, LOOP:2: B:30:0x0078->B:32:0x007e, LOOP_END, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0014, B:7:0x0021, B:10:0x002f, B:12:0x0035, B:13:0x003c, B:14:0x003f, B:16:0x0046, B:19:0x004c, B:20:0x0050, B:22:0x0056, B:23:0x005c, B:25:0x006a, B:27:0x006f, B:30:0x0078, B:32:0x007e, B:29:0x0075), top: B:40:0x0003, inners: #0, #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.util.Queue<java.lang.String> c(android.content.Context r7, java.util.List<java.lang.String> r8, int r9) {
        /*
            java.lang.Class<cn.com.chinatelecom.account.a.c> r6 = cn.com.chinatelecom.account.a.c.class
            monitor-enter(r6)
            java.util.concurrent.ConcurrentLinkedQueue r5 = new java.util.concurrent.ConcurrentLinkedQueue     // Catch: java.lang.Throwable -> L84
            r5.<init>()     // Catch: java.lang.Throwable -> L84
            java.lang.String r1 = cn.com.chinatelecom.account.a.b.a(r7)     // Catch: java.lang.Throwable -> L84
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L84
            r4 = 10
            if (r0 != 0) goto L49
            byte[] r0 = cn.com.chinatelecom.account.api.a.c.a(r1)     // Catch: java.lang.Throwable -> L84
            byte[] r1 = cn.com.chinatelecom.account.api.Helper.dneulret(r0)     // Catch: java.lang.Throwable -> L84
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Throwable -> L84
            r0.<init>(r1)     // Catch: java.lang.Throwable -> L84
            org.json.JSONArray r3 = new org.json.JSONArray     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L84
            r3.<init>(r0)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L84
            int r2 = r3.length()     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L84
            r1 = 0
        L2b:
            if (r1 >= r2) goto L3f
            if (r1 > r4) goto L3f
            org.json.JSONObject r0 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r3, r1)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L84
            if (r0 == 0) goto L3c
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L84
            r5.add(r0)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L84
        L3c:
            int r1 = r1 + 1
            goto L2b
        L3f:
            java.lang.String r0 = ""
            cn.com.chinatelecom.account.a.b.a(r7, r0)     // Catch: java.lang.Exception -> L45 java.lang.Throwable -> L84
            goto L49
        L45:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L84
        L49:
            r0 = -1
            if (r9 != r0) goto L73
            java.util.Iterator r3 = r8.iterator()     // Catch: java.lang.Throwable -> L84
        L50:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L84
            if (r0 == 0) goto L78
            java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L84
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L84
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L84
            r1.<init>(r2)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L84
            java.lang.String r0 = "rt"
            int r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r1, r0)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L84
            if (r0 == 0) goto L50
            r5.add(r2)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L84
            goto L50
        L6e:
            r0 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L84
            goto L50
        L73:
            if (r9 != 0) goto L78
            r5.addAll(r8)     // Catch: java.lang.Throwable -> L84
        L78:
            int r0 = r5.size()     // Catch: java.lang.Throwable -> L84
            if (r0 <= r4) goto L82
            r5.poll()     // Catch: java.lang.Throwable -> L84
            goto L78
        L82:
            monitor-exit(r6)
            return r5
        L84:
            r0 = move-exception
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.com.chinatelecom.account.a.c.c(android.content.Context, java.util.List, int):java.util.Queue");
    }

    public static void c(Context context) {
        b.a(context, "");
    }
}
