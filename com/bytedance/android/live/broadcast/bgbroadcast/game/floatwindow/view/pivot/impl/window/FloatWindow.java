package com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window;

import X.C1458720nxD;
import X.C1458730nxE;
import X.InterfaceC1458670nx8;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewSize;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public abstract class FloatWindow implements InterfaceC1458670nx8 {
    public final ViewGravity a;
    public final WindowManager b;
    public final WindowManager.LayoutParams c;
    public C1458720nxD d;
    public ViewSize e;
    public State f;

    public abstract View LIZLLL();

    public float LIZJ() {
        return this.e.LIZIZ();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State ATTACH;
        public static final State DETACH;
        public static final State INIT;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("INIT", 0);
            INIT = state;
            State state2 = new State("ATTACH", 1);
            ATTACH = state2;
            State state3 = new State("DETACH", 2);
            DETACH = state3;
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

    public void LIZIZ() {
        State state = this.f;
        State state2 = State.DETACH;
        if (state == state2) {
            return;
        }
        this.f = state2;
        WindowManager windowManager = this.b;
        View viewLIZLLL = LIZLLL();
        WindowViewHook.onWindowViewRemoved(new Object[]{viewLIZLLL});
        windowManager.removeView(viewLIZLLL);
    }

    public void LIZ() {
        this.f = State.ATTACH;
        try {
            WindowManager windowManager = this.b;
            View viewLIZLLL = LIZLLL();
            WindowManager.LayoutParams layoutParams = this.c;
            WindowViewHook.onWindowViewAdded(new Object[]{viewLIZLLL, layoutParams});
            windowManager.addView(viewLIZLLL, layoutParams);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.pivot.im.wi.FloatWindow", "attachToWindow", "java/lang/IllegalStateException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "has already been added to the window manager", false, 2, (Object) null)) {
                WindowManager windowManager2 = this.b;
                View viewLIZLLL2 = LIZLLL();
                WindowViewHook.onWindowViewRemoved(new Object[]{viewLIZLLL2});
                windowManager2.removeView(viewLIZLLL2);
                WindowManager windowManager3 = this.b;
                View viewLIZLLL3 = LIZLLL();
                WindowManager.LayoutParams layoutParams2 = this.c;
                WindowViewHook.onWindowViewAdded(new Object[]{viewLIZLLL3, layoutParams2});
                windowManager3.addView(viewLIZLLL3, layoutParams2);
                return;
            }
            throw e;
        }
    }

    public final void LJFF(ViewSize size) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(size, "size");
        if (this.f == State.DETACH) {
            return;
        }
        this.e = size;
        WindowManager.LayoutParams layoutParams = this.c;
        int iLIZ = -2;
        if (size.LIZJ) {
            iLIZIZ = -2;
        } else {
            iLIZIZ = (int) size.LIZIZ();
        }
        layoutParams.width = iLIZIZ;
        WindowManager.LayoutParams layoutParams2 = this.c;
        if (!size.LIZLLL) {
            iLIZ = (int) this.e.LIZ();
        }
        layoutParams2.height = iLIZ;
        this.b.updateViewLayout(LIZLLL(), this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C1458720nxD r7) {
        /*
            r6 = this;
            java.lang.String r0 = "position"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow$State r1 = r6.f
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow$State r0 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow.State.DETACH
            if (r1 != r0) goto Lc
            return
        Lc:
            r6.d = r7
            android.view.WindowManager$LayoutParams r1 = r6.c
            int r0 = r7.LIZ
            r1.x = r0
            int r0 = r7.LIZIZ
            r1.y = r0
            boolean r0 = X.C1458830nxO.LJIILJJIL
            if (r0 == 0) goto L48
            android.view.View r3 = r6.LIZLLL()
            int r4 = r7.LIZ
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity r2 = r6.a
            float r5 = r6.LIZJ()
            java.lang.String r0 = "viewGravity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            boolean r0 = X.C1458830nxO.LJIILJJIL
            if (r0 == 0) goto L81
            int[] r1 = X.C1458400nwh.LIZ
            int r0 = r2.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L69
            r0 = 2
            if (r1 != r0) goto L83
            r2 = -1
            if (r4 >= 0) goto L54
            float r2 = (float) r2
            float r4 = (float) r4
        L44:
            float r2 = r2 * r4
        L45:
            r3.setTranslationX(r2)
        L48:
            android.view.WindowManager r2 = r6.b
            android.view.View r1 = r6.LIZLLL()
            android.view.WindowManager$LayoutParams r0 = r6.c
            r2.updateViewLayout(r1, r0)
            return
        L54:
            float r4 = (float) r4
            float r4 = r4 + r5
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity r1 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity.RIGHT
            int r0 = X.C1458830nxO.LJII(r1)
            float r0 = (float) r0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 <= 0) goto L81
            float r2 = (float) r2
            int r0 = X.C1458830nxO.LJII(r1)
            float r0 = (float) r0
            float r4 = r4 - r0
            goto L44
        L69:
            if (r4 >= 0) goto L6d
            float r2 = (float) r4
            goto L45
        L6d:
            float r2 = (float) r4
            float r2 = r2 + r5
            com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity r1 = com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.ViewGravity.LEFT
            int r0 = X.C1458830nxO.LJII(r1)
            float r0 = (float) r0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r0 <= 0) goto L81
            int r0 = X.C1458830nxO.LJII(r1)
            float r0 = (float) r0
            float r2 = r2 - r0
            goto L45
        L81:
            r2 = 0
            goto L45
        L83:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.pivot.impl.window.FloatWindow.LJ(X.0nxD):void");
    }

    public FloatWindow(FragmentActivity context, ViewGravity gravity) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gravity, "gravity");
        this.a = gravity;
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        this.b = (WindowManager) systemService;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.c = layoutParams;
        this.d = new C1458720nxD(0, 0);
        this.e = ViewSize.LJ;
        State state = State.INIT;
        this.f = state;
        layoutParams.format = 1;
        layoutParams.flags = 552;
        layoutParams.windowAnimations = 0;
        layoutParams.gravity = gravity.getV() | 48;
        if (Build.VERSION.SDK_INT >= 26) {
            layoutParams.type = 2038;
        } else {
            layoutParams.type = 2002;
        }
        this.f = state;
        if (!TextUtils.isEmpty(C1458730nxE.LIZJ())) {
            layoutParams.setTitle(C1458730nxE.LIZJ());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set title ");
            sb.append((Object) layoutParams.getTitle());
            ALogger.i("GameWindowConfig", StringBuilderCache.release(sb));
        }
        if (C1458730nxE.LIZIZ() != -1) {
            layoutParams.flags = C1458730nxE.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set flags ");
            sb2.append(layoutParams.flags);
            ALogger.i("GameWindowConfig", StringBuilderCache.release(sb2));
        }
    }
}
