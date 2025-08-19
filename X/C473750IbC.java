package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473750IbC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJII(BdpAppContext appContext, String url, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(url, "url");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", url);
        jSONObject.put("blocked", z ? 1 : 0);
        LIZ(appContext, "mp_open_url_blocked", C472290IXg.LIZIZ.LIZJ.getEngineCode(), jSONObject);
    }

    public static void LIZ(BdpAppContext appContext, String event, int i, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(event, "event");
        LIZIZ(appContext.getAppInfo().getSchemeInfo(), appContext.getAppInfo().getMetaInfo(), event, i, jSONObject);
    }

    public static void LIZIZ(SchemaInfo schemaInfo, MetaInfo metaInfo, String event, int i, JSONObject jSONObject) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((i == GameEngineVersion.UnityWebGL_Unity2019_4_4_LTS.getEngineCode() || i == GameEngineVersion.GodotWebGL_3_x.getEngineCode()) && Intrinsics.areEqual("mp_performance_report", event)) {
            return;
        }
        Object[] objArr = new Object[1];
        Object[] objArr2 = new Object[2];
        objArr2[0] = event;
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        objArr2[1] = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String str = String.format("report event=%s params=%s", Arrays.copyOf(objArr2, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        objArr[0] = str;
        BdpLogger.i("UcEventHelper", objArr);
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.putOpt("_param_for_special", "micro_game");
            jSONObject.putOpt("tech_type", 7);
            jSONObject.putOpt("engine_code", Integer.valueOf(i));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.se.uce1", "r", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("UcEventHelper", e);
        }
        C473260IaP c473260IaP = new C473260IaP(event, null, schemaInfo, metaInfo);
        c473260IaP.LIZ.addKVJsonObject(jSONObject);
        c473260IaP.LIZ();
    }

    public static void LIZLLL(SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, String requestType, String pkgType, String isBackground, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(pkgType, "pkgType");
        Intrinsics.checkNotNullParameter(isBackground, "isBackground");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_type", requestType);
        jSONObject.put("subpkg_type", pkgType);
        jSONObject.put("is_background", isBackground);
        jSONObject.put("engine_code", i);
        if (C489900J2z.LIZ().LJIILL()) {
            jSONObject.put("render_type", "cloud");
        }
        LIZIZ(schemaInfo, miniAppMetaInfo, "mp_download_start", i, jSONObject);
    }

    public static void LIZJ(SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, String requestType, String resultType, String url, long j, String errMsg, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_type", requestType);
        jSONObject.put("result_type", resultType);
        jSONObject.put("url", url);
        jSONObject.put("duration", j);
        jSONObject.put("error_msg", errMsg);
        jSONObject.put("subpkg_count", 0);
        jSONObject.put("subpkg_loadcount", 0);
        jSONObject.put("subpkg_size", 0L);
        jSONObject.put("subpkg_loadsize", 0L);
        jSONObject.put("subpkg_type", "no_subpkg");
        jSONObject.put("is_background", 0);
        jSONObject.put("engine_code", i);
        if (C489900J2z.LIZ().LJIILL()) {
            jSONObject.put("render_type", "cloud");
        }
        LIZIZ(schemaInfo, miniAppMetaInfo, "mp_download_result", i, jSONObject);
    }

    public static void LJ(BdpAppContext appContext, String resultType, String errMsg, String fontName, String fontUrl, String fontMd5, long j, boolean z) throws JSONException {
        String str;
        int engineCode = GameEngineVersion.Unity2019_4_4_LTS.getEngineCode();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        Intrinsics.checkNotNullParameter(fontUrl, "fontUrl");
        Intrinsics.checkNotNullParameter(fontMd5, "fontMd5");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("font_name", fontName);
        jSONObject.put("font_url", fontUrl);
        jSONObject.put("font_md5", fontMd5);
        if (z) {
            str = "cache";
        } else {
            str = "download";
        }
        jSONObject.put("load_type", str);
        jSONObject.put("result_type", resultType);
        jSONObject.put("err_msg", errMsg);
        jSONObject.put("duration", j);
        LIZ(appContext, "mp_sc_load_font", engineCode, jSONObject);
    }

    public static void LJI(SchemaInfo schemaInfo, MiniAppMetaInfo miniAppMetaInfo, long j, int i, int i2, long j2, long j3, String errMsg, int i3) throws JSONException {
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("request_type", LiveAudienceAvatarConfig.DEFAULT);
        jSONObject.put("result_type", "success");
        jSONObject.put("url", "");
        jSONObject.put("duration", j);
        jSONObject.put("error_msg", errMsg);
        jSONObject.put("subpkg_count", i);
        jSONObject.put("subpkg_loadcount", i2);
        jSONObject.put("subpkg_size", j2);
        jSONObject.put("subpkg_loadsize", j3);
        jSONObject.put("subpkg_type", "part");
        jSONObject.put("is_background", 1);
        jSONObject.put("engine_code", i3);
        if (C489900J2z.LIZ().LJIILL()) {
            jSONObject.put("render_type", "cloud");
        }
        LIZIZ(schemaInfo, miniAppMetaInfo, "mp_download_result", i3, jSONObject);
    }

    public static void LJFF(final BdpAppContext appContext, final String resultType, boolean z, final long j, final long j2, final long j3, final String errMsg, String zipType, long j4) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        Intrinsics.checkNotNullParameter(zipType, "zipType");
        LoadStateManager loadStateManager = (LoadStateManager) appContext.getService(LoadStateManager.class);
        loadStateManager.addUnityLoadResultParam("use_preload_process", Integer.valueOf(z ? 1 : 0));
        loadStateManager.addUnityLoadResultParam("zip_type", zipType);
        loadStateManager.addUnityLoadResultParam("unzip_duration", Long.valueOf(j4));
        loadStateManager.addUnityLoadResultParam("engine_code", Integer.valueOf(C472290IXg.LIZIZ.LIZJ.getEngineCode()));
        loadStateManager.addUnityLoadResultParam("mp_load_resource_type", "js_merge");
        loadStateManager.addUnityLoadResultParam("load_pkg_type", "code_merge");
        if (Intrinsics.areEqual(resultType, "success")) {
            return;
        }
        final JSONObject unityLoadResultParams = ((LoadStateManager) appContext.getService(LoadStateManager.class)).getUnityLoadResultParams();
        int i = C482310Ip0.LIZIZ;
        C0J9U.LJFF(new Runnable() { // from class: X.0IbD
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean g = false;
            public final /* synthetic */ boolean h = false;

            @Override // java.lang.Runnable
            public final void run() {
                C473260IaP c473260IaPLJFF = C482310Ip0.LJFF(appContext, j, resultType, errMsg, j2, j3, this.g, this.h);
                c473260IaPLJFF.LIZ.addKVJsonObject(unityLoadResultParams);
                c473260IaPLJFF.LIZ();
            }
        }, ThreadPools.defaults(), true);
    }
}
