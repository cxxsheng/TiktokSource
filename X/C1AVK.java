package X;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterConfigCollection;
import com.bytedance.ies.hunter.model.Redirect;
import com.bytedance.ies.hunter.model.TargetPage;
import com.bytedance.ies.hunter.utils.HunterUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterBlackListTargetPage;
import com.bytedance.ies.ugc.aweme.hunter.settings.HunterInterceptorAb;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1AVK, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AVK {
    public static final C1AVK LIZ = new C1AVK();
    public static final HashMap<String, Uri> LIZIZ = new HashMap<>();

    @JvmStatic
    public static final boolean LIZJ(Uri uri) {
        try {
            LIZ.getClass();
            return LIZLLL(uri);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.hu.ba.hun17", "usehu", "java/lang/Throwable", ProfileManager.VERSION);
            if (uri != null) {
                Schedulers.io().scheduleDirect(new RunnableC1352130lBI(uri, "hunter full page router fail", th));
                return false;
            }
            return false;
        }
    }

    public static boolean LIZLLL(Uri uri) throws JSONException {
        Uri uriBuild;
        List<String> bundles;
        if (uri == null || !uri.isHierarchical()) {
            return false;
        }
        boolean zEquals = TextUtils.equals(uri.getHost(), "hunter_lynxview");
        boolean zEquals2 = TextUtils.equals(uri.getHost(), "hunter_popup");
        boolean zEquals3 = TextUtils.equals(uri.getHost(), "lynxview");
        boolean zEquals4 = TextUtils.equals(uri.getHost(), "lynxview_popup");
        String queryParameter = uri.getQueryParameter("channel");
        String str = "";
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("bundle");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        if (((Boolean) HunterInterceptorAb.LIZ.getValue()).booleanValue() && queryParameter.length() != 0 && queryParameter2.length() != 0) {
            HunterBlackListTargetPage[] hunterBlackListTargetPageArr = C3141013o.LIZ;
            int length = hunterBlackListTargetPageArr.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    TargetPage targetPage = hunterBlackListTargetPageArr[i].getTargetPage();
                    if (targetPage != null && TextUtils.equals(targetPage.getChannel(), queryParameter) && TextUtils.equals(targetPage.getBundle(), queryParameter2)) {
                        break;
                    }
                    i++;
                } else if (zEquals3 || zEquals4 || zEquals || zEquals2) {
                    Iterator it = ((ArrayList) C2179781ACn.LIZ()).iterator();
                    while (it.hasNext()) {
                        TargetPage[] targetPageCollection = ((HunterConfigCollection) it.next()).getTargetPageCollection();
                        if (targetPageCollection != null) {
                            for (TargetPage targetPage2 : targetPageCollection) {
                                Intrinsics.checkNotNullParameter(targetPage2, "targetPage");
                                Pair<String, String> pairLIZIZ = HunterUtilsKt.LIZIZ(uri);
                                if (pairLIZIZ == null) {
                                    pairLIZIZ = TuplesKt.to("", "");
                                }
                                String first = pairLIZIZ.getFirst();
                                String second = pairLIZIZ.getSecond();
                                if (Intrinsics.areEqual(targetPage2.getChannel(), first) && (Intrinsics.areEqual(targetPage2.getBundle(), second) || Intrinsics.areEqual(targetPage2.getBundle(), "all") || ((bundles = targetPage2.getBundles()) != null && bundles.contains(second)))) {
                                    C1AVK c1avk = LIZ;
                                    Redirect redirect = targetPage2.getRedirect();
                                    c1avk.getClass();
                                    if (redirect == null) {
                                        uriBuild = uri;
                                    } else {
                                        Uri uri2 = Uri.parse(redirect.getUrl());
                                        List<String> excludeQuery = redirect.getExcludeQuery();
                                        if (excludeQuery == null) {
                                            excludeQuery = CollectionsKt__CollectionsKt.emptyList();
                                        }
                                        Uri.Builder builderBuildUpon = uri2.buildUpon();
                                        Set<String> queryParameterNames = uri2.getQueryParameterNames();
                                        Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                                        Intrinsics.checkNotNull(queryParameterNames2);
                                        for (String str2 : queryParameterNames2) {
                                            if (!queryParameterNames.contains(str2) && !excludeQuery.contains(str2)) {
                                                builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
                                            }
                                        }
                                        builderBuildUpon.appendQueryParameter("hunter_redirect_success", ProfileManager.VERSION);
                                        uriBuild = builderBuildUpon.build();
                                        if (uriBuild == null) {
                                            continue;
                                        }
                                    }
                                    String queryParameter3 = uriBuild.getQueryParameter("channel");
                                    String queryParameter4 = uriBuild.getQueryParameter("bundle");
                                    if (queryParameter3 != null && queryParameter4 != null) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(queryParameter3);
                                        sb.append(queryParameter4);
                                        if (C1352140lBJ.LIZ.contains(StringBuilderCache.release(sb))) {
                                            C1AVN c1avn = new C1AVN();
                                            c1avn.LIZIZ(uri);
                                            c1avn.LIZJ("status_load", ProfileManager.VERSION);
                                            c1avn.LIZJ("status", "fallback");
                                            c1avn.LIZ();
                                        }
                                    }
                                    String uniqueKey = targetPage2.getUniqueKey();
                                    if (uniqueKey == null) {
                                        uniqueKey = "";
                                    }
                                    String queryParameter5 = uri.getQueryParameter(uniqueKey);
                                    if (queryParameter5 != null) {
                                        str = queryParameter5;
                                    }
                                    HashMap<String, Uri> map = LIZIZ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(queryParameter);
                                    sb2.append(queryParameter2);
                                    sb2.append(str);
                                    map.put(StringBuilderCache.release(sb2), uriBuild);
                                    return true;
                                }
                            }
                        }
                    }
                } else {
                    return false;
                }
            }
        }
        if (zEquals || zEquals2) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Uri uri, Integer num) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity == null) {
            return false;
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(currentActivity, String.valueOf(uri));
        if (num != null) {
            num.intValue();
            smartRouteBuildRoute.withParam("sessionId", num.intValue());
        }
        smartRouteBuildRoute.open();
        return true;
    }

    public static void LIZ(Uri uri, HunterDynamicData hunterDynamicData, HunterConfig hunterConfig) {
        LIZIZ(uri, Integer.valueOf(C1683010tmy.LIZ.LIZIZ(new C1AVL(hunterDynamicData, hunterConfig))));
    }
}
