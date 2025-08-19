package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel;

import X.AbstractC1648580stR;
import X.AbstractC1652650t00;
import X.AbstractC909630Zfa;
import X.C1647740ss5;
import X.C909600ZfX;
import X.InterfaceC1648120ssh;
import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftStateMachineConfig {
    public static final /* synthetic */ int LIZ = 0;

    public static abstract class Event {
        public boolean LIZ = true;

        public abstract String LIZ();

        public static final class LazyEvent extends Event {
            public final Event LIZIZ;
            public final Class<? extends InterfaceC1648120ssh> LIZJ;
            public LazyEventState LIZLLL;

            @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig.Event
            public final String LIZ() {
                return "LazyEvent";
            }

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* loaded from: classes13.dex */
            public static final class LazyEventState {
                public static final /* synthetic */ EnumEntries $ENTRIES;
                public static final /* synthetic */ LazyEventState[] $VALUES;
                public static final LazyEventState FINISH;
                public static final LazyEventState INITIALIZE;

                public static EnumEntries<LazyEventState> getEntries() {
                    return $ENTRIES;
                }

                public static LazyEventState[] values() {
                    return (LazyEventState[]) $VALUES.clone();
                }

                static {
                    LazyEventState lazyEventState = new LazyEventState("INITIALIZE", 0);
                    INITIALIZE = lazyEventState;
                    LazyEventState lazyEventState2 = new LazyEventState("FINISH", 1);
                    FINISH = lazyEventState2;
                    LazyEventState[] lazyEventStateArr = {lazyEventState, lazyEventState2};
                    $VALUES = lazyEventStateArr;
                    $ENTRIES = EnumEntriesKt.enumEntries(lazyEventStateArr);
                }

                public static LazyEventState valueOf(String str) {
                    return (LazyEventState) Enum.valueOf(LazyEventState.class, str);
                }

                public LazyEventState(String str, int i) {
                }
            }

            public LazyEvent(C1647740ss5 originEvent, Class targetStateType) {
                Intrinsics.checkNotNullParameter(originEvent, "originEvent");
                Intrinsics.checkNotNullParameter(targetStateType, "targetStateType");
                this.LIZIZ = originEvent;
                this.LIZJ = targetStateType;
                this.LIZLLL = LazyEventState.INITIALIZE;
            }
        }
    }

    public static StateMachine LIZ(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C909600ZfX.LIZ(new ALambdaS937S0100000_53(listener, (Function1<? super AbstractC909630Zfa<? extends AbstractC1652650t00, ? extends Event, ? extends AbstractC1648580stR>, Unit>) 42));
    }

    public static StateMachine LIZIZ(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C909600ZfX.LIZ(new ALambdaS916S0100000_32(listener, 298));
    }

    public static StateMachine LIZJ(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return C909600ZfX.LIZ(new ALambdaS916S0100000_32(listener, 299));
    }
}
