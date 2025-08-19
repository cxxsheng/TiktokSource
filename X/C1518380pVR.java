package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pVR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1518380pVR implements InterfaceC1518640pVr {
    @Override // X.InterfaceC1518640pVr
    public Intent LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZLLL(context);
    }

    @Override // X.InterfaceC1518640pVr
    public Intent LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZLLL(context);
    }

    public static Intent LIZLLL(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addFlags(268435456);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return intent;
    }

    @Override // X.InterfaceC1518640pVr
    public Intent LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        intent.addFlags(268435456);
        return intent;
    }
}
