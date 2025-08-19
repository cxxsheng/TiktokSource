package X;

import Y.ACListenerS23S0300000_22;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.hotspot.viewmodel.HotSpotMainViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aRT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939320aRT extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int c = 0;
    public final TextView a;
    public HotSearchItem b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C939320aRT(View itemView, HotSpotMainViewModel viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._24g_res_0x7f0abcd8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS23S0300000_22(this, itemView, viewModel, 7));
    }
}
