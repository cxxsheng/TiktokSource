package X;

import com.ss.android.ugc.aweme.ml.video.channel.experiment.AutoRefreshSetting;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.component.AutoRefreshComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B60, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B60 {
    public long LIZ;
    public AutoRefreshComponent.AutoRefreshReason LIZIZ;
    public boolean LIZJ;

    public C1B60() {
        AutoRefreshSetting.LIZ.getValue();
        this.LIZIZ = AutoRefreshComponent.AutoRefreshReason.Default;
    }

    public final void LIZ(AutoRefreshComponent.AutoRefreshReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        AutoRefreshComponent.AutoRefreshReason autoRefreshReason = AutoRefreshComponent.AutoRefreshReason.Default;
        if (reason == autoRefreshReason || this.LIZIZ != reason) {
            return;
        }
        this.LIZJ = C14OK.LIZ(System.currentTimeMillis() - this.LIZ);
        this.LIZIZ = autoRefreshReason;
        this.LIZ = 0L;
    }
}
