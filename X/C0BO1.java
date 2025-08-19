package X;

import com.bytedance.android.livesdkapi.paramtransfer.utils.BusinessParamsType;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BO1, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BO1 {
    public static final String LIZ(BusinessParamsType businessParamsType) {
        Intrinsics.checkNotNullParameter(businessParamsType, "<this>");
        String strName = businessParamsType.name();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = strName.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }
}
