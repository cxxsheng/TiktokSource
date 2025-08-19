package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aliyun_verify_api.AliYunVerifyProxy;
import com.ss.android.ugc.aweme.aliyun_verify_api.IAliYunFacade;
import com.ss.android.ugc.aweme.cert.preload.CertPreloadServiceImpl;
import com.ss.android.ugc.aweme.cert_api.AwemeCertProxy;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.cert_api.preload.CertPreloadService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1Bmb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219181Bmb {
    public static final /* synthetic */ int LIZ = 0;

    public static Activity LIZ(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return LIZ(((ContextWrapper) context).getBaseContext());
        }
        AhaUtil.Companion companion = AhaUtil.Companion;
        if (companion.activity().LIZIZ() != null) {
            return companion.activity().LIZIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("context(");
        sb.append(context);
        sb.append(") can not cast to activity, please contact to caihuangyu@bytedance.com");
        CrashlyticsWrapper.catchException(new IllegalArgumentException(StringBuilderCache.release(sb)));
        return null;
    }

    public static HashMap LIZIZ(Context context, boolean z) {
        if (TiktokSkinHelper.isNightMode()) {
            HashMap map = new HashMap();
            map.put("SCREEN_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")));
            map.put("TEXT_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF")));
            map.put("BACK_IMAGE", ContextCompat.getDrawable(context, R.drawable.__res_0x7f080f29));
            map.put("PROGRESS_BG_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E161823")));
            map.put("PROGRESS_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FE2C55")));
            Boolean bool = Boolean.TRUE;
            map.put("IS_FACE_LIVE_BACK", bool);
            map.put("IS_WEB_DARK_MODE", bool);
            map.put("IS_NEED_INIT_LOADING", Boolean.valueOf(z));
            return map;
        }
        HashMap map2 = new HashMap();
        map2.put("SCREEN_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")));
        map2.put("TEXT_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823")));
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f080f29);
        if (drawable != null) {
            DrawableCompat.setTint(drawable, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        } else {
            drawable = null;
        }
        map2.put("BACK_IMAGE", drawable);
        map2.put("PROGRESS_BG_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14FFFFFF")));
        map2.put("PROGRESS_COLOR", Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FE2C55")));
        map2.put("IS_FACE_LIVE_BACK", Boolean.TRUE);
        map2.put("IS_WEB_DARK_MODE", Boolean.FALSE);
        map2.put("IS_NEED_INIT_LOADING", Boolean.valueOf(z));
        return map2;
    }

    public static void LJFF(final Context context, final String str, final Function0 function0) {
        final CertPreloadService certPreloadServiceLJFF = CertPreloadServiceImpl.LJFF();
        if (certPreloadServiceLJFF.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(": tryPreloadAliyunVerifyPlugin start");
            ALog.e("AwemeCertManager", StringBuilderCache.release(sb));
            certPreloadServiceLJFF.LJ(context, false, new InterfaceC2219371Bmu() { // from class: X.14Pq
                @Override // X.InterfaceC2219371Bmu
                public final void onFinish(boolean z, boolean z2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(": tryPreloadAliyunVerifyPlugin success=");
                    sb2.append(z);
                    ALog.e("AwemeCertManager", StringBuilderCache.release(sb2));
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append(": tryPreloadCertPlugin start");
                    ALog.e("AwemeCertManager", StringBuilderCache.release(sb3));
                    CertPreloadService certPreloadService = certPreloadServiceLJFF;
                    Context context2 = context;
                    final String str2 = str;
                    final Function0<Unit> function02 = function0;
                    certPreloadService.LIZLLL(context2, false, new InterfaceC2219371Bmu() { // from class: X.14Pp
                        @Override // X.InterfaceC2219371Bmu
                        public final void onFinish(boolean z3, boolean z4) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(str2);
                            sb4.append(": tryPreloadCertPlugin success=");
                            sb4.append(z3);
                            ALog.e("AwemeCertManager", StringBuilderCache.release(sb4));
                            function02.invoke();
                        }
                    });
                }
            });
            return;
        }
        function0.invoke();
    }

    public static void LJ(Context context, IAwemeCert.FaceLivenessParams faceLivenessParams, final IAwemeCert.FaceLiveProxyCallback faceLiveProxyCallback, IAwemeCert.IFaceDetectViewDelegate iFaceDetectViewDelegate) {
        C2219141BmX.LIZIZ("start_face_liveness");
        AwemeCertProxy awemeCertProxy = AwemeCertProxy.INSTANCE;
        awemeCertProxy.tryLoadCertPlugin();
        AliYunVerifyProxy aliYunVerifyProxy = AliYunVerifyProxy.INSTANCE;
        aliYunVerifyProxy.tryLoadAliYunVerifyPlugin();
        IAwemeCert cert = awemeCertProxy.getCert();
        if (cert != null) {
            IAliYunFacade facade = aliYunVerifyProxy.getFacade();
            if (facade != null) {
                facade.install(context);
            }
            if (faceLivenessParams.getSetThemeConfig()) {
                cert.setTheme(LIZIZ(context, true));
            }
            if (!faceLivenessParams.getDict().containsKey("use_new_api")) {
                faceLivenessParams.getDict().put("use_new_api", "true");
            }
            cert.startFaceLiveness(context, faceLivenessParams, new IAwemeCert.FaceLiveProxyCallback() { // from class: X.1Bme
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
                public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str, String str2, JSONObject jSONObject) {
                    faceLiveProxyCallback.onDetectFaceLiveFinish(z, i, i2, str, str2, jSONObject);
                    C2219141BmX.LIZ(i, "start_face_liveness");
                }
            }, iFaceDetectViewDelegate);
            return;
        }
        ALog.e("AwemeCertManager", "startFaceLiveness without plugin installed");
        C2219141BmX.LIZ(-10000, "start_face_liveness");
        faceLiveProxyCallback.onDetectFaceLiveFinish(false, -10000, -10000, "plugin not installed", "", null);
    }

    @JvmStatic
    public static final void LIZJ(Context context, String identityName, String identityCode, HashMap<String, String> dict, IAwemeCert.FaceLiveProxyCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityName, "identityName");
        Intrinsics.checkNotNullParameter(identityCode, "identityCode");
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZLLL(context, identityName, identityCode, dict, true, callback);
    }

    @JvmStatic
    public static final void LIZLLL(Context context, String identityName, String identityCode, HashMap<String, String> dict, boolean z, IAwemeCert.FaceLiveProxyCallback callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(identityName, "identityName");
        Intrinsics.checkNotNullParameter(identityCode, "identityCode");
        Intrinsics.checkNotNullParameter(dict, "dict");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJFF(context, "startFaceLiveness", new ALambdaS320S0300000_47(context, new IAwemeCert.FaceLivenessParams(dict, null, null, null, identityName, identityCode, z), callback, 21));
    }
}
