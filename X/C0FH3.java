package X;

import android.view.ViewGroup;

/* renamed from: X.0FH3, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FH3 {
    public static final ViewGroup.LayoutParams LIZ = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.compose.ui.platform.WrappedComposition LIZ(androidx.compose.ui.platform.AbstractComposeView r10, X.AbstractC2386651IOe r11, androidx.compose.runtime.internal.ComposableLambdaImpl r12) {
        /*
            java.util.concurrent.atomic.AtomicBoolean r0 = X.C374730Efs.LIZ
            r3 = 0
            r1 = 1
            boolean r0 = r0.compareAndSet(r3, r1)
            r5 = 0
            if (r0 == 0) goto L41
            r0 = 6
            kotlinx.coroutines.channels.Channel r1 = kotlinx.coroutines.channels.ChannelKt.Channel$default(r1, r5, r5, r0, r5)
            kotlin.Lazy<kotlin.coroutines.CoroutineContext> r0 = androidx.compose.ui.platform.AndroidUiDispatcher.k
            java.lang.Object r0 = r0.getValue()
            kotlin.coroutines.CoroutineContext r0 = (kotlin.coroutines.CoroutineContext) r0
            kotlinx.coroutines.CoroutineScope r4 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1 r7 = new androidx.compose.ui.platform.GlobalSnapshotManager$ensureStarted$1
            r7.<init>(r1, r5)
            r8 = 3
            r6 = r5
            r9 = r5
            kotlinx.coroutines.BuildersKt.launch$default(r4, r5, r6, r7, r8, r9)
            kotlin.jvm.internal.ALambdaS892S0100000_8 r2 = new kotlin.jvm.internal.ALambdaS892S0100000_8
            r0 = 82
            r2.<init>(r1, r0)
            java.lang.Object r1 = androidx.compose.runtime.snapshots.SnapshotKt.LIZJ
            monitor-enter(r1)
            java.util.List<? extends kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit>> r0 = androidx.compose.runtime.snapshots.SnapshotKt.LJIIIIZZ     // Catch: java.lang.Throwable -> L3a
            java.util.List r0 = kotlin.collections.CollectionsKt.plus(r0, r2)     // Catch: java.lang.Throwable -> L3a
            androidx.compose.runtime.snapshots.SnapshotKt.LJIIIIZZ = r0     // Catch: java.lang.Throwable -> L3a
            goto L3d
        L3a:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L3d:
            monitor-exit(r1)
            androidx.compose.runtime.snapshots.SnapshotKt.LIZIZ()
        L41:
            int r0 = r10.getChildCount()
            if (r0 <= 0) goto L97
            android.view.View r4 = r10.getChildAt(r3)
            boolean r0 = r4 instanceof androidx.compose.ui.platform.AndroidComposeView
            if (r0 == 0) goto L53
            androidx.compose.ui.platform.AndroidComposeView r4 = (androidx.compose.ui.platform.AndroidComposeView) r4
            if (r4 != 0) goto L68
        L53:
            androidx.compose.ui.platform.AndroidComposeView r4 = new androidx.compose.ui.platform.AndroidComposeView
            android.content.Context r1 = r10.getContext()
            kotlin.coroutines.CoroutineContext r0 = r11.LJII()
            r4.<init>(r1, r0)
            r4.getView()
            android.view.ViewGroup$LayoutParams r0 = X.C0FH3.LIZ
            r10.addView(r4, r0)
        L68:
            X.0FGx r1 = new X.0FGx
            androidx.compose.ui.node.LayoutNode r0 = r4.getRoot()
            r1.<init>(r0)
            X.1IOU r3 = new X.1IOU
            r3.<init>(r11, r1)
            r4.getView()
            r2 = 2131413771(0x7f0acb0b, float:1.8448772E38)
            java.lang.Object r1 = r4.getTag(r2)
            boolean r0 = r1 instanceof androidx.compose.ui.platform.WrappedComposition
            if (r0 == 0) goto L88
            androidx.compose.ui.platform.WrappedComposition r1 = (androidx.compose.ui.platform.WrappedComposition) r1
            if (r1 != 0) goto L93
        L88:
            androidx.compose.ui.platform.WrappedComposition r1 = new androidx.compose.ui.platform.WrappedComposition
            r1.<init>(r4, r3)
            r4.getView()
            r4.setTag(r2, r1)
        L93:
            r1.LJ(r12)
            return r1
        L97:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r10)
            goto L53
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FH3.LIZ(androidx.compose.ui.platform.AbstractComposeView, X.1IOe, androidx.compose.runtime.internal.ComposableLambdaImpl):androidx.compose.ui.platform.WrappedComposition");
    }
}
