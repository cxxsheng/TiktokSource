package X;

import android.graphics.Point;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0z5c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886770z5c {
    public static Point LIZ;
    public static final TransmitHandler LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImageMonitor_<clinit>_mainHandler");
        LIZIZ = transmitHandler;
    }

    public static void LIZ(final String str, final JSONObject jSONObject, final JSONObject jSONObject2, final JSONObject jSONObject3) {
        ApmAgent.monitorEvent(str, jSONObject, jSONObject2, jSONObject3);
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ(str, jSONObject, jSONObject2, jSONObject3);
        } else {
            LIZIZ.post(new Runnable() { // from class: X.0hXx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Point point = C1886770z5c.LIZ;
                    C1886770z5c.LIZIZ(str, jSONObject, jSONObject2, jSONObject3);
                }
            });
        }
    }

    public static void LIZIZ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        Iterator<String> itKeys;
        try {
            JSONObject jSONObject4 = new JSONObject();
            for (JSONObject jSONObject5 : CollectionsKt__CollectionsKt.listOf((Object[]) new JSONObject[]{jSONObject, jSONObject2, jSONObject3})) {
                if (jSONObject5 != null && (itKeys = jSONObject5.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String strOptString = jSONObject5.optString(next);
                        Intrinsics.checkNotNull(strOptString);
                        if (strOptString.length() > 0) {
                            jSONObject4.put(next, strOptString);
                        }
                    }
                }
            }
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject4, "com.ss.android.ugc.aweme.helper.imagex.ImageMonitor", "com.ss.android.ugc.aweme.helper.imagex.ImageMonitor", "postMonitorV3Event", "(Ljava/lang/String;Lorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.h.ima2.ImageMonitor", "pomov3e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x023b A[LOOP:0: B:147:0x0235->B:149:0x023b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0414  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x04de  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04ec  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0131 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:356:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.facebook.imagepipeline.request.ImageRequest r18, X.C1212410hXw r19, org.json.JSONObject r20, boolean r21, boolean r22, boolean r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1886770z5c.LIZJ(com.facebook.imagepipeline.request.ImageRequest, X.0hXw, org.json.JSONObject, boolean, boolean, boolean):void");
    }
}
