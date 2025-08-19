package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.ALambdaS16S2200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718440Rzz {
    public static final void LIZ(Effect effectInList, CreationData creationData, String enterMethod, String tabName) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(effectInList, "effectInList");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        CreativeMonitorExperiment.LJII("select_voice_effect", new ALambdaS16S2200000_9(effectInList, creationData, enterMethod, tabName, 8));
    }
}
