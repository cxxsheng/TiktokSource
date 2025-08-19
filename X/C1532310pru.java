package X;

import Y.ACListenerS43S0200000_31;
import com.GlobalProxyLancet;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.LynxUI;

/* renamed from: X.0pru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532310pru {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(LynxBaseUI lynxBaseUI, C1527710pkU c1527710pkU) {
        LynxUI lynxUI;
        if ((lynxBaseUI instanceof LynxUI) && (lynxUI = (LynxUI) lynxBaseUI) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(lynxUI.getView(), new ACListenerS43S0200000_31(lynxUI, c1527710pkU, 0));
        }
        if (lynxBaseUI.getChildren().size() > 0) {
            int size = lynxBaseUI.getChildren().size();
            for (int i = 0; i < size; i++) {
                LynxBaseUI childAt = lynxBaseUI.getChildAt(i);
                if (childAt != null) {
                    LIZ(childAt, c1527710pkU);
                }
            }
        }
    }
}
