package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04p4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1256304p4 extends RecyclerView.ViewHolder {
    public final TextView a;
    public Function2<? super String, ? super Integer, Unit> b;
    public String c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1256304p4(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_0_res_0x7f0a2066);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 670));
    }
}
