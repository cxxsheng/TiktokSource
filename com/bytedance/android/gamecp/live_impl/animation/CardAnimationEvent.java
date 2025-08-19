package com.bytedance.android.gamecp.live_impl.animation;

import X.AbstractC19701411vt;
import X.C19693211uZ;
import X.C19698911vU;
import X.C19699211vX;
import X.C19699811vd;
import X.C19700911vo;
import X.InterfaceC1162304Zu;
import X.InterfaceC19693511uc;
import android.os.SystemClock;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.live_impl.animation.task.ShowCardAnimationActionTask;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CardAnimationEvent {
    public final CardAnimationControllerPreView LIZ;
    public State LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJFF;
    public GameIntroduceCardItem LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public String LJIIL;
    public Function0<Unit> LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public AbstractC19701411vt LJIJJLI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State ANIMATION_TASK_END;
        public static final State ANIMATION_TASK_START;
        public static final State DEQUEUE;
        public static final State ENQUEUE;
        public static final State EVENT_END;
        public static final State EVENT_START;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("EVENT_START", 0);
            EVENT_START = state;
            State state2 = new State("ENQUEUE", 1);
            ENQUEUE = state2;
            State state3 = new State("DEQUEUE", 2);
            DEQUEUE = state3;
            State state4 = new State("ANIMATION_TASK_START", 3);
            ANIMATION_TASK_START = state4;
            State state5 = new State("ANIMATION_TASK_END", 4);
            ANIMATION_TASK_END = state5;
            State state6 = new State("EVENT_END", 5);
            EVENT_END = state6;
            State[] stateArr = {state, state2, state3, state4, state5, state6};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    public final String LIZ() {
        if (C19698911vU.LJFF(this.LJIILJJIL)) {
            return "enter";
        }
        return "live";
    }

    public CardAnimationEvent(CardAnimationControllerPreView contrller) {
        Intrinsics.checkNotNullParameter(contrller, "contrller");
        this.LIZ = contrller;
        State state = State.EVENT_START;
        LIZIZ(state);
        this.LIZIZ = state;
        this.LIZJ = "";
        this.LJFF = 10;
        this.LJIIL = "android";
        this.LJIILJJIL = "";
        this.LJIILL = "";
        this.LJIILLIIL = "";
        this.LJIIZILJ = true;
    }

    public final void LIZJ(State nextState) {
        Intrinsics.checkNotNullParameter(nextState, "nextState");
        if (this.LIZIZ.compareTo(nextState) < 0) {
            int iOrdinal = nextState.ordinal() - this.LIZIZ.ordinal();
        }
        C19693211uZ c19693211uZ = this.LIZ.LIZLLL;
        State lastState = this.LIZIZ;
        c19693211uZ.getClass();
        Intrinsics.checkNotNullParameter(lastState, "lastState");
        Iterator<WeakReference<InterfaceC19693511uc>> it = c19693211uZ.LIZ.iterator();
        while (it.hasNext()) {
            InterfaceC19693511uc interfaceC19693511uc = it.next().get();
            if (interfaceC19693511uc != null) {
                interfaceC19693511uc.LIZIZ(this, lastState, nextState);
            }
        }
        this.LIZIZ = nextState;
        LIZIZ(nextState);
    }

    public final void LIZIZ(State state) {
        AbstractC19701411vt c19699811vd;
        InterfaceC1162304Zu interfaceC1162304Zu;
        boolean zBooleanValue = false;
        switch (C19700911vo.LIZ[state.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 5:
                return;
            case 4:
                this.LJIIIZ = SystemClock.elapsedRealtime();
                if (!this.LJIJJ) {
                    if (this.LJ) {
                        c19699811vd = new ShowCardAnimationActionTask(this.LJFF, new ALambdaS870S0100000_39(this, 157), this.LIZ);
                    } else {
                        c19699811vd = new C19699811vd(this.LJFF, new ALambdaS870S0100000_39(this, 158), this.LIZ);
                    }
                    this.LJIJJLI = c19699811vd;
                    C19699211vX c19699211vX = this.LIZ.LJIIJ;
                    if (c19699211vX != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c19699211vX.p.LIZ(c19699211vX, C19699211vX.V0[14])) != null) {
                        zBooleanValue = ((Boolean) interfaceC1162304Zu.getValue()).booleanValue();
                    }
                    c19699811vd.LJFF = zBooleanValue;
                    this.LJIJJ = true;
                }
                AbstractC19701411vt abstractC19701411vt = this.LJIJJLI;
                if (abstractC19701411vt != null) {
                    Function0<Unit> function0 = abstractC19701411vt.LIZ;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    abstractC19701411vt.LIZ();
                    return;
                }
                return;
            case 6:
                Function0<Unit> function02 = this.LJIILIIL;
                if (function02 != null) {
                    function02.invoke();
                }
                this.LJIJJLI = null;
                this.LJIJJ = false;
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
