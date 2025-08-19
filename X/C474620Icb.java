package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.bdp.appbase.strategy.PitayaPackageInfo;
import com.bytedance.bdp.appbase.strategy.StrategyError;
import com.bytedance.bdp.appbase.strategy.TaskResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Icb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C474620Icb implements TaskResultCallback {
    public final /* synthetic */ C474650Ice LIZ;
    public final /* synthetic */ double LIZIZ;
    public final /* synthetic */ long LIZJ;
    public final /* synthetic */ PuppetValue<C474650Ice> LIZLLL;

    public C474620Icb(C474650Ice c474650Ice, double d, long j, PuppetValue<C474650Ice> puppetValue) {
        this.LIZ = c474650Ice;
        this.LIZIZ = d;
        this.LIZJ = j;
        this.LIZLLL = puppetValue;
    }

    @Override // com.bytedance.bdp.appbase.strategy.TaskResultCallback
    public final void onResult(boolean z, StrategyError strategyError, JSONObject jSONObject, JSONObject jSONObject2, PitayaPackageInfo pitayaPackageInfo) throws JSONException {
        String strOptString;
        boolean z2;
        String str;
        String summary;
        C474650Ice c474650Ice = this.LIZ;
        long jOptLong = -1;
        if (jSONObject2 != null) {
            jOptLong = jSONObject2.optLong("algorithm_duration", -1L);
        }
        c474650Ice.LJIIIIZZ = Long.valueOf(jOptLong);
        C474650Ice c474650Ice2 = this.LIZ;
        String str2 = "";
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString("package_version", "");
        } else {
            strOptString = null;
        }
        c474650Ice2.LJIIIZ = strOptString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("「图片涉政检测」outputData = ");
        sb.append(jSONObject);
        BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb));
        JSONObject jSONObjectPut = new JSONObject().put("threshold", String.valueOf(this.LIZIZ));
        C474650Ice c474650Ice3 = this.LIZ;
        c474650Ice3.LJ = jSONObjectPut;
        String strValueOf = String.valueOf(jSONObject);
        c474650Ice3.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c474650Ice3.LJFF = strValueOf;
        double dOptDouble = -10.0d;
        if (jSONObject != null) {
            dOptDouble = jSONObject.optDouble("prob", -10.0d);
        }
        if (dOptDouble >= this.LIZIZ) {
            z2 = true;
            str = ProfileManager.VERSION;
        } else {
            z2 = false;
            str = "0";
        }
        jSONObjectPut.put("value", String.valueOf(dOptDouble));
        C474650Ice c474650Ice4 = this.LIZ;
        c474650Ice4.LIZJ = z2;
        c474650Ice4.getClass();
        c474650Ice4.LIZLLL = str;
        C474650Ice c474650Ice5 = this.LIZ;
        c474650Ice5.LIZIZ = z;
        if (strategyError != null && (summary = strategyError.getSummary()) != null) {
            str2 = summary;
        }
        c474650Ice5.LJI = str2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("「图片涉政检测」检测耗时 = ");
        sb2.append(System.currentTimeMillis() - this.LIZJ);
        sb2.append(" ms");
        BdpLogger.i("PICS_CHECK", StringBuilderCache.release(sb2));
        this.LIZLLL.resume(this.LIZ);
    }
}
