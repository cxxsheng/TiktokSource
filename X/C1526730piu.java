package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0piu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526730piu implements InterfaceC1526750piw {
    public final Context LIZ;

    public C1526730piu(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    @Override // X.InterfaceC1526750piw
    public final Uri LIZ(Bundle bundle, String originUrl) {
        String strLJJJJI;
        Uri uri;
        StringBuilder sb;
        Intrinsics.checkNotNullParameter(originUrl, "originUrl");
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            strLJJJJI = interfaceC1549190qJ8LIZ.LJJJJI(StatusBarUtils.getStatusBarHeight(this.LIZ), originUrl);
        } else {
            strLJJJJI = null;
        }
        try {
            uri = Uri.parse(strLJJJJI);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.con.api.com316", "oholoweur", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log("Splicing with status bar height url failed: " + strLJJJJI);
            uri = Uri.parse(originUrl);
        }
        if (bundle == null) {
            Intrinsics.checkNotNull(uri);
            return uri;
        }
        boolean z = false;
        if (TextUtils.equals(ProfileManager.VERSION, uri.getQueryParameter("append_common_params")) || TextUtils.equals(ProfileManager.VERSION, bundle.getString("add_common"))) {
            if (strLJJJJI != null) {
                sb = new StringBuilder(strLJJJJI);
            } else {
                sb = new StringBuilder("");
            }
            AppLog.appendCommonParams(sb, false);
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            uri = Uri.parse(StringsKt__StringsKt.trim((CharSequence) string).toString());
        }
        if (bundle.getBoolean("safeTemplate", false) && uri.isHierarchical()) {
            String strDecode = Uri.decode(uri.getQueryParameter("target"));
            if (!TextUtils.isEmpty(strDecode)) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                Uri uri2 = Uri.parse(strDecode);
                Set<String> queryParameterNames = uri2.getQueryParameterNames();
                if (queryParameterNames != null && (!queryParameterNames.isEmpty())) {
                    z = true;
                }
                if (z) {
                    for (String str : queryParameterNames) {
                        if (!Intrinsics.areEqual("target", str)) {
                            builderBuildUpon.appendQueryParameter(str, uri2.getQueryParameter(str));
                        }
                    }
                }
                uri = Uri.parse(builderBuildUpon.build().toString());
            }
        }
        if (uri.isHierarchical() && TextUtils.equals(ProfileManager.VERSION, uri.getQueryParameter("auto_play_bgm"))) {
            bundle.putBoolean("bundle_auto_play_audio", true);
        }
        bundle.putString("bundle_origin_url", uri.toString());
        long j = bundle.getLong("ad_id", 0L);
        if (j > 0) {
            bundle.putLong("local_temp_ad_id", j);
        }
        Intrinsics.checkNotNull(uri);
        return uri;
    }
}
