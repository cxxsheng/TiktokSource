package X;

import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534980pwD {
    public static boolean LIZJ;
    public C1535510px4 LIZ;
    public FragmentActivity LIZIZ;

    public final void LIZ() {
        C1535510px4 c1535510px4 = this.LIZ;
        FragmentActivity fragmentActivity = null;
        if (c1535510px4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentHolder");
            c1535510px4 = null;
        }
        if (c1535510px4.LIZIZ.canBackPress()) {
            FragmentActivity fragmentActivity2 = this.LIZIZ;
            if (fragmentActivity2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("annieXActivity");
            } else {
                fragmentActivity = fragmentActivity2;
            }
            fragmentActivity.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(int r12, android.content.Intent r13, androidx.fragment.app.FragmentActivity r14) {
        /*
            r11 = this;
            java.lang.String r0 = "activity"
            r5 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "intent"
            r9 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "bundle_annie_x_bid"
            java.lang.String r8 = r9.getStringExtra(r0)
            if (r8 != 0) goto L16
            java.lang.String r8 = "default_bid"
        L16:
            java.lang.String r0 = "session_id"
            java.lang.String r2 = r9.getStringExtra(r0)
            if (r2 != 0) goto L20
            java.lang.String r2 = ""
        L20:
            java.lang.String r0 = "bullet_bid_AnnieXPageHelper"
            boolean r0 = X.C1521950pbC.LIZ(r5, r8, r0)
            if (r0 != 0) goto L4a
            boolean r0 = com.bytedance.ies.bullet.service.base.IConditionCallKt.enableAnnieXLitePageClose()
            if (r0 == 0) goto L4a
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r2 = "bullet_bid_AnnieXPageHelper"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryInitAnnieXIfNeed failed, bid = "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r3.i(r2, r1, r0, r0)
            r5.finish()
            return
        L4a:
            com.bytedance.android.anniex.assemble.AnnieX r1 = com.bytedance.android.anniex.assemble.AnnieX.INSTANCE
            java.lang.Class<com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService> r0 = com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService.class
            r1.getClass()
            com.bytedance.android.anniex.base.service.IAnnieXService r1 = com.bytedance.android.anniex.assemble.AnnieX.LJI(r0, r8)
            boolean r0 = com.bytedance.ies.bullet.service.base.IConditionCallKt.getEnableLitePageBidOpt()
            r3 = 0
            if (r0 != 0) goto L5d
            r1 = r3
        L5d:
            com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService r1 = (com.bytedance.android.anniex.ability.service.IAnnieXLifecycleConfigService) r1
            if (r1 == 0) goto L73
            X.0pxQ r6 = r1.LJJIJL()
            android.net.Uri r0 = r9.getData()
            X.0pwb r7 = r1.LJJJJI(r0)
            if (r7 != 0) goto L87
        L6f:
            X.0pjX r1 = X.C1527120pjX.LIZ
            monitor-enter(r1)
            goto L75
        L73:
            r6 = r3
            goto L6f
        L75:
            android.util.LruCache<java.lang.String, X.0pwb> r0 = X.C1527120pjX.LIZIZ     // Catch: java.lang.Throwable -> L83
            java.lang.Object r7 = r0.get(r2)     // Catch: java.lang.Throwable -> L83
            X.0pwb r7 = (X.AbstractC1535220pwb) r7     // Catch: java.lang.Throwable -> L83
            if (r7 == 0) goto L86
            r0.remove(r2)     // Catch: java.lang.Throwable -> L83
            goto L86
        L83:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L86:
            monitor-exit(r1)
        L87:
            r11.LIZIZ = r5
            kotlin.jvm.internal.ALambdaS26S1400000_31 r4 = new kotlin.jvm.internal.ALambdaS26S1400000_31
            r10 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10)
            X.0px7 r0 = new X.0px7
            r0.<init>()
            r4.invoke(r0)
            X.0px4 r1 = new X.0px4
            r1.<init>(r0)
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.anniex.container.holder.AnnieXFragmentHolder"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r11.LIZ = r1
            androidx.fragment.app.FragmentManager r0 = r5.getSupportFragmentManager()
            androidx.fragment.app.FragmentTransaction r1 = r0.beginTransaction()
            X.0px4 r0 = r11.LIZ
            java.lang.String r2 = "fragmentHolder"
            if (r0 != 0) goto Lb5
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        Lb5:
            com.bytedance.android.anniex.container.ui.AnnieXFragment r0 = r0.LIZJ()
            r1.replace(r12, r0)
            r1.commit()
            android.net.Uri r1 = r9.getData()
            if (r1 == 0) goto Ld8
            X.0px4 r0 = r11.LIZ
            if (r0 != 0) goto Ld9
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
        Lcc:
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "it.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r3.LIZIZ(r1)
        Ld8:
            return
        Ld9:
            r3 = r0
            goto Lcc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1534980pwD.LIZIZ(int, android.content.Intent, androidx.fragment.app.FragmentActivity):void");
    }
}
