package X;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.RejectedExecutionException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IG0, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IG0 {
    public static final Map<String, C0IG0> LJFF = Collections.synchronizedMap(new HashMap());
    public static String LJI = null;
    public final Context LIZ;
    public final String LIZIZ;
    public JSONObject LIZJ;
    public long LIZLLL;
    public int LJ;

    public final void LJFF() {
        int iOptInt = this.LIZJ.optInt("Common_frequency");
        if (iOptInt == 0) {
            iOptInt = 1;
        }
        if (SystemClock.elapsedRealtime() - this.LIZLLL >= iOptInt * 3600000) {
            LIZLLL();
        }
    }

    public final void LIZLLL() {
        if (this.LJ != 0) {
            LJI("update thread is running, return");
            return;
        }
        this.LJ = 1;
        final HashMap map = new HashMap();
        map.put("appid", this.LIZIZ);
        map.put("status_os", Build.VERSION.RELEASE);
        map.put("status_machine", C467600IFf.LJJIIJ(C0IGT.LIZ.LIZIZ));
        map.put("status_version", Build.VERSION.SDK);
        map.put("sdkv", "3.5.15.lite");
        map.put("sdkp", "a");
        try {
            C0IGM.LIZ.execute(new Runnable() { // from class: X.0IG6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C0IGS c0igsLIZIZ = C0IGC.LIZ().LIZIZ("https://cgi.connect.qq.com/qqconnectopen/openapi/policy_conf", map);
                        String strA = c0igsLIZIZ.a();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("update: get config statusCode ");
                        sb.append(c0igsLIZIZ.d());
                        C0IFT.LJFF("openSDK_LOG.OpenConfig", StringBuilderCache.release(sb));
                        C0IG0.LIZJ(this.b, C467600IFf.LJIJI(strA));
                    } catch (Exception e) {
                        C0IFT.LIZLLL("openSDK_LOG.OpenConfig", "get config error ", e);
                    }
                    this.b.LJ = 0;
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    public final int LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get ");
        sb.append(str);
        LJI(StringBuilderCache.release(sb));
        LJFF();
        return this.LIZJ.optInt(str);
    }

    public final void LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("; appid: ");
        sb.append(this.LIZIZ);
        C0IFT.LJII("openSDK_LOG.OpenConfig", StringBuilderCache.release(sb));
    }

    public final boolean LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get ");
        sb.append(str);
        LJI(StringBuilderCache.release(sb));
        LJFF();
        Object objOpt = this.LIZJ.opt(str);
        if (objOpt == null) {
            return false;
        }
        if (objOpt instanceof Integer) {
            return !objOpt.equals(0);
        }
        if (!(objOpt instanceof Boolean)) {
            return false;
        }
        return ((Boolean) objOpt).booleanValue();
    }

    public static C0IG0 LIZIZ(Context context, String str) {
        C0IG0 c0ig0;
        Map<String, C0IG0> map = LJFF;
        synchronized (map) {
            C0IFT.LJII("openSDK_LOG.OpenConfig", "getInstance begin");
            if (str != null) {
                LJI = str;
            } else {
                str = LJI;
                if (str == null) {
                    str = "0";
                }
            }
            c0ig0 = map.get(str);
            if (c0ig0 == null) {
                c0ig0 = new C0IG0(context, str);
                map.put(str, c0ig0);
            }
            C0IFT.LJII("openSDK_LOG.OpenConfig", "getInstance end");
        }
        return c0ig0;
    }

    public static void LIZJ(C0IG0 c0ig0, JSONObject jSONObject) throws IOException {
        c0ig0.LJI("cgi back, do update");
        c0ig0.LIZJ = jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        try {
            String strRelease = "com.tencent.open.config.json";
            if (c0ig0.LIZIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("com.tencent.open.config.json");
                sb.append(".");
                sb.append(c0ig0.LIZIZ);
                strRelease = StringBuilderCache.release(sb);
            }
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(c0ig0.LIZ.openFileOutput(strRelease, 0), Charset.forName("UTF-8"));
            outputStreamWriter.write(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            outputStreamWriter.flush();
            outputStreamWriter.close();
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        c0ig0.LIZLLL = SystemClock.elapsedRealtime();
    }

    public C0IG0(Context context, String str) throws IOException {
        String strRelease;
        InputStream inputStreamOpen;
        Context applicationContext = context.getApplicationContext();
        this.LIZ = applicationContext;
        this.LIZIZ = str;
        String string = "";
        if (str == null) {
            strRelease = "com.tencent.open.config.json";
        } else {
            try {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("com.tencent.open.config.json");
                    sb.append(".");
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                } catch (IOException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } catch (FileNotFoundException unused) {
                inputStreamOpen = this.LIZ.getAssets().open("com.tencent.open.config.json");
            }
        }
        inputStreamOpen = applicationContext.openFileInput(strRelease);
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen, Charset.forName("UTF-8")));
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        stringBuffer.append(line);
                    }
                } catch (IOException e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            } catch (Throwable th) {
                try {
                    inputStreamOpen.close();
                    bufferedReader.close();
                    throw th;
                } catch (IOException e3) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    throw th;
                }
            }
        }
        string = stringBuffer.toString();
        try {
            inputStreamOpen.close();
            bufferedReader.close();
        } catch (IOException e4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        try {
            this.LIZJ = new JSONObject(string);
        } catch (JSONException unused2) {
            this.LIZJ = new JSONObject();
        }
        LIZLLL();
    }
}
