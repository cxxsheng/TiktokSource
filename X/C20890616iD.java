package X;

import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16iD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20890616iD implements InterfaceC20883516h4, InterfaceC20891316iK {
    public final InterfaceC20900516jo a;
    public final C20894116im b;
    public final String c;
    public C20890816iF d;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.c;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        C20890816iF c20890816iF = this.d;
        if (c20890816iF != null) {
            c20890816iF.LIZJ.clear();
        }
        InterfaceC20891116iI interfaceC20891116iILJJLIIIJJIZ = C20900316jm.LJJLIIIJJIZ(this);
        if (interfaceC20891116iILJJLIIIJJIZ != null) {
            interfaceC20891116iILJJLIIIJJIZ.LIZJ();
        }
    }

    @Override // X.InterfaceC20891316iK
    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.c);
        sb.append(" preload linkmic list failed");
        C21223317um.LIZJ(4, "link_preload", StringBuilderCache.release(sb), null);
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJIIZ = C20900316jm.LJJIIZ(this);
        if (anchorLinkUserCenterV2LJJIIZ != null) {
            anchorLinkUserCenterV2LJJIIZ.LIZJ(2, "multi_anchor_link_widget_create");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    @Override // X.InterfaceC20523115Cg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20890616iD.LIZIZ():void");
    }

    public C20890616iD(InterfaceC20900516jo context, C20894116im pkContextHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        this.a = context;
        this.b = pkContextHolder;
        this.c = "MultiAudienceWindowBizComponent";
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0071  */
    @Override // X.InterfaceC20891316iK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final long r17, final long r19, final com.bytedance.android.live.network.response.ExtraResponse<com.bytedance.android.livesdk.link.model.IAnchorLinkUserList, com.bytedance.android.live.base.model.Extra> r21, boolean r22) {
        /*
            r16 = this;
            java.lang.String r0 = "preloadData"
            r4 = r21
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r5 = r16
            java.lang.String r0 = r5.c
            r1.append(r0)
            java.lang.String r0 = " hit preload cache logID: "
            r1.append(r0)
            java.lang.String r0 = r4.logId
            r1.append(r0)
            java.lang.String r0 = " preloadListData="
            r1.append(r0)
            DATA r0 = r4.LIZJ
            com.bytedance.tools.kcp.modelx.runtime.FlexModel r0 = (com.bytedance.tools.kcp.modelx.runtime.FlexModel) r0
            java.lang.String r0 = X.C0PH7.LIZ(r0)
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "link_preload"
            r1 = 0
            r0 = 4
            X.C21223317um.LIZJ(r0, r2, r3, r1)
            com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer r0 = X.C20900316jm.LJJJIL(r5)
            r13 = 1
            r1 = r22
            if (r0 == 0) goto L44
            r0.LJJIII = r13
            r0.LJJIIJZLJL = r1
        L44:
            r10 = 0
            r12 = 0
            if (r1 == 0) goto L71
            X.16zz r3 = X.C21000816zz.LIZ
            r3.getClass()
            kotlin.properties.ReadOnlyProperty r2 = X.C21000816zz.LJIJJLI
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C21000816zz.LIZIZ
            r0 = 19
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L71
        L62:
            X.16iE r3 = new X.16iE
            r8 = r19
            r6 = r17
            r3.<init>()
            r15 = 3
            r14 = r3
            X.C21120817eF.LIZ(r10, r12, r13, r14, r15)
            return
        L71:
            r13 = 0
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20890616iD.LIZJ(long, long, com.bytedance.android.live.network.response.ExtraResponse, boolean):void");
    }
}
