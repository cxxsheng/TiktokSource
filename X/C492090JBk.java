package X;

import Y.ACListenerS2S0201000_3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JBk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492090JBk extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final BdpAppContext a;
    public final C06UK b;
    public final List<C492110JBm> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public C492090JBk(BdpAppContext context, C492060JBh listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = context;
        this.b = listener;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d24a0, parent, false);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        return new C492100JBl(this, view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C492100JBl c492100JBl;
        int iLIZIZ;
        float fLIZIZ;
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C492100JBl) && (c492100JBl = (C492100JBl) holder) != null) {
            C492110JBm bean = (C492110JBm) ((ArrayList) this.c).get(i);
            Intrinsics.checkNotNullParameter(bean, "bean");
            c492100JBl.b.setText(bean.LIZIZ);
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(bean.LIZJ, c492100JBl.a);
            c492100JBl.itemView.getContext();
            bdpLoadImageOptions.angle(C496360JRv.LIZIZ(12.0f));
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(c492100JBl.itemView.getContext(), bdpLoadImageOptions);
            if (c492100JBl.c.a.getAppInfo().isLandScape()) {
                c492100JBl.itemView.getContext();
                iLIZIZ = (int) C496360JRv.LIZIZ(48.0f);
                c492100JBl.itemView.getContext();
                fLIZIZ = C496360JRv.LIZIZ(72.0f);
            } else {
                c492100JBl.itemView.getContext();
                iLIZIZ = (int) C496360JRv.LIZIZ(54.0f);
                c492100JBl.itemView.getContext();
                fLIZIZ = C496360JRv.LIZIZ(72.0f);
            }
            int i2 = (int) fLIZIZ;
            ViewGroup.LayoutParams layoutParams3 = c492100JBl.a.getLayoutParams();
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams2.width = iLIZIZ;
                layoutParams2.height = iLIZIZ;
            }
            ViewGroup.LayoutParams layoutParams4 = c492100JBl.b.getLayoutParams();
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams.width = i2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c492100JBl.itemView, new ACListenerS2S0201000_3(this, i, bean, 3));
        }
    }
}
