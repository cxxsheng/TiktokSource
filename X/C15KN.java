package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.IImSkyEyeGlobalApi;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.15KN, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C15KN implements InterfaceC2241821Ci1 {
    public final C15KP LIZ;
    public C15KM LIZIZ;

    @Override // X.InterfaceC2241821Ci1
    public final void onHide() {
    }

    public final void LIZ() {
        this.LIZ.LJIILLIIL(this);
    }

    public final int LIZIZ() {
        SkyEyeContentConfig skyEyeContentConfig;
        Integer numLIZ;
        C15KM c15km = this.LIZIZ;
        if (c15km != null && (skyEyeContentConfig = c15km.LJ) != null && (numLIZ = skyEyeContentConfig.LIZ()) != null) {
            return numLIZ.intValue();
        }
        return -1;
    }

    public final int LIZJ() {
        SkyEyeContentConfig skyEyeContentConfig;
        Integer numLIZLLL;
        C15KM c15km = this.LIZIZ;
        if (c15km != null && (skyEyeContentConfig = c15km.LJ) != null && (numLIZLLL = skyEyeContentConfig.LIZLLL()) != null) {
            return numLIZLLL.intValue();
        }
        return -1;
    }

    @Override // X.InterfaceC2241821Ci1
    public final void onShow() throws JSONException {
        String str;
        C15KM c15km = this.LIZIZ;
        String str2 = null;
        if (c15km != null) {
            C15KU c15ku = C15KU.LIZ;
            String scene = c15km.LIZ;
            String toastCode = c15km.LIZIZ;
            long j = c15km.LIZJ;
            String extra = c15km.LIZLLL;
            c15ku.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(toastCode, "toastCode");
            Intrinsics.checkNotNullParameter(extra, "extra");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene(");
            sb.append(scene);
            sb.append(") toastCode(");
            sb.append(toastCode);
            sb.append(") bizId(");
            sb.append(j);
            sb.append(')');
            IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb));
            C15KZ c15kz = C15KU.LIZIZ;
            c15kz.getClass();
            Keva kevaLIZIZ = c15kz.LIZIZ();
            int iLIZJ = c15kz.LIZJ(j, kevaLIZIZ, toastCode) + 1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c15kz.LJI);
            sb2.append('-');
            sb2.append(toastCode);
            sb2.append('-');
            sb2.append(j);
            kevaLIZIZ.storeInt(StringBuilderCache.release(sb2), iLIZJ);
            IImSkyEyeGlobalApi.LIZ.getClass();
            C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().uploadFloaterResult(scene, toastCode, j, extra, 2, ""), new ApiObserver<BaseResponse>() { // from class: X.15KO
                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
                }
            }, null);
        }
        JSONObject jSONObject = new JSONObject();
        C15KM c15km2 = this.LIZIZ;
        if (c15km2 == null || (str = c15km2.LIZIZ) == null) {
            str = "";
        }
        jSONObject.put("toast_code", str);
        jSONObject.put("config_id", LIZIZ());
        jSONObject.put("ui_type", LIZJ());
        jSONObject.put("action_type", "show");
        C15KM c15km3 = this.LIZIZ;
        if (c15km3 != null) {
            str2 = c15km3.LIZLLL;
        }
        jSONObject.put("skyeye_extra", str2);
        C1866710yZG.LJI("im_warning_global_floater", jSONObject);
    }

    public C15KN(C15KP host) {
        Intrinsics.checkNotNullParameter(host, "host");
        this.LIZ = host;
    }
}
