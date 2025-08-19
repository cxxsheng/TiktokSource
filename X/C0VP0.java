package X;

import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.account.api.IBDAccountCoreApi;
import com.bytedance.sdk.account.api.call.AbsApiCall;
import com.ss.android.TTAccountConfig;
import com.ss.android.account.TTAccountInit;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.R;
import java.util.Map;

/* renamed from: X.0VP0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VP0 implements IBDAccountCoreApi {
    public static volatile C0VP0 LIZIZ;
    public final Context LIZ;

    public static C0VP0 LIZ() {
        Context applicationContext = TTAccountInit.getConfig().getApplicationContext();
        if (LIZIZ == null) {
            synchronized (C0VP0.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C0VP0(applicationContext);
                }
            }
        }
        return LIZIZ;
    }

    public C0VP0(Context context) {
        TTAccountConfig tTAccountConfig = TTAccountInit.LIZIZ;
        if (tTAccountConfig == null) {
            this.LIZ = context.getApplicationContext();
        } else {
            this.LIZ = tTAccountConfig.getApplicationContext();
        }
    }

    @Override // com.bytedance.sdk.account.api.IBDAccountCoreApi
    public final void LJIILL(String str, C0VGQ c0vgq) {
        C799190VGo.LJIILJJIL(this.LIZ, str, c0vgq).LJIIJJI();
    }

    @Override // com.bytedance.sdk.account.api.IBDAccountCoreApi
    public final void logout(String str, Map map, AbsApiCall<C798910VFm> absApiCall) {
        LIZIZ(str, map, null, absApiCall);
    }

    @Override // com.bytedance.sdk.account.api.IBDAccountCoreApi
    public final void LIZIZ(String str, Map map, Object obj, AbsApiCall<C798910VFm> absApiCall) {
        LIZJ(str, map, obj, new C0VP6(str), absApiCall);
    }

    public final void LIZJ(String str, Map map, Object obj, C0VP6 c0vp6, AbsApiCall<C798910VFm> absApiCall) {
        C801630VPy c801630VPy;
        String string;
        String string2;
        C801270VOo c801270VOo = new C801270VOo(this, map, str, absApiCall, c0vp6);
        if (TTTokenManager.LIZLLL() != null) {
            TTTokenManager.LIZLLL().LIZ(c0vp6, obj, c801270VOo);
            return;
        }
        if (!"frontier".equals(str) && !"sdk_expired_logout".equals(str)) {
            c801270VOo.LIZ(obj, map);
            return;
        }
        if (obj instanceof C801630VPy) {
            c801630VPy = (C801630VPy) obj;
        } else {
            c801630VPy = null;
        }
        if (c801630VPy != null) {
            if (c801630VPy.LJII) {
                if (TextUtils.isEmpty(c801630VPy.LIZIZ)) {
                    string = this.LIZ.getString(R.string.__res_0x7f11546d);
                } else {
                    string = c801630VPy.LIZIZ;
                }
                string2 = "";
            } else {
                string = this.LIZ.getString(R.string.__res_0x7f11546f);
                if (TextUtils.isEmpty(c801630VPy.LIZIZ)) {
                    string2 = this.LIZ.getString(R.string.__res_0x7f11546d);
                } else {
                    string2 = c801630VPy.LIZIZ;
                }
            }
        } else {
            string = this.LIZ.getString(R.string.__res_0x7f11546f);
            string2 = this.LIZ.getString(R.string.__res_0x7f11546d);
        }
        C0VP3 c0vp3 = new C0VP3();
        c0vp3.LIZ = string;
        c0vp3.LIZJ = new C0VP4(this.LIZ.getString(R.string.__res_0x7f112480), new ACListenerS4S0300000_2(c801270VOo, map, obj, 170), 4);
        if (!TextUtils.isEmpty(string2)) {
            c0vp3.LIZIZ = string2;
        }
        C0VP7.LIZ.LIZLLL(c0vp3.LIZ());
    }
}
