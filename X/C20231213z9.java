package X;

import Y.ACListenerS38S0300000_40;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_api.model.profile.MiniAppBannerInfo;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13z9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20231213z9 extends RecyclerView.Adapter<C20231313zA> {
    public final int a;
    public final c b;
    public List<MiniAppBannerInfo> c;
    public final CircleOptions d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SmartImageView smartImageView = new SmartImageView(parent.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new ViewGroup.LayoutParams((int) smartImageView.getContext().getResources().getDimension(R.dimen.__res_0x7f07081e), (int) smartImageView.getContext().getResources().getDimension(R.dimen.__res_0x7f07081d)));
        return new C20231313zA(smartImageView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C20231313zA holder = (C20231313zA) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        MiniAppBannerInfo miniAppBannerInfo = this.c.get(i);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) miniAppBannerInfo.getBackgroundImg());
        lightenImageRequestBuilderLoad.into(holder.a);
        lightenImageRequestBuilderLoad.circle(this.d);
        lightenImageRequestBuilderLoad.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS38S0300000_40(miniAppBannerInfo, holder, this, 2));
        if (miniAppBannerInfo.getType() != 3) {
            this.b.LLLLJI(miniAppBannerInfo.parseMiniAppInfo(), "banner", null);
        }
        View view = holder.itemView;
        StringBuilder sb = StringBuilderCache.get();
        String appName = miniAppBannerInfo.getAppName();
        String str = "";
        if (appName == null) {
            appName = "";
        }
        sb.append(appName);
        String description = miniAppBannerInfo.getDescription();
        if (description != null) {
            str = description;
        }
        sb.append(str);
        AccessibilityUtils.setContentDescriptionWithButtonType(view, StringBuilderCache.release(sb));
    }

    public C20231213z9(Context context, int i, c landingPageAdapter) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(landingPageAdapter, "landingPageAdapter");
        this.a = i;
        this.b = landingPageAdapter;
        this.c = new ArrayList();
        float dimension = context.getResources().getDimension(R.dimen.__res_0x7f07081c);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(dimension);
        CircleOptions circleOptionsBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(circleOptionsBuild, "build(...)");
        this.d = circleOptionsBuild;
    }
}
