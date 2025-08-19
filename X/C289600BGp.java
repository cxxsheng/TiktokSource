package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289600BGp extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public int b;
    public List<IImageModel> c;
    public int d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = this.d;
        if (i == i2 - 1 && this.b > i2) {
            return 1;
        }
        return 0;
    }

    public C289600BGp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = new ArrayList();
        this.d = 4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        IImageModel iImageModel = this.c.get(i);
        Intrinsics.checkNotNullExpressionValue(iImageModel, "get(...)");
        IImageModel avatarThumb = iImageModel;
        if (holder instanceof C289610BGq) {
            C289610BGq c289610BGq = (C289610BGq) holder;
            c289610BGq.getClass();
            Intrinsics.checkNotNullParameter(avatarThumb, "avatarThumb");
            ImageView imageView = c289610BGq.a;
            if (imageView != null) {
                ImageUtil.LJIIL(imageView, avatarThumb);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            i2 = R.layout.__res_0x7f0d3fa0;
        } else {
            i2 = R.layout.__res_0x7f0d3f9f;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C289610BGq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
