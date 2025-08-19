package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.ScrollToOpenLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yhb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C885400Yhb extends RecyclerView.ViewHolder {
    public final TextView a;
    public final RecyclerView b;
    public final ScrollToOpenLayout c;
    public final TextView d;
    public final ViewGroup e;
    public final C1020180cXt f;

    public final void h2(RecyclerView.Adapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        C1020180cXt c1020180cXt = this.f;
        RecyclerView.Adapter<?> adapter2 = c1020180cXt.a;
        if (adapter2 != adapter) {
            if (adapter2 != null) {
                try {
                    adapter2.unregisterAdapterDataObserver(c1020180cXt.b);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ala.AdapterDelegate", "se", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            c1020180cXt.a = adapter;
            adapter.registerAdapterDataObserver(c1020180cXt.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C885400Yhb(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xkg);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = recyclerView;
        this.c = (ScrollToOpenLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wy__res_0x7f0a9619);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rjt);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ae_res_0x7f0aab74);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pfb);
        C1020180cXt c1020180cXt = new C1020180cXt();
        this.f = c1020180cXt;
        recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), 0, false));
        recyclerView.setAdapter(c1020180cXt);
        if (C885150YhC.LIZ) {
            recyclerView.setRecycledViewPool(new C888820Yn7());
        }
    }
}
