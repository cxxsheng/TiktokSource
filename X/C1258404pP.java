package X;

import Y.ACListenerS40S0100000_2;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04pP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1258404pP {
    public static final void LIZJ(View view, Function1<? super View, Unit> onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(onClickListener, (Function1<? super View, Unit>) 1356));
        }
    }

    public static final int LIZIZ(String color, String defaultColor) {
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(defaultColor, "defaultColor");
        if (!TextUtils.isEmpty(color)) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.ut.vie30", "pacol", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(defaultColor);
    }

    public static final void LIZ(View view, boolean z, boolean z2, Function1<? super View, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ACListenerS40S0100000_2 aCListenerS40S0100000_2 = null;
        if (z2) {
            if (z) {
                if (view != null) {
                    LIZJ(view, listener);
                    return;
                }
                return;
            } else {
                if (view == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
                return;
            }
        }
        if (view == null) {
            return;
        }
        if (z) {
            aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(listener, (Function1<? super View, Unit>) 1355);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, aCListenerS40S0100000_2);
    }
}
