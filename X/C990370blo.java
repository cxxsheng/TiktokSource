package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.diamond.cache.model.CacheScene;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0blo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990370blo {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZ(Uri uri) {
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            HashMap<String, Integer> map = C400750Fgk.LJFF;
            if (map != null) {
                StringBuilder sb = new StringBuilder();
                String queryParameter = uri.getQueryParameter("channel");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                sb.append(queryParameter);
                sb.append('_');
                sb.append(uri.getQueryParameter("bundle"));
                String string = sb.toString();
                if (map.containsKey(string)) {
                    if (uri.getQueryParameter("thread_strategy") != null) {
                        Uri.Builder builderBuildUpon = uri.buildUpon();
                        builderBuildUpon.clearQuery();
                        Set<String> queryParameterNames = uri.getQueryParameterNames();
                        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                        for (String str : queryParameterNames) {
                            if (Intrinsics.areEqual(str, "thread_strategy")) {
                                builderBuildUpon.appendQueryParameter("thread_strategy", String.valueOf(map.get(string)));
                            } else {
                                Iterator<String> it = uri.getQueryParameters(str).iterator();
                                while (it.hasNext()) {
                                    builderBuildUpon.appendQueryParameter(str, it.next());
                                }
                            }
                        }
                        Uri uriBuild = builderBuildUpon.build();
                        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                        return uriBuild;
                    }
                    Uri.Builder builderBuildUpon2 = uri.buildUpon();
                    builderBuildUpon2.appendQueryParameter("thread_strategy", String.valueOf(map.get(string)));
                    Uri uriBuild2 = builderBuildUpon2.build();
                    Intrinsics.checkNotNullExpressionValue(uriBuild2, "build(...)");
                    return uriBuild2;
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return uri;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.fu.pre1.NearbyDiamondOptManager", "lynxUriOpt", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return uri;
        }
    }

    public static void LIZIZ(int i, Context context) {
        if (context != null && C400750Fgk.LIZIZ && i == C400750Fgk.LIZLLL) {
            Iterator<C990380blp> it = C400750Fgk.LJ.iterator();
            while (it.hasNext()) {
                C992270bos.LIZ(CacheScene.FULL, it.next(), context);
            }
        }
    }

    public static void LIZJ(int i, Context context) {
        if (context != null && C400750Fgk.LIZ && i == C400750Fgk.LIZJ) {
            Iterator<C990380blp> it = C400750Fgk.LJ.iterator();
            while (it.hasNext()) {
                String strLIZIZ = it.next().LIZIZ();
                if (strLIZIZ != null) {
                    PreloadV2.LIZ.getClass();
                    PreloadV2.LJFF(strLIZIZ, "");
                }
            }
        }
    }
}
