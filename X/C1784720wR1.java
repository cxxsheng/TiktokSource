package X;

import android.content.Context;
import android.net.Uri;
import com.oplus.gallery.olive_decoder.source.c;
import com.oplus.gallery.olive_decoder_android.source.a;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wR1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final /* synthetic */ class C1784720wR1 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static C1784710wR0 LIZ(Context context, Uri uri) {
        InterfaceC1784740wR3.LIZ.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new C1784710wR0(context, new C2363101HVp(new a(context, uri)));
    }

    @JvmStatic
    public static C1784710wR0 LIZIZ(Context context, String filePath) {
        InterfaceC1784740wR3.LIZ.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new C1784710wR0(context, new C2363101HVp(new c(filePath)));
    }
}
