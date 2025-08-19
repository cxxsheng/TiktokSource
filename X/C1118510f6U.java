package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchWidgetDefaultInstallStyleExp;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchWidgetSmartCardAlasrcPlaylet;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchWidgetSmartCardAlasrcSettings;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f6U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118510f6U {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyyMMdd");

    public static int LIZJ(Bundle extras) {
        String strLIZ;
        boolean zAreEqual;
        String strLIZ2;
        String strLIZ3;
        Intrinsics.checkNotNullParameter(extras, "extras");
        String string = extras.getString("search_widget_info");
        if (string == null) {
            return 0;
        }
        C1118540f6X c1118540f6XLIZLLL = C1118550f6Y.LIZLLL(string);
        String strLIZIZ = null;
        if (SearchWidgetDefaultInstallStyleExp.LIZ()) {
            Set<String> set = SearchWidgetSmartCardAlasrcSettings.LIZ;
            if (c1118540f6XLIZLLL != null) {
                strLIZ3 = c1118540f6XLIZLLL.LIZ();
            } else {
                strLIZ3 = null;
            }
            zAreEqual = SearchWidgetSmartCardAlasrcSettings.LIZ(strLIZ3);
        } else {
            if (c1118540f6XLIZLLL != null) {
                strLIZ = c1118540f6XLIZLLL.LIZ();
            } else {
                strLIZ = null;
            }
            zAreEqual = Intrinsics.areEqual(strLIZ, SearchWidgetSmartCardAlasrcPlaylet.LIZ.getValue());
        }
        if (!zAreEqual) {
            return 0;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        if (c1118540f6XLIZLLL != null) {
            strLIZ2 = c1118540f6XLIZLLL.LIZ();
        } else {
            strLIZ2 = null;
        }
        sb.append(strLIZ2);
        sb.append('_');
        sb.append(curUserId);
        sb.append('_');
        if (c1118540f6XLIZLLL != null) {
            strLIZIZ = c1118540f6XLIZLLL.LIZIZ();
        }
        sb.append(strLIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        int i = SearchWidgetKevaHelper.LIZ().getInt(strRelease, 0) + 1;
        SearchWidgetKevaHelper.LIZ().storeInt(strRelease, i);
        return i;
    }

    public static void LIZIZ(Bundle extras) {
        Intrinsics.checkNotNullParameter(extras, "extras");
        String string = extras.getString("words_position");
        if (string != null && string.length() != 0 && Intrinsics.areEqual(string, extras.getString("widget_red_point_pos"))) {
            String string2 = SearchWidgetKevaHelper.LIZ().getString("keva_key_hot_spot_click_uid", "");
            String curUserId = AccountProxyService.userService().getCurUserId();
            if (!Intrinsics.areEqual(string2, curUserId)) {
                SearchWidgetKevaHelper.LIZ().storeString("keva_key_hot_spot_click_uid", curUserId);
                SearchWidgetKevaHelper.LIZ().storeLong("keva_key_hot_spot_click_time_stamp", System.currentTimeMillis());
                SearchWidgetKevaHelper.LIZ().storeInt("keva_key_hot_spot_click_cnt", 1);
                return;
            }
            long j = SearchWidgetKevaHelper.LIZ().getLong("keva_key_hot_spot_click_time_stamp", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            SimpleDateFormat simpleDateFormat = LIZ;
            if (Intrinsics.areEqual(simpleDateFormat.format(new Date(j)), simpleDateFormat.format(new Date(jCurrentTimeMillis)))) {
                SearchWidgetKevaHelper.LIZ().storeInt("keva_key_hot_spot_click_cnt", SearchWidgetKevaHelper.LIZ().getInt("keva_key_hot_spot_click_cnt", 0) + 1);
            } else {
                SearchWidgetKevaHelper.LIZ().storeLong("keva_key_hot_spot_click_time_stamp", System.currentTimeMillis());
                SearchWidgetKevaHelper.LIZ().storeInt("keva_key_hot_spot_click_cnt", 1);
            }
        }
    }

    public static String LIZ(String str, String str2, String str3) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        if (Intrinsics.areEqual(str, str2)) {
            return "hot";
        }
        if (!Intrinsics.areEqual(str, str3)) {
            return null;
        }
        return "red_point";
    }
}
