package com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo;

import X.C19619511ig;
import X.C19626811jr;
import X.C19664911q0;
import X.C19684611tB;
import X.C19685511tK;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;

/* loaded from: classes35.dex */
public final class OrderGameBasicInfoComponentV3 extends GameDetailComponent<C19684611tB> {
    public OrderGameBasicInfoComponentV3() {
        super("reserve_game_info_v3");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005f A[PHI: r11
      0x005f: PHI (r11v7 java.lang.String) = (r11v0 java.lang.String), (r11v8 java.lang.String) binds: [B:31:0x005d, B:29:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0082 A[PHI: r11 r12 r13
      0x0082: PHI (r11v3 java.lang.String) = (r11v2 java.lang.String), (r11v5 java.lang.String), (r11v5 java.lang.String) binds: [B:60:0x00b4, B:41:0x007a, B:43:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v4 java.lang.String), (r12v4 java.lang.String) binds: [B:60:0x00b4, B:41:0x007a, B:43:0x0080] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r13v1 com.bytedance.android.gamecp.host_api.model.GameImageBundler) = 
      (r13v0 com.bytedance.android.gamecp.host_api.model.GameImageBundler)
      (r13v3 com.bytedance.android.gamecp.host_api.model.GameImageBundler)
      (r13v3 com.bytedance.android.gamecp.host_api.model.GameImageBundler)
     binds: [B:60:0x00b4, B:41:0x007a, B:43:0x0080] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b0 A[PHI: r11
      0x00b0: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v7 java.lang.String), (r11v7 java.lang.String) binds: [B:31:0x005d, B:33:0x0063, B:35:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3 A[PHI: r11 r12
      0x00b3: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v6 java.lang.String) binds: [B:57:0x00b0, B:38:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x00b3: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v5 java.lang.String) binds: [B:57:0x00b0, B:38:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r19, int r20, org.json.JSONObject r21) {
        /*
            r18 = this;
            r0 = 0
            r5 = r21
            if (r5 == 0) goto Lc4
            java.lang.String r1 = "data"
            org.json.JSONObject r1 = r5.optJSONObject(r1)
            if (r1 == 0) goto Lc1
            java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
        L11:
            java.lang.Class<X.11si> r1 = X.C19681711si.class
            java.lang.Object r3 = X.C637502Ty.LJII(r1, r2)
            X.11si r3 = (X.C19681711si) r3
            if (r3 == 0) goto Lc4
            r2 = r18
            X.11iX r4 = r2.LJII
            boolean r1 = r4 instanceof X.C19626811jr
            if (r1 == 0) goto Lbe
            X.11jr r4 = (X.C19626811jr) r4
        L25:
            X.11iX r6 = r2.LJI
            boolean r1 = r6 instanceof X.C19619511ig
            if (r1 == 0) goto Lbb
            X.11ig r6 = (X.C19619511ig) r6
        L2d:
            X.11tB r7 = new X.11tB
            java.lang.String r8 = X.C19643411mX.LIZIZ(r5)
            r5 = 1
            r2 = 0
            if (r6 == 0) goto Lb9
            boolean r1 = r6.LIZJ()
            if (r1 != r5) goto Lb9
            r9 = 1
        L3e:
            if (r6 == 0) goto Lb7
            boolean r1 = r6.LIZJ()
            if (r1 != r5) goto Lb7
            r1 = 1065353216(0x3f800000, float:1.0)
        L48:
            java.lang.Float r10 = java.lang.Float.valueOf(r1)
            java.lang.String r12 = ""
            if (r4 == 0) goto L5c
            X.11sg r1 = r4.LJ()
            if (r1 == 0) goto L5c
            java.lang.String r11 = r1.LJIJI()
            if (r11 != 0) goto L5f
        L5c:
            r11 = r12
            if (r4 == 0) goto Lb0
        L5f:
            X.11sg r1 = r4.LJ()
            if (r1 == 0) goto Lb0
            java.lang.String r1 = r1.LJIILIIL()
            if (r1 == 0) goto Lb0
            r12 = r1
        L6c:
            X.11sg r1 = r4.LJ()
            if (r1 == 0) goto Lb3
            com.bytedance.android.gamecp.host_api.model.GameImageBundler r13 = r1.LJFF()
        L76:
            X.11sg r1 = r4.LJ()
            if (r1 == 0) goto L82
            java.util.List r14 = r1.LJJII()
            if (r14 != 0) goto L86
        L82:
            java.util.List r14 = kotlin.collections.CollectionsKt.emptyList()
        L86:
            if (r4 == 0) goto Lae
            X.11sg r1 = r4.LJ()
            if (r1 == 0) goto Lae
            java.lang.String r15 = r1.LJJIFFI()
        L92:
            java.util.List r16 = r3.LIZIZ()
            X.11sp r1 = r3.LIZ()
            if (r1 == 0) goto La8
            java.util.List r1 = r1.LIZ()
            if (r1 == 0) goto La8
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r1, r2)
            X.11sb r0 = (X.C19681011sb) r0
        La8:
            r17 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r7
        Lae:
            r15 = r0
            goto L92
        Lb0:
            if (r4 == 0) goto Lb3
            goto L6c
        Lb3:
            r13 = r0
            if (r4 == 0) goto L82
            goto L76
        Lb7:
            r1 = 0
            goto L48
        Lb9:
            r9 = 2
            goto L3e
        Lbb:
            r6 = r0
            goto L2d
        Lbe:
            r4 = r0
            goto L25
        Lc1:
            r2 = r0
            goto L11
        Lc4:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.orderbasicinfo.OrderGameBasicInfoComponentV3.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19684611tB> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19684611tB>, Unit> function1) {
        C19626811jr c19626811jr;
        C19685511tK c19685511tK;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        C19619511ig c19619511ig = null;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        if (c19664911q0 == null || (c19685511tK = c19664911q0.LJI) == null) {
            c19685511tK = new C19685511tK(0, false, false, 0);
        }
        InterfaceC19618611iX interfaceC19618611iX2 = this.LJI;
        if (interfaceC19618611iX2 instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX2;
        }
        return new OrderGameDetailInfoItemWidgetV3(c19685511tK, c19619511ig, c19626811jr, c19664911q0, AFLambdaS397S0000000_39.get$arr$(NitaOptAB.OPEN_ALL));
    }
}
