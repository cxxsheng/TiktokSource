package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0GEO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GEO {
    public static final /* synthetic */ int LJFF = 0;
    public final String LIZ;
    public int LIZIZ;
    public final long LIZJ;
    public String LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GEO) {
            return CheckNpe.checkEqual(((C0GEO) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShowCountItem:%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("key", this.LIZ);
            jSONObject.put("count", this.LIZIZ);
            jSONObject.put("create_time", this.LIZJ);
            jSONObject.put(MiPushMessage.KEY_EXTRA, this.LIZLLL);
            jSONObject.put("transform_type", this.LJ);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.w.rec.sho85", "tjstr2", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public C0GEO(int i, long j, String key, String extra, String transformType) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(transformType, "transformType");
        this.LIZ = key;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = extra;
        this.LJ = transformType;
    }
}
