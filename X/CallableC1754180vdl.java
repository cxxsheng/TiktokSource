package X;

import java.util.concurrent.Callable;

/* renamed from: X.0vdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class CallableC1754180vdl<V> implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ boolean b;

    public CallableC1754180vdl(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0089  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object call() {
        /*
            r10 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r10.a
            com.bytedance.im.core.model.Conversation r4 = r1.LJII(r0)
            r6 = 0
            r9 = 1
            java.lang.String r3 = "0"
            java.lang.String r2 = "a:msg_degrade"
            if (r4 == 0) goto L55
            com.bytedance.im.core.model.ConversationSettingInfo r0 = r4.getSettingInfo()
            if (r0 == 0) goto L9a
            java.util.Map r0 = r0.getExt()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r0.get(r2)
        L22:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L86
            com.bytedance.im.core.model.ConversationSettingInfo r0 = r4.getSettingInfo()
            if (r0 == 0) goto L98
            java.util.Map r0 = r0.getExt()
            if (r0 == 0) goto L98
            java.lang.Object r1 = r0.get(r2)
        L38:
            java.lang.String r0 = "2"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L86
            com.bytedance.im.core.model.ConversationSettingInfo r0 = r4.getSettingInfo()
            if (r0 == 0) goto L86
            java.util.Map r0 = r0.getExt()
            if (r0 == 0) goto L86
            java.lang.Object r0 = r0.get(r2)
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LLLII(r4, r2, r3, r9)
        L55:
            boolean r0 = r10.b
            r5 = 12
            if (r0 == 0) goto L89
            java.lang.String r8 = r10.a
            r0 = 2
            X.0yLu[] r7 = new X.C1858430yLu[r0]
            X.0yLu r1 = new X.0yLu
            r1.<init>(r2, r3)
            r0 = 0
            r7[r0] = r1
            X.0yLu r4 = new X.0yLu
            com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper r0 = com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper.a
            long r2 = com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper.LIZLLL()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 / r0
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "a:no_disturb_time"
            r4.<init>(r0, r1)
            r7[r9] = r4
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r7)
            com.ss.android.ugc.aweme.im.sdk.utils.UpsetSettingsExtHelper.LIZJ(r8, r0, r6, r5)
        L86:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L89:
            java.lang.String r1 = r10.a
            X.0yLu r0 = new X.0yLu
            r0.<init>(r2, r3)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            com.ss.android.ugc.aweme.im.sdk.utils.UpsetSettingsExtHelper.LIZJ(r1, r0, r6, r5)
            goto L86
        L98:
            r1 = r6
            goto L38
        L9a:
            r0 = r6
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.CallableC1754180vdl.call():java.lang.Object");
    }
}
