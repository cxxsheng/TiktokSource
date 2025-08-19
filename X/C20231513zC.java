package X;

import Y.ACListenerS38S0300000_40;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppOrderInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13zC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20231513zC extends RecyclerView.Adapter<C20231613zD> {
    public final int a;
    public final c b;
    public List<MiniAppOrderInfo> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public C20231513zC(int i, c landingPageAdapter) {
        Intrinsics.checkNotNullParameter(landingPageAdapter, "landingPageAdapter");
        this.a = i;
        this.b = landingPageAdapter;
        this.c = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e33, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C20231613zD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C20231613zD holder = (C20231613zD) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        MiniAppOrderInfo miniAppOrderInfo = this.c.get(i);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) miniAppOrderInfo.getImage());
        lightenImageRequestBuilderLoad.into(holder.a);
        lightenImageRequestBuilderLoad.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) miniAppOrderInfo.getIcon());
        lightenImageRequestBuilderLoad2.into(holder.b);
        lightenImageRequestBuilderLoad2.display();
        DmtTextView dmtTextView = holder.c;
        String title = miniAppOrderInfo.getTitle();
        String str = "";
        if (title == null) {
            title = "";
        }
        dmtTextView.setText(title);
        DmtTextView dmtTextView2 = holder.d;
        String status = miniAppOrderInfo.getStatus();
        if (status == null) {
            status = "";
        }
        dmtTextView2.setText(status);
        DmtTextView dmtTextView3 = holder.e;
        String appName = miniAppOrderInfo.getAppName();
        if (appName == null) {
            appName = "";
        }
        dmtTextView3.setText(appName);
        DmtTextView dmtTextView4 = holder.f;
        String buttonMsg = miniAppOrderInfo.getButtonMsg();
        if (buttonMsg == null) {
            buttonMsg = "";
        }
        dmtTextView4.setText(buttonMsg);
        View view = holder.itemView;
        StringBuilder sb = StringBuilderCache.get();
        String title2 = miniAppOrderInfo.getTitle();
        if (title2 == null) {
            title2 = "";
        }
        sb.append(title2);
        String status2 = miniAppOrderInfo.getStatus();
        if (status2 == null) {
            status2 = "";
        }
        sb.append(status2);
        String appName2 = miniAppOrderInfo.getAppName();
        if (appName2 == null) {
            appName2 = "";
        }
        sb.append(appName2);
        String buttonMsg2 = miniAppOrderInfo.getButtonMsg();
        if (buttonMsg2 != null) {
            str = buttonMsg2;
        }
        sb.append(str);
        AccessibilityUtils.setContentDescriptionWithButtonType(view, StringBuilderCache.release(sb));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS38S0300000_40(miniAppOrderInfo, holder, this, 3));
        if (miniAppOrderInfo.getType() != 3) {
            this.b.LLLLJI(miniAppOrderInfo.parseToMiniAppInfo(), "deep_module", null);
        }
    }
}
