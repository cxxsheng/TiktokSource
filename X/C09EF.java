package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.school.api.SchoolService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.09EF, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09EF {
    public static boolean LIZIZ(String str) {
        if (!"chat".equals(str) && !"chat_detail".equals(str)) {
            return false;
        }
        return true;
    }

    public static JSONObject LIZ(String str, int i, Aweme aweme, String str2) {
        final JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(i, aweme);
        if (str != null) {
            if (jSONObjectLIZ == null) {
                jSONObjectLIZ = new JSONObject();
            }
            try {
                if (!"update_tips".equals(str2)) {
                    jSONObjectLIZ.put("enter_from", str2);
                }
                if ("like_banner".equals(str)) {
                    jSONObjectLIZ.put("previous_page", str);
                } else {
                    jSONObjectLIZ.put("enter_method", str);
                }
                if (aweme != null && aweme.getAwemeType() == 2) {
                    jSONObjectLIZ.put("is_photo", 1);
                }
                SchoolService schoolService = SchoolService.INSTANCE;
                C2025607pr c2025607pr = new C2025607pr();
                c2025607pr.LIZIZ = str2;
                schoolService.LJ(aweme, new C2025707ps(c2025607pr), new Function2() { // from class: X.01a7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) throws JSONException {
                        try {
                            jSONObjectLIZ.put((String) obj, obj2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.h.fee121", "lam109enmetval10", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return jSONObjectLIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.h.fee121", "wraenmetva", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return jSONObjectLIZ;
            }
        }
        throw new IllegalArgumentException();
    }
}
