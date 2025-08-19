package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0TfC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC756510TfC extends C1I2C<C757090Tg8> {
    public final C719740S4z LIZIZ;

    public abstract CompileConfigResolution LIZIZ(VideoPublishEditModel videoPublishEditModel, C757090Tg8 c757090Tg8);

    public abstract boolean LIZJ(VideoPublishEditModel videoPublishEditModel);

    @Override // X.C1I2C
    public final void LIZ(BaseVideoQualityParams baseVideoQualityParams) {
        C757090Tg8 baseParams = (C757090Tg8) baseVideoQualityParams;
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        C2382481I8d c2382481I8d = baseParams.LIZJ;
        KProperty<?>[] kPropertyArr = C757090Tg8.LJ;
        if (!c2382481I8d.getValue(baseParams, kPropertyArr[0]).booleanValue()) {
            VideoPublishEditModel videoPublishEditModel = this.LIZIZ.LIZ;
            if (LIZJ(videoPublishEditModel)) {
                baseParams.LIZJ.setValue(baseParams, kPropertyArr[0], Boolean.TRUE);
                baseParams.setOutputSize(LIZIZ(videoPublishEditModel, baseParams));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC756510TfC(C1I2B<C757090Tg8> strategy, C719740S4z initParams) {
        super(strategy);
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        this.LIZIZ = initParams;
    }
}
