package X;

/* renamed from: X.0FBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390280FBv {
    public final C02NF<C0FC0, C0FC1> LIZ = new C02NF<>(16);
    public final C0FCJ<C0FC0, C0FC1> LIZIZ = new C0FCJ<>(0);
    public final C02NG LIZJ = new C02NG();

    public final C0FC1 LIZ(C0FC8 c0fc8, InterfaceC376330EiS interfaceC376330EiS) {
        C0FC1 c0fc1LIZ;
        interfaceC376330EiS.getCacheKey();
        C0FC0 c0fc0 = new C0FC0(c0fc8, null);
        synchronized (this.LIZJ) {
            c0fc1LIZ = this.LIZ.LIZ(c0fc0);
            if (c0fc1LIZ == null) {
                c0fc1LIZ = this.LIZIZ.LIZ(c0fc0);
            }
        }
        return c0fc1LIZ;
    }

    public static void LIZIZ(C390280FBv c390280FBv, C0FC8 c0fc8, InterfaceC376330EiS interfaceC376330EiS, Object obj) {
        interfaceC376330EiS.getCacheKey();
        C0FC0 c0fc0 = new C0FC0(c0fc8, null);
        synchronized (c390280FBv.LIZJ) {
            if (obj == null) {
            } else {
                c390280FBv.LIZ.LIZIZ(c0fc0, new C0FC1(obj));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C0FC8 r9, X.InterfaceC376330EiS r10, kotlin.jvm.functions.Function1 r11, kotlin.coroutines.Continuation r12) {
        /*
            r8 = this;
            boolean r0 = r12 instanceof androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1
            if (r0 == 0) goto L69
            r7 = r12
            androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1 r7 = (androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L69
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r2 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L33
            if (r0 != r4) goto L96
            boolean r1 = r7.Z$0
            java.lang.Object r3 = r7.L$1
            X.0FC0 r3 = (X.C0FC0) r3
            java.lang.Object r0 = r7.L$0
            X.0FBv r0 = (X.C390280FBv) r0
            kotlin.ResultKt.throwOnFailure(r2)
        L2d:
            X.02NG r4 = r0.LIZJ
            monitor-enter(r4)
            if (r2 != 0) goto L7a
            goto L6f
        L33:
            kotlin.ResultKt.throwOnFailure(r2)
            X.0FC0 r3 = new X.0FC0
            r10.getCacheKey()
            r3.<init>(r9, r5)
            X.02NG r1 = r8.LIZJ
            monitor-enter(r1)
            X.02NF<X.0FC0, X.0FC1> r0 = r8.LIZ     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = r0.LIZ(r3)     // Catch: java.lang.Throwable -> La2
            X.0FC1 r0 = (X.C0FC1) r0     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto L53
            X.0FCJ<X.0FC0, X.0FC1> r0 = r8.LIZIZ     // Catch: java.lang.Throwable -> La2
            java.lang.Object r0 = r0.LIZ(r3)     // Catch: java.lang.Throwable -> La2
            X.0FC1 r0 = (X.C0FC1) r0     // Catch: java.lang.Throwable -> La2
        L53:
            if (r0 == 0) goto L56
            goto L9e
        L56:
            monitor-exit(r1)
            r7.L$0 = r8
            r7.L$1 = r3
            r1 = 0
            r7.Z$0 = r1
            r7.label = r4
            java.lang.Object r2 = r11.invoke(r7)
            if (r2 != r6) goto L67
            return r6
        L67:
            r0 = r8
            goto L2d
        L69:
            androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1 r7 = new androidx.compose.ui.text.font.AsyncTypefaceCache$runCached$1
            r7.<init>(r8, r12)
            goto L12
        L6f:
            X.0FCJ<X.0FC0, X.0FC1> r1 = r0.LIZIZ     // Catch: java.lang.Throwable -> L93
            X.0FC1 r0 = new X.0FC1     // Catch: java.lang.Throwable -> L93
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L93
            r1.LIZLLL(r3, r0)     // Catch: java.lang.Throwable -> L93
            goto L91
        L7a:
            if (r1 == 0) goto L87
            X.0FCJ<X.0FC0, X.0FC1> r1 = r0.LIZIZ     // Catch: java.lang.Throwable -> L93
            X.0FC1 r0 = new X.0FC1     // Catch: java.lang.Throwable -> L93
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L93
            r1.LIZLLL(r3, r0)     // Catch: java.lang.Throwable -> L93
            goto L91
        L87:
            X.02NF<X.0FC0, X.0FC1> r1 = r0.LIZ     // Catch: java.lang.Throwable -> L93
            X.0FC1 r0 = new X.0FC1     // Catch: java.lang.Throwable -> L93
            r0.<init>(r2)     // Catch: java.lang.Throwable -> L93
            r1.LIZIZ(r3, r0)     // Catch: java.lang.Throwable -> L93
        L91:
            monitor-exit(r4)
            return r2
        L93:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L96:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L9e:
            java.lang.Object r0 = r0.LIZ     // Catch: java.lang.Throwable -> La2
            monitor-exit(r1)
            return r0
        La2:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C390280FBv.LIZJ(X.0FC8, X.0EiS, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
