package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;

/* renamed from: X.02KG, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C02KG implements C02KA {
    public final Context LIZ;
    public final JsonElement LIZIZ;

    public abstract String LIZ();

    @Override // X.C02KA
    public final Object execute() {
        try {
            return LIZ();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sa.cm.cmd4", "exe", "java/lang/Exception", ProfileManager.VERSION);
            return e.toString();
        }
    }

    public final String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CmdExecutorBase{sourceJson=");
        JsonElement jsonElement = this.LIZIZ;
        if (jsonElement != null) {
            string = jsonElement.toString();
        } else {
            string = "";
        }
        sb.append(string);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str)) {
            if (str.contains("{did}") || str.contains("{uid}")) {
                C2370781HkX c2370781HkX = C2370781HkX.LJIJI;
                if (!TextUtils.isEmpty(c2370781HkX.LIZIZ.getDid())) {
                    str = str.replace("{did}", c2370781HkX.LIZIZ.getDid());
                }
                if (!TextUtils.isEmpty(c2370781HkX.LIZIZ.getUid())) {
                    return str.replace("{uid}", c2370781HkX.LIZIZ.getUid());
                }
                return str;
            }
            return str;
        }
        return str;
    }

    public C02KG(Context context, JsonElement jsonElement) {
        this.LIZ = context;
        this.LIZIZ = jsonElement;
    }
}
