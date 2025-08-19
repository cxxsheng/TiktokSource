package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.prefetch.TaskPagePrefetch;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138940fdR {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String url, boolean z) {
        Object obj;
        Object obj2;
        Object obj3;
        Intrinsics.checkNotNullParameter(url, "url");
        String str = "0";
        if (!AccountProxyService.userService().isLogin()) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        boolean z2 = true;
        if (C19343610fH.LIZIZ.LIZIZ().LIZLLL() == 1) {
            z2 = false;
        }
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        if (!C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        String strC = O.C(url, "&is_init_login=", obj, "&contact_permission=", obj2, "&push_permission=", obj3, "&bounce_disable=1");
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        if (z) {
            str = ProfileManager.VERSION;
        }
        String strC2 = O.C(strC, "&is_tab=", str, "&launch_method=", GoldBoosterDowngradeImpl.LIZ().getLaunchMethod());
        Intrinsics.checkNotNullExpressionValue(strC2, "toString(...)");
        return strC2;
    }

    public static String LIZ(String url, String enterFrom) {
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Uri uri = Uri.parse(url);
        String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        if (!TextUtils.isEmpty(queryParameter)) {
            Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
            boolean z = true;
            if (C19343610fH.LIZIZ.LIZIZ().LIZLLL() == 1) {
                z = false;
            }
            String str2 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            builderBuildUpon.appendQueryParameter("can_recommend", str);
            if (!C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
                str2 = "0";
            }
            builderBuildUpon.appendQueryParameter("ops_open", str2);
            if (!TextUtils.isEmpty(enterFrom)) {
                builderBuildUpon.appendQueryParameter("enter_from", enterFrom);
            }
            String string = builderBuildUpon.build().toString();
            Uri.Builder builderBuildUpon2 = uri.buildUpon();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            builderBuildUpon2.clearQuery();
            for (String str3 : queryParameterNames) {
                if (!Intrinsics.areEqual(str3, "url")) {
                    builderBuildUpon2.appendQueryParameter(str3, uri.getQueryParameter(str3));
                }
            }
            builderBuildUpon2.appendQueryParameter("url", string);
            url = builderBuildUpon2.build().toString();
            Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
        }
        StringBuilder sb = new StringBuilder(url);
        if (!TextUtils.isEmpty(enterFrom)) {
            sb.append("&enter_from=");
            sb.append(enterFrom);
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public static String LIZJ(String url, String enterFrom) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        StringBuilder sb = new StringBuilder(LIZIZ(url, true));
        sb.append("&use_xbridge3=1&enable_code_cache=1&enable_prefetch=1&is_slide_in_right=1");
        BulletLogger.INSTANCE.setSkipNoCoreALog(true);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("&from_page=");
        sb2.append(C1144030fle.LIZ.getCurrentPageName());
        sb.append(StringBuilderCache.release(sb2));
        Lazy lazy = TaskPagePrefetch.a;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("wrapPrefetchParam() shouldWrapPrefetchParam = ");
        sb3.append(TaskPagePrefetch.b);
        sb3.append(", prefetchParamAppend = ");
        sb3.append(TaskPagePrefetch.c);
        ALog.i("TaskPagePrefetch", StringBuilderCache.release(sb3));
        if (TaskPagePrefetch.b) {
            sb.append(TaskPagePrefetch.c);
        }
        Object value = TaskPagePrefetch.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).storeInt("task_boot_prefetch", 1);
        TaskPagePrefetch.b = false;
        sb.append("&show_error=1");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return LIZ(string, enterFrom);
    }
}
