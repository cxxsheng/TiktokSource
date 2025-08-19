package X;

import android.content.Context;
import android.view.OrientationEventListener;

/* renamed from: X.04Jx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public class C1121004Jx extends OrientationEventListener {
    public int LIZ;
    public final /* synthetic */ C04MM LIZIZ;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    @Override // android.view.OrientationEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onOrientationChanged(int r4) {
        /*
            r3 = this;
            if (r4 < 0) goto L7b
            r0 = 360(0x168, float:5.04E-43)
            if (r4 >= r0) goto L7b
            r1 = -1
            X.04MM r0 = r3.LIZIZ
            r0.getClass()
            r0 = 350(0x15e, float:4.9E-43)
            if (r4 > r0) goto L5d
            X.04MM r0 = r3.LIZIZ
            r0.getClass()
            r0 = 10
            if (r4 < r0) goto L5d
            X.04MM r0 = r3.LIZIZ
            r0.getClass()
            r0 = 80
            if (r4 <= r0) goto L32
            X.04MM r0 = r3.LIZIZ
            r0.getClass()
            r0 = 100
            if (r4 >= r0) goto L32
            r2 = 8
        L2d:
            int r0 = r3.LIZ
            if (r0 != r2) goto L5f
            return
        L32:
            X.04MM r0 = r3.LIZIZ
            r0.getClass()
            r0 = 170(0xaa, float:2.38E-43)
            if (r4 <= r0) goto L47
            X.04MM r0 = r3.LIZIZ
            r0.getClass()
            r0 = 190(0xbe, float:2.66E-43)
            if (r4 >= r0) goto L47
            r2 = 9
            goto L2d
        L47:
            X.04MM r0 = r3.LIZIZ
            r0.getClass()
            r0 = 260(0x104, float:3.64E-43)
            if (r4 <= r0) goto L5b
            X.04MM r0 = r3.LIZIZ
            r0.getClass()
            r0 = 280(0x118, float:3.92E-43)
            if (r4 >= r0) goto L5b
            r2 = 0
            goto L2d
        L5b:
            r2 = -1
            goto L2d
        L5d:
            r2 = 1
            goto L2d
        L5f:
            if (r2 == r1) goto L7b
            r3.LIZ = r2
            X.04MM r0 = r3.LIZIZ
            com.bytedance.common.utility.collection.WeakContainer<X.04ML> r0 = r0.LIZ
            java.util.Iterator r1 = r0.iterator()
        L6b:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r1.next()
            X.04ML r0 = (X.C04ML) r0
            r0.onScreenOrientationChanged(r2)
            goto L6b
        L7b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1121004Jx.onOrientationChanged(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1121004Jx(C04MM c04mm, Context context) {
        super(context);
        this.LIZIZ = c04mm;
        this.LIZ = -1;
    }
}
