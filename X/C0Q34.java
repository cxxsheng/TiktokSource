package X;

import com.bytedance.android.live.browser.jsbridge.base.AbsUpdateLinkmicStatusMethod;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusParamModel;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.livesdk.ktvapi.IKtvService;

/* renamed from: X.0Q34, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q34 extends AbsUpdateLinkmicStatusMethod<UpdateLinkmicStatusParamModel, UpdateLinkmicStatusResultModel> {
    public final boolean b;
    public final C0C3R c;
    public final InterfaceC945780abt d;
    public IKtvService e;

    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r8, com.bytedance.ies.web.jsbridge2.CallContext r9) {
        /*
            r7 = this;
            com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusParamModel r8 = (com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusParamModel) r8
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r6 = r8.getType()
            java.lang.String r5 = ""
            if (r6 != 0) goto L15
            r6 = r5
        L15:
            java.lang.String r0 = r8.getBiz_id()
            if (r0 == 0) goto L1c
            r5 = r0
        L1c:
            com.google.gson.JsonObject r3 = r8.getExtra()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "updateLinkmicStatus: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = ", "
            r1.append(r0)
            r1.append(r3)
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", isFeed="
            r1.append(r0)
            boolean r0 = r7.b
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "DynamicUpdate"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            X.0Q2c r4 = new X.0Q2c
            android.view.View r2 = r9.getHybridView()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r6.toUpperCase(r1)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType r0 = com.bytedance.android.live.liveinteract.plantform.dynamic.DynamicUpdateType.valueOf(r1)
            r4.<init>(r2, r0, r5, r3)
            X.0C3R r2 = r7.c
            if (r2 == 0) goto L79
            X.0Q3A r1 = new X.0Q3A
            r1.<init>()
            boolean r0 = r7.b
            r2.LLIIIL(r4, r1, r0)
        L78:
            return
        L79:
            X.0Q39 r5 = new X.0Q39
            r5.<init>(r7)
            com.bytedance.android.livesdk.ktvapi.IKtvService r0 = r7.e
            if (r0 != 0) goto L8c
            java.lang.Class<com.bytedance.android.livesdk.ktvapi.IKtvService> r0 = com.bytedance.android.livesdk.ktvapi.IKtvService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.ktvapi.IKtvService r0 = (com.bytedance.android.livesdk.ktvapi.IKtvService) r0
            r7.e = r0
        L8c:
            com.bytedance.android.livesdk.ktvapi.IKtvService r0 = r7.e
            r1 = 0
            if (r0 == 0) goto L95
            java.lang.Object r1 = r0.getRealTimeChorusMicManager()
        L95:
            boolean r0 = r1 instanceof X.C0C3R
            if (r0 == 0) goto La2
            X.0C3R r1 = (X.C0C3R) r1
            if (r1 == 0) goto La2
            boolean r0 = r7.b
            r1.LLIIIL(r4, r5, r0)
        La2:
            if (r3 == 0) goto Lbd
            java.lang.String r0 = "room_id"
            com.google.gson.JsonElement r0 = r3.get(r0)     // Catch: java.lang.Exception -> Lb1
            if (r0 == 0) goto Lbd
            long r1 = r0.getAsLong()     // Catch: java.lang.Exception -> Lb1
            goto Lbf
        Lb1:
            r6 = move-exception
            java.lang.String r3 = "c.b.a.l.liv1.j.met.DynamicUpdateLinkmicStatusMethod"
            java.lang.String r2 = "inv1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r3, r2, r1, r0)
        Lbd:
            r1 = 0
        Lbf:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            X.0CEk r1 = r0.dynamicService(r1)
            if (r1 == 0) goto Ld2
            boolean r0 = r7.b
            r1.LLIIIL(r4, r5, r0)
        Ld2:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r1 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r1 = (com.bytedance.android.live.liveinteract.api.IInteractService) r1
            if (r1 == 0) goto L78
            X.0abt r0 = r7.d
            r1.updateLinkMicStatus(r4, r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Q34.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }

    public /* synthetic */ C0Q34(boolean z, C654240Ped c654240Ped, int i) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : c654240Ped, (InterfaceC945780abt) null);
    }

    public C0Q34(boolean z, C0C3R c0c3r, InterfaceC945780abt interfaceC945780abt) {
        this.b = z;
        this.c = c0c3r;
        this.d = interfaceC945780abt;
    }
}
