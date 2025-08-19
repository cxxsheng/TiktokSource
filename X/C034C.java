package X;

import com.ss.android.ugc.aweme.feed.adapter.FeedTypeConfig;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderTypeConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.034C, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034C {
    public final boolean LIZ;
    public final List<FeedTypeConfig> LIZIZ;
    public final VideoViewHolderTypeConfig LIZJ;
    public final Function1<Aweme, Boolean> LIZLLL;
    public final List<QUIModule> LJ;

    public C034C(int i) {
        List<FeedTypeConfig> commonTypeConfigs = CollectionsKt__CollectionsKt.emptyList();
        AFLambdaS353S0000000_1 isFullScreenMode = AFLambdaS353S0000000_1.get$arr$(126);
        List<QUIModule> dynamicQUIModules = CollectionsKt__CollectionsKt.emptyList();
        Intrinsics.checkNotNullParameter(commonTypeConfigs, "commonTypeConfigs");
        Intrinsics.checkNotNullParameter(isFullScreenMode, "isFullScreenMode");
        Intrinsics.checkNotNullParameter(dynamicQUIModules, "dynamicQUIModules");
        this.LIZ = true;
        this.LIZIZ = commonTypeConfigs;
        this.LIZJ = null;
        this.LIZLLL = isFullScreenMode;
        this.LJ = dynamicQUIModules;
    }
}
