package X;

import Y.ACListenerS16S0200000_2;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.desktopguide.enums.GuideStrategyEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110860eu9 extends AbstractC1110360etL<C1110940euH> {
    public boolean LIZJ;

    public C1110860eu9() {
        super(GuideStrategyEnum.HOME_TAB_BUBBLE.getType());
    }

    @Override // X.AbstractC1110360etL
    public final C1110520etb LIZ(C1110350etK sceneInfo, C1110520etb desktopGuideConfig) {
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(desktopGuideConfig, "desktopGuideConfig");
        if (desktopGuideConfig.LIZ() != null && Intrinsics.areEqual(desktopGuideConfig.LIZIZ(), this.LIZ)) {
            C1110940euH c1110940euH = new C1110940euH();
            try {
                Object objFromJson = new Gson().fromJson(desktopGuideConfig.LIZ(), C1110940euH.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                return (C1110940euH) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.hom45", "pagustr3d", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e(this.LIZIZ, "parseGuideStrategyData: " + e);
                return c1110940euH;
            }
        }
        return new C1110940euH();
    }

    @Override // X.AbstractC1110360etL
    public final void LIZJ(C1110350etK sceneInfo, C1110520etb c1110520etb, final C1110280etD listener) {
        C1110940euH guideConfig = (C1110940euH) c1110520etb;
        Intrinsics.checkNotNullParameter(sceneInfo, "sceneInfo");
        Intrinsics.checkNotNullParameter(guideConfig, "guideConfig");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        String enterFrom = sceneInfo.LIZLLL.getEnterFrom();
        if (enterFrom.length() == 0) {
            enterFrom = sceneInfo.LIZLLL.LIZ;
        }
        C1112320ewV c1112320ewV = new C1112320ewV(enterFrom, guideConfig.LJFF(), guideConfig.LJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"), new ACListenerS16S0200000_2(listener, this, 168));
        String strLIZLLL = guideConfig.LIZLLL();
        if (strLIZLLL.length() == 0) {
            strLIZLLL = "add_desktop_with_panel";
        }
        c1112320ewV.LIZIZ = strLIZLLL;
        if (mPFHomeTabBubbleAbility != null) {
            mPFHomeTabBubbleAbility.Cb0(c1112320ewV, new InterfaceC1005100c9Z() { // from class: X.0euI
                @Override // X.InterfaceC1005100c9Z
                public final void onShow() {
                    listener.onGuideShow();
                }

                @Override // X.InterfaceC1005100c9Z
                public final void LIZ() {
                    listener.LIZ("install");
                    this.LIZJ = true;
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onDismiss() {
                    if (!this.LIZJ) {
                        listener.LIZ("close");
                        listener.LIZIZ();
                        this.LIZJ = false;
                    }
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onFail(String failMessage) {
                    Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                    listener.onFailed(failMessage);
                }
            });
        }
    }
}
