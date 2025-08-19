package com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel;

import X.AbstractC650090PVc;
import X.AbstractC650250PVs;
import X.AbstractC909630Zfa;
import X.C0PVZ;
import X.C909600ZfX;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS238S0300000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomLyricsStateMachineConfig {
    public static final KtvRoomLyricsStateMachineConfig LIZ = new KtvRoomLyricsStateMachineConfig();

    public static StateMachine LIZ(Function1 listener, Function1 function1) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createStateMachine for listener");
        sb.append(", invoke class :");
        sb.append(KtvRoomLyricsStateMachineConfig.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb));
        return C909600ZfX.LIZ(new ALambdaS488S0200000_15(listener, (Function1<? super AbstractC909630Zfa<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs>, Unit>) function1, (Function1<? super C0PVZ, Unit>) 109));
    }

    public static StateMachine LIZIZ(C0PVZ initState, Function1 listener, Function1 function1) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(initState, "initState");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createStateMachineForSinger");
        sb.append(", invoke class :");
        sb.append(KtvRoomLyricsStateMachineConfig.class.getSimpleName());
        ALogger.i("logKtvMainPath", StringBuilderCache.release(sb));
        return C909600ZfX.LIZ(new ALambdaS238S0300000_15(initState, (C0PVZ) listener, (Function1<? super AbstractC909630Zfa<? extends C0PVZ, ? extends AbstractC650090PVc, ? extends AbstractC650250PVs>, Unit>) function1, (Function1<? super C0PVZ, Unit>) 11));
    }
}
