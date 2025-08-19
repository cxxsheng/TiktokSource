package X;

import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.TrayPreEffect;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sXM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634890sXM {
    @JvmStatic
    public static final void LIZ(NormalGiftMessage normalGiftMessage) {
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        TrayPreEffect trayPreEffect;
        String extra;
        InterfaceC1604640rkZ interfaceC1604640rkZLJII;
        String fromUserId = null;
        if (normalGiftMessage != null) {
            fromUserId = normalGiftMessage.getFromUserId();
        }
        if (!Intrinsics.areEqual(fromUserId, ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId()) && normalGiftMessage != null && (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && (trayPreEffect = trayInfo.getTrayPreEffect()) != null && (extra = trayPreEffect.getExtra()) != null && extra.length() > 0) {
            try {
                GsonUtil.LIZ.getClass();
                IDressProfilePreviewConfig iDressProfilePreviewConfig = (IDressProfilePreviewConfig) GsonUtil.LIZ(extra, IDressProfilePreviewConfig.class);
                if (iDressProfilePreviewConfig.getEnablePreview() && (interfaceC1604640rkZLJII = C1635900sYz.LJII()) != null) {
                    interfaceC1604640rkZLJII.Ri1(new C955970asK(iDressProfilePreviewConfig, normalGiftMessage));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.ut.pro148", "sapre4d", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
