package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.routemonitor.sdk_impl.config.UndertakeMonitorConfigSettings;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ie3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254640ie3 {
    public static final Map<C037R, InterfaceC1254320idX> LIZ = new LinkedHashMap();

    public static boolean LIZLLL(InterfaceC1254700ie9 launchInfo) {
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        return LIZIZ(LIZ(launchInfo, "gd_label"));
    }

    public static Uri LJI(String str) {
        boolean z;
        Uri uri;
        if (str.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || (uri = Uri.parse(str)) == null || !uri.isHierarchical()) {
            return null;
        }
        return uri;
    }

    public static boolean LIZIZ(String str) {
        List<String> listLIZ = ((C1255350ifC) UndertakeMonitorConfigSettings.LIZIZ.getValue()).LIZ();
        if (listLIZ != null && (!(listLIZ instanceof Collection) || !listLIZ.isEmpty())) {
            for (String str2 : listLIZ) {
                if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String LJ(C1251120iYN c1251120iYN) {
        Uri uriLJI = LJI(c1251120iYN.LJ);
        if (uriLJI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uriLJI.getHost());
            sb.append(uriLJI.getPath());
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static String LJFF(C1251120iYN c1251120iYN) {
        Uri uriLJI = LJI(c1251120iYN.LIZIZ());
        if (uriLJI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uriLJI.getHost());
            sb.append(uriLJI.getPath());
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public static boolean LIZJ(String str) {
        RouteMonitorManager.LJIIJJI.getClass();
        C1252820ib7 c1252820ib7LIZJ = C1252660iar.LIZJ(str);
        if (c1252820ib7LIZJ == null) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFdslhPushDetailScheme ");
        sb.append(c1252820ib7LIZJ.LJJIFFI.LJ);
        Log.d("FdslhHelper", StringBuilderCache.release(sb));
        if (!LIZLLL(c1252820ib7LIZJ.LJJIFFI)) {
            return false;
        }
        C1251120iYN c1251120iYN = c1252820ib7LIZJ.LJJIFFI;
        if (!TextUtils.equals("aweme/push_detail", LJ(c1251120iYN)) && !TextUtils.equals("aweme/push_detail", LJFF(c1251120iYN))) {
            return false;
        }
        return true;
    }

    public static String LIZ(InterfaceC1254700ie9 interfaceC1254700ie9, String str) {
        Uri uriLJI;
        Uri uriLJI2 = LJI(interfaceC1254700ie9.LIZ());
        if (uriLJI2 == null) {
            return null;
        }
        String queryParameter = uriLJI2.getQueryParameter(str);
        if (StringExtKt.isNotNullOrEmpty(queryParameter)) {
            return queryParameter;
        }
        Uri uriLJI3 = LJI(interfaceC1254700ie9.LIZIZ());
        if (uriLJI3 == null) {
            return null;
        }
        String queryParameter2 = uriLJI3.getQueryParameter(str);
        if (StringExtKt.isNotNullOrEmpty(queryParameter2)) {
            return queryParameter2;
        }
        String queryParameter3 = uriLJI3.getQueryParameter("server_origin_scheme");
        if (queryParameter3 == null || (uriLJI = LJI(queryParameter3)) == null) {
            return null;
        }
        return uriLJI.getQueryParameter(str);
    }
}
