package com.bytedance.android.livesdk.chatroom.newcontainer.business.community.clearscreen;

import X.C04Q7;
import X.C04QA;
import X.C06EW;
import X.C06WE;
import X.C06WK;
import X.C0BC0;
import X.C1128804Mx;
import X.C1161304Zk;
import X.C18512076t;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$AnimType;
import com.bytedance.android.livesdk.chatroom.clearscreen.ClearScreenConst$InteractType;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS278S0300000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class SessionClearScreenBusiness extends C04Q7<LiveContext> {
    public C1161304Zk b;
    public Boolean c = C06EW.LIZ.getValue();
    public final C18512076t d = new C06WK() { // from class: X.076t
        @Override // X.C06WK
        public final boolean LIZ() {
            return true;
        }

        @Override // X.C06WK
        public final long LIZLLL() {
            return 0L;
        }

        @Override // X.C06WK
        public final boolean isGlobal() {
            return true;
        }

        @Override // X.C06WK
        public final ClearScreenConst$AnimType LJFF() {
            return ClearScreenConst$AnimType.None;
        }

        @Override // X.C06WK
        public final ClearScreenConst$InteractType getInteractType() {
            return ClearScreenConst$InteractType.SCROLL_CLEAR;
        }

        @Override // X.C06WK
        public final void LIZJ() {
            ALogger.i("ScrollClear", "onEnterClearEnd");
            C18510076r.LIZJ(true);
        }

        @Override // X.C06WK
        public final void LJ() {
            C1161404Zl c1161404Zl;
            InterfaceC282640Avj interfaceC282640Avj;
            InterfaceC282640Avj realAction;
            ALogger.i("ScrollClear", "onExitClearEnd");
            C18510076r.LIZJ(false);
            C1161304Zk c1161304Zk = this.LIZ.b;
            InterfaceC275220Ajl currentFragment = null;
            if ((c1161304Zk instanceof C1161404Zl) && (c1161404Zl = (C1161404Zl) c1161304Zk) != null && (interfaceC282640Avj = c1161404Zl.LJIJJLI) != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
                currentFragment = realAction.getCurrentFragment();
            }
            C18510076r.LIZLLL(false, currentFragment);
        }

        @Override // X.C06WK
        public final boolean LIZIZ(C1552205vh param) {
            C1161404Zl c1161404Zl;
            InterfaceC282640Avj interfaceC282640Avj;
            InterfaceC282640Avj realAction;
            Intrinsics.checkNotNullParameter(param, "param");
            C1161304Zk c1161304Zk = this.LIZ.b;
            InterfaceC275220Ajl currentFragment = null;
            if ((c1161304Zk instanceof C1161404Zl) && (c1161404Zl = (C1161404Zl) c1161304Zk) != null && (interfaceC282640Avj = c1161404Zl.LJIJJLI) != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
                currentFragment = realAction.getCurrentFragment();
            }
            boolean zLIZIZ = C18510076r.LIZIZ(currentFragment);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("intercept, clearBySlide=");
            sb.append(zLIZIZ);
            ALogger.i("ScrollClear", StringBuilderCache.release(sb));
            return zLIZIZ;
        }
    };

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean value = C06EW.LIZ.getValue();
        this.c = value;
        if (value.booleanValue()) {
            this.b = context;
            C06WE.LIZ.LIZIZ(this.d);
            return null;
        }
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LIZLLL(C1161304Zk context, ContainerScrollLifecycle containerScrollLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerScrollLifecycle != null) {
            C04QA.LJ(containerScrollLifecycle, new ALambdaS278S0300000_3(c1128804Mx, this, context, 4));
            return null;
        }
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (containerLifecycle != null) {
            C04QA.LIZ(containerLifecycle, AFLambdaS299S0000000_3.get$arr$(90));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS834S0100000_3(this, 84));
            return null;
        }
        return null;
    }
}
