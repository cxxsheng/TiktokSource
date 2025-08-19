package com.bytedance.android.gamecp.common.ui.popup.manager;

import X.C1261570ipE;
import X.C1616830s4E;
import X.C1FXM;
import X.C1FXN;
import X.C1FXP;
import X.C1FXR;
import X.C851540XLx;
import X.InterfaceC2312511FXa;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LivePopupInfo {
    public final C1FXM LIZ;
    public final InterfaceC2312511FXa LIZIZ;
    public final C1616830s4E<State> LIZJ;
    public final C1616830s4E LIZLLL;
    public final long LJ;
    public final int LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State DISMISSED;
        public static final State SHOWING;
        public static final State WAITING;
        public final int value;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("WAITING", 0, 0);
            WAITING = state;
            State state2 = new State("SHOWING", 1, 1);
            SHOWING = state2;
            State state3 = new State("DISMISSED", 2, 2);
            DISMISSED = state3;
            State[] stateArr = {state, state2, state3};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public final boolean isAtLeast(State target) {
            Intrinsics.checkNotNullParameter(target, "target");
            if (this.value >= target.value) {
                return true;
            }
            return false;
        }

        public State(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
    public final void LIZ(State target) {
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.LIZJ.c.isAtLeast(target)) {
            return;
        }
        C1616830s4E<State> c1616830s4E = this.LIZJ;
        c1616830s4E.getClass();
        ?? Invoke = c1616830s4E.a.invoke(c1616830s4E.c, target);
        if (Invoke != 0) {
            c1616830s4E.c = Invoke;
            c1616830s4E.b.onNext(Invoke);
        }
        int i = C1FXN.LIZ[target.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (this.LIZ.isShowing()) {
                        C1FXM c1fxm = this.LIZ;
                        c1fxm.getClass();
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            C1FXM.LIZ(c1fxm);
                            return;
                        }
                        if (C1261570ipE.LIZIZ()) {
                            C851540XLx.LIZ(c1fxm);
                        }
                        C1FXM.LIZ(c1fxm);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        C1FXM c1fxm2 = this.LIZ;
        InterfaceC2312511FXa interfaceC2312511FXa = this.LIZIZ;
        c1fxm2.getClass();
        if (interfaceC2312511FXa == null) {
            return;
        }
        if (interfaceC2312511FXa instanceof C1FXP) {
            C1FXP c1fxp = (C1FXP) interfaceC2312511FXa;
            View view = c1fxp.LIZ;
            int i2 = c1fxp.LIZIZ;
            int i3 = c1fxp.LIZJ;
            int i4 = c1fxp.LIZLLL;
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                C1FXM.LIZIZ(c1fxm2, view, i2, i3, i4);
                return;
            }
            ModalEventMonitor.record(2, C1FXM.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZIZ(c1fxm2, view);
            }
            C1FXM.LIZIZ(c1fxm2, view, i2, i3, i4);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(c1fxm2);
            return;
        }
        if (!(interfaceC2312511FXa instanceof C1FXR)) {
            return;
        }
        C1FXR c1fxr = (C1FXR) interfaceC2312511FXa;
        View view2 = c1fxr.LIZ;
        int i5 = c1fxr.LIZIZ;
        int i6 = c1fxr.LIZJ;
        int i7 = c1fxr.LIZLLL;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            C1FXM.LIZJ(c1fxm2, view2, i5, i6, i7);
            return;
        }
        ModalEventMonitor.record(2, C1FXM.class.getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZJ(c1fxm2, view2);
        }
        C1FXM.LIZJ(c1fxm2, view2, i5, i6, i7);
        PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(c1fxm2);
    }

    public LivePopupInfo(C1FXM popup, InterfaceC2312511FXa params) {
        Intrinsics.checkNotNullParameter(popup, "popup");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = popup;
        this.LIZIZ = params;
        C1616830s4E<State> c1616830s4E = new C1616830s4E<>(State.WAITING);
        this.LIZJ = c1616830s4E;
        this.LIZLLL = c1616830s4E;
        long j = popup.LIZJ;
        this.LJ = j <= 0 ? 0L : j;
        this.LJFF = popup.LIZIZ;
    }
}
