package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.absettings.SearchSingleVideoAwemePatchFixSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xi4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860210Xi4 {
    public static C860200Xi3 LIZ(View itemView, InterfaceC860220Xi5 host, InterfaceC872350Y3y observer) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (((Boolean) SearchSingleVideoAwemePatchFixSettings.LIZ.getValue()).booleanValue()) {
            return new C860200Xi3(itemView, host, observer);
        }
        return null;
    }
}
