package X;

import android.content.ComponentCallbacks2;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m1V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384500m1V implements InterfaceC714370RtQ {
    public final C1384470m1S a;

    public C1384500m1V(C1384470m1S textCopyViewWrapper) {
        Intrinsics.checkNotNullParameter(textCopyViewWrapper, "textCopyViewWrapper");
        this.a = textCopyViewWrapper;
    }

    public final void LIZ(boolean z) {
        C0XIN c0xin;
        C0XIN c0xin2;
        if (z) {
            ComponentCallbacks2 currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof C0XIN) && (c0xin2 = (C0XIN) currentActivity) != null) {
                c0xin2.registerActivityOnKeyDownListener(this);
                return;
            }
            return;
        }
        ComponentCallbacks2 currentActivity2 = AppMonitor.INSTANCE.getCurrentActivity();
        if (!(currentActivity2 instanceof C0XIN) || (c0xin = (C0XIN) currentActivity2) == null) {
            return;
        }
        c0xin.unRegisterActivityOnKeyDownListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    @Override // X.InterfaceC714370RtQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onKeyDown(int r7, android.view.KeyEvent r8) {
        /*
            r6 = this;
            r0 = 4
            r5 = 1
            r4 = 0
            if (r7 != r0) goto L39
            X.0m1S r1 = r6.a
            boolean r0 = r1.LJIIL
            if (r0 == 0) goto L39
            r1.LIZJ(r5)
            r0 = 1
        Lf:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            boolean r3 = r1.booleanValue()
            if (r3 == 0) goto L36
            X.0XNK r2 = X.C0XNK.LJII
            r0 = 2
            java.lang.String[] r1 = new java.lang.String[r0]
            java.lang.String r0 = java.lang.String.valueOf(r7)
            r1[r4] = r0
            if (r8 == 0) goto L37
            java.lang.String r0 = r8.toString()
        L2f:
            r1[r5] = r0
            java.lang.String r0 = "onKeyDown"
            r2.LJIILIIL(r0, r4, r1)
        L36:
            return r3
        L37:
            r0 = 0
            goto L2f
        L39:
            r0 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1384500m1V.onKeyDown(int, android.view.KeyEvent):boolean");
    }
}
