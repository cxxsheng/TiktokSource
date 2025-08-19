package X;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.11eI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19592311eI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, AwemeRawAd awemeRawAd, String str2, String str3) {
        int i = 0;
        if (str2 != null && (StringsKt__StringsJVMKt.startsWith$default(str2, "http://", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str2, "https://", false, 2, null))) {
            i = 1;
        }
        C19818112Zc c19818112ZcLIZIZ = C19818012Zb.LIZIZ(str3, str, awemeRawAd, null, Boolean.FALSE, null);
        c19818112ZcLIZIZ.LIZLLL("download_compliance_info", "refer");
        c19818112ZcLIZIZ.LIZJ(Integer.valueOf(i ^ 1), "url_useful");
        c19818112ZcLIZIZ.LJIIIZ();
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) {
        int i;
        String str5 = str3;
        if (str2 != null && (StringsKt__StringsJVMKt.startsWith$default(str2, "http://", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(str2, "https://", false, 2, null))) {
            i = 1;
        } else {
            i = 0;
        }
        if (str5 == null) {
            str5 = "";
        }
        C19818112Zc c19818112ZcLIZJ = C19818012Zb.LIZJ("landing_ad", str, str5, str4, null, null, Boolean.FALSE, null);
        c19818112ZcLIZJ.LIZLLL("download_compliance_info", "refer");
        c19818112ZcLIZJ.LIZJ(Integer.valueOf(i ^ 1), "url_useful");
        c19818112ZcLIZJ.LJIIIZ();
    }
}
