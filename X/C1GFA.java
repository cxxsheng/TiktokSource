package X;

import O.O;
import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeInitConfig;
import com.bytedance.locallife.cube.api.config.LynxInitConfig;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.ICubeCustomizeInterceptor;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.mob.PoiLynxKitMonitor;
import com.bytedance.locallife.cube.mob.PoiLynxKitReportInfo;
import com.bytedance.locallife.cube.model.CubeSchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GFA, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GFA {
    public static final C1GFA LIZ = new C1GFA();
    public static final CopyOnWriteArrayList<ICubeCustomizeInterceptor> LIZIZ = new CopyOnWriteArrayList<>();

    public static Float LJFF(CubeConfig cubeConfig) {
        Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
        Iterator<ICubeCustomizeInterceptor> it = LIZIZ.iterator();
        while (it.hasNext()) {
            Float fontScale = it.next().getFontScale(cubeConfig);
            if (fontScale != null) {
                return fontScale;
            }
        }
        return null;
    }

    public static Integer LJIILIIL(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return Integer.MIN_VALUE;
            }
            return 1073741824;
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r6) {
        /*
            r5 = 0
            if (r6 == 0) goto Lb
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Throwable -> L41
            if (r0 != 0) goto Lb
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            if (r0 == 0) goto Lf
            return r5
        Lf:
            android.net.Uri r3 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = "bid"
            java.lang.String r1 = r3.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L41
            if (r1 != 0) goto L1d
            java.lang.String r1 = "default_bid"
        L1d:
            com.bytedance.ies.bullet.service.sdk.SchemaService$Companion r0 = com.bytedance.ies.bullet.service.sdk.SchemaService.Companion     // Catch: java.lang.Throwable -> L41
            com.bytedance.ies.bullet.service.sdk.SchemaService r0 = r0.getInstance()     // Catch: java.lang.Throwable -> L41
            com.bytedance.ies.bullet.service.schema.ISchemaData r2 = r0.generateSchemaData(r1, r3)     // Catch: java.lang.Throwable -> L41
            com.bytedance.ies.bullet.service.sdk.param.UrlParam r1 = new com.bytedance.ies.bullet.service.sdk.param.UrlParam     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = "url"
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L41
            java.lang.Object r0 = r1.getValue()     // Catch: java.lang.Throwable -> L41
            android.net.Uri r0 = (android.net.Uri) r0     // Catch: java.lang.Throwable -> L41
            if (r0 == 0) goto L37
            r3 = r0
        L37:
            X.0hsD r0 = new X.0hsD     // Catch: java.lang.Throwable -> L41
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = r0.LIZIZ()     // Catch: java.lang.Throwable -> L41
            return r0
        L41:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.cu.ut.cub"
            java.lang.String r2 = "gecodcak"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r1 == 0) goto L6f
            X.C1533980pub.LJFF()
            X.0puZ r0 = X.C1533960puZ.LIZ
            r0.LJ()
            X.0pud r0 = X.C1533980pub.LIZLLL()
            r0.getApmService()
            X.0pDf r0 = X.C1507360pDf.LIZ
            r0.LIZ(r1)
            return r5
        L6f:
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GFA.LIZJ(java.lang.String):java.lang.String");
    }

    public static String LJII(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (z) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(lynxSchema)");
            return LJI(new CubeInternalSchemaModel(uri, str, 0L));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.ut.cub", "glyscki", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C2333271GEw.LIZJ("getLynxSchemaKeyInfo failed", thM1869exceptionOrNullimpl);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (String) obj;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r6) {
        /*
            r3 = 0
            if (r6 == 0) goto Le
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)
            if (r0 != 0) goto Le
            r0 = 0
        La:
            r5 = 0
            if (r0 == 0) goto L10
            return r5
        Le:
            r0 = 1
            goto La
        L10:
            android.net.Uri r1 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L55
            java.lang.String r0 = "prefetch_lynx_version"
            java.lang.String r0 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L29
            java.lang.Long r2 = kotlin.text.StringsKt.toLongOrNull(r0)     // Catch: java.lang.Throwable -> L55
        L20:
            java.lang.String r0 = "channel"
            java.lang.String r1 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L55
            if (r2 == 0) goto L50
            goto L2b
        L29:
            r2 = r5
            goto L20
        L2b:
            if (r1 == 0) goto L33
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L55
            if (r0 != 0) goto L34
        L33:
            r3 = 1
        L34:
            if (r3 != 0) goto L50
            X.0puE r0 = X.C1533980pub.LJ()     // Catch: java.lang.Throwable -> L55
            if (r0 == 0) goto L4b
            X.0puJ r0 = (X.C1533800puJ) r0     // Catch: java.lang.Throwable -> L55
            long r3 = r0.LIZIZ(r1)     // Catch: java.lang.Throwable -> L55
        L42:
            long r1 = r2.longValue()     // Catch: java.lang.Throwable -> L55
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L50
            goto L4e
        L4b:
            r3 = -1
            goto L42
        L4e:
            r2 = r6
            goto L51
        L50:
            r2 = r5
        L51:
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L55
            goto L68
        L55:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.cu.ut.cub"
            java.lang.String r2 = "chsc"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L68:
            java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r2)
            if (r1 == 0) goto L77
            java.lang.String r0 = "checkSchema failed lynxSchema:"
            java.lang.String r0 = O.O.C(r0, r6)
            X.C2333271GEw.LIZJ(r0, r1)
        L77:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 != 0) goto L7e
            r5 = r2
        L7e:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GFA.LIZIZ(java.lang.String):java.lang.String");
    }

    public static String LJI(CubeInternalSchemaModel cubeInternalSchemaModel) {
        Object obj;
        Uri uri;
        String queryParameter;
        LoaderUtil loaderUtil;
        String schema;
        Object obj2 = null;
        if (cubeInternalSchemaModel == null) {
            return null;
        }
        try {
            uri = cubeInternalSchemaModel.schemaUri;
            queryParameter = uri.getQueryParameter("cache_key");
            loaderUtil = LoaderUtil.INSTANCE;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.ut.cub", "glyscki", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (loaderUtil.isNotNullOrEmpty(queryParameter)) {
            Result.m1866constructorimpl(queryParameter);
            obj = queryParameter;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
            if (thM1869exceptionOrNullimpl != null) {
                C2333271GEw.LIZJ("getLynxSchemaKeyInfo failed lynxSchema:" + cubeInternalSchemaModel.schemaUri, thM1869exceptionOrNullimpl);
            }
            if (!Result.m1872isFailureimpl(obj)) {
                obj2 = obj;
            }
            return (String) obj2;
        }
        String lynxBundle = cubeInternalSchemaModel.getLynxBundle();
        String lynxChannel = cubeInternalSchemaModel.getLynxChannel();
        if (loaderUtil.isNotNullOrEmpty(lynxBundle) && loaderUtil.isNotNullOrEmpty(lynxChannel)) {
            schema = lynxBundle + '|' + lynxChannel;
        } else {
            schema = cubeInternalSchemaModel.getSchema();
        }
        Iterator<ICubeCustomizeInterceptor> it = LIZIZ.iterator();
        while (it.hasNext()) {
            String strAppendCacheUniqueKey = it.next().appendCacheUniqueKey(cubeInternalSchemaModel, uri);
            if (strAppendCacheUniqueKey != null) {
                schema = schema + strAppendCacheUniqueKey;
            }
        }
        return schema;
    }

    public static boolean LJIIJ(CubeSchemaData cubeSchemaData) {
        if (cubeSchemaData == null) {
            return true;
        }
        String enterFrom = cubeSchemaData.getEnterFrom();
        if (enterFrom != null && !StringsKt__StringsKt.isBlank(enterFrom)) {
            return false;
        }
        String scene = cubeSchemaData.getScene();
        if ((scene != null && !StringsKt__StringsKt.isBlank(scene)) || cubeSchemaData.getRenderTemplateInMain() != null || cubeSchemaData.getReadResInMain() != null) {
            return false;
        }
        String group = cubeSchemaData.getGroup();
        if ((group == null || StringsKt__StringsKt.isBlank(group)) && cubeSchemaData.getDisableJsCtxShare() == null && cubeSchemaData.getEnableCanvas() == null && cubeSchemaData.getEnableCanvasOptimize() == null && cubeSchemaData.getEnableDynamicV8() == null && cubeSchemaData.getLynxPresetWidth() == null && cubeSchemaData.getLynxPresetHeight() == null && cubeSchemaData.getLynxPresetWidthSpecMode() == null && cubeSchemaData.getLynxPresetHeightSpecMode() == null && cubeSchemaData.getPresetSafePoint() == null && cubeSchemaData.getThreadStrategy() == null && cubeSchemaData.getEnableVsyncAlignedMessageLoop() == null && cubeSchemaData.getEnablePreFetchImage() == null && cubeSchemaData.getEnableFontScale() == null && cubeSchemaData.getEnableJsGroupThread() == null) {
            return true;
        }
        return false;
    }

    public static CubeSchemaData LJIIL(String str) {
        boolean z;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        Object objCreateFailure7;
        Object objCreateFailure8;
        Integer intOrNull;
        Object objCreateFailure9;
        Integer intOrNull2;
        Object objCreateFailure10;
        Integer intOrNull3;
        Object objCreateFailure11;
        Integer intOrNull4;
        Object objCreateFailure12;
        Object objCreateFailure13;
        Integer intOrNull5;
        Object objCreateFailure14;
        Object objCreateFailure15;
        Object objCreateFailure16;
        Object objCreateFailure17;
        Object objCreateFailure18;
        Object objCreateFailure19;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        Object obj = null;
        if (z) {
            return null;
        }
        Uri uri = Uri.parse(str);
        CubeSchemaData cubeSchemaData = new CubeSchemaData();
        cubeSchemaData.setOriginUrl(str);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            objCreateFailure = uri.getQueryParameter("enter_from");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter enter_from failure", thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        cubeSchemaData.setEnterFrom((String) objCreateFailure);
        try {
            objCreateFailure2 = uri.getQueryParameter(Scene.SCENE_SERVICE);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter scene failure", thM1869exceptionOrNullimpl2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        cubeSchemaData.setScene((String) objCreateFailure2);
        try {
            objCreateFailure3 = uri.getQueryParameter("render_temp_in_main");
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
        if (thM1869exceptionOrNullimpl3 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter render_temp_in_main failure", thM1869exceptionOrNullimpl3);
        }
        if (Result.m1872isFailureimpl(objCreateFailure3)) {
            objCreateFailure3 = null;
        }
        cubeSchemaData.setRenderTemplateInMain(C1504030p8I.LIZJ((String) objCreateFailure3));
        try {
            objCreateFailure4 = uri.getQueryParameter("read_res_info_in_main");
            Result.m1866constructorimpl(objCreateFailure4);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure4 = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure4);
        }
        Throwable thM1869exceptionOrNullimpl4 = Result.m1869exceptionOrNullimpl(objCreateFailure4);
        if (thM1869exceptionOrNullimpl4 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter read_res_info_in_main failure", thM1869exceptionOrNullimpl4);
        }
        if (Result.m1872isFailureimpl(objCreateFailure4)) {
            objCreateFailure4 = null;
        }
        cubeSchemaData.setReadResInMain(C1504030p8I.LIZJ((String) objCreateFailure4));
        try {
            objCreateFailure5 = uri.getQueryParameter("enable_canvas");
            Result.m1866constructorimpl(objCreateFailure5);
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure5 = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure5);
        }
        Throwable thM1869exceptionOrNullimpl5 = Result.m1869exceptionOrNullimpl(objCreateFailure5);
        if (thM1869exceptionOrNullimpl5 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter enable_canvas failure", thM1869exceptionOrNullimpl5);
        }
        if (Result.m1872isFailureimpl(objCreateFailure5)) {
            objCreateFailure5 = null;
        }
        cubeSchemaData.setEnableCanvas(C1504030p8I.LIZJ((String) objCreateFailure5));
        try {
            objCreateFailure6 = uri.getQueryParameter("enable_canvas_optimize");
            Result.m1866constructorimpl(objCreateFailure6);
        } catch (Throwable th6) {
            CatcherTrace.reportThrowable(th6, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure6 = ResultKt.createFailure(th6);
            Result.m1866constructorimpl(objCreateFailure6);
        }
        Throwable thM1869exceptionOrNullimpl6 = Result.m1869exceptionOrNullimpl(objCreateFailure6);
        if (thM1869exceptionOrNullimpl6 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter enable_canvas_optimize failure", thM1869exceptionOrNullimpl6);
        }
        if (Result.m1872isFailureimpl(objCreateFailure6)) {
            objCreateFailure6 = null;
        }
        cubeSchemaData.setEnableCanvasOptimize(C1504030p8I.LIZJ((String) objCreateFailure6));
        try {
            objCreateFailure7 = uri.getQueryParameter("enable_dynamic_v8");
            Result.m1866constructorimpl(objCreateFailure7);
        } catch (Throwable th7) {
            CatcherTrace.reportThrowable(th7, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure7 = ResultKt.createFailure(th7);
            Result.m1866constructorimpl(objCreateFailure7);
        }
        Throwable thM1869exceptionOrNullimpl7 = Result.m1869exceptionOrNullimpl(objCreateFailure7);
        if (thM1869exceptionOrNullimpl7 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter enable_dynamic_v8 failure", thM1869exceptionOrNullimpl7);
        }
        if (Result.m1872isFailureimpl(objCreateFailure7)) {
            objCreateFailure7 = null;
        }
        cubeSchemaData.setEnableDynamicV8(C1504030p8I.LIZJ((String) objCreateFailure7));
        try {
            objCreateFailure8 = uri.getQueryParameter("lynx_preset_width_mode");
            Result.m1866constructorimpl(objCreateFailure8);
        } catch (Throwable th8) {
            CatcherTrace.reportThrowable(th8, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure8 = ResultKt.createFailure(th8);
            Result.m1866constructorimpl(objCreateFailure8);
        }
        Throwable thM1869exceptionOrNullimpl8 = Result.m1869exceptionOrNullimpl(objCreateFailure8);
        if (thM1869exceptionOrNullimpl8 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter lynx_preset_width_mode failure", thM1869exceptionOrNullimpl8);
        }
        if (Result.m1872isFailureimpl(objCreateFailure8)) {
            objCreateFailure8 = null;
        }
        String str2 = (String) objCreateFailure8;
        if (str2 != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2);
        } else {
            intOrNull = null;
        }
        cubeSchemaData.setLynxPresetWidthSpecMode(intOrNull);
        try {
            objCreateFailure9 = uri.getQueryParameter("lynx_preset_width");
            Result.m1866constructorimpl(objCreateFailure9);
        } catch (Throwable th9) {
            CatcherTrace.reportThrowable(th9, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure9 = ResultKt.createFailure(th9);
            Result.m1866constructorimpl(objCreateFailure9);
        }
        Throwable thM1869exceptionOrNullimpl9 = Result.m1869exceptionOrNullimpl(objCreateFailure9);
        if (thM1869exceptionOrNullimpl9 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter lynx_preset_width failure", thM1869exceptionOrNullimpl9);
        }
        if (Result.m1872isFailureimpl(objCreateFailure9)) {
            objCreateFailure9 = null;
        }
        String str3 = (String) objCreateFailure9;
        if (str3 != null) {
            intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str3);
        } else {
            intOrNull2 = null;
        }
        cubeSchemaData.setLynxPresetWidth(intOrNull2);
        try {
            objCreateFailure10 = uri.getQueryParameter("lynx_preset_height_mode");
            Result.m1866constructorimpl(objCreateFailure10);
        } catch (Throwable th10) {
            CatcherTrace.reportThrowable(th10, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure10 = ResultKt.createFailure(th10);
            Result.m1866constructorimpl(objCreateFailure10);
        }
        Throwable thM1869exceptionOrNullimpl10 = Result.m1869exceptionOrNullimpl(objCreateFailure10);
        if (thM1869exceptionOrNullimpl10 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter lynx_preset_height_mode failure", thM1869exceptionOrNullimpl10);
        }
        if (Result.m1872isFailureimpl(objCreateFailure10)) {
            objCreateFailure10 = null;
        }
        String str4 = (String) objCreateFailure10;
        if (str4 != null) {
            intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str4);
        } else {
            intOrNull3 = null;
        }
        cubeSchemaData.setLynxPresetHeightSpecMode(intOrNull3);
        try {
            objCreateFailure11 = uri.getQueryParameter("lynx_preset_height");
            Result.m1866constructorimpl(objCreateFailure11);
        } catch (Throwable th11) {
            CatcherTrace.reportThrowable(th11, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure11 = ResultKt.createFailure(th11);
            Result.m1866constructorimpl(objCreateFailure11);
        }
        Throwable thM1869exceptionOrNullimpl11 = Result.m1869exceptionOrNullimpl(objCreateFailure11);
        if (thM1869exceptionOrNullimpl11 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter lynx_preset_height failure", thM1869exceptionOrNullimpl11);
        }
        if (Result.m1872isFailureimpl(objCreateFailure11)) {
            objCreateFailure11 = null;
        }
        String str5 = (String) objCreateFailure11;
        if (str5 != null) {
            intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(str5);
        } else {
            intOrNull4 = null;
        }
        cubeSchemaData.setLynxPresetHeight(intOrNull4);
        try {
            objCreateFailure12 = uri.getQueryParameter("preset_safe_point");
            Result.m1866constructorimpl(objCreateFailure12);
        } catch (Throwable th12) {
            CatcherTrace.reportThrowable(th12, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure12 = ResultKt.createFailure(th12);
            Result.m1866constructorimpl(objCreateFailure12);
        }
        Throwable thM1869exceptionOrNullimpl12 = Result.m1869exceptionOrNullimpl(objCreateFailure12);
        if (thM1869exceptionOrNullimpl12 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter preset_safe_point failure", thM1869exceptionOrNullimpl12);
        }
        if (Result.m1872isFailureimpl(objCreateFailure12)) {
            objCreateFailure12 = null;
        }
        cubeSchemaData.setPresetSafePoint(C1504030p8I.LIZJ((String) objCreateFailure12));
        try {
            objCreateFailure13 = uri.getQueryParameter("thread_strategy");
            Result.m1866constructorimpl(objCreateFailure13);
        } catch (Throwable th13) {
            CatcherTrace.reportThrowable(th13, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure13 = ResultKt.createFailure(th13);
            Result.m1866constructorimpl(objCreateFailure13);
        }
        Throwable thM1869exceptionOrNullimpl13 = Result.m1869exceptionOrNullimpl(objCreateFailure13);
        if (thM1869exceptionOrNullimpl13 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter thread_strategy failure", thM1869exceptionOrNullimpl13);
        }
        if (Result.m1872isFailureimpl(objCreateFailure13)) {
            objCreateFailure13 = null;
        }
        String str6 = (String) objCreateFailure13;
        if (str6 != null) {
            intOrNull5 = StringsKt__StringNumberConversionsKt.toIntOrNull(str6);
        } else {
            intOrNull5 = null;
        }
        cubeSchemaData.setThreadStrategy(intOrNull5);
        try {
            if (Intrinsics.areEqual(uri.getQueryParameter("enable_multi_js_group"), ProfileManager.VERSION)) {
                String queryParameter = uri.getQueryParameter("channel");
                String queryParameter2 = uri.getQueryParameter("bundle");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(queryParameter);
                sb.append(queryParameter2);
                objCreateFailure14 = StringBuilderCache.release(sb);
            } else {
                objCreateFailure14 = uri.getQueryParameter("group");
            }
            Result.m1866constructorimpl(objCreateFailure14);
        } catch (Throwable th14) {
            CatcherTrace.reportThrowable(th14, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure14 = ResultKt.createFailure(th14);
            Result.m1866constructorimpl(objCreateFailure14);
        }
        Throwable thM1869exceptionOrNullimpl14 = Result.m1869exceptionOrNullimpl(objCreateFailure14);
        if (thM1869exceptionOrNullimpl14 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter group failure", thM1869exceptionOrNullimpl14);
        }
        if (Result.m1872isFailureimpl(objCreateFailure14)) {
            objCreateFailure14 = null;
        }
        cubeSchemaData.setGroup((String) objCreateFailure14);
        try {
            objCreateFailure15 = uri.getQueryParameter("disable_js_ctx_share");
            Result.m1866constructorimpl(objCreateFailure15);
        } catch (Throwable th15) {
            CatcherTrace.reportThrowable(th15, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure15 = ResultKt.createFailure(th15);
            Result.m1866constructorimpl(objCreateFailure15);
        }
        Throwable thM1869exceptionOrNullimpl15 = Result.m1869exceptionOrNullimpl(objCreateFailure15);
        if (thM1869exceptionOrNullimpl15 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter disable_js_ctx_share failure", thM1869exceptionOrNullimpl15);
        }
        if (Result.m1872isFailureimpl(objCreateFailure15)) {
            objCreateFailure15 = null;
        }
        cubeSchemaData.setDisableJsCtxShare(C1504030p8I.LIZJ((String) objCreateFailure15));
        try {
            objCreateFailure16 = uri.getQueryParameter("enable_vsync_aligned_message_loop");
            Result.m1866constructorimpl(objCreateFailure16);
        } catch (Throwable th16) {
            CatcherTrace.reportThrowable(th16, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure16 = ResultKt.createFailure(th16);
            Result.m1866constructorimpl(objCreateFailure16);
        }
        Throwable thM1869exceptionOrNullimpl16 = Result.m1869exceptionOrNullimpl(objCreateFailure16);
        if (thM1869exceptionOrNullimpl16 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter enable_vsync_aligned_message_loop failure", thM1869exceptionOrNullimpl16);
        }
        if (Result.m1872isFailureimpl(objCreateFailure16)) {
            objCreateFailure16 = null;
        }
        cubeSchemaData.setEnableVsyncAlignedMessageLoop(C1504030p8I.LIZJ((String) objCreateFailure16));
        try {
            objCreateFailure17 = uri.getQueryParameter("enable_prefetch_image");
            Result.m1866constructorimpl(objCreateFailure17);
        } catch (Throwable th17) {
            CatcherTrace.reportThrowable(th17, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure17 = ResultKt.createFailure(th17);
            Result.m1866constructorimpl(objCreateFailure17);
        }
        Throwable thM1869exceptionOrNullimpl17 = Result.m1869exceptionOrNullimpl(objCreateFailure17);
        if (thM1869exceptionOrNullimpl17 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter enable_prefetch_image failure", thM1869exceptionOrNullimpl17);
        }
        if (Result.m1872isFailureimpl(objCreateFailure17)) {
            objCreateFailure17 = null;
        }
        cubeSchemaData.setEnablePreFetchImage(C1504030p8I.LIZJ((String) objCreateFailure17));
        try {
            String queryParameter3 = uri.getQueryParameter("enable_font_scale");
            if (queryParameter3 != null) {
                new BooleanParam(null);
                objCreateFailure18 = BooleanParam.LIZ(queryParameter3);
            } else {
                objCreateFailure18 = null;
            }
            Result.m1866constructorimpl(objCreateFailure18);
        } catch (Throwable th18) {
            CatcherTrace.reportThrowable(th18, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure18 = ResultKt.createFailure(th18);
            Result.m1866constructorimpl(objCreateFailure18);
        }
        Throwable thM1869exceptionOrNullimpl18 = Result.m1869exceptionOrNullimpl(objCreateFailure18);
        if (thM1869exceptionOrNullimpl18 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter enable_font_scale failure", thM1869exceptionOrNullimpl18);
        }
        if (Result.m1872isFailureimpl(objCreateFailure18)) {
            objCreateFailure18 = null;
        }
        cubeSchemaData.setEnableFontScale((Boolean) objCreateFailure18);
        try {
            objCreateFailure19 = uri.getQueryParameter("enable_js_group_thread");
            Result.m1866constructorimpl(objCreateFailure19);
        } catch (Throwable th19) {
            CatcherTrace.reportThrowable(th19, "c.b.lo.cu.ut.cub", "parseSchemaConfig$cube_saas_release", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure19 = ResultKt.createFailure(th19);
            Result.m1866constructorimpl(objCreateFailure19);
        }
        Throwable thM1869exceptionOrNullimpl19 = Result.m1869exceptionOrNullimpl(objCreateFailure19);
        if (thM1869exceptionOrNullimpl19 != null) {
            C2333271GEw.LIZJ("parseSchemaData get parameter enable_js_group_thread failure", thM1869exceptionOrNullimpl19);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure19)) {
            obj = objCreateFailure19;
        }
        cubeSchemaData.setEnableJsGroupThread(C1504030p8I.LIZJ((String) obj));
        cubeSchemaData.setParseDuration(SystemClock.elapsedRealtime() - jElapsedRealtime);
        return cubeSchemaData;
    }

    public static CubeInternalSchemaModel LIZ(CubeInternalSchemaModel schemaModel, Function1 operator) {
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        Intrinsics.checkNotNullParameter(operator, "operator");
        String str = (String) operator.invoke(schemaModel.getSchema());
        if (Intrinsics.areEqual(str, schemaModel.getSchema())) {
            return schemaModel;
        }
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(newSchema)");
        return new CubeInternalSchemaModel(uri, schemaModel.originSchema, schemaModel.schemaCost);
    }

    public static CubeInternalSchemaModel LIZLLL(long j, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uriInterceptSchema = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uriInterceptSchema, "parse(schema)");
        Iterator<ICubeCustomizeInterceptor> it = LIZIZ.iterator();
        while (it.hasNext()) {
            uriInterceptSchema = it.next().interceptSchema(uriInterceptSchema);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema:");
        sb.append(schema);
        sb.append(",newSchemaUri:");
        sb.append(uriInterceptSchema);
        C2333271GEw.LIZ(StringBuilderCache.release(sb));
        return new CubeInternalSchemaModel(uriInterceptSchema, schema, System.currentTimeMillis() - j);
    }

    public static String LJIIIIZZ(String str, boolean z) {
        boolean z2;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            return "";
        }
        try {
            String queryParameter = Uri.parse(str).getQueryParameter("surl");
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(queryParameter)) {
                Uri surlParse = Uri.parse(queryParameter);
                if (z) {
                    Intrinsics.checkNotNullExpressionValue(surlParse, "surlParse");
                    return ExtKt.removeQuery(surlParse);
                }
                return String.valueOf(queryParameter);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.cu.ut.cub", "glysur2", "java/lang/Exception", ProfileManager.VERSION);
            C2333271GEw.LIZJ(O.C("getLynxSurl failed lynxSchema:", str), e);
        }
        return "";
    }

    public static JSONObject LJIIIZ(CubeInternalSchemaModel schemaModel, CubeConfig cubeConfig) {
        Unit unit;
        Intrinsics.checkNotNullParameter(schemaModel, "schemaModel");
        JSONObject jSONObject = new JSONObject();
        Uri uri = schemaModel.schemaUri;
        try {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null) {
                for (String str : queryParameterNames) {
                    try {
                        Result.m1866constructorimpl(jSONObject.put(str, uri.getQueryParameter(str)));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.cu.ut.cub", "gqitejson", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.lo.cu.ut.cub", "gqitejson", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        if (cubeConfig != null) {
            try {
                LIZ.getClass();
                Float fLJFF = LJFF(cubeConfig);
                if (fLJFF == null && !Intrinsics.areEqual(cubeConfig.getLynxInitConfig().getFontScaleEnable(), Boolean.FALSE)) {
                    fLJFF = cubeConfig.getLynxInitConfig().getFontScale();
                }
                if (fLJFF != null) {
                    jSONObject.put("font_scale", fLJFF.toString());
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
                return jSONObject;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.lo.cu.ut.cub", "gqitejson", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
            }
        }
        return jSONObject;
    }

    public static CubeConfig LJIIJJI(CubeSchemaData cubeSchemaData, CubeConfig old) throws JSONException {
        boolean shareGroup;
        boolean enableCanvas;
        boolean enableCanvasOptimize;
        boolean enableDynamicV8;
        int widthSize;
        int widthSpecMode;
        int heightSize;
        int heightSpecMode;
        boolean presetSafePoint;
        int threadStrategy;
        boolean enableVsyncAlignedMessageLoop;
        boolean enableJsGroupThread;
        boolean readResOnMainThread;
        boolean renderTemplateOnMainThread;
        boolean enablePreFetchImage;
        Integer numLJIILIIL;
        Integer numLJIILIIL2;
        Intrinsics.checkNotNullParameter(old, "old");
        if (cubeSchemaData == null || LJIIJ(cubeSchemaData)) {
            return old;
        }
        String scene = cubeSchemaData.getScene();
        if (scene == null) {
            scene = old.getScene();
        }
        CubeInitConfig cubeInitConfig = old.getCubeInitConfig();
        String enterFrom = cubeSchemaData.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = old.getCubeInitConfig().getEnterFrom();
        }
        CubeInitConfig cubeInitConfigCopy = cubeInitConfig.copy(enterFrom, cubeInitConfig.identifierId);
        LynxInitConfig lynxInitConfig = old.getLynxInitConfig();
        Boolean enableFontScale = cubeSchemaData.getEnableFontScale();
        if (enableFontScale == null) {
            enableFontScale = old.getLynxInitConfig().getFontScaleEnable();
        }
        String group = cubeSchemaData.getGroup();
        if (group == null) {
            group = old.getLynxInitConfig().getGroupName();
        }
        Boolean disableJsCtxShare = cubeSchemaData.getDisableJsCtxShare();
        if (disableJsCtxShare != null) {
            if (!disableJsCtxShare.booleanValue()) {
                shareGroup = true;
            } else {
                shareGroup = false;
            }
        } else {
            shareGroup = old.getLynxInitConfig().getShareGroup();
        }
        Boolean enableCanvas2 = cubeSchemaData.getEnableCanvas();
        if (enableCanvas2 != null) {
            enableCanvas = enableCanvas2.booleanValue();
        } else {
            enableCanvas = old.getLynxInitConfig().getEnableCanvas();
        }
        Boolean enableCanvasOptimize2 = cubeSchemaData.getEnableCanvasOptimize();
        if (enableCanvasOptimize2 != null) {
            enableCanvasOptimize = enableCanvasOptimize2.booleanValue();
        } else {
            enableCanvasOptimize = old.getLynxInitConfig().getEnableCanvasOptimize();
        }
        Boolean enableDynamicV82 = cubeSchemaData.getEnableDynamicV8();
        if (enableDynamicV82 != null) {
            enableDynamicV8 = enableDynamicV82.booleanValue();
        } else {
            enableDynamicV8 = old.getLynxInitConfig().getEnableDynamicV8();
        }
        Integer lynxPresetWidth = cubeSchemaData.getLynxPresetWidth();
        if (lynxPresetWidth != null) {
            widthSize = lynxPresetWidth.intValue();
        } else {
            widthSize = old.getLynxInitConfig().getWidthSize();
        }
        Integer lynxPresetWidthSpecMode = cubeSchemaData.getLynxPresetWidthSpecMode();
        if (lynxPresetWidthSpecMode != null && (numLJIILIIL2 = LJIILIIL(lynxPresetWidthSpecMode.intValue())) != null) {
            widthSpecMode = numLJIILIIL2.intValue();
        } else {
            widthSpecMode = old.getLynxInitConfig().getWidthSpecMode();
        }
        Integer lynxPresetHeight = cubeSchemaData.getLynxPresetHeight();
        if (lynxPresetHeight != null) {
            heightSize = lynxPresetHeight.intValue();
        } else {
            heightSize = old.getLynxInitConfig().getHeightSize();
        }
        Integer lynxPresetHeightSpecMode = cubeSchemaData.getLynxPresetHeightSpecMode();
        if (lynxPresetHeightSpecMode != null && (numLJIILIIL = LJIILIIL(lynxPresetHeightSpecMode.intValue())) != null) {
            heightSpecMode = numLJIILIIL.intValue();
        } else {
            heightSpecMode = old.getLynxInitConfig().getHeightSpecMode();
        }
        Boolean presetSafePoint2 = cubeSchemaData.getPresetSafePoint();
        if (presetSafePoint2 != null) {
            presetSafePoint = presetSafePoint2.booleanValue();
        } else {
            presetSafePoint = old.getLynxInitConfig().getPresetSafePoint();
        }
        Integer threadStrategy2 = cubeSchemaData.getThreadStrategy();
        if (threadStrategy2 != null) {
            threadStrategy = threadStrategy2.intValue();
        } else {
            threadStrategy = old.getLynxInitConfig().getThreadStrategy();
        }
        Boolean enableVsyncAlignedMessageLoop2 = cubeSchemaData.getEnableVsyncAlignedMessageLoop();
        if (enableVsyncAlignedMessageLoop2 != null) {
            enableVsyncAlignedMessageLoop = enableVsyncAlignedMessageLoop2.booleanValue();
        } else {
            enableVsyncAlignedMessageLoop = old.getLynxInitConfig().getEnableVsyncAlignedMessageLoop();
        }
        Boolean enableJsGroupThread2 = cubeSchemaData.getEnableJsGroupThread();
        if (enableJsGroupThread2 != null) {
            enableJsGroupThread = enableJsGroupThread2.booleanValue();
        } else {
            enableJsGroupThread = old.getLynxInitConfig().getEnableJsGroupThread();
        }
        LynxInitConfig lynxInitConfigCopy = lynxInitConfig.copy(lynxInitConfig.fontScale, enableFontScale, lynxInitConfig.mobileAdapterScale, lynxInitConfig.mobileAdapterScaleEnable, lynxInitConfig.enableSyncFlush, enableJsGroupThread, group, shareGroup, enableCanvas, lynxInitConfig.jsPaths, enableDynamicV8, enableCanvasOptimize, widthSize, widthSpecMode, heightSize, heightSpecMode, lynxInitConfig.codeCacheSourceUrl, presetSafePoint, threadStrategy, lynxInitConfig.enableMultiAsyncThread, lynxInitConfig.lynxModuleMap, enableVsyncAlignedMessageLoop, lynxInitConfig.enableUIFlush);
        LynxLoadConfig lynxLoadConfig = old.getLynxLoadConfig();
        Boolean readResInMain = cubeSchemaData.getReadResInMain();
        if (readResInMain != null) {
            readResOnMainThread = readResInMain.booleanValue();
        } else {
            readResOnMainThread = old.getLynxLoadConfig().getReadResOnMainThread();
        }
        Boolean renderTemplateInMain = cubeSchemaData.getRenderTemplateInMain();
        if (renderTemplateInMain != null) {
            renderTemplateOnMainThread = renderTemplateInMain.booleanValue();
        } else {
            renderTemplateOnMainThread = old.getLynxLoadConfig().getRenderTemplateOnMainThread();
        }
        Boolean enablePreFetchImage2 = cubeSchemaData.getEnablePreFetchImage();
        if (enablePreFetchImage2 != null) {
            enablePreFetchImage = enablePreFetchImage2.booleanValue();
        } else {
            enablePreFetchImage = old.getLynxLoadConfig().getEnablePreFetchImage();
        }
        CubeConfig cubeConfigCopy = old.copy(old.activity, scene, cubeInitConfigCopy, lynxInitConfigCopy, lynxLoadConfig.copy(readResOnMainThread, renderTemplateOnMainThread, lynxLoadConfig.initData, lynxLoadConfig.customGlobalProps, lynxLoadConfig.monitorContext, enablePreFetchImage, lynxLoadConfig.enableAsyncRequestImage));
        LIZ.getClass();
        String originUrl = cubeSchemaData.getOriginUrl();
        String enterFrom2 = cubeSchemaData.getEnterFrom();
        if (enterFrom2 == null) {
            enterFrom2 = old.getCubeInitConfig().getEnterFrom();
        }
        JSONObject jSONObject = new JSONObject();
        String scene2 = cubeSchemaData.getScene();
        if (scene2 == null) {
            scene2 = old.getScene();
        }
        jSONObject.put("cube_key", scene2);
        jSONObject.put("current_thread", C1504030p8I.LIZ());
        Boolean enableCanvas3 = cubeSchemaData.getEnableCanvas();
        if (enableCanvas3 != null) {
            jSONObject.put("enable_canvas", C1504030p8I.LIZLLL(Boolean.valueOf(enableCanvas3.booleanValue())));
        }
        Boolean enableCanvasOptimize3 = cubeSchemaData.getEnableCanvasOptimize();
        if (enableCanvasOptimize3 != null) {
            jSONObject.put("enable_canvas_optimize", C1504030p8I.LIZLLL(Boolean.valueOf(enableCanvasOptimize3.booleanValue())));
        }
        Boolean enableDynamicV83 = cubeSchemaData.getEnableDynamicV8();
        if (enableDynamicV83 != null) {
            jSONObject.put("enable_dynamic_v8", C1504030p8I.LIZLLL(Boolean.valueOf(enableDynamicV83.booleanValue())));
        }
        Integer lynxPresetWidth2 = cubeSchemaData.getLynxPresetWidth();
        if (lynxPresetWidth2 != null) {
            jSONObject.put("preset_width", String.valueOf(lynxPresetWidth2.intValue()));
        }
        Integer lynxPresetHeight2 = cubeSchemaData.getLynxPresetHeight();
        if (lynxPresetHeight2 != null) {
            jSONObject.put("preset_height", String.valueOf(lynxPresetHeight2.intValue()));
        }
        Integer lynxPresetWidthSpecMode2 = cubeSchemaData.getLynxPresetWidthSpecMode();
        if (lynxPresetWidthSpecMode2 != null) {
            jSONObject.put("preset_width_spec", String.valueOf(lynxPresetWidthSpecMode2.intValue()));
        }
        Integer lynxPresetHeightSpecMode2 = cubeSchemaData.getLynxPresetHeightSpecMode();
        if (lynxPresetHeightSpecMode2 != null) {
            jSONObject.put("preset_height_spec", String.valueOf(lynxPresetHeightSpecMode2.intValue()));
        }
        Boolean presetSafePoint3 = cubeSchemaData.getPresetSafePoint();
        if (presetSafePoint3 != null) {
            jSONObject.put("preset_safe_point", C1504030p8I.LIZLLL(Boolean.valueOf(presetSafePoint3.booleanValue())));
        }
        Integer threadStrategy3 = cubeSchemaData.getThreadStrategy();
        if (threadStrategy3 != null) {
            jSONObject.put("thread_strategy", String.valueOf(threadStrategy3.intValue()));
        }
        String group2 = cubeSchemaData.getGroup();
        if (group2 != null) {
            jSONObject.put("group", group2);
        }
        Boolean disableJsCtxShare2 = cubeSchemaData.getDisableJsCtxShare();
        if (disableJsCtxShare2 != null) {
            jSONObject.put("disable_js_ctx_share", C1504030p8I.LIZLLL(Boolean.valueOf(disableJsCtxShare2.booleanValue())));
        }
        Boolean enableJsGroupThread3 = cubeSchemaData.getEnableJsGroupThread();
        if (enableJsGroupThread3 != null) {
            jSONObject.put("enable_js_group_thread", C1504030p8I.LIZLLL(Boolean.valueOf(enableJsGroupThread3.booleanValue())));
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("parse_schema_duration", cubeSchemaData.getParseDuration());
        PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, originUrl, jSONObject2, jSONObject, enterFrom2);
        poiLynxKitReportInfo.setEventName("cube_schema_data_apply");
        PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
        return cubeConfigCopy;
    }
}
