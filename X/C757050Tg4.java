package X;

import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0Tg4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757050Tg4 extends C1I2C<C757080Tg7> {
    public final String LIZIZ;

    @Override // X.C1I2B
    public final String getName() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C757050Tg4(C1I2B strategy) {
        super(strategy);
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZIZ = "Setting";
    }

    @Override // X.C1I2C
    public final void LIZ(BaseVideoQualityParams baseVideoQualityParams) {
        C757080Tg7 baseParams = (C757080Tg7) baseVideoQualityParams;
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        C749510TLm c749510TLmLIZ = C01B7.LIZ();
        if (c749510TLmLIZ.LIZLLL() == 1) {
            C1I9E c1i9e = baseParams.LIZJ;
            KProperty<?>[] kPropertyArr = C757080Tg7.LJI;
            c1i9e.setValue(baseParams, kPropertyArr[0], Boolean.TRUE);
            if (C757030Tg2.LIZ()) {
                baseParams.LIZLLL.setValue(baseParams, kPropertyArr[1], 1080);
                String strLIZ = c749510TLmLIZ.LIZ();
                Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
                baseParams.LJ.setValue(baseParams, kPropertyArr[2], strLIZ);
            } else {
                baseParams.LIZLLL.setValue(baseParams, kPropertyArr[1], Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W));
                String strLIZIZ = c749510TLmLIZ.LIZIZ();
                Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
                baseParams.LJ.setValue(baseParams, kPropertyArr[2], strLIZIZ);
            }
            baseParams.LJFF.setValue(baseParams, kPropertyArr[3], Boolean.valueOf(C704590Rde.LIZ()));
        }
    }
}
