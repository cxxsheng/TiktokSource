package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0cDE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1007370cDE {
    public static final boolean LIZIZ() {
        return Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper());
    }

    public static final String LIZ() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            return "main";
        }
        return "others";
    }

    public static final String LIZLLL(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static final Boolean LIZJ(String str) {
        boolean z;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (Intrinsics.areEqual(lowerCase, ProfileManager.VERSION)) {
            return Boolean.TRUE;
        }
        if (!Intrinsics.areEqual(lowerCase, "0")) {
            return null;
        }
        return Boolean.FALSE;
    }
}
