package X;

import android.net.Uri;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q47, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q47 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String lynxUrl, int i, int i2) {
        String str;
        String queryParameter;
        if ((i2 & 2) != 0) {
            i = -1;
        }
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Uri uri = Uri.parse(lynxUrl);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        C0C6S.LIZ();
        String queryParameter2 = uri.getQueryParameter("business_type");
        if (queryParameter2 == null || queryParameter2.length() == 0) {
            builderBuildUpon.appendQueryParameter("business_type", "livelinkmic");
        }
        String queryParameter3 = uri.getQueryParameter("business_group");
        if (queryParameter3 == null || queryParameter3.length() == 0) {
            builderBuildUpon.appendQueryParameter("business_group", "livelinkmic");
        }
        builderBuildUpon.appendQueryParameter("show_from", String.valueOf(i));
        if (FoldScreenUtils.LJFF()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        builderBuildUpon.appendQueryParameter("is_android_fold", str);
        if (C0C6S.LIZIZ() && C668970Q5s.LJI().enableMultiLinkDynamicCodeCache() && ((queryParameter = uri.getQueryParameter("enable_code_cache")) == null || queryParameter.length() == 0)) {
            builderBuildUpon.appendQueryParameter("enable_code_cache", ProfileManager.VERSION);
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static String LIZIZ(Long l, boolean z, String lynxUrl, String str) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Uri.Builder builderBuildUpon = Uri.parse(lynxUrl).buildUpon();
        if (l != null) {
            l.longValue();
            if (l.longValue() > 0) {
                builderBuildUpon.appendQueryParameter("multilink_room_id", l.toString());
            }
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            builderBuildUpon.appendQueryParameter("multilink_is_feed", str2);
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            builderBuildUpon.appendQueryParameter("multilink_enter_from", str3);
        }
        if (str != null && str.length() > 0) {
            builderBuildUpon.appendQueryParameter("enter_from", str);
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
