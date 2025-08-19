package com.bytedance.android.gamecp.business.gamedetail.component.nav;

import X.C19626811jr;
import X.C19657411on;
import X.C19660911pM;
import X.C19664911q0;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NavBarComponent extends GameDetailComponent<C19657411on> {
    public final C19660911pM LJIIJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NavBarComponent(C19660911pM componentFactory) {
        super("nav_bar_v3");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        this.LJIIJ = componentFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r12, int r13, org.json.JSONObject r14) {
        /*
            r11 = this;
            r1 = 0
            if (r14 == 0) goto L4f
            java.lang.String r0 = "children"
            org.json.JSONArray r0 = r14.optJSONArray(r0)
            if (r0 == 0) goto L4f
            java.util.List r0 = X.C19643411mX.LIZLLL(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r3 = r0.iterator()
            r7 = r1
        L16:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L50
            java.lang.Object r6 = r3.next()
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            java.lang.String r2 = X.C19643411mX.LIZIZ(r6)
            java.lang.String r0 = "col_list"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L16
            X.11iX r7 = r11.LJI
            boolean r0 = r7 instanceof X.C19619511ig
            if (r0 == 0) goto L4d
            X.11ig r7 = (X.C19619511ig) r7
        L36:
            X.11pM r4 = r11.LJIIJ
            java.lang.String r5 = X.C19643411mX.LIZIZ(r6)
            X.11iX r8 = r11.LJII
            boolean r0 = r8 instanceof X.C19626811jr
            if (r0 == 0) goto L4b
            X.11jr r8 = (X.C19626811jr) r8
        L44:
            r10 = r13
            r9 = r12
            com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps r7 = r4.LJFF(r5, r6, r7, r8, r9, r10)
            goto L16
        L4b:
            r8 = r1
            goto L44
        L4d:
            r7 = r1
            goto L36
        L4f:
            r7 = r1
        L50:
            if (r14 == 0) goto L6e
            java.lang.String r0 = "data"
            org.json.JSONObject r0 = r14.optJSONObject(r0)
            if (r0 == 0) goto L5e
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
        L5e:
            java.lang.Class<X.01Yj> r0 = X.C394201Yj.class
            java.lang.Object r0 = X.C637502Ty.LJII(r0, r1)
            X.01Yj r0 = (X.C394201Yj) r0
            if (r0 == 0) goto L6e
            java.util.List r3 = r0.LIZ()
            if (r3 != 0) goto L72
        L6e:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L72:
            int r1 = r3.size()
            r0 = 1
            if (r1 <= r0) goto L7a
            r0 = 0
        L7a:
            X.11on r1 = new X.11on
            if (r14 == 0) goto L8e
            java.lang.String r2 = X.C19643411mX.LIZIZ(r14)
        L82:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            r5 = 1
            java.lang.String r6 = "tab_game_detail"
            r8 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return r1
        L8e:
            java.lang.String r2 = "nav_bar_v3"
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19657411on> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19657411on>, Unit> function1) {
        C19626811jr c19626811jr;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        NavBarWidget navBarWidget = new NavBarWidget(c19664911q0, c19626811jr, new ALambdaS512S0200000_39(this, c19664911q0, 67));
        navBarWidget.Eh(AFLambdaS397S0000000_39.get$arr$(122));
        return navBarWidget;
    }
}
