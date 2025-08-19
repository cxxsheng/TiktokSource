package androidx.compose.ui.layout;

import X.C0F11;
import X.C0F3U;
import X.C0F4Z;
import X.C0FCX;
import X.C0FI0;
import X.C0FK7;
import X.C391780FHp;
import X.InterfaceC387300F0j;
import X.InterfaceC387420F0v;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class IntermediateLayoutModifierNode extends C0FK7 implements C0FI0 {
    @Override // X.C0FI0
    public final /* synthetic */ int LJJJZ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZ(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJJLJ(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZIZ(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJLIIL(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZLLL(this, c0f11, c0f4z, i);
    }

    @Override // X.C0FI0
    public final /* synthetic */ int LJLILLLLZI(C0F11 c0f11, C0F4Z c0f4z, int i) {
        return C391780FHp.LIZJ(this, c0f11, c0f4z, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0088, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e A[PHI: r4
      0x006e: PHI (r4v2 X.0FLp) = (r4v1 X.0FLp), (r4v1 X.0FLp), (r4v1 X.0FLp), (r4v4 X.0FLp) binds: [B:19:0x0036, B:21:0x003d, B:23:0x0041, B:38:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C0FK7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLZ() {
        /*
            r9 = this;
            androidx.compose.ui.node.NodeCoordinator r0 = r9.h
            r8 = 0
            if (r0 == 0) goto L96
            X.0FHG r0 = r0.LJLJJL()
            if (r0 == 0) goto L96
            X.0FHH r0 = r0.l
            if (r0 == 0) goto L96
            X.C0FK2.LJ(r9)
            X.0FK7 r1 = r9.a
            boolean r0 = r1.f1548m
            if (r0 == 0) goto L8b
            X.0FK7 r7 = r1.e
            androidx.compose.ui.node.LayoutNode r6 = X.C0FK2.LJ(r9)
        L1e:
            if (r6 == 0) goto L8a
        L20:
            X.0FK5 r0 = r6.x
            X.0FK7 r0 = r0.LJ
            int r0 = r0.d
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L7b
        L2a:
            if (r7 == 0) goto L7b
            int r0 = r7.c
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L78
            r5 = r7
            r4 = r8
        L34:
            boolean r0 = r5 instanceof androidx.compose.ui.layout.IntermediateLayoutModifierNode
            if (r0 != 0) goto L6e
            int r0 = r5.c
            r0 = r0 & 512(0x200, float:7.175E-43)
            r3 = 1
            if (r0 == 0) goto L6e
            boolean r0 = r5 instanceof X.C0FKA
            if (r0 == 0) goto L6e
            r0 = r5
            X.0FKA r0 = (X.C0FKA) r0
            X.0FK7 r2 = r0.o
            r1 = 0
        L49:
            if (r2 == 0) goto L73
            int r0 = r2.c
            r0 = r0 & 512(0x200, float:7.175E-43)
            if (r0 == 0) goto L56
            int r1 = r1 + 1
            if (r1 != r3) goto L59
            r5 = r2
        L56:
            X.0FK7 r2 = r2.f
            goto L49
        L59:
            if (r4 != 0) goto L64
            X.0FLp r4 = new X.0FLp
            r0 = 16
            X.0FK7[] r0 = new X.C0FK7[r0]
            r4.<init>(r0)
        L64:
            if (r5 == 0) goto L6a
            r4.LIZIZ(r5)
            r5 = r8
        L6a:
            r4.LIZIZ(r2)
            goto L56
        L6e:
            X.0FK7 r5 = X.C0FK2.LIZJ(r4)
            goto L75
        L73:
            if (r1 != r3) goto L6e
        L75:
            if (r5 == 0) goto L78
            goto L34
        L78:
            X.0FK7 r7 = r7.e
            goto L2a
        L7b:
            androidx.compose.ui.node.LayoutNode r6 = r6.LJJI()
            if (r6 == 0) goto L8a
            X.0FK5 r0 = r6.x
            if (r0 == 0) goto L88
            X.0FJr r7 = r0.LIZLLL
            goto L20
        L88:
            r7 = r8
            goto L1e
        L8a:
            return
        L8b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitAncestors called on an unattached node"
            r0.toString()
            r1.<init>(r0)
            throw r1
        L96:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "could not fetch lookahead coordinates"
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.layout.IntermediateLayoutModifierNode.LJLZ():void");
    }

    @Override // X.C0FI0
    public final InterfaceC387300F0j LJ(InterfaceC387420F0v interfaceC387420F0v, C0F3U c0f3u, long j) {
        C0FCX c0fcxLJJI = c0f3u.LJJI(j);
        return interfaceC387420F0v.LJJIL(c0fcxLJJI.a, c0fcxLJJI.b, MapsKt__MapsKt.emptyMap(), new ALambdaS892S0100000_8(c0fcxLJJI, 67));
    }
}
