package X;

import android.content.Context;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Rv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20818416Rv {
    public static C1189720gxL LIZ(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        String str7;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            str7 = "product_page_search_icon";
        } else {
            str7 = "product_page_search_bar";
        }
        String string = context.getString(R.string.__res_0x7f118d28);
        Intrinsics.checkNotNullExpressionValue(string, "context.getString(R.stri…s_search_default_suggest)");
        return new C1189720gxL(str, str2, str7, string, str3, str4, str5, str6);
    }
}
