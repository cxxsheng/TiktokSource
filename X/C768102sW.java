package X;

import android.content.Context;
import com.ss.android.ugc.aweme.awemepaas_adapt.douyin.SettingsUiFlavorServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02sW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C768102sW {
    public static boolean LIZIZ() {
        if (!SettingsUiFlavorServiceImpl.LIZ().defaultNotificationRelatedRegistryShouldRegister()) {
            return false;
        }
        return true;
    }

    public static void LIZ(InterfaceC768602sb interfaceC768602sb, Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        C03BQ.LIZ(interfaceC768602sb, context, url);
    }
}
