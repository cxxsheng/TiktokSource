package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08RG, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08RG {
    @JvmStatic
    public static String LIZ(Resources resource, String text) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(resource, "resource");
        StringBuilder sb = new StringBuilder(text);
        sb.replace(0, 1, "");
        sb.replace(sb.length() - 1, sb.length(), "");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f11093f))) {
            String string2 = resource.getString(R.string.__res_0x7f110940);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f110aae))) {
            String string3 = resource.getString(R.string.__res_0x7f110aaf);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f11092c))) {
            String string4 = resource.getString(R.string.__res_0x7f11092d);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f110984))) {
            String string5 = resource.getString(R.string.__res_0x7f110985);
            Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
            return string5;
        }
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f110a5c))) {
            String string6 = resource.getString(R.string.__res_0x7f110a5d);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            return string6;
        }
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f11095a))) {
            String string7 = resource.getString(R.string.__res_0x7f11095b);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            return string7;
        }
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f11099d))) {
            String string8 = resource.getString(R.string.__res_0x7f11099e);
            Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
            return string8;
        }
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f110982))) {
            String string9 = resource.getString(R.string.__res_0x7f110983);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            return string9;
        }
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f110a87))) {
            String string10 = resource.getString(R.string.__res_0x7f110a88);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            return string10;
        }
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f1109dc))) {
            String string11 = resource.getString(R.string.__res_0x7f1109dd);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
            return string11;
        }
        if (Intrinsics.areEqual(string, resource.getString(R.string.__res_0x7f110987))) {
            String string12 = resource.getString(R.string.__res_0x7f110988);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
            return string12;
        }
        return string;
    }
}
