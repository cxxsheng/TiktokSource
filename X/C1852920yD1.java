package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.closefriends.notes.EnableBubbleExp;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCloseFriendsService;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.vh.HViewHolder;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.ALambdaS57S1300000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852920yD1 extends SkylightVHComponent<C1853070yDG> {
    public AvatarImageView LJIIJJI;
    public RemoteImageView LJIIL;
    public View LJIILIIL;
    public View LJIILJJIL;

    public final InterfaceC1406130maO LJL() {
        return (InterfaceC1406130maO) LJJJZ(InterfaceC1406130maO.class);
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLIIIJJIZ() {
        this.LJIIJJI = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.bed);
        this.LJIIL = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id._4u9_res_0x7f0ac800);
        this.LJIILIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.u5p);
        this.LJIILJJIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJJLIIIIJ(), R.id.u5q);
    }

    @Override // X.AbstractC1852350yC6
    public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        SkylightColorRingInfo skylightColorRingInfoLJJIIZI = null;
        if (!(c0bii instanceof C1852870yCw) || (c1852870yCw = (C1852870yCw) c0bii) == null) {
            return null;
        }
        InterfaceC1406130maO interfaceC1406130maOLJL = LJL();
        if (interfaceC1406130maOLJL != null) {
            skylightColorRingInfoLJJIIZI = interfaceC1406130maOLJL.LJJIIZI(c1852870yCw);
        }
        C1853070yDG c1853070yDG = new C1853070yDG(0);
        c1853070yDG.LIZ = skylightColorRingInfoLJJIIZI;
        return c1853070yDG;
    }

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        InterfaceC1406130maO interfaceC1406130maOLJL;
        if (c0bii instanceof C1852870yCw) {
            c1852870yCw = (C1852870yCw) c0bii;
        } else {
            c1852870yCw = null;
        }
        if (c1852870yCw == null) {
            return false;
        }
        InterfaceC1852030yBa interfaceC1852030yBa = (InterfaceC1852030yBa) LJJJZ(InterfaceC1852030yBa.class);
        if ((interfaceC1852030yBa != null && interfaceC1852030yBa.LJJIJIL(c1852870yCw.LIZJ)) || (interfaceC1406130maOLJL = LJL()) == null || !interfaceC1406130maOLJL.LJJJ(c1852870yCw)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1852350yC6
    public final void LJJLIIIJLJLI(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        Integer numValueOf;
        String strLJJIJ;
        Context contextLIZIZ;
        InterfaceC1401760mTL interfaceC1401760mTL;
        if (!this.LJIIIIZZ || !MomentService.INSTANCE.LIZJ()) {
            return;
        }
        HViewHolder hViewHolder = null;
        if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
            InterfaceC1852070yBe interfaceC1852070yBe = (InterfaceC1852070yBe) LJJJZ(InterfaceC1852070yBe.class);
            if (interfaceC1852070yBe != null) {
                interfaceC1852070yBe.LJJJJ(c1852870yCw);
            }
            C1852870yCw c1852870yCw2 = (C1852870yCw) c0bii;
            InterfaceC1851900yBN interfaceC1851900yBN = (InterfaceC1851900yBN) LJJJZ(InterfaceC1851900yBN.class);
            if (interfaceC1851900yBN != null) {
                numValueOf = Integer.valueOf(interfaceC1851900yBN.LJIIZILJ(c1852870yCw2));
            } else {
                numValueOf = null;
            }
            InterfaceC1406130maO interfaceC1406130maOLJL = LJL();
            if (interfaceC1406130maOLJL != null) {
                strLJJIJ = interfaceC1406130maOLJL.LJJIJ(c1852870yCw2, numValueOf);
            } else {
                strLJJIJ = null;
            }
            MomentPageEnterParamsBuilder momentPageEnterParamsBuilder = new MomentPageEnterParamsBuilder(new ALambdaS57S1300000_29(this, numValueOf, c1852870yCw2, strLJJIJ, 1));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterMomentPage >> enterParams = ");
            sb.append(momentPageEnterParamsBuilder);
            ALog.d("SkylightColorRingClickComponent", StringBuilderCache.release(sb));
            InterfaceC1852980yD7 interfaceC1852980yD7 = (InterfaceC1852980yD7) LJJJZ(InterfaceC1852980yD7.class);
            if (interfaceC1852980yD7 != null) {
                contextLIZIZ = interfaceC1852980yD7.LIZIZ(LJJL());
            } else {
                contextLIZIZ = null;
            }
            Context contextTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(contextLIZIZ);
            C2319041FjH c2319041FjH = C2319041FjH.LIZIZ;
            if (contextTryAsFragmentActivity == null) {
                contextTryAsFragmentActivity = LJJL();
            }
            Bundle bundle = new Bundle();
            bundle.putString("anim_config", "anim_ring_transition");
            IFamiliarCloseFriendsService.DefaultImpls.enterMomentPage$default(c2319041FjH, contextTryAsFragmentActivity, momentPageEnterParamsBuilder, null, bundle, 4, null);
            C1407050mbs c1407050mbs = C1407050mbs.LIZIZ;
            boolean zGc = c1407050mbs.Gc(LJJLIIIIJ());
            String uid = c1852870yCw2.LIZ;
            Intrinsics.checkNotNullParameter(uid, "uid");
            if (!zGc && (interfaceC1401760mTL = (InterfaceC1401760mTL) LJJJZ(InterfaceC1401760mTL.class)) != null) {
                interfaceC1401760mTL.LJII();
            }
            if (EnableBubbleExp.LIZ()) {
                c1407050mbs.Cc();
            }
            HViewHolder hViewHolder2 = this.LIZLLL;
            if (hViewHolder2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("holder");
            } else {
                hViewHolder = hViewHolder2;
            }
            hViewHolder.j2(UpdateStateFrom.REFRESH);
        }
    }
}
