package X;

import android.graphics.Point;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0z5i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886830z5i {
    public static Point LIZ;

    static {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "SearchImageReporter_<clinit>_mainHandler");
    }

    public static void LIZIZ(String str, JSONObject jSONObject) {
        try {
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.helper.imagex.SearchImageReporter", "com.ss.android.ugc.aweme.helper.imagex.SearchImageReporter", "postMonitorV3Event", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.h.ima2.sea78", "pomov3e", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZ(final String str, final JSONObject jSONObject) {
        if (ABManager.getInstance().getIntValue(true, "search_image_reporter_thread_opt", 31744, 0) == 1) {
            C0H2A c0h2aLJFF = C0H2A.LJFF();
            c0h2aLJFF.LJI().post(new Runnable() { // from class: X.0hXy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Point point = C1886830z5i.LIZ;
                    C1886830z5i.LIZIZ(str, jSONObject);
                }
            });
            return;
        }
        LIZIZ(str, jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x03ec  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0424 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x04f1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:332:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0500  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x050a  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0313 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:361:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.facebook.imagepipeline.request.ImageRequest r29, java.lang.String r30, org.json.JSONObject r31, boolean r32, boolean r33, boolean r34) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1886830z5i.LIZJ(com.facebook.imagepipeline.request.ImageRequest, java.lang.String, org.json.JSONObject, boolean, boolean, boolean):void");
    }
}
