package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1518090pUy implements InterfaceC1518130pV2 {
    @Override // X.InterfaceC1518130pV2
    public Intent LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZLLL(context);
    }

    public static Intent LIZLLL(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addFlags(268435456);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return intent;
    }

    @Override // X.InterfaceC1518130pV2
    public Intent LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        intent.addFlags(268435456);
        return intent;
    }

    @Override // X.InterfaceC1518130pV2
    public Intent LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT >= 26) {
            Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            intent.addFlags(268435456);
            return intent;
        }
        return LIZLLL(context);
    }
}
