package X;

import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.191c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215133191c extends AbstractC215135191e {
    public final Pair<String, JSONObject> LIZJ;
    public final C191Z LIZLLL;
    public final C146D LJ;

    public final void LIZIZ() {
        IAdRouterTaskFactoryService iAdRouterTaskFactoryService = C1555220qSr.LIZ;
        iAdRouterTaskFactoryService.LJ(iAdRouterTaskFactoryService.LJIIIIZZ(this.LJ.getAweme(), "draw_ad"), this.LJ.getContext()).execute();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    @Override // X.AbstractC215135191e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r6 = this;
            X.191Z r0 = r6.LIZLLL
            if (r0 == 0) goto L84
            java.util.List r0 = r0.getComponents()
            if (r0 == 0) goto L84
            java.util.Iterator r5 = r0.iterator()
            r2 = 0
        Lf:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r4 = r5.next()
            X.18zv r4 = (X.InterfaceC21510018zv) r4
            com.bytedance.ies.android.loki_api.model.LokiComponentData r0 = r4.LJIIIZ()
            java.util.Map r1 = r0.getHostData()
            if (r1 == 0) goto Lf
            java.lang.String r0 = "loki_should_send_show"
            java.lang.Object r1 = r1.get(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lf
            com.bytedance.ies.android.loki_api.component.IComponentView r0 = r4.LJIIJ()
            if (r0 == 0) goto L7e
            com.bytedance.ies.android.loki_api.component.IComponentView r0 = r4.LJIIJ()
            if (r0 == 0) goto L7c
            java.lang.String r0 = r0.getFailReason()
        L43:
            boolean r0 = com.bytedance.commerce.base.string.StringUtilKt.isNotNullOrEmpty(r0)
            if (r0 != 0) goto L7e
            X.191Z r0 = r6.LIZLLL
            com.bytedance.ies.android.loki_api.event.ILokiBus r2 = r0.LIZ()
            if (r2 == 0) goto L64
            kotlin.Pair<java.lang.String, org.json.JSONObject> r0 = r6.LIZJ
            java.lang.Object r1 = r0.getFirst()
            java.lang.String r1 = (java.lang.String) r1
            kotlin.Pair<java.lang.String, org.json.JSONObject> r0 = r6.LIZJ
            java.lang.Object r0 = r0.getSecond()
            org.json.JSONObject r0 = (org.json.JSONObject) r0
            r2.LJ(r1, r0)
        L64:
            com.bytedance.ies.android.loki_api.component.IComponentView r0 = r4.LJIIJ()
            if (r0 == 0) goto L7a
            android.view.View r3 = r0.realView()
            if (r3 == 0) goto L7a
            X.191g r2 = new X.191g
            r2.<init>()
            r0 = 500(0x1f4, double:2.47E-321)
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
        L7a:
            r2 = 1
            goto Lf
        L7c:
            r0 = 0
            goto L43
        L7e:
            r6.LIZIZ()
            goto L7a
        L82:
            if (r2 != 0) goto L87
        L84:
            r6.LIZIZ()
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C215133191c.LIZ():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C215133191c(Pair<String, ? extends JSONObject> pair, C191Z c191z, C146D provider) {
        super(pair, c191z, provider);
        Intrinsics.checkNotNullParameter(pair, "pair");
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZJ = pair;
        this.LIZLLL = c191z;
        this.LJ = provider;
    }
}
