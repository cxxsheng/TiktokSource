package X;

import X.AbstractC813540Voz;
import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0Voc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC813310Voc<K extends AbstractC813540Voz, PubInfo> {
    public K LIZ;
    public final SharedPreferences LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public final Context LJ;
    public final String LJFF = "TicketGuardManager";

    public abstract boolean LIZ();

    public abstract boolean LIZIZ();

    public abstract K LIZJ(String str);

    public abstract String LIZLLL();

    public abstract String LJFF();

    public abstract String LJII();

    public abstract K LJIIIIZZ(String str);

    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJFF());
        sb.append("_");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public final String LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJII());
        sb.append("_");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public final void LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL);
        sb.append(",timestamp=");
        sb.append(System.currentTimeMillis());
        this.LIZLLL = StringBuilderCache.release(sb);
        this.LIZIZ.edit().putString(this.LIZJ, this.LIZLLL).apply();
    }

    public AbstractC813310Voc(Context context) {
        this.LJ = context;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "sp_TicketGuardHelper", 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context.getSharedPrefere…ME, Context.MODE_PRIVATE)");
        this.LIZIZ = sharedPreferences;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZLLL());
        sb.append('_');
        sb.append("TicketGuardManager");
        String strRelease = StringBuilderCache.release(sb);
        this.LIZJ = strRelease;
        this.LIZLLL = sharedPreferences.getString(strRelease, "");
    }

    public final boolean LJIIJ(String str) {
        AbstractC813540Voz abstractC813540VozLIZJ;
        K k = this.LIZ;
        boolean z = true;
        if (k != null && k.LIZ()) {
            return true;
        }
        synchronized (this) {
            K k2 = this.LIZ;
            if (k2 != null && k2.LIZ()) {
                return true;
            }
            if (this.LIZ != null) {
                return LIZ();
            }
            try {
                boolean zLIZIZ = LIZIZ();
                boolean z2 = this.LIZIZ.getBoolean("has_gen_key", false);
                if (!zLIZIZ && z2) {
                    KProperty[] kPropertyArr = TicketGuardEventHelper.LIZ;
                    TicketGuardEventHelper.onEvent("bd_ticket_guard_contains_alias_not_match", new JSONObject());
                }
                C812910Vny.LIZIZ("AbsKeyHelper", "containsAlias: " + zLIZIZ + ", spContainsAlias: " + z2);
                if (zLIZIZ) {
                    abstractC813540VozLIZJ = (K) LJIIIIZZ(str);
                } else {
                    abstractC813540VozLIZJ = LIZJ(str);
                }
                if (abstractC813540VozLIZJ != null) {
                    if (!z2) {
                        this.LIZIZ.edit().putBoolean("has_gen_key", true).apply();
                    }
                    if (abstractC813540VozLIZJ.LIZ) {
                        LJIIIZ();
                    }
                } else {
                    abstractC813540VozLIZJ = (K) null;
                }
                this.LIZ = (K) abstractC813540VozLIZJ;
                if (abstractC813540VozLIZJ == null || !abstractC813540VozLIZJ.LIZ()) {
                    z = false;
                }
                return z;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.AbsKeyHelper", "tryGetKey", "java/lang/Throwable", ProfileManager.VERSION);
                C812910Vny.LIZJ(6, "AbsKeyHelper", "containsAlias failed", th);
                KProperty[] kPropertyArr2 = TicketGuardEventHelper.LIZ;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, str);
                TicketGuardEventHelper.LJ.getClass();
                jSONObject.put("error_desc", TicketGuardEventHelper.LIZIZ(th));
                TicketGuardEventHelper.onEvent("bd_ticket_guard_contains_alias_error", jSONObject);
                return false;
            }
        }
    }
}
