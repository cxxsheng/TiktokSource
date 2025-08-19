package X;

import android.net.Uri;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.LaunchMode;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey(clientExperiment = true, exposure = true, value = "lhft_to_ecom_android")
/* renamed from: X.0ftc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148970ftc {
    public static boolean LIZ(Uri uri) {
        boolean z;
        boolean zContains$default;
        boolean zEquals;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (AppMonitor.INSTANCE.isAppHot() && !RouteMonitor.LJJJJLL().isColdBoot()) {
            z = false;
        } else {
            z = true;
        }
        String queryParameter = uri.getQueryParameter("gd_label");
        if (queryParameter != null) {
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String lowerCase = queryParameter.toLowerCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            zContains$default = StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "click_schema_lhft_", false, 2, (Object) null);
        } else {
            zContains$default = false;
        }
        String queryParameter2 = uri.getQueryParameter("lhft");
        if (queryParameter2 != null) {
            Locale ENGLISH2 = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH2, "ENGLISH");
            String lowerCase2 = queryParameter2.toLowerCase(ENGLISH2);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            zEquals = lowerCase2.equals("ecom");
        } else {
            zEquals = false;
        }
        LaunchMode launchMode = RouteMonitor.LJJJJLL().getLaunchMode();
        if (launchMode != LaunchMode.PUSH && launchMode != LaunchMode.EXTERNAL) {
            z2 = false;
        } else {
            z2 = true;
        }
        String queryParameter3 = uri.getQueryParameter("id");
        if (queryParameter3 != null && queryParameter3.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        boolean z4 = !z3;
        if (z && zContains$default && zEquals && z2 && z4) {
            return true;
        }
        return false;
    }
}
