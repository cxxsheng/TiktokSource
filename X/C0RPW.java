package X;

import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS5S3200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RPW, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RPW implements C1FDD {
    public final ShortVideoContext LIZ;

    public C0RPW(ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = shortVideoContext;
    }

    @Override // X.C1FDD
    public final void LIZ(String str, Effect effect, String clickContent) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(clickContent, "clickContent");
        CreativeMonitorExperiment.LJII("prop_customized_complete", new ALambdaS5S3200000_16(this, "upload", str, effect, clickContent, 3));
    }

    @Override // X.C1FDD
    public final void LIZIZ(String str, Effect effect, String clickContent) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(clickContent, "clickContent");
        CreativeMonitorExperiment.LJII("prop_customized_click", new ALambdaS5S3200000_16(this, "upload", str, effect, clickContent, 2));
    }
}
