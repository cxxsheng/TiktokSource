package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pV7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1518180pV7 implements InterfaceC1518200pV9 {
    @Override // X.InterfaceC1518200pV9
    public Intent LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZLLL(context);
    }

    @Override // X.InterfaceC1518200pV9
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

    @Override // X.InterfaceC1518200pV9
    public Intent LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        intent.addFlags(268435456);
        return intent;
    }
}
