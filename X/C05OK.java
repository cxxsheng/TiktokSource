package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05OK, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05OK extends RecyclerView.ViewHolder implements InterfaceC1742710vLG {
    public static final /* synthetic */ int e = 0;
    public final LifecycleOwner a;
    public final View b;
    public final String c;
    public final ConstraintLayout d;

    @Override // X.InterfaceC1742710vLG
    public final void LLIIZ(int i) {
        if (i == 1) {
            this.d.setAlpha(1.0f);
            this.d.setClickable(true);
        } else {
            this.d.setAlpha(0.5f);
            this.d.setClickable(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05OK(LifecycleOwner lifecycleOwner, C1742520vKx viewModel, View rootView, String str) {
        super(rootView);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = lifecycleOwner;
        this.b = rootView;
        this.c = str;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d6d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ConstraintLayout constraintLayout = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.d = constraintLayout;
        AObjectS142S0100000_2 aObjectS142S0100000_2 = new AObjectS142S0100000_2(this, 118);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS40S0100000_2(this, 4672));
        viewModel.dl1(aObjectS142S0100000_2);
    }
}
