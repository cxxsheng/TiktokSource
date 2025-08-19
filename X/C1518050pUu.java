package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pUu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1518050pUu implements InterfaceC1518060pUv {
    @Override // X.InterfaceC1518060pUv
    public Intent LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.addFlags(268435456);
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return intent;
    }
}
