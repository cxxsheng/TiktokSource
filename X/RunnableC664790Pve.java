package X;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.interactivesong.RequestSongAvatarMicSeatView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultilinkHamletBasicGuestMicSeatLayer;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC664790Pve implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MultilinkHamletBasicGuestMicSeatLayer a;

    public RunnableC664790Pve(MultilinkHamletBasicGuestMicSeatLayer multilinkHamletBasicGuestMicSeatLayer) {
        this.a = multilinkHamletBasicGuestMicSeatLayer;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        ViewGroup viewGroup;
        MultilinkHamletBasicGuestMicSeatLayer multilinkHamletBasicGuestMicSeatLayer = this.a;
        LinkMicQuickInteractView linkMicQuickInteractView = multilinkHamletBasicGuestMicSeatLayer.z;
        if (linkMicQuickInteractView != null) {
            linkMicQuickInteractView.LJIIJJI(4, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(multilinkHamletBasicGuestMicSeatLayer.LJJJJL(), new ViewGroup.LayoutParams(-1, -1));
            ViewParent parent = multilinkHamletBasicGuestMicSeatLayer.LJJJJL().getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, multilinkHamletBasicGuestMicSeatLayer.LJJJJL());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linkMicQuickInteractView.getExtraContainer());
            linkMicQuickInteractView.getExtraContainer().addView(multilinkHamletBasicGuestMicSeatLayer.LJJJJL());
            linkMicQuickInteractView.getStaticBg().setVisibility(8);
            RequestSongAvatarMicSeatView requestSongAvatarMicSeatViewLJJJJL = multilinkHamletBasicGuestMicSeatLayer.LJJJJL();
            Context context = multilinkHamletBasicGuestMicSeatLayer.B;
            Intrinsics.checkNotNull(context);
            requestSongAvatarMicSeatViewLJJJJL.LIZJ(context, linkMicQuickInteractView);
            C664550PvG c664550PvG = multilinkHamletBasicGuestMicSeatLayer.e;
            if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
                multilinkHamletBasicGuestMicSeatLayer.LJJJJL().LIZIZ(iLinkPlayerInfoBridge);
            }
        }
    }
}
