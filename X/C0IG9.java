package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tencent.open.web.security.JniInterface;
import org.json.JSONObject;

/* renamed from: X.0IG9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IG9 {
    public static SharedPreferences LJFF;
    public final String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public long LIZLLL = -1;
    public C465370I6q LJ;

    public static synchronized SharedPreferences LIZ() {
        if (LJFF == null) {
            Context context = C0IFY.LIZ;
            if (context == null) {
                context = null;
            }
            LJFF = KevaSpAopHook.getSharedPreferences(context, "token_info_file", 0);
        }
        return LJFF;
    }

    public final boolean LJII() {
        if (this.LIZIZ != null && System.currentTimeMillis() < this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final String LJI() {
        JSONObject jSONObjectLIZIZ;
        String string = this.LIZJ;
        try {
            if (TextUtils.isEmpty(string)) {
                String str = this.LIZ;
                try {
                    LIZJ("loadSession");
                    jSONObjectLIZIZ = LIZIZ(str, this.LJ);
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("login loadSession");
                    sb.append(e.toString());
                    C0IFT.LJFF("QQToken", StringBuilderCache.release(sb));
                    jSONObjectLIZIZ = null;
                }
                if (jSONObjectLIZIZ != null) {
                    string = JSONObjectProtectorUtils.getString(jSONObjectLIZIZ, "openid");
                    if (!TextUtils.isEmpty(string)) {
                        LJIIIIZZ(string);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getOpenId from Session openId = ");
                sb2.append(string);
                sb2.append(" appId = ");
                sb2.append(this.LIZ);
                C0IFT.LJFF("QQToken", StringBuilderCache.release(sb2));
                return string;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getOpenId from field openId = ");
            sb3.append(string);
            sb3.append(" appId = ");
            sb3.append(this.LIZ);
            C0IFT.LJFF("QQToken", StringBuilderCache.release(sb3));
            return string;
        } catch (Exception e2) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getLocalOpenIdByAppId ");
            sb4.append(e2.toString());
            C0IFT.LJFF("QQToken", StringBuilderCache.release(sb4));
            return string;
        }
    }

    public C0IG9(String str) {
        this.LIZ = str;
        try {
            ThreadMethodProxy.start(new TransmitThread() { // from class: X.0IGO
                public CallbackRunnable _d_p;

                @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay((IContextGetter) this);
                        this.u.LIZJ("create");
                    } finally {
                        StackCarrier.restore((IContextGetter) this);
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    public static String LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Base64.encodeToString(C467600IFf.LJJIII(str), 2));
        sb.append("_aes_google");
        return StringBuilderCache.release(sb);
    }

    public static String LJFF(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Base64.encodeToString(C467600IFf.LJJIII(str), 2));
        sb.append("_spkey");
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIIZZ(String str) {
        this.LIZJ = str;
        C0IG8 c0ig8LIZ = C0IG8.LIZ();
        c0ig8LIZ.getClass();
        C0IFT.LJFF("AttaReporter", "updateOpenId");
        if (str == null) {
            str = "";
        }
        c0ig8LIZ.LIZJ = str;
    }

    public final synchronized void LIZJ(String str) {
        if (this.LJ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initAESUtils ");
            sb.append(str);
            C0IFT.LJFF("QQToken", StringBuilderCache.release(sb));
            Context context = C0IFY.LIZ;
            if (context == null) {
                context = null;
            }
            this.LJ = new C465370I6q(context);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initAESUtils ");
            sb2.append(str);
            sb2.append(" end");
            C0IFT.LJFF("QQToken", StringBuilderCache.release(sb2));
        }
    }

    public static synchronized JSONObject LIZIZ(String str, C465370I6q c465370I6q) {
        String strLIZLLL;
        Context context = C0IFY.LIZ;
        if (context == null) {
            context = null;
        }
        if (context == null) {
            C0IFT.LJFF("QQToken", "loadJsonPreference context null");
            return null;
        }
        if (str == null) {
            C0IFT.LJFF("QQToken", "loadJsonPreference prefKey is null");
            return null;
        }
        String string = LIZ().getString(LJ(str), "");
        if (TextUtils.isEmpty(string)) {
            if (!JniInterface.LIZ) {
                C467730IFs.LJI(C467800IFz.LJIIIIZZ, C467800IFz.LJIIIZ);
                JniInterface.LIZ();
            }
            if (!JniInterface.LIZ) {
                C0IFT.LJFF("QQToken", "loadJsonPreference jni load fail SECURE_LIB_VERSION=5");
                return null;
            }
            String strLJFF = LJFF(str);
            String string2 = LIZ().getString(strLJFF, "");
            if (TextUtils.isEmpty(string2)) {
                String strEncodeToString = Base64.encodeToString(C467600IFf.LJJIII(str), 2);
                String string3 = LIZ().getString(strEncodeToString, "");
                try {
                    if (TextUtils.isEmpty(string3)) {
                        C0IFT.LJFF("QQToken", "loadJsonPreference oldDesValue null");
                        return null;
                    }
                    strLIZLLL = JniInterface.d1(string3);
                    if (TextUtils.isEmpty(strLIZLLL)) {
                        C0IFT.LJFF("QQToken", "loadJsonPreference decodeResult d1 empty");
                        return null;
                    }
                    LIZLLL(str, new JSONObject(strLIZLLL), c465370I6q);
                    LIZ().edit().remove(strEncodeToString).apply();
                } catch (Exception e) {
                    C0IFT.LIZLLL("QQToken", "Catch Exception", e);
                    return null;
                } finally {
                    LIZ().edit().remove(strEncodeToString).apply();
                }
            } else {
                try {
                    try {
                        strLIZLLL = JniInterface.d2(string2);
                        LIZLLL(str, new JSONObject(strLIZLLL), c465370I6q);
                        LIZ().edit().remove(strLJFF).apply();
                    } catch (Exception e2) {
                        C0IFT.LIZLLL("QQToken", "Catch Exception", e2);
                        return null;
                    }
                } finally {
                    LIZ().edit().remove(strLJFF).apply();
                }
            }
        }
        strLIZLLL = c465370I6q.LIZLLL(string);
        try {
            JSONObject jSONObject = new JSONObject(strLIZLLL);
            C0IFT.LJFF("QQToken", "loadJsonPreference sucess");
            return jSONObject;
        } catch (Exception e3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadJsonPreference decode ");
            sb.append(e3.toString());
            C0IFT.LJFF("QQToken", StringBuilderCache.release(sb));
            return null;
        }
    }

    public static synchronized boolean LIZLLL(String str, JSONObject jSONObject, C465370I6q c465370I6q) {
        Context context = C0IFY.LIZ;
        if (context == null) {
            context = null;
        }
        if (context == null) {
            C0IFT.LJFF("QQToken", "saveJsonPreference context null");
            return false;
        }
        if (str != null && jSONObject != null) {
            try {
                String string = JSONObjectProtectorUtils.getString(jSONObject, "expires_in");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject.put("expires_time", System.currentTimeMillis() + (Long.parseLong(string) * 1000));
                    String strLJ = LJ(str);
                    String strLIZ = c465370I6q.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    if (strLJ.length() > 6 && strLIZ != null) {
                        LIZ().edit().putString(strLJ, strLIZ).commit();
                        C0IFT.LJFF("QQToken", "saveJsonPreference sucess");
                        return true;
                    }
                    C0IFT.LJFF("QQToken", "saveJsonPreference keyEncode or josnEncode null");
                    return false;
                }
                C0IFT.LJFF("QQToken", "expires is null");
                return false;
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveJsonPreference exception:");
                sb.append(e.toString());
                C0IFT.LIZJ("QQToken", StringBuilderCache.release(sb));
                return false;
            }
        }
        C0IFT.LJFF("QQToken", "saveJsonPreference prefKey or jsonObject null");
        return false;
    }
}
