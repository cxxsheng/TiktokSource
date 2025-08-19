package com.bytedance.android.livesdk.interactivity.chatchannel.link;

import X.C05F3;
import X.C1576740r1Z;
import X.C1578920r55;
import X.C1580910r8I;
import X.C1586090rGe;
import X.C2269111Dkw;
import X.InterfaceC1579000r5D;
import X.InterfaceC1580870r8E;
import X.InterfaceC1702406ep;
import X.InterfaceC2269091Dku;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE;
import com.bytedance.android.livesdk.config.LIVE_CHANNEL_MIC_BUTTON_MARGIN_FIX;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.ext.DataContextExtKt;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.android.livesdk.vscore_api.tab.MultiTabType;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChannelLinkStatusSingleTabWidget extends RoomRecyclableWidget {
    public IChannelLinkService a;
    public IChannelLinkService.ICurrentUserLinkStatus b;
    public HSImageView d;
    public ProgressBar e;
    public boolean f;
    public C1578920r55 g;
    public CompositeDisposable h;
    public final CompositeDisposable c = new CompositeDisposable();
    public final CompositeDisposable i = new CompositeDisposable();
    public final Boolean j = LIVE_CHANNEL_MIC_BUTTON_MARGIN_FIX.INSTANCE.getValue();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 229));
    public final C1586090rGe l = new InterfaceC2269091Dku() { // from class: X.0rGe
        @Override // X.InterfaceC2269091Dku
        public final /* synthetic */ void LIZIZ(boolean z) {
        }

        @Override // X.InterfaceC2269091Dku
        public final void LIZ(boolean z) {
            if (z) {
                IChannelLinkService iChannelLinkService = this.LIZ.a;
                if (iChannelLinkService != null) {
                    iChannelLinkService.LJJI("targetPageShow");
                    return;
                }
                return;
            }
            IChannelLinkService iChannelLinkService2 = this.LIZ.a;
            if (iChannelLinkService2 == null) {
                return;
            }
            iChannelLinkService2.LJIJJLI("targetPageHide");
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38cb;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        if (LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE.INSTANCE.getValue().booleanValue()) {
            ((C2269111Dkw) this.k.getValue()).LJII();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRoleLIZIZ;
        super.onPause();
        IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus = this.b;
        if (iCurrentUserLinkStatus == null || iCurrentUserLinkStatus.getLinkStatus() != 2) {
            IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus2 = this.b;
            if (iCurrentUserLinkStatus2 != null) {
                rtcUserRoleLIZIZ = iCurrentUserLinkStatus2.LIZIZ();
            } else {
                rtcUserRoleLIZIZ = null;
            }
            if (rtcUserRoleLIZIZ != IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcVisibleUser) {
                return;
            }
        }
        if (LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE.INSTANCE.getValue().booleanValue()) {
            ((C2269111Dkw) this.k.getValue()).LJFF();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        if (LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE.INSTANCE.getValue().booleanValue()) {
            ((C2269111Dkw) this.k.getValue()).LJ();
        }
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        UtilityKotlinExtentionsKt.LJIJI(contentView);
        Kg(false);
        CompositeDisposable compositeDisposable = this.h;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.c.clear();
        this.i.clear();
        this.a = null;
    }

    public final void vh() {
        boolean zLIZ;
        long j;
        C1578920r55 c1578920r55 = this.g;
        if (c1578920r55 != null) {
            zLIZ = C1576740r1Z.LIZ(c1578920r55);
        } else {
            zLIZ = false;
        }
        IChannelLinkService iChannelLinkService = null;
        if (zLIZ && this.f) {
            C1578920r55 c1578920r552 = this.g;
            if (c1578920r552 != null) {
                j = c1578920r552.LIZIZ;
            } else {
                j = 0;
            }
            Object objLJFF = ChatChannelUtils.LJFF(j, getRoomContext());
            if (objLJFF instanceof IChannelLinkService) {
                iChannelLinkService = (IChannelLinkService) objLJFF;
            }
            Ig(iChannelLinkService);
            return;
        }
        Ig(null);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRoleLIZIZ;
        super.onResume();
        IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus = this.b;
        C1578920r55 c1578920r55 = this.g;
        if (iCurrentUserLinkStatus != null && c1578920r55 != null) {
            th(c1578920r55.LIZ, iCurrentUserLinkStatus);
            uh(c1578920r55.LIZ, iCurrentUserLinkStatus);
        }
        IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus2 = this.b;
        if (iCurrentUserLinkStatus2 == null || iCurrentUserLinkStatus2.getLinkStatus() != 2) {
            IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus3 = this.b;
            if (iCurrentUserLinkStatus3 != null) {
                rtcUserRoleLIZIZ = iCurrentUserLinkStatus3.LIZIZ();
            } else {
                rtcUserRoleLIZIZ = null;
            }
            if (rtcUserRoleLIZIZ != IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcVisibleUser) {
                return;
            }
        }
        if (LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE.INSTANCE.getValue().booleanValue()) {
            ((C2269111Dkw) this.k.getValue()).LJI();
        }
    }

    public final void Kg(boolean z) {
        ViewGroup viewGroup;
        int iLJIIJ;
        if (!this.j.booleanValue() && (viewGroup = this.containerView) != null) {
            if (z) {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(16);
            } else {
                iLJIIJ = 0;
            }
            LayoutParamExtensionsKt.LJIIL(viewGroup, iLJIIJ);
        }
    }

    public final boolean Jg(IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus) {
        IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole rtcUserRoleLIZIZ;
        IChannelLinkService iChannelLinkService;
        String idString;
        IBaseUser user;
        if (iCurrentUserLinkStatus != null) {
            rtcUserRoleLIZIZ = iCurrentUserLinkStatus.LIZIZ();
        } else {
            rtcUserRoleLIZIZ = null;
        }
        if (rtcUserRoleLIZIZ == IChannelLinkService.ICurrentUserLinkStatus.RtcUserRole.RtcVisibleUser && (iChannelLinkService = this.a) != null) {
            if (iCurrentUserLinkStatus == null || (user = iCurrentUserLinkStatus.getUser()) == null || (idString = user.getIdString()) == null) {
                idString = "";
            }
            if (iChannelLinkService.LJIIJJI(idString)) {
                return true;
            }
        }
        return false;
    }

    public final void Ig(IChannelLinkService iChannelLinkService) {
        if (iChannelLinkService != null && Intrinsics.areEqual(this.a, iChannelLinkService)) {
            return;
        }
        this.c.clear();
        if (iChannelLinkService != null) {
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            UtilityKotlinExtentionsKt.LJIL(contentView);
            Kg(true);
            this.a = iChannelLinkService;
            RxUtilKt.LIZIZ(RxUtilKt.LJ(iChannelLinkService.LJIIIZ()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 540), 276)), this.c);
            return;
        }
        View contentView2 = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView2, "contentView");
        UtilityKotlinExtentionsKt.LJIJI(contentView2);
        Kg(false);
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.d = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.owu);
        this.e = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ow8);
        HSImageView hSImageView = this.d;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, C05F3.LIZ(500L, new ALambdaS916S0100000_32(this, 543)));
        }
        if (this.j.booleanValue()) {
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            LayoutParamExtensionsKt.LJIIL(contentView, UtilityKotlinExtentionsKt.LJIIJ(16));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        PropertyOwner propertyOwnerXk;
        Disposable disposableSubscribe;
        Disposable disposableLIZ;
        this.h = new CompositeDisposable();
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        UtilityKotlinExtentionsKt.LJIJI(contentView);
        Kg(false);
        if (LIVE_CHANNEL_LINK_ACTIVITY_PERMISSION_GUARANTOR_ENABLE.INSTANCE.getValue().booleanValue() && (getContext() instanceof FragmentActivity)) {
            C2269111Dkw c2269111Dkw = (C2269111Dkw) this.k.getValue();
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            c2269111Dkw.LJIIIIZZ((FragmentActivity) context);
        }
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epLJIILL = ChatChannelUtils.LJIILL(getRoomContext());
        if (interfaceC1702406epLJIILL != null && (disposableLIZ = DataContextExtKt.LIZ(interfaceC1702406epLJIILL, new ALambdaS916S0100000_32(this, 544))) != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.h);
        }
        InterfaceC1580870r8E interfaceC1580870r8ELJI = ChatChannelUtils.LJI(getRoomContext());
        if (interfaceC1580870r8ELJI != null && (propertyOwnerXk = interfaceC1580870r8ELJI.Xk()) != null && (disposableSubscribe = propertyOwnerXk.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 545), 276))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.h);
        }
        vh();
    }

    public final void th(PublicScreenAreaPageType publicScreenAreaPageType, IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus) {
        if (publicScreenAreaPageType == PublicScreenAreaPageType.ChatChannel && iCurrentUserLinkStatus.getLinkStatus() != 2 && iCurrentUserLinkStatus.getLinkStatus() != 1) {
            C1580910r8I.LIZIZ("livesdk_match_chat_member_voice_show", new HashMap());
        }
    }

    public final void Lg(boolean z, C1578920r55 c1578920r55) {
        IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus;
        C1578920r55 c1578920r552;
        PublicScreenAreaPageType publicScreenAreaPageType;
        if (true == this.f && (c1578920r552 = this.g) != null && (publicScreenAreaPageType = c1578920r552.LIZ) != null && publicScreenAreaPageType.ordinal() == c1578920r55.LIZ.ordinal()) {
            return;
        }
        PublicScreenAreaPageType publicScreenAreaPageType2 = c1578920r55.LIZ;
        if (publicScreenAreaPageType2 == PublicScreenAreaPageType.ChatChannel && (iCurrentUserLinkStatus = this.b) != null) {
            th(publicScreenAreaPageType2, iCurrentUserLinkStatus);
            uh(c1578920r55.LIZ, iCurrentUserLinkStatus);
        }
        this.f = true;
        this.g = c1578920r55;
        vh();
    }

    public final void uh(PublicScreenAreaPageType publicScreenAreaPageType, IChannelLinkService.ICurrentUserLinkStatus iCurrentUserLinkStatus) {
        boolean z;
        if (publicScreenAreaPageType == PublicScreenAreaPageType.ChatChannel && iCurrentUserLinkStatus.getLinkStatus() == 2) {
            if (iCurrentUserLinkStatus.getSilenceStatus() == 0) {
                z = true;
            } else {
                z = false;
            }
            C1580910r8I.LJ(MultiTabType.CHANNEL_CHAT_TAB.getTabId(), "chat", false, z);
        }
    }
}
