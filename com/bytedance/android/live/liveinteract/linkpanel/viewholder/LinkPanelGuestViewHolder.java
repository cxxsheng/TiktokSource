package com.bytedance.android.live.liveinteract.linkpanel.viewholder;

import X.AbstractC296050BcG;
import X.C0C07;
import X.C1621630sBy;
import X.C295890Bc0;
import X.C309360Bxj;
import X.InterfaceC1162204Zt;
import X.InterfaceC294680Ba3;
import X.InterfaceC294910BaQ;
import X.InterfaceC295530BbQ;
import X.InterfaceC295990BcA;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.linkpanel.util.HighScoreSongBadgeProvider;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkPanelGuestViewHolder extends RecyclerView.ViewHolder {
    public ILinkPlayerInfoBridge A;
    public String B;
    public final boolean C;
    public final boolean D;
    public final IRoom E;
    public String F;
    public final int a;
    public final InterfaceC295530BbQ b;
    public final Map<AbstractC296050BcG, View> c;
    public final int d;
    public final HSImageView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final ConstraintLayout i;
    public final TextView j;
    public final TextView k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f5900m;
    public final ImageView n;
    public final TextView o;
    public final ImageView p;
    public final View q;
    public final LinearLayout r;
    public final TextView s;

    /* renamed from: t, reason: collision with root package name */
    public final View f5901t;
    public final TextView u;
    public final TextView v;
    public final LinearLayout w;
    public final TextView x;
    public final TextView y;
    public final TextView z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x047d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0a56  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x034f A[EDGE_INSN: B:410:0x034f->B:132:0x034f BREAK  A[LOOP:0: B:55:0x017c->B:412:0x017c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0276  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(final com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r19) {
        /*
            Method dump skipped, instructions count: 2822
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.viewholder.LinkPanelGuestViewHolder.h2(com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge):void");
    }

    public final boolean k2() {
        InterfaceC294680Ba3 interfaceC294680Ba3PaidLinkMicContext;
        InterfaceC294910BaQ widget;
        if (!LinkPanelUtilKt.LJJ(this.E) || (interfaceC294680Ba3PaidLinkMicContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicContext()) == null || (widget = interfaceC294680Ba3PaidLinkMicContext.getWidget()) == null || !widget.He()) {
            return false;
        }
        return true;
    }

    public static InterfaceC295990BcA j2(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        String positionTagName;
        IMicPosTagInfo micPosTagInfo = iLinkPlayerInfoBridge.getMicPosTagInfo();
        if (micPosTagInfo == null) {
            return HighScoreSongBadgeProvider.LIZ;
        }
        if (micPosTagInfo.getTagType() > 0 && (positionTagName = micPosTagInfo.getPositionTagName()) != null && positionTagName.length() > 0) {
            return C295890Bc0.LIZ;
        }
        return HighScoreSongBadgeProvider.LIZ;
    }

    public final boolean l2(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        boolean z;
        IRoom iRoom = this.E;
        if (iRoom != null && iRoom.isLiveTypeAudio() && C0C07.LLFFF.LIZ().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        IRoom iRoom2 = this.E;
        if ((iRoom2 != null && !iRoom2.isLiveTypeAudio() && C0C07.LLJJIJIL.LIZ().booleanValue()) || z || iLinkPlayerInfoBridge.getApplyTypeNew() == LinkApplyType.PREPARE_APPLY.getValue()) {
            return true;
        }
        return false;
    }

    public static void i2(TextView textView, ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        if (iLinkPlayerInfoBridge.getAlreadyInvited()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) textView.getText());
            sb.append(' ');
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a524));
            textView.setText(StringBuilderCache.release(sb));
            textView.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LinkPanelGuestViewHolder(View view, int i, InterfaceC295530BbQ interfaceC295530BbQ, Map<AbstractC296050BcG, ? extends View> badgeTypeMap) {
        boolean zBooleanValue;
        IRoom value;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(badgeTypeMap, "badgeTypeMap");
        this.a = i;
        this.b = interfaceC295530BbQ;
        this.c = badgeTypeMap;
        this.d = 100;
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.j0l);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tv_name);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2h__res_0x7f0ab959);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2t2_res_0x7f0abb33);
        this.i = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2t__res_0x7f0abb3b);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2t9_res_0x7f0abb3a);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2gx_res_0x7f0ab91e);
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rx5);
        this.f5900m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.s_e_res_0x7f0a7edf);
        this.n = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.m3s);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._154_res_0x7f0ab6cb);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.m9r);
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.jwr);
        this.r = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.srv);
        this.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2_r_res_0x7f0abe4f);
        this.f5901t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nta);
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2_s_res_0x7f0abe50);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2_n_res_0x7f0abe4b);
        this.w = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.n3n);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2s6_res_0x7f0abb0e);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a2m);
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3dq_res_0x7f0abeee);
        this.B = "";
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.C = zBooleanValue;
        this.D = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.E = value;
        this.F = "";
    }
}
