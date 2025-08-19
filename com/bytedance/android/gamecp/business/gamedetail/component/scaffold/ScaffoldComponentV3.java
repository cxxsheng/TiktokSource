package com.bytedance.android.gamecp.business.gamedetail.component.scaffold;

import X.AbstractC19665611q7;
import X.C19619511ig;
import X.C19625611jf;
import X.C19660911pM;
import X.C19663511pm;
import X.C19663611pn;
import X.C19664211pt;
import X.C19674411rX;
import X.C835770Wjk;
import X.InterfaceC19618611iX;
import com.bytedance.android.gamecp.business.gamedetail.page.root.AudienceGameRootReduerKt;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ScaffoldComponentV3 extends ScaffoldComponent {
    @Override // com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponent
    public final int LJI() {
        return 33;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaffoldComponentV3(C19660911pM componentFactory) {
        super(componentFactory, "scaffold_v3");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponent
    public final void LJII(PureWidget<C19663611pn> widget) {
        C19619511ig c19619511ig;
        int i;
        int type;
        GameStageType gameStageType;
        Intrinsics.checkNotNullParameter(widget, "widget");
        InterfaceC19618611iX interfaceC19618611iX = this.LJI;
        String str = null;
        if (interfaceC19618611iX instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX;
        } else {
            c19619511ig = null;
        }
        C19674411rX<S> c19674411rXLIZ = C19625611jf.LIZ();
        Function2<C19664211pt, AbstractC19665611q7, C19664211pt> function2 = AudienceGameRootReduerKt.LIZ;
        if (c19619511ig != null) {
            str = c19619511ig.LJJ;
        }
        int i2 = 1;
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            i = 6;
        } else {
            i = 1;
        }
        if (!C835770Wjk.LIZ()) {
            i2 = 2;
        }
        if (c19619511ig != null && (gameStageType = c19619511ig.LJIJ) != null) {
            type = gameStageType.getType();
        } else {
            type = C19663511pm.LJIIIZ;
        }
        widget.Ig(c19674411rXLIZ, function2, new C19664211pt(new C19663511pm("tab_game_detail", type, i, i2, 216)));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006e A[PHI: r2
      0x006e: PHI (r2v4 X.11q3) = (r2v0 X.11q3), (r2v5 X.11q3) binds: [B:34:0x006c, B:32:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072 A[PHI: r2
      0x0072: PHI (r2v3 X.11q3) = (r2v0 X.11q3), (r2v4 X.11q3) binds: [B:34:0x006c, B:36:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponent, com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.sve_core.PureWidget<X.C19663611pn> LIZ(X.C19664911q0 r13, com.bytedance.ies.sve_list.SVEAdapter<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, ?> r14, androidx.fragment.app.FragmentManager r15, kotlin.jvm.functions.Function1<? super com.bytedance.ies.sve_core.PureWidget<X.C19663611pn>, kotlin.Unit> r16) {
        /*
            r12 = this;
            P extends X.0QPa r0 = r12.LJ
            X.11pn r0 = (X.C19663611pn) r0
            r5 = 0
            if (r0 == 0) goto La2
            X.11pp r0 = r0.LIZLLL
            if (r0 == 0) goto La2
            com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps r0 = r0.LIZIZ
            if (r0 == 0) goto La2
            int r1 = r0.getType()
            X.11pM r0 = r12.LJIIJ
            com.bytedance.ies.sve_core.PureWidget r7 = r0.LIZ(r1)
        L19:
            P extends X.0QPa r0 = r12.LJ
            X.11pn r0 = (X.C19663611pn) r0
            if (r0 == 0) goto La0
            X.11pq r0 = r0.LJ
            if (r0 == 0) goto La0
            com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps r0 = r0.LIZIZ
            if (r0 == 0) goto La0
            int r1 = r0.getType()
            X.11pM r0 = r12.LJIIJ
            com.bytedance.ies.sve_core.PureWidget r8 = r0.LIZ(r1)
        L31:
            P extends X.0QPa r0 = r12.LJ
            X.11pn r0 = (X.C19663611pn) r0
            if (r0 == 0) goto L9e
            X.11pr r0 = r0.LJFF
            if (r0 == 0) goto L9e
            com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps r0 = r0.LIZIZ
            if (r0 == 0) goto L9e
            int r1 = r0.getType()
            X.11pM r0 = r12.LJIIJ
            com.bytedance.ies.sve_core.PureWidget r9 = r0.LIZ(r1)
        L49:
            X.11iX r6 = r12.LJII
            boolean r0 = r6 instanceof X.C19626811jr
            if (r0 == 0) goto L9c
            X.11jr r6 = (X.C19626811jr) r6
        L51:
            com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV2 r4 = new com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV2
            X.11iX r1 = r12.LJI
            boolean r0 = r1 instanceof X.C19619511ig
            if (r0 == 0) goto L5c
            r5 = r1
            X.11ig r5 = (X.C19619511ig) r5
        L5c:
            X.11q4 r10 = new X.11q4
            r3 = 0
            if (r13 == 0) goto L65
            X.11q3 r2 = r13.LIZLLL
            if (r2 != 0) goto L6e
        L65:
            X.11q3 r2 = new X.11q3
            r0 = 31
            r2.<init>(r3, r3, r3, r0)
            if (r13 == 0) goto L72
        L6e:
            X.11na r1 = r13.LIZ
            if (r1 != 0) goto L79
        L72:
            X.11na r1 = new X.11na
            r0 = 63
            r1.<init>(r3, r0)
        L79:
            r10.<init>(r2, r1)
            com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponentV3$createWidget$4 r11 = new com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponentV3$createWidget$4
            X.11pM r0 = r12.LJIIJ
            r11.<init>(r0)
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = com.bytedance.android.gamecp.host_api.GameCpTargetUtils.isNovel()
            if (r0 != 0) goto L90
            r0 = 1
            r4.setMergeMode(r0)
        L90:
            kotlin.jvm.internal.ALambdaS512S0200000_39 r1 = new kotlin.jvm.internal.ALambdaS512S0200000_39
            r0 = 84
            r2 = r16
            r1.<init>(r12, r2, r0)
            r4.q = r1
            return r4
        L9c:
            r6 = r5
            goto L51
        L9e:
            r9 = r5
            goto L49
        La0:
            r8 = r5
            goto L31
        La2:
            r7 = r5
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponentV3.LIZ(X.11q0, com.bytedance.ies.sve_list.SVEAdapter, androidx.fragment.app.FragmentManager, kotlin.jvm.functions.Function1):com.bytedance.ies.sve_core.PureWidget");
    }
}
