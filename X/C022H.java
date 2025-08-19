package X;

import android.net.Uri;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.022H, reason: invalid class name */
/* loaded from: classes.dex */
public final class C022H {
    public static List<String> LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList();
        }
        return Uri.parse(str).getPathSegments();
    }

    public static String LIZIZ(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return Uri.parse(str).getQueryParameter(str2);
    }

    public static boolean LIZJ(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Uri uri2 = Uri.parse(str2);
        if (!TextUtils.equals(uri.getScheme(), uri2.getScheme()) || !TextUtils.equals(uri.getHost(), uri2.getHost())) {
            return false;
        }
        List<String> pathSegments = uri.getPathSegments();
        List<String> pathSegments2 = uri2.getPathSegments();
        if (pathSegments.size() != pathSegments2.size()) {
            return false;
        }
        int size = pathSegments.size();
        for (int i = 0; i < size; i++) {
            if (!pathSegments.get(i).startsWith(Constants.COLON_SEPARATOR) && !pathSegments.get(i).equals(pathSegments2.get(i))) {
                return false;
            }
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() != 0) {
            Set<String> queryParameterNames2 = uri2.getQueryParameterNames();
            Iterator<String> it = queryParameterNames.iterator();
            Iterator<String> it2 = queryParameterNames2.iterator();
            while (it.hasNext()) {
                if (!it2.hasNext() || !TextUtils.equals(it.next(), it2.next())) {
                    return false;
                }
            }
        }
        return true;
    }
}
