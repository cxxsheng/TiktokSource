package X;

import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;

/* renamed from: X.0yAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851630yAw extends AbstractC1851770yBA<C1851990yBW> implements InterfaceC1852020yBZ {
    public static final /* synthetic */ int LJIILL = 0;
    public final boolean LJIILJJIL = true;

    @Override // X.InterfaceC1852020yBZ
    public final RemoteImageView LJI() {
        return this.LJIILIIL;
    }

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLI() {
        return this.LJIILJJIL;
    }

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        Object obj = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        }
        if ((obj instanceof RecommendFriendsInfo) && obj != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1852350yC6
    public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        Object obj;
        C1852870yCw c1852870yCw;
        C1851990yBW c1851990yBW = new C1851990yBW();
        RecommendFriendsInfo recommendFriendsInfo = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            obj = c1852870yCw.LIZJ;
        } else {
            obj = null;
        }
        if (obj instanceof RecommendFriendsInfo) {
            recommendFriendsInfo = (RecommendFriendsInfo) obj;
        }
        c1851990yBW.LIZ = recommendFriendsInfo;
        return c1851990yBW;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b0  */
    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    /* renamed from: LJL, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJZZIII(X.C1851990yBW r11, com.ss.android.ugc.aweme.vh.UpdateStateFrom r12) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1851630yAw.LJJZZIII(X.0yBW, com.ss.android.ugc.aweme.vh.UpdateStateFrom):void");
    }
}
