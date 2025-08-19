package X;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tum, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766170Tum extends RecyclerView.Adapter<C766210Tuq> {
    public final int a;
    public final int b;
    public final int c;
    public final Pair<Integer, Bitmap>[] d;
    public boolean e = true;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0307, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C766210Tuq(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C766210Tuq holder = (C766210Tuq) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        DuxImageView duxImageView = holder.a;
        ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
        layoutParams.height = this.b;
        layoutParams.width = this.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        Pair<Integer, Bitmap>[] pairArr = this.d;
        Bitmap second = null;
        if (i > pairArr.length) {
            duxImageView.setImageBitmap(null);
            return;
        }
        Pair<Integer, Bitmap> pair = pairArr[i];
        if (pair != null || (pair = pairArr[0]) != null) {
            second = pair.getSecond();
        }
        duxImageView.setImageBitmap(second);
    }

    public C766170Tum(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = new Pair[i3];
    }
}
