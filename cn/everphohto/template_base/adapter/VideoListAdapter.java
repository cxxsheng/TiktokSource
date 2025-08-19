package cn.everphohto.template_base.adapter;

import X.C1112680ex5;
import X.C1140390ffm;
import X.C1377740lqb;
import X.C981603lr;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.cut_ui.MediaItem;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class VideoListAdapter extends RecyclerView.Adapter<C981603lr> {
    public final C1377740lqb a;
    public final Function2<MediaItem, Integer, Unit> b;
    public final List<MediaItem> c;
    public final Set<Integer> d;
    public final Lazy e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLJI(MediaItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int i = 0;
        for (MediaItem mediaItem : this.c) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (Intrinsics.areEqual(mediaItem.a, item.a)) {
                ((ArrayList) this.c).set(i, item);
                notifyItemChanged(i);
                return;
            }
            i = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new RecyclerView.ViewHolder(parent) { // from class: X.03lr
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d127d, parent, false));
                Intrinsics.checkNotNullParameter(parent, "parent");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final C981603lr holder, final int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final MediaItem mediaItem = (MediaItem) ((ArrayList) this.c).get(i);
        Uri uriLIZJ = mediaItem.LIZJ();
        if (Intrinsics.areEqual(uriLIZJ, Uri.EMPTY)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0hl_res_0x7f0aac99).setTag(R.id._0hl_res_0x7f0aac99, null);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0hl_res_0x7f0aac99)).setImageResource(0);
        } else if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0hl_res_0x7f0aac99).getTag(R.id._0hl_res_0x7f0aac99), uriLIZJ)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0hl_res_0x7f0aac99).setTag(R.id._0hl_res_0x7f0aac99, uriLIZJ);
            C1377740lqb c1377740lqb = this.a;
            Context context = holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1377740lqb.LIZ(context, uriLIZJ, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0hl_res_0x7f0aac99), holder.itemView.getMeasuredWidth(), holder.itemView.getMeasuredHeight());
        }
        if (mediaItem.c) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.goj).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.goj)).setText(holder.itemView.getContext().getResources().getString(R.string.__res_0x7f1121a7, Float.valueOf((mediaItem.k * 1.0f) / 1000.0f)));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.goj).setVisibility(8);
        }
        if (this.d.contains(Integer.valueOf(i))) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.uah).setVisibility(0);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.uah).setVisibility(4);
        }
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        C1112680ex5.LIZ(itemView, new Function0<Unit>() { // from class: cn.everphohto.template_base.adapter.VideoListAdapter.onBindViewHolder.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C1140390ffm c1140390ffm = (C1140390ffm) VideoListAdapter.this.e.getValue();
                c1140390ffm.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - c1140390ffm.LIZ > 500) {
                    c1140390ffm.LIZ = jCurrentTimeMillis;
                    if (mediaItem.c) {
                        VideoListAdapter.this.notifyItemChanged(i);
                        VideoListAdapter.this.b.invoke(mediaItem, Integer.valueOf(getAdapterPosition()));
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoListAdapter(C1377740lqb imageLoader, List<MediaItem> items, Function2<? super MediaItem, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = imageLoader;
        this.b = listener;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new LinkedHashSet();
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(0));
        arrayList.addAll(items);
        imageLoader.LIZIZ(new ALambdaS909S0100000_25(this, 0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C981603lr holder = (C981603lr) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty()) {
            for (Object obj : payloads) {
                if (Intrinsics.areEqual(obj, (Object) 0)) {
                    if (this.d.contains(Integer.valueOf(i))) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.uah).setVisibility(0);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.uah).setVisibility(4);
                    }
                } else if (Intrinsics.areEqual(obj, (Object) 1)) {
                    Uri uriLIZJ = ((MediaItem) ((ArrayList) this.c).get(i)).LIZJ();
                    if (Intrinsics.areEqual(uriLIZJ, Uri.EMPTY)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0hl_res_0x7f0aac99).setTag(R.id._0hl_res_0x7f0aac99, null);
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0hl_res_0x7f0aac99)).setImageResource(0);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0hl_res_0x7f0aac99).setTag(R.id._0hl_res_0x7f0aac99, uriLIZJ);
                        C1377740lqb c1377740lqb = this.a;
                        Context context = holder.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        c1377740lqb.LIZ(context, uriLIZJ, (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id._0hl_res_0x7f0aac99), holder.itemView.getMeasuredWidth(), holder.itemView.getMeasuredHeight());
                    }
                }
            }
            return;
        }
        onBindViewHolder(holder, i);
    }
}
