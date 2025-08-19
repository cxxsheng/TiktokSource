package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.music.new_model.ChartItem;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DOI, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DOI extends RecyclerView.ViewHolder {
    public final C1DON a;
    public ChartItem b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DOI(View view, C1DOK c1dok) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = c1dok;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new DebounceOnClickListener() { // from class: X.1DOJ
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                ChartItem chartItem;
                C2259071DNm chartInfo;
                C1DOI c1doi = this.a;
                C1DON c1don = c1doi.a;
                if (c1don != null && (chartItem = c1doi.b) != null && (chartInfo = chartItem.getChartInfo()) != null) {
                    c1don.LIZ(chartInfo);
                }
            }
        });
    }
}
