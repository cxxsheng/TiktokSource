package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.touch;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MoveWindowChecker {
    public final List<RecyclerView> LIZ;
    public final List<View> LIZIZ;
    public float LIZJ;
    public float LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public RecyclerView LJI;
    public float LJII;
    public float LJIIIIZZ;
    public State LJIIIZ;
    public MenuType LJIIJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DOWN;
        public static final State MOVE;
        public static final State UP;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("DOWN", 0);
            DOWN = state;
            State state2 = new State("MOVE", 1);
            MOVE = state2;
            State state3 = new State("UP", 2);
            UP = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MoveWindowChecker(List<? extends RecyclerView> list, List<? extends View> specialViews) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(specialViews, "specialViews");
        this.LIZ = list;
        this.LIZIZ = specialViews;
        this.LJIIIZ = State.DOWN;
        this.LJIIJ = MenuType.MESSAGE;
    }

    public static boolean LIZ(View view, int i, int i2) {
        if (view == null) {
            return false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i3 = iArr[0];
        int i4 = iArr[1];
        int measuredWidth = view.getMeasuredWidth() + i3;
        int measuredHeight = view.getMeasuredHeight() + i4;
        if (i4 > i2 || i2 > measuredHeight || i < i3 || i > measuredWidth) {
            return false;
        }
        return true;
    }
}
