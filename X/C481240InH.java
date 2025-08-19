package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0InH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481240InH {
    public static final Map<String, PackageInfo> LIZ = new ConcurrentHashMap(2);

    public static PackageInfo LIZ(String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, PackageInfo> map = LIZ;
        if (((ConcurrentHashMap) map).containsKey(str)) {
            return (PackageInfo) ((ConcurrentHashMap) map).get(str);
        }
        Context contextLIZ = C473470Iak.LIZ();
        if (contextLIZ != null && (packageManager = contextLIZ.getPackageManager()) != null) {
            packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 4096);
            if (packageArchiveInfo != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" parse success!");
                BdpLogger.i("StarkPackageInfoHelper", StringBuilderCache.release(sb));
                ((ConcurrentHashMap) map).put(str, packageArchiveInfo);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PackageInfo parse failed with apk=");
                sb2.append(str);
                BdpLogger.w("StarkPackageInfoHelper", StringBuilderCache.release(sb2));
                return packageArchiveInfo;
            }
        }
        return packageArchiveInfo;
    }
}
