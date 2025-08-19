package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14Nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20297414Nl {
    public static final C20297414Nl LIZ = new C20297414Nl();

    public static void LIZ() {
        C2329561G0p c2329561G0p = C2329561G0p.LIZ;
        C2329561G0p.LJIIIIZZ();
    }

    public static void LIZIZ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("msg", str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.f.liv509", "moexc", "java/lang/Exception", ProfileManager.VERSION);
        }
        C19826012at c19826012atLJIILIIL = LiveOuterService.LLLLLLIL().LJIILIIL();
        if (c19826012atLJIILIIL != null) {
            c19826012atLJIILIIL.LIZIZ("ttlive_setting_request", new JSONObject(), new JSONObject(), jSONObject);
        }
        C1EWD.LIZJ(6, "ttlive_setting_request", str);
    }
}
