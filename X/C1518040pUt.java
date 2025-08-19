package X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518040pUt {
    public static final Map<String, InterfaceC1518060pUv> LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("meizu", new C1518050pUu() { // from class: X.0pUs
        @Override // X.C1518050pUu, X.InterfaceC1518060pUv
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
