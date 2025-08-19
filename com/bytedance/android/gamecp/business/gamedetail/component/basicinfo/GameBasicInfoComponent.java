package com.bytedance.android.gamecp.business.gamedetail.component.basicinfo;

import X.C19619511ig;
import X.C19626811jr;
import X.C19664911q0;
import X.C19684411t9;
import X.C19685411tJ;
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
public final class GameBasicInfoComponent extends GameDetailComponent<C19684411t9> {
    public GameBasicInfoComponent() {
        super("game_info");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005e A[PHI: r10
      0x005e: PHI (r10v5 java.lang.String) = (r10v0 java.lang.String), (r10v6 java.lang.String) binds: [B:31:0x005c, B:29:0x0059] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d8 A[PHI: r10 r11
      0x00d8: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:31:0x005c, B:38:0x006f] A[DONT_GENERATE, DONT_INLINE]
      0x00d8: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v5 java.lang.String) binds: [B:31:0x005c, B:38:0x006f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc A[PHI: r10 r11 r12
      0x00dc: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String) binds: [B:63:0x00d9, B:41:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x00dc: PHI (r11v2 java.lang.String) = (r11v1 java.lang.String), (r11v4 java.lang.String) binds: [B:63:0x00d9, B:41:0x0079] A[DONT_GENERATE, DONT_INLINE]
      0x00dc: PHI (r12v1 com.bytedance.android.gamecp.host_api.model.GameImageBundler) = 
      (r12v0 com.bytedance.android.gamecp.host_api.model.GameImageBundler)
      (r12v3 com.bytedance.android.gamecp.host_api.model.GameImageBundler)
     binds: [B:63:0x00d9, B:41:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r21, int r22, org.json.JSONObject r23) {
        /*
            r20 = this;
            java.lang.String r11 = ""
            r1 = r23
            if (r1 == 0) goto Led
            java.lang.String r7 = X.C19643411mX.LIZIZ(r1)
            java.lang.String r0 = "data"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto Lea
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
        L16:
            java.lang.Class<X.11sm> r0 = X.C19682111sm.class
            java.lang.Object r2 = X.C637502Ty.LJII(r0, r1)
            X.11sm r2 = (X.C19682111sm) r2
            if (r2 == 0) goto Led
            r1 = r20
            X.11iX r3 = r1.LJII
            boolean r0 = r3 instanceof X.C19626811jr
            if (r0 == 0) goto Le7
            X.11jr r3 = (X.C19626811jr) r3
        L2a:
            X.11iX r5 = r1.LJI
            boolean r0 = r5 instanceof X.C19619511ig
            if (r0 == 0) goto Le4
            X.11ig r5 = (X.C19619511ig) r5
        L32:
            X.11t9 r6 = new X.11t9
            r4 = 1
            r1 = 0
            if (r5 == 0) goto Le1
            boolean r0 = r5.LIZJ()
            if (r0 != r4) goto Le1
            r8 = 1
        L3f:
            if (r5 == 0) goto Lde
            boolean r0 = r5.LIZJ()
            if (r0 != r4) goto Lde
            r0 = 1065353216(0x3f800000, float:1.0)
        L49:
            java.lang.Float r9 = java.lang.Float.valueOf(r0)
            if (r3 == 0) goto L5b
            X.11sg r0 = r3.LJ()
            if (r0 == 0) goto L5b
            java.lang.String r10 = r0.LJIJI()
            if (r10 != 0) goto L5e
        L5b:
            r10 = r11
            if (r3 == 0) goto Ld8
        L5e:
            X.11sg r0 = r3.LJ()
            if (r0 == 0) goto L6b
            java.lang.String r0 = r0.LJIILIIL()
            if (r0 == 0) goto L6b
            r11 = r0
        L6b:
            X.11sg r0 = r3.LJ()
            if (r0 == 0) goto Ld8
            com.bytedance.android.gamecp.host_api.model.GameImageBundler r12 = r0.LJFF()
        L75:
            X.11sg r0 = r3.LJ()
            if (r0 == 0) goto Ldc
            java.util.List r13 = r0.LJJII()
        L7f:
            X.11t8 r0 = r2.LIZ()
            if (r0 == 0) goto L8f
            java.lang.Boolean r1 = r0.LIZLLL()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L8f:
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r1)
            java.lang.Boolean r15 = r2.LIZJ()
            X.11t8 r16 = r2.LIZ()
            X.11ht r5 = com.bytedance.android.gamecp.business.GamePlatformType.Companion
            if (r3 == 0) goto Ld6
            X.11sg r0 = r3.LJ()
            if (r0 == 0) goto Ld6
            java.lang.Long r0 = r0.LJI()
            if (r0 == 0) goto Ld6
            long r0 = r0.longValue()
            int r4 = (int) r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
        Lb4:
            r5.getClass()
            boolean r0 = X.C19614611ht.LIZIZ(r0)
            java.lang.Boolean r17 = java.lang.Boolean.valueOf(r0)
            if (r3 == 0) goto Ld3
            X.11sg r0 = r3.LJ()
            if (r0 == 0) goto Ld3
            java.lang.String r18 = r0.LJJIFFI()
        Lcb:
            X.11tE r19 = r2.LIZIZ()
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r6
        Ld3:
            r18 = 0
            goto Lcb
        Ld6:
            r0 = 0
            goto Lb4
        Ld8:
            r12 = 0
            if (r3 == 0) goto Ldc
            goto L75
        Ldc:
            r13 = 0
            goto L7f
        Lde:
            r0 = 0
            goto L49
        Le1:
            r8 = 2
            goto L3f
        Le4:
            r5 = 0
            goto L32
        Le7:
            r3 = 0
            goto L2a
        Lea:
            r1 = 0
            goto L16
        Led:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.GameBasicInfoComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19684411t9> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19684411t9>, Unit> function1) {
        C19626811jr c19626811jr;
        C19685411tJ c19685411tJ;
        C19685411tJ c19685411tJ2;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        C19619511ig c19619511ig = null;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        if (c19626811jr != null && c19626811jr.LJII()) {
            InterfaceC19618611iX interfaceC19618611iX2 = this.LJI;
            if (interfaceC19618611iX2 instanceof C19619511ig) {
                c19619511ig = (C19619511ig) interfaceC19618611iX2;
            }
            if (c19664911q0 == null || (c19685411tJ2 = c19664911q0.LIZJ) == null) {
                c19685411tJ2 = new C19685411tJ(0, false, false, 0);
            }
            AudienceGameDetailInfoWidgetV2 audienceGameDetailInfoWidgetV2 = new AudienceGameDetailInfoWidgetV2(c19619511ig, c19626811jr, c19685411tJ2);
            audienceGameDetailInfoWidgetV2.Eh(AFLambdaS397S0000000_39.get$arr$(97));
            return audienceGameDetailInfoWidgetV2;
        }
        InterfaceC19618611iX interfaceC19618611iX3 = this.LJI;
        if (interfaceC19618611iX3 instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX3;
        }
        if (c19664911q0 == null || (c19685411tJ = c19664911q0.LIZJ) == null) {
            c19685411tJ = new C19685411tJ(0, false, false, 0);
        }
        AudienceGameDetailInfoWidget audienceGameDetailInfoWidget = new AudienceGameDetailInfoWidget(c19619511ig, c19626811jr, c19685411tJ);
        audienceGameDetailInfoWidget.Eh(AFLambdaS397S0000000_39.get$arr$(98));
        return audienceGameDetailInfoWidget;
    }
}
