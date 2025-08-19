package com.bytedance.android.gamecp.hybrid_impl.lynx;

import com.lynx.tasm.behavior.Behavior;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public final class GameCpBehaviorProvider {
    public static final GameCpBehaviorProvider INSTANCE = new GameCpBehaviorProvider();
    public static final Lazy behaviorList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(76));

    @JvmStatic
    public static /* synthetic */ void getBehaviorList$annotations() {
    }

    public static final List<Behavior> getBehaviorList() {
        return (List) behaviorList$delegate.getValue();
    }
}
