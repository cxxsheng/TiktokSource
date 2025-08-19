package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.BottomBarDiversionController;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomArticleAnchorPresenter;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.ThirdApkUtils;
import com.ss.ugc.aweme.ReadingBarStruct;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19Ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21566919Ls {
    public static boolean LIZJ() {
        if (C780950UdW.LIZ().LJ() == 1) {
            return true;
        }
        if (C780950UdW.LIZ().LJ() == 2 && BottomBarDiversionController.LIZ(2) == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ReadingBarStruct readingBarStruct = aweme.toutiaoReadingBar;
        if (readingBarStruct != null && readingBarStruct.openAppSchema != null) {
            return ThirdApkUtils.isAppInstall(C440190H7u.LIZ, "com.ss.android.article.news");
        }
        return false;
    }

    public static int LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ApplicationInfo applicationInfoLIZLLL = LIZLLL(context);
        ApplicationInfo applicationInfoLJ = LJ(context);
        if (applicationInfoLIZLLL != null) {
            if (applicationInfoLJ != null) {
                return 1;
            }
            return 13;
        }
        if (applicationInfoLJ != null) {
            return 35;
        }
        return 0;
    }

    public static ApplicationInfo LIZLLL(Context context) {
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        PackageManager packageManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (SystemClock.elapsedRealtime() - FeedBottomArticleAnchorPresenter.I <= FeedBottomArticleAnchorPresenter.K) {
            return FeedBottomArticleAnchorPresenter.G;
        }
        try {
            packageManager = context.getPackageManager();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee65", "toutiaapki", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (packageManager != null) {
            applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, "com.ss.android.article.news", 128);
        } else {
            applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = null;
        }
        if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo == null) {
            return null;
        }
        C21566919Ls c21566919Ls = FeedBottomArticleAnchorPresenter.F;
        FeedBottomArticleAnchorPresenter.I = SystemClock.elapsedRealtime();
        FeedBottomArticleAnchorPresenter.G = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        return applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
    }

    public static ApplicationInfo LJ(Context context) {
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        PackageManager packageManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (SystemClock.elapsedRealtime() - FeedBottomArticleAnchorPresenter.f10015J <= FeedBottomArticleAnchorPresenter.K) {
            return FeedBottomArticleAnchorPresenter.H;
        }
        try {
            packageManager = context.getPackageManager();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee65", "toutialitapki", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (packageManager != null) {
            applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, "com.ss.android.article.lite", 128);
        } else {
            applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = null;
        }
        if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo == null) {
            return null;
        }
        C21566919Ls c21566919Ls = FeedBottomArticleAnchorPresenter.F;
        FeedBottomArticleAnchorPresenter.f10015J = SystemClock.elapsedRealtime();
        FeedBottomArticleAnchorPresenter.H = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        return applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
    }

    public static boolean LIZIZ(Context context, Aweme aweme) {
        String str;
        ReadingBarStruct readingBarStruct;
        Integer num;
        ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(context, "context");
        if (aweme == null) {
            return false;
        }
        ReadingBarStruct readingBarStruct2 = aweme.toutiaoReadingBar;
        Object obj = null;
        if (readingBarStruct2 != null) {
            str = readingBarStruct2.openAppSchema;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) && (readingBarStruct = aweme.toutiaoReadingBar) != null && !TextUtils.isEmpty(readingBarStruct.openAppSchema) && !TextUtils.isEmpty(readingBarStruct.abParam)) {
            try {
                JSONObject jSONObject = new JSONObject(readingBarStruct.abParam);
                String string = JSONObjectProtectorUtils.getString(jSONObject, "target_app_package_name");
                if (TextUtils.isEmpty(string)) {
                    return false;
                }
                long j = JSONObjectProtectorUtils.getLong(jSONObject, "target_app_min_update_version_code");
                if (j <= 0) {
                    return false;
                }
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(packageManager, string, 128)) != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null) {
                    obj = bundle.get("UPDATE_VERSION_CODE");
                }
                if (!(obj instanceof Integer) || (num = (Integer) obj) == null) {
                    return false;
                }
                if (num.intValue() >= j) {
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee65", "chraddiv", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return false;
    }
}
