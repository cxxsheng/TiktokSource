package X;

import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xEy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1815690xEy extends AbstractC1816710xGc<ResultData<VoipInfoV2>> {
    public final WeakReference<AbstractC1814990xDq> LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1815690xEy(AbstractC1814990xDq stateReporter) {
        super(false, true, 2);
        Intrinsics.checkNotNullParameter(stateReporter, "stateReporter");
        this.LIZLLL = new WeakReference<>(stateReporter);
    }
}
