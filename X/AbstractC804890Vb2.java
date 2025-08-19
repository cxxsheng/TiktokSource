package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0Vb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC804890Vb2 implements InterfaceC804870Vb0 {
    public final InterfaceC804880Vb1 LIZ;

    public void LJIIIZ(C805000VbD<?> c805000VbD) {
    }

    public abstract String LJIILL();

    public final Context LIZLLL() {
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 != null) {
            return interfaceC804880Vb1.getApplicationContext();
        }
        return null;
    }

    public final boolean LJI() {
        JSONObject jSONObjectLIZ;
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 == null || (jSONObjectLIZ = interfaceC804880Vb1.getSetting().LIZ(LJIILL())) == null || jSONObjectLIZ.optInt("is_enable", 1) == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIIZZ() {
        JSONObject jSONObjectLIZ;
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 == null) {
            return false;
        }
        C804860Vaz setting = interfaceC804880Vb1.getSetting();
        setting.getClass();
        if (!TextUtils.equals(ProfileManager.VERSION, "cm_config") || (jSONObjectLIZ = setting.LIZ("cm_config")) == null || jSONObjectLIZ.optInt("need_read_phone_permission", 0) != 1) {
            return false;
        }
        return true;
    }

    public AbstractC804890Vb2(InterfaceC804880Vb1 interfaceC804880Vb1) {
        this.LIZ = interfaceC804880Vb1;
    }

    public final void LJIILJJIL(final C805000VbD<?> c805000VbD) {
        TransmitHandler handler;
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 != null && (handler = interfaceC804880Vb1.getHandler()) != null) {
            handler.post(new Runnable() { // from class: X.0VbB
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    C805000VbD c805000VbD2 = c805000VbD;
                    C0VIV c0viv = c805000VbD2.LIZ;
                    if (c0viv != null) {
                        T t2 = c805000VbD2.LIZIZ;
                        if (t2 instanceof Bundle) {
                            c0viv.LIZ((Bundle) t2);
                        } else {
                            c0viv.LJ(new C0V1C("unknown"));
                        }
                    }
                }
            });
        }
    }

    public final boolean LJII(boolean z) {
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 == null) {
            return false;
        }
        JSONObject jSONObjectLIZ = interfaceC804880Vb1.getSetting().LIZ(LJIILL());
        if (jSONObjectLIZ != null) {
            if (jSONObjectLIZ.optInt("need_data_mobile", 1) == 1) {
                return true;
            }
            return false;
        }
        return z;
    }

    public final long LJFF(String str) {
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 != null) {
            C804860Vaz setting = interfaceC804880Vb1.getSetting();
            String strLJIILL = LJIILL();
            setting.getClass();
            if (TextUtils.isEmpty(str)) {
                return setting.LIZIZ(strLJIILL);
            }
            JSONObject jSONObjectLIZ = setting.LIZ("global_config");
            if (jSONObjectLIZ == null) {
                return setting.LIZIZ(strLJIILL);
            }
            JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("scene_timeout");
            if (jSONObjectOptJSONObject == null) {
                return setting.LIZIZ(strLJIILL);
            }
            if (jSONObjectOptJSONObject.has(str)) {
                return jSONObjectOptJSONObject.optLong(str);
            }
            return setting.LIZIZ(strLJIILL);
        }
        return 4000L;
    }

    public final void LJIIJ(String str, JSONObject jSONObject) {
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 != null) {
            interfaceC804880Vb1.onEvent(str, jSONObject);
        }
    }

    public static C0V1B LJ(int i, int i2, String str, String str2) {
        C0V1B c0v1b = new C0V1B();
        c0v1b.LJII = i;
        c0v1b.LIZJ = str;
        c0v1b.LIZLLL = str2;
        c0v1b.LJIIIIZZ = i2;
        c0v1b.LJI = null;
        return c0v1b;
    }

    public final void LJIIL(String str, String str2, String str3, int i, C0VIV c0viv) {
        if (c0viv != null) {
            c0viv.LJ(LJ(i, 1, "-6", "no_mobile_data_error"));
        }
        LJIIJ("one_click_number_request_response", C0V1G.LIZIZ(LIZLLL(), false, "-6", "no_mobile_data_error", 0L, null, str, str2, str3, i, c0viv));
    }

    public final void LJIIJJI(String str, String str2, String str3, int i, String str4, int i2, C0VIV c0viv) {
        if (c0viv != null) {
            c0viv.LJ(LJ(i, i2, "-5", "carrier_disable_error"));
        }
        LJIIJ(str4, C0V1G.LIZIZ(LIZLLL(), false, "-5", "carrier_disable_error", 0L, null, str, str2, str3, i, c0viv));
    }

    public final void LJIILIIL(String str, String str2, String str3, String str4, String str5, String str6, int i, int i2, long j, JSONObject jSONObject, C0VIV c0viv) {
        String str7;
        TransmitHandler handler;
        final C805000VbD c805000VbD = new C805000VbD(c0viv, C0V1G.LIZLLL(i, i2, str, str2, jSONObject));
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 != null && (handler = interfaceC804880Vb1.getHandler()) != null) {
            handler.post(new Runnable() { // from class: X.0VbC
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    C805000VbD c805000VbD2 = c805000VbD;
                    C0VIV c0viv2 = c805000VbD2.LIZ;
                    if (c0viv2 != null) {
                        T t2 = c805000VbD2.LIZIZ;
                        if (t2 instanceof C0V1B) {
                            c0viv2.LJ((C0V1C) t2);
                        }
                    }
                }
            });
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                str7 = "";
            } else {
                str7 = "one_click_login_token_response";
            }
        } else {
            str7 = "one_click_number_request_response";
        }
        LJIIJ(str7, C0V1G.LIZIZ(LIZLLL(), false, str, str2, j, str3, C0V1G.LIZJ(str4), str5, str6, i, c0viv));
    }
}
