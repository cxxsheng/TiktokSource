package X;

import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613680rz9 extends C1613630rz4<AnchorTabLabel> {
    public final InterfaceC1612240rwp LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public InterfaceC956410at2 LJIIIIZZ;
    public InterfaceC956240asl LJIIIZ;
    public C2323751Fqs LJIIJ;
    public long LJIIJJI;
    public C956230ask LJIIL;
    public boolean LJIILIIL;

    @Override // X.C1613630rz4
    public final void LIZJ() {
        this.LJIILIIL = false;
        super.LIZJ();
    }

    @Override // X.C1613630rz4, X.AbstractC1612520rxH
    public final void LIZIZ() {
        InterfaceC956410at2 interfaceC956410at2;
        super.LIZIZ();
        this.LJIILIIL = true;
        C2323751Fqs c2323751Fqs = this.LJIIJ;
        if (c2323751Fqs != null && (interfaceC956410at2 = this.LJIIIIZZ) != null) {
            interfaceC956410at2.LIZLLL(c2323751Fqs, this.LJIIIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    @Override // X.C1613630rz4, X.AbstractC1612520rxH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.Object r10) {
        /*
            r9 = this;
            com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel r10 = (com.bytedance.android.livesdkapi.depend.model.live.AnchorTabLabel) r10
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            long r0 = java.lang.System.currentTimeMillis()
            r9.LJIIJJI = r0
            java.lang.Class<com.bytedance.android.livesdk.chatroom.IRoomContextService> r0 = com.bytedance.android.livesdk.chatroom.IRoomContextService.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdk.chatroom.IRoomContextService r3 = (com.bytedance.android.livesdk.chatroom.IRoomContextService) r3
            r4 = 0
            if (r3 == 0) goto Lb6
            X.0rwp r0 = r9.LIZJ
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r0.getDataCenter()
            r0 = 0
            X.0riw r0 = r3.getRoomDslService(r2, r0)
            if (r0 == 0) goto Lb6
            X.06ep r0 = r0.Ia()
            if (r0 == 0) goto Lb6
            java.lang.Object r0 = r0.getValue()
            X.0at2 r0 = (X.InterfaceC956410at2) r0
        L32:
            r9.LJIIIIZZ = r0
            com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel r0 = r10.dslLabel
            if (r0 == 0) goto Lb4
            X.0ask r3 = X.C956320ast.LIZIZ(r0)
            X.1Fqs r0 = r3.LIZ
            r9.LJIIJ = r0
        L40:
            r9.LJIIL = r3
            X.0at2 r2 = r9.LJIIIIZZ
            r1 = 1
            if (r2 == 0) goto Lb2
            if (r3 == 0) goto Lb0
            java.lang.String r0 = r3.LIZJ
            X.1Fqs r4 = r3.LIZ
        L4d:
            boolean r0 = r2.LJFF(r4, r0)
            if (r0 != r1) goto Lb2
            r0 = 1
        L54:
            r2 = r0 ^ 1
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "render label, noCache:"
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0rz7 r0 = r9.LIZ
            android.view.ViewGroup r2 = r0.getContainer()
            boolean r0 = r9.LIZIZ
            if (r0 != 0) goto Laf
            if (r2 == 0) goto Laf
            X.0ask r4 = r9.LJIIL
            if (r4 == 0) goto Laf
            X.0at2 r3 = r9.LJIIIIZZ
            if (r3 == 0) goto Laf
            com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel r0 = r10.dslLabel
            if (r0 == 0) goto Laf
            java.lang.String r5 = r0.getDslData()
            if (r5 != 0) goto L85
            java.lang.String r5 = ""
        L85:
            android.content.Context r6 = r2.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r0)
            r7 = 0
            X.0rzA r8 = new X.0rzA
            r8.<init>()
            X.0asl r0 = r3.LIZ(r4, r5, r6, r7, r8)
            r9.LJIIIZ = r0
            if (r0 == 0) goto Laf
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto Laf
            int r0 = r9.LJII
            com.bytedance.android.live.core.utils.LayoutParamExtensionsKt.LJIILL(r2, r0)
            int r0 = r9.LJI
            com.bytedance.android.live.core.utils.LayoutParamExtensionsKt.LJIIJ(r2, r0)
            r2.addView(r1)
        Laf:
            return
        Lb0:
            r0 = r4
            goto L4d
        Lb2:
            r0 = 0
            goto L54
        Lb4:
            r3 = r4
            goto L40
        Lb6:
            r0 = r4
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1613680rz9.LIZ(java.lang.Object):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1613680rz9(InterfaceC1612240rwp userInfoAbility, C1612170rwi callback) {
        super(callback);
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZJ = userInfoAbility;
        this.LIZLLL = UtilityKotlinExtentionsKt.LJIIJ(30);
        this.LJ = UtilityKotlinExtentionsKt.LJIIJ(8);
        this.LJFF = UtilityKotlinExtentionsKt.LJIIJ(78);
        this.LJI = UtilityKotlinExtentionsKt.LJIIJ(12);
        this.LJII = UtilityKotlinExtentionsKt.LJIIJ(110);
        new CompositeDisposable();
    }
}
