package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pV8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518190pV8 {
    public static final Map<String, InterfaceC1518200pV9> LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("meizu", new C1518180pV7() { // from class: X.0pV5
        @Override // X.C1518180pV7, X.InterfaceC1518200pV9
        public final Intent LIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent("com.meizu.safe.security.SHOW_APPSEC");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.putExtra("packageName", context.getPackageName());
            return intent;
        }

        @Override // X.C1518180pV7, X.InterfaceC1518200pV9
        public final Intent LIZJ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent("com.meizu.connectivitysettings.CONNECTIVITY_SETTINGS");
            intent.addFlags(268435456);
            intent.putExtra(":settings:show_fragment", "com.meizu.settings.location.MzLocationSettings");
            return intent;
        }

        @Override // X.C1518180pV7, X.InterfaceC1518200pV9
        public final Intent LIZIZ(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            ComponentName componentName = new ComponentName("com.android.settings", "com.android.settings.applications.InstalledAppDetails");
            Intent intent = new Intent();
            intent.setComponent(componentName);
            intent.setData(Uri.fromParts("package", context.getPackageName(), null));
            intent.setFlags(268435456);
            return intent;
        }
    }));
}
