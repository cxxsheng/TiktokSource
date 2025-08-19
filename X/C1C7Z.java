package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

/* renamed from: X.1C7Z, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C7Z {
    public static String LIZIZ(Supplier<Uri> supplier) {
        Uri uri;
        String string;
        if (supplier != null) {
            uri = supplier.get();
            if (uri != null) {
                string = uri.toString();
            }
            C2215191BgA.LIZJ("HU", "getUriString : %s", uri);
            return string;
        }
        uri = null;
        string = "";
        C2215191BgA.LIZJ("HU", "getUriString : %s", uri);
        return string;
    }

    public static String LIZ(Context context) {
        List<ResolveInfo> listQueryIntentServices;
        Objects.requireNonNull(context);
        PackageManager packageManager = context.getPackageManager();
        if (Build.VERSION.SDK_INT >= 33) {
            listQueryIntentServices = packageManager.queryIntentServices(new Intent("com.xiaomi.dist.intent.action.APP_HANDOFF"), PackageManager.ResolveInfoFlags.of(0L));
        } else {
            listQueryIntentServices = packageManager.queryIntentServices(new Intent("com.xiaomi.dist.intent.action.APP_HANDOFF"), 0);
        }
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            if (serviceInfo != null && serviceInfo.isEnabled()) {
                String str = serviceInfo.packageName;
                if (Objects.equals(serviceInfo.name, "com.xiaomi.dist.handoff.AppHandoffService") && "com.milink.service".equals(str) && (serviceInfo.applicationInfo.flags & 1) != 0) {
                    return str;
                }
            }
        }
        return null;
    }
}
