package Y;

import android.view.View;

/* loaded from: classes39.dex */
public class ACListenerS1S1202000_43 implements View.OnClickListener {
    public final int $t;
    public int i3;
    public int i4;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$0(Y.ACListenerS1S1202000_43 r9, android.view.View r10) {
        /*
            java.lang.Object r8 = r9.l1
            X.178g r8 = (X.C210223178g) r8
            java.lang.String r7 = r9.s0
            int r6 = r9.i3
            java.lang.Object r5 = r9.l2
            com.bytedance.android.livesdk.link.model.IBattleRecord r5 = (com.bytedance.android.livesdk.link.model.IBattleRecord) r5
            int r4 = r9.i4
            r8.getClass()
            X.16pu r0 = X.C20901916k2.LIZIZ()
            r3 = 0
            r1 = 1
            if (r0 == 0) goto L9b
            boolean r0 = r0.S1()
            if (r0 != r1) goto L9b
            X.172i r0 = r8.b
            if (r0 == 0) goto L9b
            X.16qO r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto L9b
            java.util.List r0 = r0.LLILII()
            if (r0 == 0) goto L9b
            java.util.Iterator r2 = r0.iterator()
        L33:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.live.base.model.user.IBaseUser r0 = (com.bytedance.android.live.base.model.user.IBaseUser) r0
            java.lang.String r0 = X.C1639270seQ.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L33
            if (r1 == 0) goto L9b
            r0 = 2131864220(0x7f11aa9c, float:1.9362391E38)
            X.C21198317qk.LIZ(r0, r3)
        L52:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r1 = "oncemore_click_from"
            java.lang.String r0 = "pk_history"
            r2.put(r1, r0)
            X.0fsz r4 = new X.0fsz
            r4.<init>()
            X.0ft9 r1 = new X.0ft9
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.LIZ
            r1.<init>(r0)
            r1.LIZIZ(r2)
            X.16pX r2 = new X.16pX
            r2.<init>()
            com.bytedance.android.livesdk.revenue.log.LogCommon r0 = com.bytedance.android.livesdk.revenue.log.LogCommon.ROOM
            r2.LIZIZ(r0)
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.util.List<java.lang.Object> r0 = r2.LIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.addAll(r0)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto La3
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.lang.String r0 = "livesdk_pk_oncemore_click"
            r3.LLIZLLLIL(r0, r1, r2)
            return
        L9b:
            X.16eV r0 = r8.c
            if (r0 == 0) goto L52
            r0.wt(r6, r5, r4)
            goto L52
        La3:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS1S1202000_43.onClick$0(Y.ACListenerS1S1202000_43, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:33:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$1(Y.ACListenerS1S1202000_43 r9, android.view.View r10) {
        /*
            java.lang.Object r8 = r9.l1
            X.178d r8 = (X.C210220178d) r8
            java.lang.String r4 = r9.s0
            java.lang.Object r7 = r9.l2
            com.bytedance.android.livesdk.link.model.IBattleRecord r7 = (com.bytedance.android.livesdk.link.model.IBattleRecord) r7
            int r6 = r9.i3
            int r5 = r9.i4
            r8.getClass()
            X.16pu r0 = X.C20901916k2.LIZIZ()
            r3 = 0
            r1 = 1
            if (r0 == 0) goto L9b
            boolean r0 = r0.S1()
            if (r0 != r1) goto L9b
            X.172i r0 = r8.b
            if (r0 == 0) goto L9b
            X.16qO r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto L9b
            java.util.List r0 = r0.LLILII()
            if (r0 == 0) goto L9b
            java.util.Iterator r2 = r0.iterator()
        L33:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.live.base.model.user.IBaseUser r0 = (com.bytedance.android.live.base.model.user.IBaseUser) r0
            java.lang.String r0 = X.C1639270seQ.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L33
            if (r1 == 0) goto L9b
            r0 = 2131864220(0x7f11aa9c, float:1.9362391E38)
            X.C21198317qk.LIZ(r0, r3)
        L52:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r1 = "oncemore_click_from"
            java.lang.String r0 = "pk_history"
            r2.put(r1, r0)
            X.0fsz r4 = new X.0fsz
            r4.<init>()
            X.0ft9 r1 = new X.0ft9
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.LIZ
            r1.<init>(r0)
            r1.LIZIZ(r2)
            X.16pX r2 = new X.16pX
            r2.<init>()
            com.bytedance.android.livesdk.revenue.log.LogCommon r0 = com.bytedance.android.livesdk.revenue.log.LogCommon.ROOM
            r2.LIZIZ(r0)
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.util.List<java.lang.Object> r0 = r2.LIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.addAll(r0)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto Lad
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.lang.String r0 = "livesdk_pk_oncemore_click"
            r3.LLIZLLLIL(r0, r1, r2)
        L9a:
            return
        L9b:
            long r3 = r7.getRivalLivingRoomId()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L9a
            X.16eV r0 = r8.d
            if (r0 == 0) goto L52
            r0.wt(r6, r7, r5)
            goto L52
        Lad:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS1S1202000_43.onClick$1(Y.ACListenerS1S1202000_43, android.view.View):void");
    }

    public ACListenerS1S1202000_43(Object obj, String str, Object obj2, int i, int i2, int i3) {
        this.$t = i3;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
        this.i3 = i;
        this.i4 = i2;
    }
}
