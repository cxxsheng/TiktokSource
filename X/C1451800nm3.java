package X;

import com.bytedance.android.livesdk.widget.crop.CustomCoverCropFragment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451800nm3 {
    public static void LIZ(final int i, final String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(enterFrom, "live_take_page")) {
            C1448930nhQ c1448930nhQ = new C1448930nhQ() { // from class: X.0nm4
                @Override // X.InterfaceC1448940nhR
                public final void LIZJ(String biz, String sense, String type, Map<String, String> params, C1451820nm5 config) {
                    Intrinsics.checkNotNullParameter(biz, "biz");
                    Intrinsics.checkNotNullParameter(sense, "sense");
                    Intrinsics.checkNotNullParameter(type, "type");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(config, "config");
                    int i2 = i;
                    if (i2 > 0) {
                        C1451800nm3 c1451800nm3 = CustomCoverCropFragment.Companion;
                        String str = enterFrom;
                        c1451800nm3.getClass();
                        C1451800nm3.LIZ(i2 - 1, str);
                    }
                }
            };
            C1451820nm5 c1451820nm5 = new C1451820nm5();
            c1451820nm5.LIZJ(1000);
            C1450900nkb.LIZ("privacy_start_live", "privacy_crop_cover", c1448930nhQ, c1451820nm5, 4);
        }
    }
}
