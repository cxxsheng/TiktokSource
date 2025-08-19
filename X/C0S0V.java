package X;

import com.ss.android.ugc.aweme.memories.data.pastmemory.LaunchMemoriesListConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S0V, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S0V {
    public static final LaunchMemoriesListConfig LIZ(Function1<? super LaunchMemoriesListConfig, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LaunchMemoriesListConfig launchMemoriesListConfig = new LaunchMemoriesListConfig();
        block.invoke(launchMemoriesListConfig);
        return launchMemoriesListConfig;
    }
}
