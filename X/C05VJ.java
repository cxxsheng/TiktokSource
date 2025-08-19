package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05VJ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05VJ implements InterfaceC1826600xWZ {
    public final FrameLayout LIZ;
    public final View LIZIZ;
    public final View LIZJ;

    @Override // X.InterfaceC1826600xWZ
    public final void LIZIZ(Function0<Unit> onEmptyRetry) {
        Intrinsics.checkNotNullParameter(onEmptyRetry, "onEmptyRetry");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZJ, new ACListenerS40S0100000_2(onEmptyRetry, 4069));
    }

    @Override // X.InterfaceC1826600xWZ
    public final void LIZ(boolean z) {
        int i;
        int i2;
        int childCount = this.LIZ.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ, i3);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt == this.LIZIZ) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i2);
            } else {
                if (!z) {
                    i = 0;
                } else {
                    i = 4;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(i);
            }
        }
    }

    public C05VJ(FrameLayout container, Function1<? super ViewGroup, ? extends Pair<? extends View, ? extends View>> function1) {
        Pair<? extends View, ? extends View> pairInvoke;
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = container;
        if (function1 == null || (pairInvoke = function1.invoke(container)) == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(container.getContext());
            appCompatTextView.setText(R.string.__res_0x7f112a71);
            appCompatTextView.setTextColor(-1);
            appCompatTextView.setGravity(17);
            pairInvoke = TuplesKt.to(appCompatTextView, appCompatTextView);
        }
        container.addView((View) pairInvoke.getFirst(), -1, -1);
        View view = (View) pairInvoke.getFirst();
        View view2 = (View) pairInvoke.getSecond();
        this.LIZIZ = view;
        this.LIZJ = view2;
    }
}
