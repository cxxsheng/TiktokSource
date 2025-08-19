package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.LiveInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright.SkylightUserActiveComponent;
import com.ss.android.ugc.aweme.im.utils.EnableIMLiveShowLogRefactor;
import com.ss.android.ugc.aweme.vh.HViewHolder;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yB7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851740yB7 extends SkylightUserActiveComponent {
    public static WeakReference<View> LJIL;
    public RecommendFriendsInfo LJIJJLI;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright.SkylightUserActiveComponent, X.AbstractC1851660yAz, X.InterfaceC1851850yBI
    public final C1851920yBP LJIILJJIL() {
        return null;
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJJLIIL() {
        RecommendFriendsInfo recommendFriendsInfo;
        if (EnableIMLiveShowLogRefactor.LIZ() && (recommendFriendsInfo = this.LJIJJLI) != null) {
            LJLILLLLZI(recommendFriendsInfo);
        }
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLJ() {
        RecommendFriendsInfo recommendFriendsInfo;
        if (EnableIMLiveShowLogRefactor.LIZ() && (recommendFriendsInfo = this.LJIJJLI) != null) {
            LJLILLLLZI(recommendFriendsInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright.SkylightUserActiveComponent, X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        Object obj = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        }
        if ((obj instanceof LiveInfo) && obj != null) {
            return true;
        }
        return false;
    }

    public final void LJLILLLLZI(RecommendFriendsInfo recommendFriendsInfo) {
        InterfaceC1851820yBF interfaceC1851820yBF;
        if (recommendFriendsInfo != null && (interfaceC1851820yBF = (InterfaceC1851820yBF) LJJJZ(InterfaceC1851820yBF.class)) != null) {
            interfaceC1851820yBF.LJJJI(recommendFriendsInfo, LJJLIIIJ());
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright.SkylightUserActiveComponent, X.AbstractC1851660yAz
    public final void LJLIIL(RecommendFriendsInfo recommendFriendsInfo, Integer num) {
        LJLIIIL(recommendFriendsInfo, num);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.vh.components.lowerright.SkylightUserActiveComponent, X.AbstractC1851660yAz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIIL(com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo r6, java.lang.Integer r7) {
        /*
            r5 = this;
            java.lang.Class<X.0yBa> r0 = X.InterfaceC1852030yBa.class
            X.0mTK r0 = r5.LJJJZ(r0)
            X.0yBa r0 = (X.InterfaceC1852030yBa) r0
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L1f
            boolean r0 = r0.LJJJJLL(r6)
            if (r0 != r3) goto L1f
            r0 = 1
        L13:
            r1 = 8
            if (r0 != 0) goto L21
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIJJI
            if (r0 == 0) goto L1e
            r0.setVisibility(r1)
        L1e:
            return
        L1f:
            r0 = 0
            goto L13
        L21:
            r2 = 0
            if (r6 == 0) goto L6b
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon r0 = r6.LJIILJJIL()
            if (r0 == 0) goto L6b
            if (r6 == 0) goto Lad
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon r0 = r6.LJIILJJIL()
            if (r0 == 0) goto La2
            java.lang.Integer r0 = r0.LIZJ()
            if (r0 == 0) goto La0
            if (r6 == 0) goto L9c
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon r0 = r6.LJIILJJIL()
            if (r0 == 0) goto L9c
            java.lang.Integer r3 = r0.LIZJ()
            if (r3 == 0) goto L9c
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L99
            r1 = 2131246295(0x7f083cd7, float:1.810909E38)
        L50:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIJJI
            if (r0 == 0) goto L57
            r0.setImageResource(r1)
        L57:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIJJI
            if (r0 == 0) goto L5e
            r0.setVisibility(r4)
        L5e:
            java.lang.Class<X.0yBc> r0 = X.InterfaceC1852050yBc.class
            X.0mTK r0 = r5.LJJJZ(r0)
            X.0yBc r0 = (X.InterfaceC1852050yBc) r0
            if (r0 == 0) goto L6b
            r0.LJJII(r2, r4)
        L6b:
            r5.LJIJJLI = r6
            if (r6 == 0) goto L8f
            kotlin.Pair r3 = r5.LJJIJLIJ(r6)
            java.lang.Class<X.0yBF> r0 = X.InterfaceC1851820yBF.class
            X.0mTK r2 = r5.LJJJZ(r0)
            X.0yBF r2 = (X.InterfaceC1851820yBF) r2
            if (r2 == 0) goto L8f
            java.util.HashMap<java.lang.String, kotlin.Pair<java.lang.Boolean, java.lang.String>> r1 = com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder.E
            if (r1 == 0) goto L8c
            java.lang.String r0 = r6.LJIIL()
            if (r0 != 0) goto L89
            java.lang.String r0 = ""
        L89:
            r1.get(r0)
        L8c:
            r2.LJIIIIZZ(r6, r3, r7)
        L8f:
            boolean r0 = com.ss.android.ugc.aweme.im.utils.EnableIMLiveShowLogRefactor.LIZ()
            if (r0 != 0) goto L98
            r5.LJLILLLLZI(r6)
        L98:
            return
        L99:
            r3.intValue()
        L9c:
            r1 = 2131246294(0x7f083cd6, float:1.8109089E38)
            goto L50
        La0:
            if (r6 == 0) goto Lad
        La2:
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon r0 = r6.LJIILJJIL()
            if (r0 == 0) goto Lad
            java.lang.String r0 = r0.LIZIZ()
            goto Lae
        Lad:
            r0 = r2
        Lae:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L6b
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJIIJJI
            if (r0 == 0) goto Lbb
            r0.setVisibility(r1)
        Lbb:
            java.lang.Class<X.0yBc> r0 = X.InterfaceC1852050yBc.class
            X.0mTK r1 = r5.LJJJZ(r0)
            X.0yBc r1 = (X.InterfaceC1852050yBc) r1
            if (r1 == 0) goto L6b
            if (r6 == 0) goto Ld1
            com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon r0 = r6.LJIILJJIL()
            if (r0 == 0) goto Ld1
            java.lang.String r2 = r0.LIZIZ()
        Ld1:
            r1.LJJII(r2, r3)
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1851740yB7.LJLIIIL(com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo, java.lang.Integer):void");
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLIIIJLLLLLLLZ(ViewGroup parent, View itemView, HViewHolder holder, C1852360yC7 abilityManager, InterfaceC1852320yC3 outerProvider) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(abilityManager, "abilityManager");
        Intrinsics.checkNotNullParameter(outerProvider, "outerProvider");
        super.LJJLIIIJLLLLLLLZ(parent, itemView, holder, abilityManager, outerProvider);
        LJIL = new WeakReference<>(parent);
    }
}
