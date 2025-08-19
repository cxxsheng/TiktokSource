package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.quick.module.ClickDescFeedLayerMaskRootModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1223510hpq extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ByteXGenericLifecycleObserver {
    public final C1223520hpr a;
    public final QUIManager b;
    public Aweme c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.c == null) {
            return 1;
        }
        return 2;
    }

    public C1223510hpq(C1223520hpr viewPagerParams) {
        Intrinsics.checkNotNullParameter(viewPagerParams, "viewPagerParams");
        this.a = viewPagerParams;
        this.b = new QUIManager();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            QUIManager qUIManager = this.b;
            C1223520hpr c1223520hpr = this.a;
            ClickDescFeedLayerMaskRootModule clickDescFeedLayerMaskRootModule = new ClickDescFeedLayerMaskRootModule(-1, c1223520hpr.LIZ, c1223520hpr.LIZIZ);
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init(clickDescFeedLayerMaskRootModule, context, this.a.LIZJ);
            final View viewRootView = this.b.rootView();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewRootView, new ViewGroup.LayoutParams(-1, -1));
            return new RecyclerView.ViewHolder(viewRootView) { // from class: X.0eVU
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewRootView);
                    Intrinsics.checkNotNullParameter(viewRootView, "itemView");
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d08c6, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1013903r4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String nickname;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i == 0) {
            if (holder instanceof C1095570eVU) {
                this.b.bind(ClickDescFeedLayerMaskRootModule.class, this.a.LIZLLL);
                return;
            }
            return;
        }
        if (i != 1 || !(holder instanceof C1013903r4)) {
            return;
        }
        int iLJJJZ = VideoViewHolder.LJJJZ(this.a.LIZLLL);
        int iLJJLIIIIJ = VideoViewHolder.LJJLIIIIJ(this.a.LIZLLL);
        C1013903r4 c1013903r4 = (C1013903r4) holder;
        Aweme aweme = this.c;
        String eventType = this.a.LIZLLL.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c1013903r4.getClass();
        if (aweme == null) {
            return;
        }
        C1006880cCR c1006880cCRLIZIZ = C1006870cCQ.LIZIZ(aweme);
        new C20279914Gs().LJIJJLI(c1013903r4.itemView.getContext(), aweme, c1013903r4.a, iLJJJZ, iLJJLIIIIJ, eventType);
        UrlModel urlModel = c1006880cCRLIZIZ.LIZ;
        if (!C1006870cCQ.LIZ(urlModel)) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.intoImageView(c1013903r4.a);
        lightenImageRequestBuilderLoad.callerId("RelatedRecVideoVH");
        lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f0814c1);
        lightenImageRequestBuilderLoad.display();
        SmartImageView smartImageView = c1013903r4.a;
        StringBuilder sb = StringBuilderCache.get();
        User author = aweme.getAuthor();
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append("的作品");
        smartImageView.setContentDescription(StringBuilderCache.release(sb));
    }
}
