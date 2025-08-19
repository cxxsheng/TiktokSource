package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import java.util.HashMap;

/* renamed from: X.0eso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110030eso {

    @SerializedName("event_extra")
    public String LIZ = "{}";

    @SerializedName("guide_config")
    public C1110520etb LIZIZ;

    @SerializedName("install_config")
    public C1110340etJ LIZJ;

    public final C1110520etb LIZ() {
        return this.LIZIZ;
    }

    public final C1110340etJ LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyData(desktopGuideConfig=");
        sb.append(this.LIZIZ);
        sb.append(", desktopInstallConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final HashMap<String, String> LIZLLL() {
        try {
            HashMap<String, String> map = (HashMap) new Gson().fromJson(this.LIZ, new TypeToken<HashMap<String, String>>() { // from class: X.089T
            }.getType());
            if (map == null) {
                return new HashMap<>();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.api.des.str55", "geexwma", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("StrategyData", "refreshDesktopAppStatusIfNeed: " + e);
            return new HashMap<>();
        }
    }

    public final void LJ(C1110520etb c1110520etb) {
        this.LIZIZ = c1110520etb;
    }

    public final void LJFF(C1110340etJ c1110340etJ) {
        this.LIZJ = c1110340etJ;
    }
}
