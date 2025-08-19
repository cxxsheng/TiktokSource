package com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.special;

import X.C05F3;
import X.C306570BtE;
import X.C306580BtF;
import X.C663620Ptl;
import X.C666570PyW;
import X.C666610Pya;
import X.InterfaceC664060PuT;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkCommonSpecialMicSeatBasicLayer extends C666570PyW {
    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3df7;
    }

    @Override // X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkCommonSpecialMicSeatBasicLayer";
    }

    @Override // X.C666570PyW, X.AbstractC663910PuE
    public final IVoiceLiveTheme LJIJI() {
        C663620Ptl c663620Ptl = this.e;
        if (c663620Ptl != null) {
            return c663620Ptl.LIZJ;
        }
        return null;
    }

    @Override // X.C666570PyW
    public final void LJJ() {
        IImageModel iconMicLock;
        C306580BtF.k.getClass();
        if (C306570BtE.LJ()) {
            C666610Pya.LIZ(this.f);
            return;
        }
        C666610Pya.LIZ(this.f);
        View view = this.g;
        IImageModel iconMicLock2 = null;
        if (view != null) {
            view.setBackground(null);
        }
        IVoiceLiveTheme iVoiceLiveThemeLJIJI = LJIJI();
        IVoiceLiveTheme.Companion companion = IVoiceLiveTheme.Companion;
        if (iVoiceLiveThemeLJIJI != null) {
            iconMicLock = iVoiceLiveThemeLJIJI.getIconMicLock();
        } else {
            iconMicLock = null;
        }
        if (companion.isImageModelValid(iconMicLock)) {
            ImageView imageView = this.h;
            if (iVoiceLiveThemeLJIJI != null) {
                iconMicLock2 = iVoiceLiveThemeLJIJI.getIconMicLock();
            }
            ImageUtil.LJ(imageView, iconMicLock2, 0);
        }
    }

    @Override // X.C666570PyW, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ((C663620Ptl) obj, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkCommonSpecialMicSeatBasicLayer(MicSeatScene scene, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
    }

    @Override // X.C666570PyW
    /* renamed from: LJJI */
    public final void LIZIZ(C663620Ptl itemData, int i) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        super.LIZIZ(itemData, i);
        if (LJIIL() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJIILLIIL(), C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 208)));
        }
    }
}
