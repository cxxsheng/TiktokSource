package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.hybrid.AnnieHybridComponentDelegate;
import com.bytedance.android.live.liveinteract.banner.LabelBannerUrl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ph1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C655720Ph1 extends C0XF0<LabelBannerUrl, C655730Ph2> {
    public final InterfaceC655750Ph4 b;
    public C655730Ph2 c;

    public C655720Ph1(C655320PgN listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d9f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C655730Ph2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.0Ph3, com.bytedance.android.live.hybrid.AnnieHybridComponentDelegate] */
    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, LabelBannerUrl labelBannerUrl) {
        String url;
        final C655730Ph2 holder = (C655730Ph2) viewHolder;
        LabelBannerUrl item = labelBannerUrl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        this.c = holder;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder, isLoading=");
        sb.append(holder.e);
        sb.append(", isLoadSuccess=");
        sb.append(holder.e);
        sb.append(", holderUrl=");
        LabelBannerUrl labelBannerUrl2 = holder.c;
        String url2 = null;
        if (labelBannerUrl2 != null) {
            url = labelBannerUrl2.getUrl();
        } else {
            url = null;
        }
        sb.append(url);
        sb.append(", itemUrl=");
        sb.append(item.getUrl());
        ALogger.d("KtvLabelBannerViewBinder", StringBuilderCache.release(sb));
        if (holder.e || holder.d) {
            if (((Boolean) C668970Q5s.LJLJLJ.getValue(null, C668970Q5s.LIZ[85])).booleanValue() && this.b.pd()) {
                LabelBannerUrl labelBannerUrl3 = holder.c;
                if (labelBannerUrl3 != null) {
                    url2 = labelBannerUrl3.getUrl();
                }
                if (Intrinsics.areEqual(url2, item.getUrl())) {
                    return;
                }
            } else {
                return;
            }
        }
        holder.release();
        holder.c = item;
        holder.e = true;
        final Context context = holder.itemView.getContext();
        String url3 = item.getUrl();
        if (url3 == null) {
            url3 = "";
        }
        final Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(url3);
        final int iLJJI = C1621630sBy.LJJI();
        ?? r1 = new AnnieHybridComponentDelegate(context, uriCreateLynxSchemeByUrl, iLJJI) { // from class: X.0Ph3
            @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
            public final void LIZ(HybridCard hybridCard, String str) {
            }

            @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
            public final void LIZIZ(HybridCard hybridCard, View view, int i) {
                ViewGroup viewGroup = this.LIZJ.a;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                ViewGroup viewGroup2 = this.LIZJ.a;
                if (viewGroup2 != null) {
                    viewGroup2.addView(hybridCard);
                }
                C655730Ph2 c655730Ph2 = this.LIZJ;
                c655730Ph2.d = true;
                c655730Ph2.e = false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, uriCreateLynxSchemeByUrl, iLJJI);
                Intrinsics.checkNotNull(context);
            }
        };
        holder.b = r1;
        r1.loadUrl(item.getUrl());
        this.b.Mi();
    }
}
