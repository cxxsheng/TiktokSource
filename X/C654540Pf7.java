package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pf7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654540Pf7 extends C654560Pf9<KtvMVInfo> {
    public final Function0<Unit> LJII;

    @Override // X.C654560Pf9
    public final View LJ() {
        FrameLayout frameLayout = this.LJFF;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(this.LIZ);
            this.LJFF = frameLayout2;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.topMargin = C1621630sBy.LIZJ(10.0f);
            layoutParams.bottomMargin = C1621630sBy.LIZJ(10.0f);
            layoutParams.leftMargin = C1621630sBy.LIZJ(10.0f);
            layoutParams.rightMargin = C1621630sBy.LIZJ(10.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, layoutParams);
            TextView textView = new TextView(frameLayout2.getContext());
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 19;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
            textView.setText(R.string.__res_0x7f119e85);
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            textView.setTextSize(1, 14.0f);
            frameLayout2.addView(textView);
            TextView textView2 = new TextView(frameLayout2.getContext());
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams3.gravity = 21;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams3);
            textView2.setText(R.string.__res_0x7f119dba);
            textView2.setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f086daf, 0, 0, 0);
            textView2.setCompoundDrawablePadding(C1621630sBy.LIZJ(3.0f));
            textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 4557));
            textView2.setTextSize(1, 15.0f);
            frameLayout2.addView(textView2);
            return frameLayout2;
        }
        return frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C654540Pf7(Context context, C650640PXf vm, InterfaceC654660PfJ<KtvMVInfo> vhProvider, InterfaceC654650PfI<KtvMVInfo> interfaceC654650PfI, Function0<Unit> changeMvCallback) {
        super(context, vhProvider, interfaceC654650PfI);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(vhProvider, "vhProvider");
        Intrinsics.checkNotNullParameter(changeMvCallback, "changeMvCallback");
        this.LJII = changeMvCallback;
    }
}
