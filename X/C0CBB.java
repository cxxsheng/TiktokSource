package X;

import android.view.ViewGroup;
import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CBB, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CBB {
    public final DataCenter LIZ;
    public final ViewGroup LIZIZ;
    public final C0C62 LIZJ;
    public final InterfaceC314020CCn LIZLLL;
    public final InteractAnimationController LJ;
    public final HashSet<C0CAX> LJFF;
    public final HashMap<Class<? extends C0CAV>, Function3<Class<? extends C0CAV>, C0CCV, C304500Bpt, C0CAV>> LJI;
    public final ArrayList<C0CC7> LJII;
    public C0CAX LJIIIIZZ;
    public List<Integer> LJIIIZ;
    public C0CAX LJIIJ;
    public final List<Integer> LJIIJJI;
    public final List<Integer> LJIIL;
    public C0CAV LJIILIIL;

    public final int LIZ() {
        C0CAX c0cax = this.LJIIIIZZ;
        if (c0cax != null) {
            return c0cax.LIZIZ;
        }
        return 0;
    }

    public final C0C5M LIZIZ() {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C62 c0c62 = this.LIZJ;
        if (c0c62 != null && (interfaceC1702406epLLIIZ = c0c62.LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null) {
            return value.LJJIII();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0035 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(int r5, java.util.List r6, java.lang.Integer r7) {
        /*
            r4 = this;
            java.lang.String r0 = "playModes"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r3 = 1
            if (r7 != 0) goto L14
            X.0CAX r0 = r4.LJIIIIZZ
            if (r0 == 0) goto L12
            int r0 = r0.LIZ
        Le:
            if (r5 == r0) goto L11
            r3 = 0
        L11:
            return r3
        L12:
            r0 = 0
            goto Le
        L14:
            int r2 = r7.intValue()
            X.0CAX r1 = r4.LJIIIIZZ
            if (r1 == 0) goto L3d
            int r0 = r1.LIZ
            if (r5 != r0) goto L3d
            int r0 = r1.LIZIZ
            if (r2 != r0) goto L3d
            r0 = 5
            if (r2 == r0) goto L36
            if (r2 == r3) goto L36
            r0 = 7
            if (r2 == r0) goto L2f
        L2c:
            r0 = 2
            if (r2 != r0) goto L3d
        L2f:
            boolean r0 = com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode.haveDynamicLayoutPlayMode(r6)
            if (r0 == 0) goto L3d
            return r3
        L36:
            boolean r0 = com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode.haveDynamicLayoutPlayMode(r6)
            if (r0 != 0) goto L2c
            return r3
        L3d:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CBB.LIZLLL(int, java.util.List, java.lang.Integer):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final X.C0CCV r25, final java.util.List<java.lang.Integer> r26, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r27) {
        /*
            r24 = this;
            java.lang.String r0 = "switchType"
            r7 = r25
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.0QCx r0 = X.C668690Q4q.LIZ
            kotlin.Pair r1 = X.C668690Q4q.LIZJ(r7)
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r21 = r0.intValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r10 = r0.intValue()
            X.0CCt r0 = X.C314080CCt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r6 = 0
            java.lang.Integer r5 = java.lang.Integer.valueOf(r6)
            r8 = r24
            if (r0 == 0) goto Ldd
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            java.lang.Boolean r1 = r0.isAnchor()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ldd
            boolean r0 = X.C1503405np.LIZJ()
            if (r0 == 0) goto Lf3
            r13 = 0
        L4d:
            boolean r0 = X.C668970Q5s.LJJJJI()
            r3 = 0
            if (r0 == 0) goto L61
            X.0Q1z r0 = X.C667990Q1y.h
            r0.getClass()
            X.0Q1y r0 = X.C668000Q1z.LIZ(r3)
            if (r0 == 0) goto L61
            r0.g = r3
        L61:
            long r0 = java.lang.System.currentTimeMillis()
            X.0Q1r r4 = X.C309840ByV.LIZLLL()
            boolean r2 = r4 instanceof X.C664030PuQ
            if (r2 == 0) goto Ldb
            X.0PuQ r4 = (X.C664030PuQ) r4
            if (r4 == 0) goto L75
            r4.LIZLLL = r0
            r4.LIZ = r6
        L75:
            java.lang.StringBuilder r9 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r2 = "SwitcherSwitchLayoutTs: "
            r9.append(r2)
            if (r4 == 0) goto L86
            long r2 = r4.LIZLLL
            java.lang.Long r3 = java.lang.Long.valueOf(r2)
        L86:
            r9.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r9)
            int r11 = X.C668690Q4q.LJII(r6, r10, r6)
            X.0Q4y r9 = new X.0Q4y
            X.0CCn r2 = r8.LIZLLL
            int r14 = r2.hf()
            boolean r15 = X.C307660Buz.LIZLLL()
            r12 = 0
            kotlin.Triple r2 = new kotlin.Triple
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r3 = "VideoTalkLayoutSwitcher#trySwitchLayout, with switchType = "
            r6.append(r3)
            r6.append(r7)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r6)
            r2.<init>(r5, r5, r3)
            if (r27 == 0) goto Ld8
            java.util.List r18 = r27.getUiFeatureList()
        Lb8:
            r20 = 580(0x244, float:8.13E-43)
            r16 = r12
            r19 = r12
            r17 = r2
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20)
            X.0CBC r2 = new X.0CBC
            r23 = r26
            r16 = r2
            r17 = r0
            r19 = r7
            r20 = r4
            r22 = r8
            r16.<init>()
            X.C668690Q4q.LJIIJ(r9, r2)
            return
        Ld8:
            r18 = 0
            goto Lb8
        Ldb:
            r4 = r3
            goto L75
        Ldd:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r8.LIZ
            if (r2 == 0) goto Lf3
            java.lang.String r1 = "status_bar_is_visible"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Lf3
            boolean r13 = r0.booleanValue()
            goto L4d
        Lf3:
            r13 = 1
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0CBB.LJ(X.0CCV, java.util.List, com.bytedance.android.livesdkapi.depend.message.ClientUIInfo):void");
    }

    public final boolean LIZJ(int i, int i2, List<Integer> oldPlayModes, List<Integer> newPlayModes) {
        Intrinsics.checkNotNullParameter(oldPlayModes, "oldPlayModes");
        Intrinsics.checkNotNullParameter(newPlayModes, "newPlayModes");
        C0CAX c0cax = this.LJIIIIZZ;
        if (c0cax == null || i != c0cax.LIZ || i2 != c0cax.LIZIZ || LinkMicPlayMode.haveDynamicLayoutPlayMode(oldPlayModes) != LinkMicPlayMode.haveDynamicLayoutPlayMode(newPlayModes)) {
            return false;
        }
        return true;
    }

    public C0CBB(DataCenter dataCenter, ViewGroup viewGroup, C0C62 c0c62, InterfaceC314020CCn callback, InteractAnimationController mAnimationController) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(mAnimationController, "mAnimationController");
        this.LIZ = dataCenter;
        this.LIZIZ = viewGroup;
        this.LIZJ = c0c62;
        this.LIZLLL = callback;
        this.LJ = mAnimationController;
        this.LJFF = new HashSet<>();
        this.LJI = new HashMap<>();
        this.LJII = new ArrayList<>();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
    }
}
