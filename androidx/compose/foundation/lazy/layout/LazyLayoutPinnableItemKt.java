package androidx.compose.foundation.lazy.layout;

/* loaded from: classes54.dex */
public final class LazyLayoutPinnableItemKt {
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.lang.Object r8, int r9, X.C0FAS r10, kotlin.jvm.functions.Function2<? super X.C0F5S, ? super java.lang.Integer, kotlin.Unit> r11, X.C0F5S r12, int r13) {
        /*
            r0 = -2079116560(0xffffffff841332f0, float:-1.7303156E-36)
            r1 = r12
            androidx.compose.runtime.ComposerImpl r3 = r1.LJIJJLI(r0)
            r0 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r3.LJIILJJIL(r0)
            r8 = r8
            boolean r1 = r3.LJIIJJI(r8)
            r10 = r10
            boolean r0 = r3.LJIIJJI(r10)
            r1 = r1 | r0
            java.lang.Object r5 = r3.LJII()
            if (r1 != 0) goto L28
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r5 != r0) goto L30
        L28:
            X.0F0d r5 = new X.0F0d
            r5.<init>(r8, r10)
            r3.LJIILIIL(r5)
        L30:
            r2 = 0
            r3.LJJJJ(r2)
            X.0F0d r5 = (X.C387240F0d) r5
            androidx.compose.runtime.ParcelableSnapshotMutableIntState r0 = r5.LIZJ
            r9 = r9
            r0.LJ(r9)
            X.0Exy r4 = androidx.compose.ui.layout.PinnableContainerKt.LIZ
            java.lang.Object r1 = r3.LJIILLIIL(r4)
            X.0Ebg r1 = (X.InterfaceC372130Ebg) r1
            X.0FR4 r7 = X.C0FQP.LIZ()
            X.0FR4 r6 = r7.LJIIIZ()     // Catch: java.lang.Throwable -> Lcf
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r5.LJFF     // Catch: java.lang.Throwable -> Lca
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lca
            X.0Ebg r0 = (X.InterfaceC372130Ebg) r0     // Catch: java.lang.Throwable -> Lca
            if (r1 == r0) goto L7c
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r5.LJFF     // Catch: java.lang.Throwable -> Lca
            r0.setValue(r1)     // Catch: java.lang.Throwable -> Lca
            int r0 = r5.LIZ()     // Catch: java.lang.Throwable -> Lca
            if (r0 <= 0) goto L7c
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r5.LJ     // Catch: java.lang.Throwable -> Lca
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lca
            X.0Ebi r0 = (X.InterfaceC372150Ebi) r0     // Catch: java.lang.Throwable -> Lca
            if (r0 == 0) goto L6e
            r0.release()     // Catch: java.lang.Throwable -> Lca
        L6e:
            if (r1 == 0) goto L71
            goto L73
        L71:
            r1 = 0
            goto L77
        L73:
            X.0F0d r1 = r1.LIZJ()     // Catch: java.lang.Throwable -> Lca
        L77:
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = r5.LJ     // Catch: java.lang.Throwable -> Lca
            r0.setValue(r1)     // Catch: java.lang.Throwable -> Lca
        L7c:
            X.C0FR4.LJIILL(r6)     // Catch: java.lang.Throwable -> Lcf
            r7.LIZJ()
            r0 = -913235405(0xffffffffc9912233, float:-1188934.4)
            r3.LJIILJJIL(r0)
            boolean r0 = r3.LJIIJJI(r5)
            java.lang.Object r1 = r3.LJII()
            if (r0 != 0) goto L9b
            X.0F5X r0 = X.C0F5S.LIZ
            r0.getClass()
            X.0F5Y r0 = X.C0F5X.LIZIZ
            if (r1 != r0) goto La5
        L9b:
            kotlin.jvm.internal.ALambdaS892S0100000_8 r1 = new kotlin.jvm.internal.ALambdaS892S0100000_8
            r0 = 28
            r1.<init>(r5, r0)
            r3.LJIILIIL(r1)
        La5:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            r3.LJJJJ(r2)
            X.C385290Ewu.LIZIZ(r5, r1, r3)
            X.0FOm r1 = r4.LIZIZ(r5)
            r12 = r13
            int r0 = r12 >> 6
            r0 = r0 & 112(0x70, float:1.57E-43)
            r2 = r2 | r0
            r11 = r11
            androidx.compose.runtime.CompositionLocalKt.LIZ(r1, r11, r3, r2)
            X.1IOV r0 = r3.LJJJJJL()
            if (r0 == 0) goto Lc9
            kotlin.jvm.internal.ALambdaS6S0302000_8 r7 = new kotlin.jvm.internal.ALambdaS6S0302000_8
            r13 = 1
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r0.LIZLLL = r7
        Lc9:
            return
        Lca:
            r0 = move-exception
            X.C0FR4.LJIILL(r6)     // Catch: java.lang.Throwable -> Lcf
            throw r0     // Catch: java.lang.Throwable -> Lcf
        Lcf:
            r0 = move-exception
            r7.LIZJ()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.LazyLayoutPinnableItemKt.LIZ(java.lang.Object, int, X.0FAS, kotlin.jvm.functions.Function2, X.0F5S, int):void");
    }
}
