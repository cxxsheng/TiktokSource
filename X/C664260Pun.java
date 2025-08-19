package X;

import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664260Pun extends C664690PvU {
    public View y;

    @Override // X.C664690PvU, X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3df1;
    }

    @Override // X.C664690PvU, X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkAudioCommonFirstUserV2GuestMicSeatBasicLayer";
    }

    @Override // X.C664690PvU, X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_d_res_0x7f0ab181);
        View view = this.u;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Puo
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    View view2 = this.a.u;
                    if (view2 != null && (viewTreeObserver2 = view2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    View view3 = this.a.u;
                    if (view3 != null) {
                        int measuredWidth = view3.getMeasuredWidth();
                        View view4 = this.a.y;
                        if (view4 != null) {
                            view4.setTranslationY(measuredWidth * (-0.1f));
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664260Pun(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, layoutConfig, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }
}
