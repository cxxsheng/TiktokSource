package X;

import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335550Cys {
    public static final String LIZ(ECLogExtraData eCLogExtraData) {
        Intrinsics.checkNotNullParameter(eCLogExtraData, "<this>");
        return LIZIZ(eCLogExtraData);
    }

    public static final String LIZIZ(ECLogExtraData eCLogExtraData) {
        Intrinsics.checkNotNullParameter(eCLogExtraData, "<this>");
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(eCLogExtraData.getEComEntranceForm());
        if (strTakeIfNotEmpty == null) {
            C1029180cmP c1029180cmP = C1029180cmP.LIZ;
            String enterMethod = eCLogExtraData.getEnterMethod();
            c1029180cmP.getClass();
            return C1029180cmP.LIZ(enterMethod);
        }
        return strTakeIfNotEmpty;
    }

    public static final boolean LIZJ(ECLogExtraData eCLogExtraData) {
        Intrinsics.checkNotNullParameter(eCLogExtraData, "<this>");
        if (Intrinsics.areEqual(eCLogExtraData.getModuleLabel(), "guess_you_like_product") && Intrinsics.areEqual(eCLogExtraData.getEnterFrom(), "product_flow_page")) {
            return true;
        }
        return false;
    }
}
