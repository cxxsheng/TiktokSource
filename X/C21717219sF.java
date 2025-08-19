package X;

import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.19sF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21717219sF {
    public final InterfaceC21716819sB LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public long LJ;
    public AbstractC21717519sI LJFF;

    public C21717219sF(C21716519s8 c21716519s8) {
        this.LIZ = c21716519s8;
    }

    public final void LIZ(final String str, final String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("retry fetch, count = ");
        sb.append(this.LJ);
        StringBuilderCache.release(sb);
        if (this.LIZLLL > 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("fetch fail, module = ");
            sb2.append(str);
            sb2.append(", retry times = ");
            sb2.append(this.LIZLLL);
            StringBuilderCache.release(sb2);
            InterfaceC21716819sB interfaceC21716819sB = this.LIZ;
            if (interfaceC21716819sB != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("fetch fail. try times = ");
                sb3.append(this.LIZLLL);
                sb3.append(", max = ");
                sb3.append(10);
                ((C21716519s8) interfaceC21716819sB).LIZ(StringBuilderCache.release(sb3), null, -999, null, null);
            }
            this.LIZLLL = 0;
            return;
        }
        new PthreadTimer("tting/Fetcher").schedule(new TransmitTimerTask() { // from class: X.19sC
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    this.d.LIZIZ(str, str2);
                } finally {
                    StackCarrier.restore(this);
                }
            }
        }, 5000L);
    }

    public final void LIZIZ(String str, String str2) {
        String str3;
        long j = this.LJ;
        if (j >= Long.MAX_VALUE) {
            this.LJ = 1L;
        } else {
            this.LJ = j + 1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start to fetch, module = ");
        sb.append(str);
        sb.append(", fetch count = ");
        sb.append(this.LJ);
        StringBuilderCache.release(sb);
        if (this.LJFF == null) {
            InterfaceC21716819sB interfaceC21716819sB = this.LIZ;
            if (interfaceC21716819sB != null) {
                ((C21716519s8) interfaceC21716819sB).LIZ("netClient is null", null, -996, null, null);
                return;
            }
            return;
        }
        String str4 = C970610bFw.LIZLLL;
        if (TextUtils.isEmpty(str4)) {
            str3 = null;
        } else {
            str3 = C970610bFw.LIZJ;
            if (str4.equals("us-east-1")) {
                str3 = C970610bFw.LIZ;
            } else if (str4.equals("ap-singapore-1")) {
                str3 = C970610bFw.LIZIZ;
            } else if (str4.equals("cn-north-1")) {
                str3 = C970610bFw.LIZJ;
            }
        }
        if (TextUtils.isEmpty(str3)) {
            InterfaceC21716819sB interfaceC21716819sB2 = this.LIZ;
            if (interfaceC21716819sB2 != null) {
                ((C21716519s8) interfaceC21716819sB2).LIZ("host is null", null, -998, null, null);
                return;
            }
            return;
        }
        this.LIZLLL++;
        HashMap map = new HashMap();
        map.put("caller_name", "VideoCloud");
        map.put("device_platform", "android");
        map.put("os_version", Build.VERSION.RELEASE);
        map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(this.LIZJ);
        map.put("config_version", StringBuilderCache.release(sb2));
        if (!map.containsKey("device_brand")) {
            map.put("device_brand", Build.BRAND);
        }
        if (!map.containsKey("device_type")) {
            map.put("device_type", Build.MODEL.toLowerCase());
        }
        if (!TextUtils.isEmpty(str) && !str.equals("all")) {
            map.put("module", str);
        }
        if (this.LIZIZ) {
            map.put("debug", ProfileManager.VERSION);
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("config_key", str2);
        }
        if (C970610bFw.LIZ(C970610bFw.LJ) != null) {
            map.putAll(C970610bFw.LIZ(C970610bFw.LJ));
        }
        if (C970610bFw.LIZ(C970610bFw.LJFF) != null) {
            map.putAll(C970610bFw.LIZ(C970610bFw.LJFF));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append(str3);
        sb3.append("/vod/settings/v1");
        String strRelease = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("param = ");
        sb4.append(map.toString());
        StringBuilderCache.release(sb4);
        AbstractC21717519sI abstractC21717519sI = this.LJFF;
        final C21717319sG c21717319sG = new C21717319sG(this, str, str2);
        C21717119sE c21717119sE = (C21717119sE) abstractC21717519sI;
        synchronized (c21717119sE) {
            C21717019sD c21717019sD = c21717119sE.LIZ;
            if (c21717019sD.LJI == null) {
                TTVNetClient tTVNetClient = C0ILX.LIZ;
                if (tTVNetClient != null) {
                    c21717019sD.LJI = tTVNetClient;
                } else {
                    c21717019sD.LJI = new TTHTTPNetwork();
                }
            }
            c21717119sE.LIZ.getClass();
            String strLIZ = C21717019sD.LIZ(strRelease, map);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("setting query ");
                sb5.append(strLIZ);
                TTVideoEngineLog.d("VodSettings", StringBuilderCache.release(sb5));
            }
            c21717119sE.LIZ.LJI.startTask(strLIZ, null, new TTVNetClient.CompletionListener() { // from class: X.19sH
                @Override // com.ss.ttvideoengine.net.TTVNetClient.CompletionListener
                public final void onCompletion(JSONObject jSONObject, Error error) {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("setting result ");
                        sb6.append(jSONObject);
                        TTVideoEngineLog.d("VodSettings", StringBuilderCache.release(sb6));
                    }
                    if (error != null) {
                        InterfaceC21717619sJ interfaceC21717619sJ = c21717319sG;
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append(" fail. info: ");
                        sb7.append(error.toString());
                        ((C21717319sG) interfaceC21717619sJ).LIZ(null, new Error(StringBuilderCache.release(sb7)));
                        return;
                    }
                    if (jSONObject == null) {
                        return;
                    }
                    ((C21717319sG) c21717319sG).LIZ(jSONObject, null);
                }
            });
        }
    }
}
