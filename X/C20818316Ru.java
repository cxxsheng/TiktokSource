package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Ru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20818316Ru {
    public static C1189730gxM LIZ(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        String str7;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            str7 = "product_page_search_icon";
        } else {
            str7 = "product_page_search_bar";
        }
        String string = context.getString(R.string.__res_0x7f118d28);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new C1189730gxM(str, str2, str7, string, str3, str4, str5, str6);
    }
}
