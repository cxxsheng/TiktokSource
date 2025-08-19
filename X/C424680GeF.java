package X;

import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GeF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424680GeF {
    public static final boolean LIZ(PixelPlasticModel pixelPlasticModel) {
        if (pixelPlasticModel == null) {
            return false;
        }
        if (!Intrinsics.areEqual(pixelPlasticModel.getContextModel().getEnterFrom(), "record_inspire_card") && !Intrinsics.areEqual(pixelPlasticModel.getContextModel().getEnterFrom(), "inspiration_page") && !Intrinsics.areEqual(pixelPlasticModel.getContextModel().getEnterFrom(), "card_detail_page")) {
            return false;
        }
        return true;
    }
}
