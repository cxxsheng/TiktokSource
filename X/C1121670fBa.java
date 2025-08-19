package X;

import android.app.Activity;
import com.bytedance.android.ug.expore.lowmau.BackTaskPriorityFrequencyManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.main.experiment.BackFakeQuitExp;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1121670fBa implements InterfaceC1108100eph {
    public final /* synthetic */ InterfaceC1121660fBZ LIZ;
    public final /* synthetic */ Activity LIZIZ;
    public final /* synthetic */ C12H4 LIZJ;

    @Override // X.InterfaceC1108100eph
    public final void onClick() {
        C12H4 c12h4 = this.LIZJ;
        c12h4.getClass();
        if (BackFakeQuitExp.LIZ()) {
            c12h4.LIZ();
        } else {
            c12h4.LIZIZ();
        }
    }

    @Override // X.InterfaceC1108100eph
    public final void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("task task key ");
        sb.append(this.LIZ.getKey());
        sb.append(" is show ");
        sb.append(z);
        CrashlyticsWrapper.log("UGLowMauUserBackHandler", StringBuilderCache.release(sb));
        if (!z) {
            C1121640fBX.LIZIZ++;
            C1121640fBX.LIZ(this.LIZIZ, this.LIZJ);
            return;
        }
        Lazy lazy = BackTaskPriorityFrequencyManager.LIZ;
        String key = this.LIZ.getKey();
        Intrinsics.checkNotNullParameter(key, "key");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy2 = BackTaskPriorityFrequencyManager.LIZ;
        Keva keva = (Keva) lazy2.getValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(key);
        sb2.append("Low_task_seven_day_key");
        keva.storeLong(StringBuilderCache.release(sb2), jCurrentTimeMillis);
        ((Keva) lazy2.getValue()).storeLong("low_task_one_day_key", System.currentTimeMillis());
    }

    public C1121670fBa(InterfaceC1121660fBZ interfaceC1121660fBZ, Activity activity, C12H4 c12h4) {
        this.LIZ = interfaceC1121660fBZ;
        this.LIZIZ = activity;
        this.LIZJ = c12h4;
    }
}
