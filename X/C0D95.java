package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.opt.asyncInflate.IAsyncInflater;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0D95, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D95 extends RecyclerView.Adapter<C326880Ckt> {
    public List<C0AQ8> a = CollectionsKt__CollectionsKt.emptyList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.a.size() > 1) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String str2;
        final C326880Ckt holder = (C326880Ckt) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<C0AQ8> list = this.a;
        if (list != null && !list.isEmpty()) {
            List<C0AQ8> list2 = this.a;
            final C0AQ8 c0aq8 = list2.get(i % list2.size());
            SimpleDraweeView simpleDraweeView = holder.a;
            if (c0aq8 != null) {
                str = c0aq8.LIZ;
            } else {
                str = null;
            }
            simpleDraweeView.setImageURI(str);
            if (holder.b.getWidth() > 0) {
                holder.h2(c0aq8);
            } else {
                TimonTransmit.android_view_View_post(holder.b, new Runnable() { // from class: X.0Cku
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        holder.h2(c0aq8);
                    }
                });
            }
            List<C0AQ8> list3 = this.a;
            C0AQ8 c0aq82 = list3.get((i + 1) % list3.size());
            if (c0aq82 != null && (str2 = c0aq82.LIZ) != null) {
                ImageRequest imageRequestFromUri = ImageRequest.fromUri(str2);
                if (!Fresco.getImagePipeline().isInBitmapMemoryCache(imageRequestFromUri)) {
                    Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestFromUri, null);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View view$default = IAsyncInflater.DefaultImpls.getView$default(companion.get(PluginResourcesKt.pluginContext(context, true)), R.layout.__res_0x7f0d0e67, null, false, 4, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view$default, new RecyclerView.LayoutParams(-1, view$default.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070542)));
        return new C326880Ckt(view$default);
    }
}
