package com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session;

import X.C04JT;
import X.C04OA;
import X.C04Q4;
import X.C04Q7;
import X.C04QA;
import X.C1128904My;
import X.C1131604Nz;
import X.C1136104Ps;
import X.C1136604Px;
import X.C1161304Zk;
import X.InterfaceC272730Afk;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.livesdk.room.LiveScope;
import com.bytedance.android.livesdk.room.LiveSessionStateManager;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import com.bytedance.android.livesdk.room.state.LiveSessionState;
import java.util.List;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AbsSessionEngine {
    public C1161304Zk LIZ;
    public final LiveSessionStateManager LIZIZ;

    public final C04JT LIZJ() {
        C1161304Zk c1161304Zk = this.LIZ;
        if (c1161304Zk != null) {
            return (C04JT) c1161304Zk.LIZ(C04JT.class);
        }
        return null;
    }

    public AbsSessionEngine() {
        C04Q4 c04q4LIZ = C1136104Ps.LIZ(LiveScope.SESSION, new C1136604Px(0));
        Intrinsics.checkNotNull(c04q4LIZ, "null cannot be cast to non-null type com.bytedance.android.livesdk.room.LiveSessionStateManager");
        this.LIZIZ = (LiveSessionStateManager) c04q4LIZ;
    }

    public final void LJ(ContainerScrollLifecycle containerScrollLifecycle, C1128904My c1128904My) {
        if (containerScrollLifecycle != null) {
            C04QA.LJ(containerScrollLifecycle, new ALambdaS527S0200000_2(this, c1128904My, 21));
            C04QA.LJFF(containerScrollLifecycle, new ALambdaS527S0200000_2(this, c1128904My, 22));
        }
    }

    public final void LIZ(ContainerLifecycle containerLifecycle, C04OA c04oa) {
        if (containerLifecycle != null) {
            ALambdaS833S0100000_2 aLambdaS833S0100000_2 = new ALambdaS833S0100000_2(this, 81);
            if (containerLifecycle == ContainerLifecycle.ON_ATTACH) {
                aLambdaS833S0100000_2.invoke();
            }
            C04QA.LIZ(containerLifecycle, new ALambdaS527S0200000_2(this, c04oa, 18));
            C04QA.LIZJ(containerLifecycle, new ALambdaS527S0200000_2(this, c04oa, 19));
            C04QA.LJIIIIZZ(containerLifecycle, new ALambdaS833S0100000_2(this, 82));
            C04QA.LJII(containerLifecycle, new ALambdaS833S0100000_2(this, 83));
            C04QA.LJI(containerLifecycle, new ALambdaS833S0100000_2(this, 84));
            C04QA.LJIIIZ(containerLifecycle, new ALambdaS833S0100000_2(this, 85));
            C04QA.LIZIZ(containerLifecycle, new ALambdaS527S0200000_2(this, c04oa, 20));
            C04QA.LIZLLL(containerLifecycle, new ALambdaS833S0100000_2(this, 86));
            ALambdaS833S0100000_2 aLambdaS833S0100000_22 = new ALambdaS833S0100000_2(this, 80);
            if (containerLifecycle == ContainerLifecycle.ON_ROOM_DATA_CHANGED) {
                aLambdaS833S0100000_22.invoke();
            }
            ALambdaS527S0200000_2 aLambdaS527S0200000_2 = new ALambdaS527S0200000_2(this, c04oa, 17);
            if (containerLifecycle == ContainerLifecycle.ON_SAVE_INSTANCE_STATE) {
                aLambdaS527S0200000_2.invoke();
            }
        }
    }

    public final void LIZIZ(Bundle bundle, Activity activity, Fragment fragment, InterfaceC272730Afk interfaceC272730Afk, List<? extends C04Q7<?>> nodeList) {
        C1131604Nz c1131604Nz;
        Context context;
        Intrinsics.checkNotNullParameter(nodeList, "nodeList");
        if (this.LIZ == null) {
            LIZLLL(bundle, activity, fragment, interfaceC272730Afk, nodeList);
        }
        C1161304Zk c1161304Zk = this.LIZ;
        if (c1161304Zk != null) {
            c1161304Zk.LJIIJJI = activity;
            if (fragment != null) {
                context = fragment.getContext();
            } else {
                context = null;
            }
            c1161304Zk.LJIILIIL = context;
        }
        this.LIZIZ.transition(LiveSessionState.SESSION_CREATE_FINISHING);
        C1161304Zk c1161304Zk2 = this.LIZ;
        if (c1161304Zk2 != null && (c1131604Nz = c1161304Zk2.LJIJ) != null) {
            c1131604Nz.LIZIZ = Boolean.TRUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0079 A[PHI: r4
      0x0079: PHI (r4v2 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:29:0x0077, B:27:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.os.Bundle r9, android.app.Activity r10, androidx.fragment.app.Fragment r11, X.InterfaceC272730Afk r12, java.util.List<? extends X.C04Q7<?>> r13) {
        /*
            r8 = this;
            java.lang.String r0 = "nodeList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.bytedance.android.livesdkapi.init.LiveInitAssistant r0 = com.bytedance.android.livesdkapi.init.LiveInitAssistant.INSTANCE
            r0.getClass()
            X.17zn r0 = com.bytedance.android.livesdkapi.init.LiveInitAssistant.LJII
            boolean r0 = r0.LIZIZ
            if (r0 == 0) goto L17
            com.bytedance.livesdk.init.LiveInitExecutorProxy r1 = com.bytedance.livesdk.init.LiveInitExecutorProxy.INSTANCE
            java.lang.String r0 = "AbsSessionEngine"
            r1.ensureLazy(r0)
        L17:
            com.bytedance.android.livesdk.room.LiveSessionStateManager r0 = r8.LIZIZ
            com.bytedance.android.livesdk.room.data.LiveContext r2 = r0.getContext()
            X.04Zk r2 = (X.C1161304Zk) r2
            r8.LIZ = r2
            java.lang.String r6 = ""
            if (r2 == 0) goto L41
            r2.LJIIJJI = r10
            r2.LJIIIIZZ = r9
            long r0 = X.C1131304Nw.LIZ(r9)
            r2.LIZLLL = r0
            android.os.Bundle r1 = com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt.getEnterLiveExtra(r9)
            if (r1 != 0) goto Lcb
            r0 = r6
        L36:
            r2.LJ = r0
            android.os.Bundle r1 = com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt.getEnterLiveExtra(r9)
            if (r1 != 0) goto Lc3
            r0 = r6
        L3f:
            r2.LJFF = r0
        L41:
            if (r12 == 0) goto L4c
            X.04Zk r1 = r8.LIZ
            if (r1 == 0) goto L4c
            java.lang.Class<X.0Afk> r0 = X.InterfaceC272730Afk.class
            r1.LIZJ(r0, r12)
        L4c:
            com.bytedance.android.livesdk.room.LiveSessionStateManager r0 = r8.LIZIZ
            r0.addBusinessUnit(r13)
            X.04Zk r2 = r8.LIZ
            if (r2 == 0) goto L5f
            java.lang.Class<X.04JT> r1 = X.C04JT.class
            com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session.RealSessionCallbackService r0 = new com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session.RealSessionCallbackService
            r0.<init>(r2, r8)
            r2.LIZJ(r1, r0)
        L5f:
            X.04JT r0 = r8.LIZJ()
            if (r0 == 0) goto L68
            r0.EV0()
        L68:
            X.04Nz r2 = new X.04Nz
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            X.04Zk r1 = r8.LIZ
            if (r1 == 0) goto L76
            java.lang.String r4 = r1.LJFF
            if (r4 != 0) goto L79
        L76:
            r4 = r6
            if (r1 == 0) goto L7e
        L79:
            java.lang.String r0 = r1.LJ
            if (r0 == 0) goto L7e
            r6 = r0
        L7e:
            r7 = r5
            r2.<init>(r3, r4, r5, r6, r7)
            if (r1 == 0) goto L86
            r1.LJIJ = r2
        L86:
            com.bytedance.android.livesdk.room.LiveSessionStateManager r1 = r8.LIZIZ
            com.bytedance.android.livesdk.room.state.LiveSessionState r0 = com.bytedance.android.livesdk.room.state.LiveSessionState.SESSION_PRE_START_CREATE
            r1.transition(r0)
            r0 = 0
            if (r9 == 0) goto Lc1
            java.lang.String r1 = "enter_preview_smooth"
            r0 = 0
            boolean r0 = r9.getBoolean(r1, r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
            java.lang.String r2 = "live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME"
            r0 = -1
            long r0 = r9.getLong(r2, r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        La7:
            X.04Zk r2 = r8.LIZ
            if (r2 == 0) goto Lb9
            r2.LJIIJ = r0
            long r0 = X.C1131304Nw.LIZ(r9)
            r2.LIZLLL = r0
            r2.LJIILJJIL = r9
            r2.LJIIL = r11
            r2.LJIIIZ = r3
        Lb9:
            com.bytedance.android.livesdk.room.LiveSessionStateManager r1 = r8.LIZIZ
            com.bytedance.android.livesdk.room.state.LiveSessionState r0 = com.bytedance.android.livesdk.room.state.LiveSessionState.SESSION_PRE_SESSION_INIT
            r1.transition(r0)
            return
        Lc1:
            r3 = r0
            goto La7
        Lc3:
            java.lang.String r0 = "enter_method"
            java.lang.String r0 = r1.getString(r0, r6)
            goto L3f
        Lcb:
            java.lang.String r0 = "enter_from_merge"
            java.lang.String r0 = r1.getString(r0, r6)
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.newcontainer.business.boot.room.engin.session.AbsSessionEngine.LIZLLL(android.os.Bundle, android.app.Activity, androidx.fragment.app.Fragment, X.0Afk, java.util.List):void");
    }
}
