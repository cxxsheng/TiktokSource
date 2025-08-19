package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.view.PaidLinkCountDownView;
import com.bytedance.android.live.liveinteract.view.PositionNameCountDownController;
import com.bytedance.android.live.liveinteract.view.PositionNameTv;
import com.bytedance.android.live.liveinteract.view.SeatPosTagLabelTextView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PvF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664540PvF extends C664490PvA {
    public final LinkWindowLayoutConfig k;
    public PaidLinkCountDownView l;

    /* renamed from: m, reason: collision with root package name */
    public PositionNameCountDownController f1980m;
    public View n;

    @Override // X.AbstractC663290PtE
    public final String LJIILL() {
        int i = C663810Pu4.LIZ[LJIIZILJ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                return "MultiLinkAudioCommonGuestStatusLayer";
            }
            return "MultiLinkAudioCommonCPositionGuestMicSeatStatusLayer";
        }
        return "MultiLinkAudioCommonLargeGuestMicSeatStatusLayer";
    }

    @Override // X.AbstractC663290PtE
    public final int LJIILIIL() {
        int i = C663810Pu4.LIZ[LJIIZILJ().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i != 4) {
                    return R.layout.__res_0x7f0d3dea;
                }
                return R.layout.__res_0x7f0d3de0;
            }
            return R.layout.__res_0x7f0d3dec;
        }
        return R.layout.__res_0x7f0d3deb;
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        boolean zBooleanValue;
        C0Q7B themeManager;
        super.onDetach();
        PositionNameCountDownController positionNameCountDownController = this.f1980m;
        if (positionNameCountDownController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positionNameCountDownController");
            positionNameCountDownController = null;
        }
        positionNameCountDownController.LJI = null;
        if (positionNameCountDownController.LIZLLL instanceof AppCompatActivity) {
            Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
            if (boolIsAnchor != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
            } else {
                zBooleanValue = false;
            }
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (themeManager = iInteractService.getThemeManager(zBooleanValue)) != null) {
                themeManager.LJFF(positionNameCountDownController.LJII, 2);
            }
        }
        QmiHandler.removeCallbacks2(positionNameCountDownController.LJ, positionNameCountDownController.LJIIIIZZ);
        QmiHandler.removeCallbacks2(positionNameCountDownController.LJ, positionNameCountDownController.LJIIIZ);
        QmiHandler.removeCallbacks2(positionNameCountDownController.LJ, positionNameCountDownController.LJIIJ);
    }

    @Override // X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZJ(context);
    }

    @Override // X.C664490PvA, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1bn_res_0x7f0ab203);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (PaidLinkCountDownView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.a9v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        PositionNameTv positionNameTv = this.f;
        Intrinsics.checkNotNull(positionNameTv);
        PaidLinkCountDownView paidLinkCountDownView = this.l;
        if (paidLinkCountDownView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paidLinkCountDownView");
            paidLinkCountDownView = null;
        }
        SeatPosTagLabelTextView seatPosTagLabelTextView = this.g;
        Context context2 = LJIILLIIL().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.f1980m = new PositionNameCountDownController(positionNameTv, paidLinkCountDownView, seatPosTagLabelTextView, context2);
        PositionNameTv positionNameTv2 = this.f;
        if (positionNameTv2 != null) {
            positionNameTv2.LJJIIJ("#80000000");
        }
    }

    @Override // X.C664490PvA, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ(i, (C664550PvG) obj);
    }

    @Override // X.C664490PvA
    /* renamed from: LJIJJLI */
    public final void LIZIZ(int i, C664550PvG itemData) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        super.LIZIZ(i, itemData);
        PositionNameCountDownController positionNameCountDownController = this.f1980m;
        PositionNameCountDownController positionNameCountDownController2 = null;
        if (positionNameCountDownController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positionNameCountDownController");
            positionNameCountDownController = null;
        }
        C0CI6 c0ci6 = itemData.LJIIJ;
        if (c0ci6 != null) {
            iLinkPlayerInfoBridge = c0ci6.LIZ;
        } else {
            iLinkPlayerInfoBridge = null;
        }
        positionNameCountDownController.LIZ(iLinkPlayerInfoBridge, C309430Bxq.LJIIL(), itemData.LIZLLL, this.k.LJIJJ());
        PositionNameCountDownController positionNameCountDownController3 = this.f1980m;
        if (positionNameCountDownController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positionNameCountDownController");
        } else {
            positionNameCountDownController2 = positionNameCountDownController3;
        }
        positionNameCountDownController2.LJFF();
        if (this.k.LJIJJ() == 24) {
            PositionNameTv positionNameTv = this.f;
            if (positionNameTv != null) {
                UtilityKotlinExtentionsKt.LJIJI(positionNameTv);
            }
            PositionNameTv positionNameTv2 = this.f;
            if (positionNameTv2 != null) {
                TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                positionNameTv2.setAlpha(0.0f);
            }
            SeatPosTagLabelTextView seatPosTagLabelTextView = this.g;
            if (seatPosTagLabelTextView != null) {
                UtilityKotlinExtentionsKt.LJIJI(seatPosTagLabelTextView);
            }
            SeatPosTagLabelTextView seatPosTagLabelTextView2 = this.g;
            if (seatPosTagLabelTextView2 != null) {
                TransmitHandler transmitHandler2 = UtilityKotlinExtentionsKt.LIZ;
                seatPosTagLabelTextView2.setAlpha(0.0f);
            }
        }
    }

    @Override // X.C664490PvA, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(Object obj, int i, Bundle bundle) {
        LJIIIZ((C664550PvG) obj, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C664540PvF(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.k = layoutConfig;
    }

    @Override // X.C664490PvA
    /* renamed from: LJIL */
    public final void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        PositionNameCountDownController positionNameCountDownController = this.f1980m;
        PositionNameCountDownController positionNameCountDownController2 = null;
        if (positionNameCountDownController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positionNameCountDownController");
            positionNameCountDownController = null;
        }
        C0CI6 c0ci6 = itemData.LJIIJ;
        if (c0ci6 != null) {
            iLinkPlayerInfoBridge = c0ci6.LIZ;
        } else {
            iLinkPlayerInfoBridge = null;
        }
        positionNameCountDownController.LIZ(iLinkPlayerInfoBridge, C309430Bxq.LJIIL(), LJIIL(), this.k.LJIJJ());
        PositionNameCountDownController positionNameCountDownController3 = this.f1980m;
        if (positionNameCountDownController3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positionNameCountDownController");
        } else {
            positionNameCountDownController2 = positionNameCountDownController3;
        }
        positionNameCountDownController2.LJFF();
    }
}
