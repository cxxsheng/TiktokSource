package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0vD6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737650vD6 extends BaseAdapter<Emoji> {
    public boolean A;
    public final C08QF x;
    public final RecyclerView y;
    public final float z;

    public C1737650vD6(C1739550vGA listener, RecyclerView rv) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(rv, "rv");
        this.x = listener;
        this.y = rv;
        EmojiColumnsHelper emojiColumnsHelper = EmojiColumnsHelper.LIZ;
        Context applicationContext = PlatformAbility.LIZIZ.getApplication().getApplicationContext();
        this.z = ((EmojiColumnsHelper.LJFF(0, 0, applicationContext) - UIUtils.dip2Px(applicationContext, 16.0f)) / 4) - UIUtils.dip2Px(applicationContext, 16.0f);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C08QE.f;
        C08QF listener = this.x;
        Intrinsics.checkNotNullParameter(listener, "listener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f6c, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C08QE(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listener);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        View view;
        C1746130vQm c1746130vQmUserFrescoImCache;
        if (viewHolder instanceof C08QE) {
            C08QE c08qe = (C08QE) viewHolder;
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            Emoji emoji = (Emoji) obj;
            float f = this.z;
            c08qe.getClass();
            Intrinsics.checkNotNullParameter(emoji, "emoji");
            c08qe.d = i;
            c08qe.e = emoji;
            ViewGroup.LayoutParams layoutParams = c08qe.c.getLayoutParams();
            int i2 = (int) f;
            layoutParams.width = i2;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c08qe.c, layoutParams);
            UrlModel animateUrl = emoji.getAnimateUrl();
            if (animateUrl == null) {
                animateUrl = emoji.getStaticUrl();
            }
            LoadParams.Builder builder = new LoadParams.Builder(c08qe.c);
            LoadParams loadParams = builder.LIZIZ;
            loadParams.LIZIZ = animateUrl;
            boolean z = true;
            loadParams.LJI = true;
            IIMInternalService.Companion.getClass();
            IIMMainProxy imMainProxy = C1844710xzm.LIZ().getImMainProxy();
            if (imMainProxy == null || (c1746130vQmUserFrescoImCache = imMainProxy.userFrescoImCache()) == null || !c1746130vQmUserFrescoImCache.LIZ) {
                z = false;
            }
            builder.LIZIZ(z);
            C1883590z0U.LIZIZ(builder.LIZ());
            C1474605jB.LIZIZ(c08qe.itemView, emoji.getDisplayName());
        }
        if (!this.A && viewHolder != null && (view = viewHolder.itemView) != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0vD7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayoutManager linearLayoutManager;
                    RecyclerView.LayoutManager layoutManager = this.a.y.getLayoutManager();
                    if ((layoutManager instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        int i3 = i;
                        C1737650vD6 c1737650vD6 = this.a;
                        if (linearLayoutManager.findLastVisibleItemPosition() == i3 && !c1737650vD6.A) {
                            c1737650vD6.A = true;
                            C1742570vL2.LIZ("enter_resource_detail_perf");
                        }
                    }
                }
            });
        }
    }
}
