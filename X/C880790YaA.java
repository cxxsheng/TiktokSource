package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MultiColumnInnerReRankExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YaA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880790YaA extends ViewModel {
    public int a = -1;

    public final void Yk1(int i) {
        if (!MultiColumnInnerReRankExperiment.LIZ()) {
            AbstractC881270Yaw abstractC881270Yaw = MixSearchReRankExperiment.LIZ;
            if (!Intrinsics.areEqual(MixSearchReRankExperiment.LIZ, C881100Yaf.LIZ)) {
                return;
            }
        }
        this.a = i;
    }
}
