package X;

import Y.ACListenerS0S0210000_2;
import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1402205Ub extends AbstractC430600Gnn {
    public static final /* synthetic */ int h = 0;
    public final View b;
    public final boolean c;
    public final C057W d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // X.AbstractC430600Gnn
    public final void i2(CoCreatorModel coCreatorModel) {
        boolean zLIZ;
        if (this.c) {
            j2(false);
            View view = this.b;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 1046));
            return;
        }
        C057W c057w = this.d;
        if (c057w != null) {
            zLIZ = c057w.LIZ();
        } else {
            zLIZ = true;
        }
        j2(zLIZ);
        View view2 = this.b;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS0S0210000_2(view2, zLIZ, this, 17));
    }

    public final void j2(boolean z) {
        FragmentActivity fragmentActivityH2 = h2();
        if (fragmentActivityH2 == null) {
            return;
        }
        if (z) {
            ((View) this.e.getValue()).setAlpha(1.0f);
            ((View) this.f.getValue()).setAlpha(1.0f);
            ((TextView) this.g.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivityH2.getResources(), R.color.TextPrimary));
        } else {
            ((View) this.e.getValue()).setAlpha(0.34f);
            ((View) this.f.getValue()).setAlpha(0.34f);
            ((TextView) this.g.getValue()).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragmentActivityH2.getResources(), R.color.__res_0x7f060187));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1402205Ub(View view, boolean z, C430620Gnp c430620Gnp) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = view;
        this.c = z;
        this.d = c430620Gnp;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 396));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 397));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 398));
    }
}
