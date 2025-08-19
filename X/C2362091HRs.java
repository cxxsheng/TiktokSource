package X;

import android.content.Context;
import android.view.OrientationEventListener;

/* renamed from: X.1HRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2362091HRs extends OrientationEventListener {
    public int LIZ;
    public final /* synthetic */ C2362101HRt LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054  */
    @Override // android.view.OrientationEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onOrientationChanged(int r9) {
        /*
            r8 = this;
            if (r9 < 0) goto Lc0
            r0 = 360(0x168, float:5.04E-43)
            if (r9 >= r0) goto Lc0
            X.1HRt r0 = r8.LIZIZ
            r0.getClass()
            r3 = 0
            r7 = 9
            r6 = 8
            r5 = 1
            r4 = -1
            r2 = 10
            if (r9 <= r2) goto L54
            int r1 = 360 - r9
            X.1HRt r0 = r8.LIZIZ
            r0.getClass()
            if (r1 <= r2) goto L54
            int r0 = r9 + (-90)
            int r1 = java.lang.Math.abs(r0)
            X.1HRt r0 = r8.LIZIZ
            r0.getClass()
            if (r1 > r2) goto L33
            r2 = 8
        L2e:
            int r0 = r8.LIZ
            if (r0 != r2) goto L56
            return
        L33:
            int r0 = r9 + (-180)
            int r1 = java.lang.Math.abs(r0)
            X.1HRt r0 = r8.LIZIZ
            r0.getClass()
            if (r1 > r2) goto L43
            r2 = 9
            goto L2e
        L43:
            int r0 = r9 + (-270)
            int r1 = java.lang.Math.abs(r0)
            X.1HRt r0 = r8.LIZIZ
            r0.getClass()
            if (r1 > r2) goto L52
            r2 = 0
            goto L2e
        L52:
            r2 = -1
            goto L2e
        L54:
            r2 = 1
            goto L2e
        L56:
            if (r0 == r4) goto L88
            if (r0 == r5) goto L7f
            if (r0 == r7) goto L7f
            if (r0 == 0) goto L84
            if (r0 == r6) goto L84
        L60:
            if (r2 == r4) goto Lc0
            X.1HRt r0 = r8.LIZIZ
            com.bytedance.common.utility.collection.WeakContainer<X.1HRv> r0 = r0.LIZLLL
            java.util.Iterator r1 = r0.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L6f:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r0 = r1.next()
            X.1HRv r0 = (X.InterfaceC2362121HRv) r0
            r0.LIZ(r2, r3)
            goto L6f
        L7f:
            if (r2 == r6) goto L88
            if (r2 != 0) goto L60
            goto L88
        L84:
            if (r2 == r5) goto L88
            if (r2 != r7) goto L60
        L88:
            r3 = 1
            goto L60
        L8a:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onOrientationChanged:  cur = "
            r1.append(r0)
            int r0 = r8.LIZ
            java.lang.String r0 = X.C2405331IzA.LIZIZ(r0)
            r1.append(r0)
            java.lang.String r0 = " target "
            r1.append(r0)
            java.lang.String r0 = X.C2405331IzA.LIZIZ(r2)
            r1.append(r0)
            java.lang.String r0 = ", isScreenModeChange "
            r1.append(r0)
            r1.append(r3)
            r0 = 32
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ScreenOrientationHelper"
            X.C844080Wx9.LIZ(r0, r1)
            r8.LIZ = r2
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2362091HRs.onOrientationChanged(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2362091HRs(C2362101HRt c2362101HRt, Context context) {
        super(context);
        this.LIZIZ = c2362101HRt;
        this.LIZ = -1;
    }
}
