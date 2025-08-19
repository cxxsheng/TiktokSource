package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576590Mcg extends AbstractC576280McB {
    public static final /* synthetic */ int n = 0;
    public View i;
    public RoundCornerFrameLayout j;
    public DmtTextView k;
    public SimpleDraweeView l;

    /* renamed from: m, reason: collision with root package name */
    public RemoteImageView f1805m;

    @Override // X.AbstractC576280McB
    public final void LJIILIIL() {
        Context context;
        View view = this.d;
        if (view != null) {
            context = view.getContext();
        } else {
            context = null;
        }
        C576430McQ.LIZ(context, this.g);
    }

    @Override // X.AbstractC576280McB
    public final void LJFF() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DmtTextView dmtTextView;
        SimpleDraweeView simpleDraweeView;
        RoundCornerFrameLayout roundCornerFrameLayout;
        super.LJFF();
        View view = this.d;
        RemoteImageView remoteImageView = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p5w);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.d;
        if (view2 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.vz6);
        } else {
            dmtTextView = null;
        }
        this.k = dmtTextView;
        View view3 = this.d;
        if (view3 != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.bd_);
        } else {
            simpleDraweeView = null;
        }
        this.l = simpleDraweeView;
        View view4 = this.d;
        if (view4 != null) {
            roundCornerFrameLayout = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.l_4_res_0x7f0a5330);
        } else {
            roundCornerFrameLayout = null;
        }
        this.j = roundCornerFrameLayout;
        View view5 = this.i;
        if (view5 != null) {
            view5.setBackgroundResource(R.drawable.im_bg_red_packet_msg_mask_opt);
        }
        View view6 = this.d;
        if (view6 != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.fca);
        }
        this.f1805m = remoteImageView;
        int iDp2px = UnitUtils.dp2px(12.0d);
        RoundCornerFrameLayout roundCornerFrameLayout2 = this.j;
        if (roundCornerFrameLayout2 != null) {
            roundCornerFrameLayout2.LIZ(iDp2px, iDp2px, iDp2px, iDp2px);
        }
    }

    @Override // X.AbstractC576280McB
    public final void LJIJ(C1853250yDY event) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        UrlModel avatarThumb = event.LIZJ.getAvatarThumb();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FireGoSireCell");
        sb.append('-');
        RefMsgHint refMsgHint = this.g;
        if (refMsgHint != null) {
            numValueOf = Integer.valueOf(refMsgHint.getRefMsgType());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("-updateUserEvent");
        ImFrescoHelper.LIZ(this.l, avatarThumb, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C576590Mcg(ViewGroup parentView, int i) {
        super(parentView, i, R.layout.__res_0x7f0d1c5e);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011a  */
    @Override // X.AbstractC576280McB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint r8, X.C1702080uHj r9) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C576590Mcg.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.RefMsgHint, X.0uHj):void");
    }
}
