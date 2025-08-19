package X;

/* renamed from: X.0uVX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710640uVX {
    public final C1710730uVg LIZ = new C1710730uVg();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00b3  */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, androidx.constraintlayout.widget.ConstraintLayout] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<? extends X.InterfaceC1710670uVa<? extends X.C05I4>> r13, java.util.List<? extends X.InterfaceC1710680uVb> r14, X.InterfaceC581950MlK r15, int r16, android.view.ViewGroup r17) {
        /*
            r12 = this;
            r7 = r15
            java.lang.String r0 = "cellUIS"
            r5 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "containerHolders"
            r6 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "holderContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "parent"
            r8 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0uVg r0 = r12.LIZ
            r0.getClass()
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            com.im.platform.PlatformAbility r4 = com.im.platform.PlatformAbility.LIZIZ
            X.0vI1 r1 = r4.getApplication()
            android.content.Context r0 = r8.getContext()
            java.lang.String r2 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            boolean r0 = r1.LJIILIIL(r0)
            r3 = 1
            r10 = r16
            if (r0 != 0) goto Lb3
            X.0vSC r1 = r4.getFont()
            android.content.Context r0 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            boolean r0 = r1.LJIIIZ(r0)
            if (r0 != 0) goto Lb3
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpPrecise.LIZIZ()
            if (r0 == 0) goto Laa
            int r0 = com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpPrecise.LIZ()
            r1 = 4
            r0 = r0 & 4
            if (r0 != r1) goto Lb3
        L5b:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellLayout$layoutHolder$cellHolderMapData$1 r4 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellLayout$layoutHolder$cellHolderMapData$1
            r11 = 0
            r0 = r4
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            java.lang.Object r1 = kotlinx.coroutines.BuildersKt.runBlocking$default(r11, r0, r3, r11)
            X.0uVk r1 = (X.C1710770uVk) r1
        L68:
            T r3 = r9.element
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
            if (r3 == 0) goto L8f
            r0 = 0
            r3.setClipChildren(r0)
            android.content.Context r0 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            X.C1710730uVg.LIZIZ(r3, r1)
            X.0uVq r0 = X.C1710830uVq.LIZ
            android.content.Context r1 = r8.getContext()
            java.lang.String r0 = "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            X.C1710830uVq.LJ(r1, r3)
            r8.addView(r3)
        L8f:
            java.util.Iterator r3 = r6.iterator()
        L93:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lcc
            java.lang.Object r1 = r3.next()
            X.0uVb r1 = (X.InterfaceC1710680uVb) r1
            android.content.Context r0 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            r1.viewCreated(r0, r8)
            goto L93
        Laa:
            com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpNormal r0 = com.ss.android.ugc.aweme.im.abtest.ABCellViewHolderExpNormal.INSTANCE
            boolean r0 = r0.isToMapOptOpen()
            if (r0 == 0) goto Lb3
            goto L5b
        Lb3:
            X.0uVY r1 = new X.0uVY
            r1.<init>(r10)
            android.content.Context r0 = r8.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r1.LIZ(r0, r8)
            r9.element = r0
            X.0uVR r7 = (X.C1710580uVR) r7
            X.0uVk r1 = com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellLayoutKt.LJ(r5, r6, r7, r8)
            goto L68
        Lcc:
            java.util.Iterator r1 = r5.iterator()
        Ld0:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Le3
            java.lang.Object r0 = r1.next()
            X.0uVa r0 = (X.InterfaceC1710670uVa) r0
            r0.viewCreated(r8)
            r0.setClickListener(r8)
            goto Ld0
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1710640uVX.LIZ(java.util.List, java.util.List, X.0MlK, int, android.view.ViewGroup):void");
    }
}
