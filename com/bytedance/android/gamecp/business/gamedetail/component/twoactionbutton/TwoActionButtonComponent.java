package com.bytedance.android.gamecp.business.gamedetail.component.twoactionbutton;

import X.C1759040vlb;
import X.C19623911jO;
import X.C19626811jr;
import X.C19629711kK;
import X.C19643411mX;
import X.C19649911na;
import X.C19656711og;
import X.C19660911pM;
import X.C19664911q0;
import X.C19665211q3;
import X.C19685411tJ;
import X.C19685511tK;
import X.C197290120v;
import X.C962170b2K;
import X.C968440bCR;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.base.gamedetail.ItemViewLayoutStyle;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TwoActionButtonComponent extends GameDetailComponent<C968440bCR> {
    public final C19660911pM LJIIJ;
    public PureWidget<DetailPageViewItemProps> LJIIJJI;
    public PureWidget<DetailPageViewItemProps> LJIIL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwoActionButtonComponent(C19660911pM componentFactory) {
        super("two_action_button");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        this.LJIIJ = componentFactory;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C968440bCR> pureWidget, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        String strLIZIZ;
        List<JSONObject> listLIZ;
        String strLIZIZ2 = null;
        if (jSONObject != null && (listLIZ = C19643411mX.LIZ(jSONObject)) != null) {
            jSONObject2 = (JSONObject) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0);
            jSONObject3 = (JSONObject) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 1);
        } else {
            jSONObject2 = null;
            jSONObject3 = null;
        }
        C19660911pM c19660911pM = this.LJIIJ;
        if (jSONObject2 != null) {
            strLIZIZ = C19643411mX.LIZIZ(jSONObject2);
        } else {
            strLIZIZ = null;
        }
        GameDetailComponent<DetailPageViewItemProps> gameDetailComponentLJ = c19660911pM.LJ(strLIZIZ);
        if (gameDetailComponentLJ != null) {
            gameDetailComponentLJ.LJFF(this.LJIIJJI, jSONObject2);
        }
        C19660911pM c19660911pM2 = this.LJIIJ;
        if (jSONObject3 != null) {
            strLIZIZ2 = C19643411mX.LIZIZ(jSONObject3);
        }
        GameDetailComponent<DetailPageViewItemProps> gameDetailComponentLJ2 = c19660911pM2.LJ(strLIZIZ2);
        if (gameDetailComponentLJ2 != null) {
            gameDetailComponentLJ2.LJFF(this.LJIIL, jSONObject3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r23, int r24, org.json.JSONObject r25) {
        /*
            r22 = this;
            java.lang.String r16 = ""
            if (r25 == 0) goto L9f
            java.lang.String r3 = X.C19643411mX.LIZIZ(r25)
        L8:
            r7 = 0
            if (r25 == 0) goto L9c
            java.util.List r1 = X.C19643411mX.LIZ(r25)
        Lf:
            r5 = 0
            if (r1 == 0) goto L99
            java.lang.Object r10 = kotlin.collections.CollectionsKt.getOrNull(r1, r5)
            org.json.JSONObject r10 = (org.json.JSONObject) r10
            r0 = 1
            if (r1 == 0) goto L9a
            java.lang.Object r6 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            org.json.JSONObject r6 = (org.json.JSONObject) r6
        L21:
            r1 = r22
            X.11pM r8 = r1.LJIIJ
            if (r10 == 0) goto L96
            java.lang.String r9 = X.C19643411mX.LIZIZ(r10)
        L2b:
            X.11iX r11 = r1.LJI
            boolean r0 = r11 instanceof X.C19619511ig
            if (r0 == 0) goto L94
            X.11ig r11 = (X.C19619511ig) r11
        L33:
            X.11iX r12 = r1.LJII
            boolean r0 = r12 instanceof X.C19626811jr
            if (r0 == 0) goto L92
            X.11jr r12 = (X.C19626811jr) r12
        L3b:
            r14 = r24
            r13 = r23
            com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps r4 = r8.LJFF(r9, r10, r11, r12, r13, r14)
            X.11pM r15 = r1.LJIIJ
            if (r6 == 0) goto L4b
            java.lang.String r16 = X.C19643411mX.LIZIZ(r6)
        L4b:
            X.11iX r2 = r1.LJI
            boolean r0 = r2 instanceof X.C19619511ig
            if (r0 == 0) goto L90
            X.11ig r2 = (X.C19619511ig) r2
        L53:
            X.11iX r1 = r1.LJII
            boolean r0 = r1 instanceof X.C19626811jr
            if (r0 == 0) goto L8e
            X.11jr r1 = (X.C19626811jr) r1
        L5b:
            r18 = r2
            r19 = r1
            r20 = r13
            r21 = r14
            r17 = r6
            com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps r2 = r15.LJFF(r16, r17, r18, r19, r20, r21)
            if (r4 == 0) goto L8c
            r1 = 1
        L6c:
            if (r2 == 0) goto L6f
            r5 = 1
        L6f:
            int r1 = r1 + r5
            boolean r0 = r4 instanceof X.C19624411jT
            if (r0 == 0) goto L7b
            r0 = r4
            X.11jT r0 = (X.C19624411jT) r0
            if (r0 == 0) goto L7b
            r0.LIZ = r1
        L7b:
            boolean r0 = r2 instanceof X.C19624411jT
            if (r0 == 0) goto L86
            r0 = r2
            X.11jT r0 = (X.C19624411jT) r0
            if (r0 == 0) goto L86
            r0.LIZ = r1
        L86:
            X.0bCR r0 = new X.0bCR
            r0.<init>(r3, r4, r2)
            return r0
        L8c:
            r1 = 0
            goto L6c
        L8e:
            r1 = r7
            goto L5b
        L90:
            r2 = r7
            goto L53
        L92:
            r12 = r7
            goto L3b
        L94:
            r11 = r7
            goto L33
        L96:
            r9 = r16
            goto L2b
        L99:
            r10 = r7
        L9a:
            r6 = r7
            goto L21
        L9c:
            r1 = r7
            goto Lf
        L9f:
            r3 = r16
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.twoactionbutton.TwoActionButtonComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C968440bCR> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C968440bCR>, Unit> function1) {
        C19649911na c19649911na;
        C197290120v c197290120v;
        C19685411tJ c19685411tJ;
        C19665211q3 c19665211q3;
        C19656711og c19656711og;
        C1759040vlb c1759040vlb;
        C19685511tK c19685511tK;
        C19623911jO c19623911jO;
        C962170b2K c962170b2K;
        String id;
        PureWidget pureWidgetLIZ;
        String id2;
        PureWidget pureWidgetLIZ2;
        C19626811jr c19626811jr;
        boolean z;
        DetailPageViewItemProps detailPageViewItemProps;
        DetailPageViewItemProps detailPageViewItemProps2;
        if (c19664911q0 == null || (c19649911na = c19664911q0.LIZ) == null) {
            c19649911na = new C19649911na(false, 63);
        }
        if (c19664911q0 == null || (c197290120v = c19664911q0.LIZIZ) == null) {
            c197290120v = new C197290120v(null);
        }
        if (c19664911q0 == null || (c19685411tJ = c19664911q0.LIZJ) == null) {
            c19685411tJ = new C19685411tJ(0, false, false, 0);
        }
        if (c19664911q0 == null || (c19665211q3 = c19664911q0.LIZLLL) == null) {
            c19665211q3 = new C19665211q3(false, false, 0, 31);
        }
        if (c19664911q0 == null || (c19656711og = c19664911q0.LJ) == null) {
            c19656711og = new C19656711og(false);
        }
        if (c19664911q0 == null || (c1759040vlb = c19664911q0.LJFF) == null) {
            c1759040vlb = new C1759040vlb(0, 3, 0);
        }
        if (c19664911q0 == null || (c19685511tK = c19664911q0.LJI) == null) {
            c19685511tK = new C19685511tK(0, false, false, 0);
        }
        if (c19664911q0 == null || (c19623911jO = c19664911q0.LJII) == null) {
            c19623911jO = new C19623911jO(0);
        }
        if (c19664911q0 == null || (c962170b2K = c19664911q0.LJIIIIZZ) == null) {
            c962170b2K = new C962170b2K((Object) null);
        }
        C19664911q0 c19664911q02 = new C19664911q0(c19649911na, c197290120v, c19685411tJ, c19665211q3, c19656711og, c1759040vlb, c19685511tK, c19623911jO, c962170b2K, new C19629711kK(ItemViewLayoutStyle.TwoButtonLayout), null, 1024);
        C19660911pM c19660911pM = this.LJIIJ;
        C968440bCR c968440bCR = (C968440bCR) this.LJ;
        if (c968440bCR != null && (detailPageViewItemProps2 = c968440bCR.LIZIZ) != null) {
            id = detailPageViewItemProps2.getId();
        } else {
            id = null;
        }
        GameDetailComponent<DetailPageViewItemProps> gameDetailComponentLJ = c19660911pM.LJ(id);
        if (gameDetailComponentLJ != null) {
            pureWidgetLIZ = gameDetailComponentLJ.LIZ(c19664911q02, null, fragmentManager, null);
        } else {
            pureWidgetLIZ = null;
        }
        this.LJIIJJI = pureWidgetLIZ;
        C19660911pM c19660911pM2 = this.LJIIJ;
        C968440bCR c968440bCR2 = (C968440bCR) this.LJ;
        if (c968440bCR2 != null && (detailPageViewItemProps = c968440bCR2.LIZJ) != null) {
            id2 = detailPageViewItemProps.getId();
        } else {
            id2 = null;
        }
        GameDetailComponent<DetailPageViewItemProps> gameDetailComponentLJ2 = c19660911pM2.LJ(id2);
        if (gameDetailComponentLJ2 != null) {
            pureWidgetLIZ2 = gameDetailComponentLJ2.LIZ(c19664911q02, null, fragmentManager, null);
        } else {
            pureWidgetLIZ2 = null;
        }
        this.LJIIL = pureWidgetLIZ2;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        PureWidget<DetailPageViewItemProps> pureWidget = this.LJIIJJI;
        PureWidget<DetailPageViewItemProps> pureWidget2 = this.LJIIL;
        if (c19626811jr != null && c19626811jr.LJII()) {
            z = true;
        } else {
            z = false;
        }
        return new TwoActionButtonWidget(pureWidget, pureWidget2, z, c19626811jr, new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 261));
    }
}
