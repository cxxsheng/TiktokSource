package Y;

import X.AbstractC918570Zu0;
import X.C04YW;
import X.C918050ZtA;
import X.C918510Ztu;
import X.C936980aNh;
import X.InterfaceC936920aNb;
import android.net.Uri;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ARunnableS10S0200100_22 implements Runnable {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS10S0200100_22 aRunnableS10S0200100_22) {
        C918510Ztu c918510Ztu = (C918510Ztu) aRunnableS10S0200100_22.l0;
        Buffer buffer = (Buffer) aRunnableS10S0200100_22.l1;
        long j = aRunnableS10S0200100_22.j2;
        c918510Ztu.getClass();
        try {
            AbstractC918570Zu0 abstractC918570Zu0 = c918510Ztu.f2691m;
            if (abstractC918570Zu0 != null) {
                ByteBuffer byteBuffer = (ByteBuffer) buffer;
                if (j > 0) {
                    if (j < abstractC918570Zu0.LIZLLL) {
                        abstractC918570Zu0.LIZ();
                        abstractC918570Zu0.LJFF();
                    }
                    abstractC918570Zu0.LIZJ = j;
                    abstractC918570Zu0.LIZLLL = j;
                    if (!abstractC918570Zu0.LJIIIZ) {
                        abstractC918570Zu0.LJIIIZ = true;
                    }
                    abstractC918570Zu0.LIZIZ(j, byteBuffer);
                }
                c918510Ztu.e.incrementAndGet();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.asr.AnchorAsrService", "processAudioFrame", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static final void run$0(ARunnableS10S0200100_22 aRunnableS10S0200100_22) throws JSONException {
        Uri uri = (Uri) aRunnableS10S0200100_22.l0;
        InterfaceC936920aNb interfaceC936920aNb = (InterfaceC936920aNb) aRunnableS10S0200100_22.l1;
        long j = aRunnableS10S0200100_22.j2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", uri);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.fre.ima27", "lamresuc2", "org/json/JSONException", ProfileManager.VERSION);
        }
        interfaceC936920aNb.monitorStatusRate("hotsoon_image_load_error_rate", 0, jSONObject);
        if (j > 0) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("duration", j);
                jSONObject2.put("url", uri);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.co.ut.fre.ima27", "lamresuc2", "org/json/JSONException", ProfileManager.VERSION);
            }
            interfaceC936920aNb.monitorCommonLog("hotsoon_image_load_duration", "hotsoon_image_load", jSONObject2);
            interfaceC936920aNb.LIZ(j);
            Logger.debug();
        }
        String string = uri.toString();
        boolean z = !C918050ZtA.LIZ.getValue().LIZ;
        HashMap map = new HashMap();
        map.put("url", string);
        map.put("load_duration", Long.valueOf(j));
        map.put("cache_key_with_host", Boolean.valueOf(z));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageLoadSuccess, url=");
        sb.append(string);
        ALogger.i("LiveImageMonitor", StringBuilderCache.release(sb));
        InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
        if (interfaceC936920aNbLJIIIZ != null) {
            interfaceC936920aNbLJIIIZ.monitorStatusAndDuration("ttlive_image_load_status_all", 0, C04YW.LIZ(j), new JSONObject(map));
        }
    }

    public ARunnableS10S0200100_22(Uri uri, InterfaceC936920aNb interfaceC936920aNb, long j, int i) {
        this.$t = i;
        this.l0 = uri;
        this.l1 = interfaceC936920aNb;
        this.j2 = j;
    }

    public ARunnableS10S0200100_22(C918510Ztu c918510Ztu, Buffer buffer, int i, int i2, int i3, long j, int i4) {
        this.$t = i4;
        this.l0 = c918510Ztu;
        this.l1 = buffer;
        this.j2 = j;
    }
}
