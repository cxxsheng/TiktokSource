package X;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898590zOg extends RecyclerView.Adapter<C1898600zOh> {
    public final List<String> a = new ArrayList();
    public InterfaceC1898620zOj b;
    public View.OnClickListener c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C1898600zOh holder = (C1898600zOh) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.a.setImageBitmap(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2903, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1898600zOh(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C1898600zOh holder = (C1898600zOh) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            final String url = (String) ((ArrayList) this.a).get(i);
            holder.a.setTag(url);
            Intrinsics.checkNotNullParameter(url, "url");
            InterfaceC1898620zOj interfaceC1898620zOj = holder.d.b;
            if (interfaceC1898620zOj != null) {
                interfaceC1898620zOj.onLoading(url);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(url);
            lightenImageRequestBuilderLoad.with(holder.itemView.getContext());
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
            lightenImageRequestBuilderLoad.callerId(String.valueOf(url.hashCode()));
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.into(holder.a);
            lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
            lightenImageRequestBuilderLoad.LJII = true;
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            final C1898590zOg c1898590zOg = holder.d;
            lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.0zOi
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onRelease(Uri uri) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onStart(Uri uri, View view) {
                    if (!Intrinsics.areEqual(holder.a.getTag(), url)) {
                        return;
                    }
                    holder.c.setVisibility(0);
                    holder.b.setVisibility(8);
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    if (!Intrinsics.areEqual(holder.a.getTag(), url)) {
                        return;
                    }
                    InterfaceC1898620zOj interfaceC1898620zOj2 = c1898590zOg.b;
                    if (interfaceC1898620zOj2 != null) {
                        interfaceC1898620zOj2.onFailed(url, th);
                    }
                    holder.a.setVisibility(8);
                    holder.c.setVisibility(8);
                    holder.b.setVisibility(0);
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    if (!Intrinsics.areEqual(holder.a.getTag(), url)) {
                        return;
                    }
                    if (imageInfo == null) {
                        InterfaceC1898620zOj interfaceC1898620zOj2 = c1898590zOg.b;
                        if (interfaceC1898620zOj2 != null) {
                            interfaceC1898620zOj2.onFailed(url, null);
                        }
                        holder.a.setVisibility(8);
                        holder.c.setVisibility(8);
                        holder.b.setVisibility(0);
                        return;
                    }
                    InterfaceC1898620zOj interfaceC1898620zOj3 = c1898590zOg.b;
                    if (interfaceC1898620zOj3 != null) {
                        interfaceC1898620zOj3.LJ(holder.getAdapterPosition(), url);
                    }
                    holder.a.setVisibility(0);
                    holder.c.setVisibility(8);
                    holder.b.setVisibility(8);
                }
            });
        }
    }
}
