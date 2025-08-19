package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import androidx.core.provider.FontRequest;
import androidx.core.util.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1A20, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A20 {
    public static C1A27 LIZ(Context context) {
        ApplicationInfo applicationInfo;
        C1A23 c1a23 = new C1A23();
        PackageManager packageManager = context.getPackageManager();
        Preconditions.checkNotNull(packageManager, "Package manager required to locate emoji font provider");
        Iterator it = c1a23.LIZ.LIZJ(packageManager, new Intent("androidx.content.action.LOAD_EMOJI_FONT")).iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            ProviderInfo providerInfoLIZ = c1a23.LIZ.LIZ((ResolveInfo) it.next());
            if (providerInfoLIZ != null && (applicationInfo = providerInfoLIZ.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                try {
                    String str = providerInfoLIZ.authority;
                    String str2 = providerInfoLIZ.packageName;
                    Signature[] signatureArrLIZIZ = c1a23.LIZ.LIZIZ(packageManager, str2);
                    ArrayList arrayList = new ArrayList();
                    for (Signature signature : signatureArrLIZIZ) {
                        arrayList.add(signature.toByteArray());
                    }
                    return new C1A27(context, new FontRequest(str, str2, "emojicompat-emoji-font", (List<List<byte[]>>) Collections.singletonList(arrayList)));
                } catch (PackageManager.NameNotFoundException unused) {
                    return null;
                }
            }
        }
    }
}
