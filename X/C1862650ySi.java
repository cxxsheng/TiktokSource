package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ySi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862650ySi implements InterfaceC1863000yTH {
    @Override // X.InterfaceC1863000yTH
    public final int LIZLLL() {
        return 37;
    }

    @Override // X.InterfaceC1863000yTH
    public final List<Integer> LIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf(10);
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZIZ(InterfaceC1862950yTC hintContext) {
        Intrinsics.checkNotNullParameter(hintContext, "hintContext");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
    
        if ((!android.text.TextUtils.isEmpty(r0)) != false) goto L33;
     */
    @Override // X.InterfaceC1863000yTH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(X.InterfaceC1862950yTC r9, X.C1862060yRl r10) {
        /*
            r8 = this;
            java.lang.String r0 = "hintContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "outResult"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vNB r0 = r0.getHostEnv()
            X.0yMF r0 = r0.LJIIZILJ()
            r0.getClass()
            boolean r0 = X.C1858640yMF.LJII
            r7 = 1
            if (r0 != 0) goto L1d
            return r7
        L1d:
            com.bytedance.im.core.model.Conversation r6 = r9.getConversation()
            r5 = 0
            if (r6 == 0) goto Lb2
            boolean r1 = r6.isGroupChat()
            r0 = 0
            if (r1 == 0) goto L71
            java.util.Map r2 = r6.getLocalExt()
            if (r2 == 0) goto L40
            java.lang.String r1 = "a:s_un_read_transfer_group_msg"
            java.lang.Object r2 = r2.get(r1)
            java.lang.String r2 = (java.lang.String) r2
        L39:
            boolean r1 = android.text.TextUtils.isEmpty(r2)
            if (r1 != 0) goto Lb2
            goto L42
        L40:
            r2 = r0
            goto L39
        L42:
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo> r1 = com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo.class
            java.lang.Object r1 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJ(r1, r2)     // Catch: java.lang.Exception -> L5f
            com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo r1 = (com.ss.android.ugc.aweme.im.sdk.group.msgfilter.TransferGroupInfo) r1     // Catch: java.lang.Exception -> L5f
            if (r1 == 0) goto L50
            java.lang.String r0 = r1.getCreateTime()     // Catch: java.lang.Exception -> L5f
        L50:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)     // Catch: java.lang.Exception -> L5f
            if (r0 == 0) goto Lb2
            if (r1 == 0) goto Lb2
            boolean r0 = r1.isThirdParty()     // Catch: java.lang.Exception -> L5f
            if (r0 != 0) goto Lb2
            goto L87
        L5f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.i.com8.con41"
            java.lang.String r0 = "haunreatra3ms"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            r0 = 14
            X.C559630LqQ.LJI(r4, r5, r5, r0)
            return r7
        L71:
            java.util.Map r1 = r6.getLocalExt()
            if (r1 == 0) goto L7f
            java.lang.String r0 = "a:s_un_read_transfer_msg"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
        L7f:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Lb2
        L87:
            android.text.SpannableStringBuilder r4 = new android.text.SpannableStringBuilder
            r4.<init>()
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131836147(0x7f113cf3, float:1.9305453E38)
            java.lang.String r0 = r1.getString(r0)
            r4.append(r0)
            java.util.List<X.0yPs> r3 = r10.LIZIZ
            X.0yTM r2 = new X.0yTM
            int r1 = r4.length()
            int r0 = X.C1862780ySv.LIZ(r8, r6)
            r2.<init>(r5, r1, r0)
            r3.add(r2)
            java.lang.StringBuilder r0 = r10.LIZ
            r0.append(r4)
            return r5
        Lb2:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1862650ySi.LJ(X.0yTC, X.0yRl):boolean");
    }

    @Override // X.InterfaceC1863000yTH
    public final void LIZJ(InterfaceC1862950yTC interfaceC1862950yTC, InterfaceC1863000yTH interfaceC1863000yTH, C1862060yRl c1862060yRl) {
        C1862780ySv.LIZIZ(interfaceC1862950yTC, c1862060yRl, interfaceC1863000yTH);
    }
}
