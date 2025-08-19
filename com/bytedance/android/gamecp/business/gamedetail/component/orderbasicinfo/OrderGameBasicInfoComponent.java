package com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo;

import X.C19619511ig;
import X.C19626811jr;
import X.C19664911q0;
import X.C19684711tC;
import X.C19685511tK;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;

/* loaded from: classes35.dex */
public final class OrderGameBasicInfoComponent extends GameDetailComponent<C19684711tC> {
    public OrderGameBasicInfoComponent() {
        super("reserve_game_info");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005c A[PHI: r9
      0x005c: PHI (r9v5 java.lang.String) = (r9v0 java.lang.String), (r9v6 java.lang.String) binds: [B:31:0x005a, B:29:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0075 A[PHI: r9 r10
      0x0075: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v4 java.lang.String), (r9v4 java.lang.String) binds: [B:48:0x008d, B:38:0x006d, B:40:0x0073] A[DONT_GENERATE, DONT_INLINE]
      0x0075: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String), (r10v3 java.lang.String) binds: [B:48:0x008d, B:38:0x006d, B:40:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d A[PHI: r9
      0x008d: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v5 java.lang.String), (r9v5 java.lang.String) binds: [B:31:0x005a, B:33:0x0060, B:35:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r15, int r16, org.json.JSONObject r17) {
        /*
            r14 = this;
            r12 = 0
            r3 = r17
            if (r3 == 0) goto L9b
            java.lang.String r0 = "data"
            org.json.JSONObject r0 = r3.optJSONObject(r0)
            if (r0 == 0) goto L98
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
        L11:
            java.lang.Class<X.11sn> r0 = X.C19682211sn.class
            java.lang.Object r1 = X.C637502Ty.LJII(r0, r1)
            X.11sn r1 = (X.C19682211sn) r1
            if (r1 == 0) goto L9b
            X.11iX r2 = r14.LJII
            boolean r0 = r2 instanceof X.C19626811jr
            if (r0 == 0) goto L96
            X.11jr r2 = (X.C19626811jr) r2
        L23:
            X.11iX r4 = r14.LJI
            boolean r0 = r4 instanceof X.C19619511ig
            if (r0 == 0) goto L94
            X.11ig r4 = (X.C19619511ig) r4
        L2b:
            X.11tC r5 = new X.11tC
            java.lang.String r6 = X.C19643411mX.LIZIZ(r3)
            r3 = 1
            if (r4 == 0) goto L92
            boolean r0 = r4.LIZJ()
            if (r0 != r3) goto L92
            r7 = 1
        L3b:
            if (r4 == 0) goto L90
            boolean r0 = r4.LIZJ()
            if (r0 != r3) goto L90
            r0 = 1065353216(0x3f800000, float:1.0)
        L45:
            java.lang.Float r8 = java.lang.Float.valueOf(r0)
            java.lang.String r10 = ""
            if (r2 == 0) goto L59
            X.11sg r0 = r2.LJ()
            if (r0 == 0) goto L59
            java.lang.String r9 = r0.LJIJI()
            if (r9 != 0) goto L5c
        L59:
            r9 = r10
            if (r2 == 0) goto L8d
        L5c:
            X.11sg r0 = r2.LJ()
            if (r0 == 0) goto L8d
            java.lang.String r0 = r0.LJIILIIL()
            if (r0 == 0) goto L8d
            r10 = r0
        L69:
            X.11sg r0 = r2.LJ()
            if (r0 == 0) goto L75
            java.util.List r11 = r0.LJJII()
            if (r11 != 0) goto L79
        L75:
            java.util.List r11 = kotlin.collections.CollectionsKt.emptyList()
        L79:
            if (r2 == 0) goto L85
            X.11sg r0 = r2.LJ()
            if (r0 == 0) goto L85
            java.lang.String r12 = r0.LJJIFFI()
        L85:
            X.11tE r13 = r1.LIZ()
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13)
            return r5
        L8d:
            if (r2 == 0) goto L75
            goto L69
        L90:
            r0 = 0
            goto L45
        L92:
            r7 = 2
            goto L3b
        L94:
            r4 = r12
            goto L2b
        L96:
            r2 = r12
            goto L23
        L98:
            r1 = r12
            goto L11
        L9b:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameBasicInfoComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19684711tC> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19684711tC>, Unit> function1) {
        C19626811jr c19626811jr;
        C19685511tK c19685511tK;
        C19685511tK c19685511tK2;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        C19619511ig c19619511ig = null;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        if (c19626811jr != null && c19626811jr.LJII()) {
            if (c19664911q0 == null || (c19685511tK2 = c19664911q0.LJI) == null) {
                c19685511tK2 = new C19685511tK(0, false, false, 0);
            }
            InterfaceC19618611iX interfaceC19618611iX2 = this.LJI;
            if (interfaceC19618611iX2 instanceof C19619511ig) {
                c19619511ig = (C19619511ig) interfaceC19618611iX2;
            }
            return new OrderGameDetailInfoItemWidgetV2(c19685511tK2, c19619511ig, c19626811jr, AFLambdaS397S0000000_39.get$arr$(125));
        }
        if (c19664911q0 == null || (c19685511tK = c19664911q0.LJI) == null) {
            c19685511tK = new C19685511tK(0, false, false, 0);
        }
        InterfaceC19618611iX interfaceC19618611iX3 = this.LJI;
        if (interfaceC19618611iX3 instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX3;
        }
        return new OrderGameDetailInfoItemWidget(c19685511tK, c19619511ig, c19626811jr, AFLambdaS397S0000000_39.get$arr$(126));
    }
}
