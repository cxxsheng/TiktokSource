package com.bytedance.android.livesdk.interactivity.api.publicscreen.highlight;

import X.C04YF;
import X.C1594560rUJ;
import X.C1594580rUL;
import X.C1594640rUR;
import X.C1594670rUU;
import X.C1606520rnb;
import X.C1674706aM;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1594190rTi;
import X.InterfaceC1594660rUT;
import X.InterfaceC1594730rUa;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.InteractivityPlatfromContextUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AbsPSHighlightComp implements InterfaceC1594730rUa {
    public final String LIZ;
    public final InterfaceC1594660rUT LIZIZ;
    public final DataCenter LIZJ;
    public final Lazy LIZLLL;
    public final PropertyOwner<IPSHighlightCompLifecycle$State> LJ;

    public void LJIIIZ() {
    }

    public void LJIIJ() {
    }

    public void LJIIJJI() {
    }

    public void LJIIL() {
    }

    public void LJIILIIL(FailReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public void LJIILJJIL(InterruptReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public void LJIILL() {
    }

    public String LJ() {
        return this.LIZ;
    }

    public InterfaceC1594660rUT LJI() {
        return this.LIZIZ;
    }

    public void LIZIZ() {
        InteractivityPlatfromContextUtils.LIZ(this.LIZJ, new ALambdaS916S0100000_32(this, 493));
    }

    public final boolean LJII() {
        if (this.LJ.c == IPSHighlightCompLifecycle$State.Destroyed) {
            return true;
        }
        return false;
    }

    public final void LJIIZILJ() {
        InteractivityPlatfromContextUtils.LIZ(this.LIZJ, new ALambdaS916S0100000_32(this, 495));
    }

    public final C1606520rnb<C1594640rUR> LJFF() {
        C1606520rnb<C1594640rUR> c1606520rnb;
        C1594670rUU c1594670rUUZl0;
        InterfaceC1594190rTi interfaceC1594190rTiLIZLLL = LIZLLL();
        if (interfaceC1594190rTiLIZLLL != null && (c1594670rUUZl0 = interfaceC1594190rTiLIZLLL.zl0()) != null) {
            c1606520rnb = c1594670rUUZl0.LIZ;
        } else {
            c1606520rnb = null;
        }
        if (!(c1606520rnb instanceof C1606520rnb)) {
            return null;
        }
        return c1606520rnb;
    }

    public final InterfaceC1594190rTi LIZLLL() {
        InterfaceC1702406ep<InterfaceC1594190rTi> interfaceC1702406epGH;
        C04YF c04yf = MiddlewareRoomContext.y8;
        DataCenter dataCenter = this.LIZJ;
        c04yf.getClass();
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(this.LIZJ, C04YF.LIZ(0L, dataCenter));
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epGH = interfaceC1583400rCJLIZ.GH()) != null) {
            return interfaceC1702406epGH.getValue();
        }
        return null;
    }

    public final <T> T LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) ((Map) this.LIZLLL.getValue()).get(key);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public final void LJIIIIZZ(IPSHighlightCompLifecycle$State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LJ.LIZJ(state);
        int i = C1594560rUJ.LIZ[state.ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i == 6) {
                            C1606520rnb<C1594640rUR> c1606520rnbLJFF = LJFF();
                            if (c1606520rnbLJFF != null) {
                                c1606520rnbLJFF.LIZJ(C1594580rUL.LIZ(this));
                            }
                            LJIIJJI();
                            return;
                        }
                        return;
                    }
                    LJIIL();
                    C1606520rnb<C1594640rUR> c1606520rnbLJFF2 = LJFF();
                    if (c1606520rnbLJFF2 == null) {
                        return;
                    }
                    c1606520rnbLJFF2.LIZJ(C1594580rUL.LIZ(this));
                    return;
                }
                LJIILL();
                C1606520rnb<C1594640rUR> c1606520rnbLJFF3 = LJFF();
                if (c1606520rnbLJFF3 == null) {
                    return;
                }
                c1606520rnbLJFF3.LIZJ(C1594580rUL.LIZ(this));
                return;
            }
            LJIIIZ();
            C1606520rnb<C1594640rUR> c1606520rnbLJFF4 = LJFF();
            if (c1606520rnbLJFF4 == null) {
                return;
            }
            c1606520rnbLJFF4.LIZJ(C1594580rUL.LIZ(this));
            return;
        }
        C1606520rnb<C1594640rUR> c1606520rnbLJFF5 = LJFF();
        if (c1606520rnbLJFF5 != null) {
            c1606520rnbLJFF5.LIZJ(C1594580rUL.LIZ(this));
        }
        LJIIJ();
    }

    public final void LJIILLIIL(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        ((Map) this.LIZLLL.getValue()).put(key, obj);
    }

    public AbsPSHighlightComp(String id, InterfaceC1594660rUT type, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = id;
        this.LIZIZ = type;
        this.LIZJ = dataCenter;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(18));
        this.LJ = new PropertyOwner<>(IPSHighlightCompLifecycle$State.Initialized, AFLambdaS445S0000000_32.get$arr$(17));
    }
}
