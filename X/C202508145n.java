package X;

import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.145n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202508145n {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        C1572940qvR.LIZ(new C1572920qvP("videodetail_ad", label, "0", null, null, null, null, 32)).LIZIZ();
    }

    public static void LIZIZ(Integer num, String str, String str2) {
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("videodetail_ad", "video_over", str2, null, null, null, null, 32));
        c1570200qr1LIZ.LJIILIIL.LIZJ(num, "break");
        c1570200qr1LIZ.LJIILIIL.LIZJ(str, "break_reason");
        c1570200qr1LIZ.LIZIZ();
    }

    public static void LIZ(Integer num, String str, String str2, String str3, String str4, String str5) {
        C19818112Zc c19818112ZcLIZ = AdLogService.LJI().LIZ("videodetail_ad", str, str2, str3, str4, null);
        c19818112ZcLIZ.LIZLLL(str5, "refer");
        c19818112ZcLIZ.LIZLLL(num, "duration");
        c19818112ZcLIZ.LJIIIZ();
    }

    public static void LIZJ(int i, Long l, String label, String str, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(label, "label");
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("videodetail_ad", label, str2, null, null, null, null, 32));
        c1570200qr1LIZ.LJIILIIL.LIZJ(num, "result");
        c1570200qr1LIZ.LJIILIIL.LIZJ(str, MiPushCommandMessage.KEY_REASON);
        c1570200qr1LIZ.LJIILIIL.LIZJ(l, "duration");
        c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(i), "is_banner");
        c1570200qr1LIZ.LIZIZ();
    }
}
