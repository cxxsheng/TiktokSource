package X;

import com.GlobalProxyLancet;
import com.bytedance.android.btm.impl.page.model.Flag;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Ezv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303881Ezv {
    public static final /* synthetic */ int LJ = 0;
    public C438700H2b<Object> LIZ;
    public PageInfo LIZIZ;
    public Flag LIZJ = Flag.NOT_SURE;
    public boolean LIZLLL;

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pageInfo", String.valueOf(this.LIZIZ));
            jSONObject.put("flag", this.LIZJ.toString());
            jSONObject.put("sentEvent", this.LIZLLL);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.mo.PausedInfo", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…ent)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
