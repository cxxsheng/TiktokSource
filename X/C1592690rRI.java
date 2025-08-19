package X;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.stylesetting.model.BaseStyleSettingModel;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rRI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592690rRI extends AbstractC1592710rRK<AbstractC1592780rRR, Float> {
    public static final C1592690rRI LIZ = new C1592690rRI();

    @Override // X.AbstractC1592710rRK
    public final BaseStyleSettingModel<AbstractC1592780rRR> LIZ() {
        return C1592700rRJ.LIZIZ;
    }

    @Override // X.AbstractC1592710rRK
    public final /* bridge */ /* synthetic */ Float LIZIZ(AbstractC1592930rRg abstractC1592930rRg) {
        return LIZJ((AbstractC1592780rRR) abstractC1592930rRg);
    }

    public static Float LIZJ(AbstractC1592780rRR style) {
        float f;
        float f2;
        float f3;
        Intrinsics.checkNotNullParameter(style, "style");
        if (Intrinsics.areEqual(style, C1592850rRY.LIZ)) {
            f2 = PublicScreenABHelper.LJIIJ().LJIIIIZZ;
            f3 = 16.0f;
        } else if (Intrinsics.areEqual(style, C1592860rRZ.LIZ)) {
            f2 = PublicScreenABHelper.LJIIJ().LJIIIIZZ;
            f3 = 18.0f;
        } else {
            if (Intrinsics.areEqual(style, C1592870rRa.LIZ)) {
                f = 1.0f;
                return Float.valueOf(f);
            }
            throw new NoWhenBranchMatchedException();
        }
        f = f3 / f2;
        return Float.valueOf(f);
    }
}
