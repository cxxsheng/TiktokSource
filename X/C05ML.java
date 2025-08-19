package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ML, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05ML extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final int a;
    public final int b;
    public final List<Bitmap> c = new ArrayList(7);
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.c).size();
    }

    public final void LLLLIL(List<Bitmap> list) {
        if (list != null && !list.isEmpty()) {
            ((ArrayList) this.c).clear();
            ((ArrayList) this.c).addAll(list);
            notifyDataSetChanged();
        }
    }

    public C05ML(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d376b, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.ImageView");
        final ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.height = this.b;
        layoutParams.width = this.a;
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        return new RecyclerView.ViewHolder(imageView) { // from class: X.05MM
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(imageView);
                Intrinsics.checkNotNullParameter(imageView, "itemView");
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Bitmap bitmap = (Bitmap) ((ArrayList) this.c).get(i);
        View view = holder.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.ImageView");
        ImageView imageView = (ImageView) view;
        imageView.setImageBitmap(bitmap);
        imageView.setFocusable(true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(imageView.getContext().getString(R.string.__res_0x7f118c4c, Integer.valueOf(i + 1)));
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int adapterPosition = holder.getAdapterPosition();
        if (this.d != 0 && getItemCount() != 0) {
            float itemCount = (((adapterPosition * 1.0f) / getItemCount()) * this.d) / 1000;
            float f = 60;
            string = context.getResources().getString(R.string.__res_0x7f118c4d, Integer.valueOf((int) (itemCount / f)), Integer.valueOf((int) (itemCount % f)));
            Intrinsics.checkNotNull(string);
        } else {
            string = "";
        }
        sb.append(string);
        imageView.setContentDescription(StringBuilderCache.release(sb));
    }
}
