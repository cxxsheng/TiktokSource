package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Hn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C605202Hn {
    public static String LIZ(Uri uri) {
        boolean z;
        String cdn = ExtKt.getCDN(uri, "default_bid");
        if (cdn == null) {
            cdn = "";
        }
        if (cdn.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String strSafeGetQueryParameter = ExtKt.safeGetQueryParameter(uri, "channel");
            String strSafeGetQueryParameter2 = ExtKt.safeGetQueryParameter(uri, "bundle");
            if (strSafeGetQueryParameter != null && strSafeGetQueryParameter.length() != 0 && strSafeGetQueryParameter2 != null && strSafeGetQueryParameter2.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSafeGetQueryParameter);
                sb.append('_');
                sb.append(strSafeGetQueryParameter2);
                return StringBuilderCache.release(sb);
            }
            if (cdn.length() == 0) {
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
            return cdn;
        }
        String string2 = Uri.parse(cdn).buildUpon().clearQuery().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
