package X;

import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.login.LoginStatusHelper;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03XH, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03XH extends AbstractC8145030a {
    public static final C03XH c = new C03XH();
    public static final String d = "login_info";

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return d;
    }

    static {
        String str = LoginStatusHelper.LIZ;
        LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.03XI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strLJI = C199926134f.LJI("st_login_id", "");
                if (strLJI.length() > 0) {
                    LoginStatusHelper.LIZIZ = LoginStatusHelper.LIZ(strLJI);
                    LoginStatusHelper.LIZJ = C199926134f.LJ("st_logout_timestamp", 0L);
                }
                Object value = LoginStatusHelper.LIZLLL.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((IAccountUserService) value).addUserChangeListener((C03XJ) LoginStatusHelper.LJ.getValue());
            }
        });
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        C886603Rt<Value> c886603Rt = this.a;
        String str = LoginStatusHelper.LIZ;
        JSONObject jSONObject = new JSONObject();
        Object value = LoginStatusHelper.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (!((IAccountUserService) value).isLogin() && LoginStatusHelper.LIZJ != 0) {
            jSONObject.put("login_id", LoginStatusHelper.LIZIZ);
            jSONObject.put("logout_timestamp", LoginStatusHelper.LIZJ);
        } else {
            jSONObject.put("login_id", "");
            jSONObject.put("logout_timestamp", 0);
        }
        c886603Rt.LIZ(jSONObject);
    }
}
