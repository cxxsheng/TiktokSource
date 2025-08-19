package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.ies.ugc.classroom_host_impl.utils.shortcut_permmission.ShortcutPermissionStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C439820H6j implements InterfaceC439830H6k {
    public static final C439820H6j LIZ = new C439820H6j();

    @Override // X.InterfaceC439830H6k
    public final ShortcutPermissionStatus LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ShortcutPermissionStatus.UNKNOWN;
    }

    @Override // X.InterfaceC439830H6k
    public final Intent LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", context.getPackageName(), null));
        return intent;
    }
}
