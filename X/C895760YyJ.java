package X;

import android.content.Context;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIntermediateCommonOptimizeExperiment;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895760YyJ {
    public static final /* synthetic */ int LIZ = 0;

    public static DynamicDocument LIZ(ContainerIntermediateFragment fragment, Context context, C896070Yyo performanceOption, InterfaceC1168590gPG dataProvider, Set abilityList) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(performanceOption, "performanceOption");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        Intrinsics.checkNotNullParameter(abilityList, "abilityList");
        return new DynamicDocument(context, new C893390YuU(null, "search_intermediate", null, AFLambdaS379S0000000_21.get$arr$(102), dataProvider, abilityList, performanceOption.LIZJ, new C893570Yum(false, true, false, 0, false, ThreadStrategyForRendering.ALL_ON_UI, performanceOption.LIZLLL, ((Boolean) SearchIntermediateCommonOptimizeExperiment.LIZJ.getValue()).booleanValue(), performanceOption.LJ, true, false, false, 252690303), false, fragment, null, null, AFLambdaS379S0000000_21.get$arr$(103), false, null, null, false, null, 2092293));
    }
}
