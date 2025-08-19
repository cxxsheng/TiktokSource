package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20545315Ku {
    public static final InterfaceC20545415Kv LIZ = C2401111IsM.LIZIZ.LLLL("aweme_location_dialog_guide_images");

    public static void LIZIZ(Activity activity, C15JD callback, C20545615Kx config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        LIZ(callback, "location_permission_inapp_dialog_guide_anim.webp", config);
    }

    public static void LIZJ(Activity activity, C15JD callback, C20545615Kx config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        LIZ(callback, "location_service_inapp_dialog_guide_anim.webp", config);
    }

    public static void LIZ(C15JD c15jd, String str, C20545615Kx c20545615Kx) {
        Boolean boolValueOf;
        if (c20545615Kx.LJIIIIZZ) {
            InterfaceC20545415Kv interfaceC20545415Kv = LIZ;
            if (interfaceC20545415Kv != null) {
                interfaceC20545415Kv.LIZIZ();
                boolValueOf = Boolean.valueOf(interfaceC20545415Kv.LIZJ());
            } else {
                boolValueOf = Boolean.FALSE;
            }
            c20545615Kx.LJIIIZ = boolValueOf;
            if (interfaceC20545415Kv != null) {
                interfaceC20545415Kv.LIZLLL(str, c15jd.LIZIZ(), R.drawable.__res_0x7f084d9f, R.drawable.__res_0x7f0815f7, true, null);
                return;
            }
            return;
        }
        c20545615Kx.LJIIIZ = Boolean.FALSE;
        c15jd.LIZ();
    }
}
