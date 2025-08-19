package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS613S0100000_2;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05CU, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05CU {
    public final View LIZ;
    public final Function2<Float, Float, Unit> LIZIZ;

    public final void LIZ(Function0<Unit> onOutsideTouch) {
        Intrinsics.checkNotNullParameter(onOutsideTouch, "onOutsideTouch");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZ, new ATListenerS613S0100000_2(this, 11));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS40S0100000_2(onOutsideTouch, 4070));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C05CU(View outSideTouch, Function2<? super Float, ? super Float, Unit> function2) {
        Intrinsics.checkNotNullParameter(outSideTouch, "outSideTouch");
        this.LIZ = outSideTouch;
        this.LIZIZ = function2;
        outSideTouch.setFocusable(true);
        outSideTouch.setContentDescription(outSideTouch.getContext().getString(R.string.__res_0x7f1114cb));
    }
}
