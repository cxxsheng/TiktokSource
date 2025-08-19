package X;

import android.content.Context;
import android.net.Uri;
import android.util.SparseArray;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.locallife.aweme.groupon.guesslike.lynx.GuessLikeLynxCard;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.exp.LifeMallPreloadCoverExp;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.experiment.NearbyLargeFontModeCompat;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c39, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001120c39 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.Map] */
    public static Uri LIZJ(Uri uri, String scene) {
        Uri uri2;
        Uri.Builder builderBuildUpon;
        boolean z;
        Uri uriBuild;
        LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Uri.Builder builderBuildUpon2 = uri.buildUpon();
        String str = "a_surl";
        String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "a_surl");
        String string = null;
        if (strSafeGetQueryParameter == null) {
            str = "surl";
            strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "surl");
            if (strSafeGetQueryParameter == null) {
                str = "url";
                strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "url");
                if (strSafeGetQueryParameter == null) {
                    str = null;
                    strSafeGetQueryParameter = null;
                }
            }
        }
        if (strSafeGetQueryParameter != null) {
            uri2 = Uri.parse(strSafeGetQueryParameter);
        } else {
            uri2 = null;
        }
        if (uri2 != null) {
            builderBuildUpon = uri2.buildUpon();
        } else {
            builderBuildUpon = null;
        }
        Pair pair = new Pair("saas_scene", scene);
        Intrinsics.checkNotNull(builderBuildUpon2);
        LIZ(uri, pair, builderBuildUpon2, uri2, builderBuildUpon);
        C424301eA c424301eA = new C424301eA(scene);
        ?? EmptyMap = c424301eA.LIZIZ;
        if (EmptyMap != 0) {
            Intrinsics.checkNotNull(EmptyMap);
        } else {
            Map<String, Object> map = c424301eA.LIZ;
            if (map != null) {
                EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                Iterator it = map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    EmptyMap.put(entry.getKey(), entry.getValue().toString());
                }
            } else {
                EmptyMap = MapsKt__MapsKt.emptyMap();
            }
        }
        for (Map.Entry entry2 : EmptyMap.entrySet()) {
            LIZ(uri, new Pair(entry2.getKey(), entry2.getValue()), builderBuildUpon2, uri2, builderBuildUpon);
        }
        if (C1001080c35.LIZIZ(scene)) {
            LIZ(uri, new Pair("enable_image_set_custom_cache", ProfileManager.VERSION), builderBuildUpon2, uri2, builderBuildUpon);
        }
        if (C1001080c35.LIZ(scene)) {
            LIZ(uri, new Pair("enable_image_set_high_priority", ProfileManager.VERSION), builderBuildUpon2, uri2, builderBuildUpon);
        }
        C969100bDV<LifeMallPreloadCoverExp> c969100bDV = LifeMallPreloadCoverExp.LIZJ;
        LifeMallPreloadCoverExp lifeMallPreloadCoverExpLIZ2 = C973450bKW.LIZ(scene);
        if (lifeMallPreloadCoverExpLIZ2 != null && lifeMallPreloadCoverExpLIZ2.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (lifeMallPreloadCoverExpLIZ = C973450bKW.LIZ(scene)) != null) {
            try {
                objCreateFailure = GsonProvider.CC.get().getGson().toJson(lifeMallPreloadCoverExpLIZ.LIZIZ());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.exp1.lif15", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str2 = (String) objCreateFailure;
            if (str2 != null) {
                builderBuildUpon2.appendQueryParameter("image_memory_preload_config", str2);
            }
        }
        if (builderBuildUpon != null && (uriBuild = builderBuildUpon.build()) != null) {
            string = uriBuild.toString();
        }
        Uri uriBuild2 = builderBuildUpon2.build();
        if (str != null && C1009520cGh.LIZ(string)) {
            Intrinsics.checkNotNull(uriBuild2);
            Intrinsics.checkNotNull(string);
            uriBuild2 = C601502Gc.LIZIZ(uriBuild2, str, string);
        }
        if (NearbyLargeFontModeCompat.LIZ()) {
            float fLIZ = C831750WdG.LIZ();
            Intrinsics.checkNotNull(uriBuild2);
            uriBuild2 = C5798027t.LIZ(SchemaUtilsKt.removeQueryParameterSafely(uriBuild2, "font_scale"), MapsKt__MapsKt.mapOf(TuplesKt.to("font_scale", String.valueOf(fLIZ)), TuplesKt.to("enable_font_scale", ProfileManager.VERSION)));
        }
        Intrinsics.checkNotNull(uriBuild2);
        return uriBuild2;
    }

    public static C1001150c3C LIZIZ(Uri uri, String scene, Context context, boolean z) {
        C1001160c3D c1001160c3D;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(scene, "scene");
        AnnieX.INSTANCE.ensureLynxInitialized(context);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri);
        sb.append(scene);
        int iHashCode = StringBuilderCache.release(sb).hashCode();
        SparseArray<C1001160c3D> sparseArray = GuessLikeLynxCard.u;
        synchronized (sparseArray) {
            if (sparseArray.indexOfKey(iHashCode) >= 0) {
                c1001160c3D = sparseArray.get(iHashCode);
            } else {
                Uri uriLIZJ = LIZJ(uri, scene);
                c1001160c3D = new C1001160c3D(LynxViewBuilderParams.Companion.parseUri(uriLIZJ), uriLIZJ);
                sparseArray.put(iHashCode, c1001160c3D);
            }
        }
        LynxViewBuilderParams lynxViewBuilderParams = c1001160c3D.LIZ;
        Uri uri2 = c1001160c3D.LIZIZ;
        String queryParameter = uri2.getQueryParameter("bid");
        if (queryParameter == null) {
            queryParameter = "default_bid";
        }
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder(queryParameter, MapsKt__MapsKt.emptyMap(), lynxViewBuilderParams, false);
        if (z) {
            C1565560qjX.LIZIZ();
            z2 = true;
        } else {
            z2 = false;
        }
        AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uri2, z2, null, null, false, "Life_Guess_Like");
        return new C1001150c3C(AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelBuild), annieXLynxModelBuild, c1001160c3D.LIZIZ);
    }

    public static void LIZ(Uri uri, Pair pair, Uri.Builder builder, Uri uri2, Uri.Builder builder2) {
        if (uri.getQueryParameter((String) pair.getFirst()) == null) {
            builder.appendQueryParameter((String) pair.getFirst(), (String) pair.getSecond());
        }
        if (uri2 != null && uri2.getQueryParameter((String) pair.getFirst()) == null && builder2 != null) {
            builder2.appendQueryParameter(Uri.encode((String) pair.getFirst()), Uri.encode((String) pair.getSecond()));
        }
    }
}
