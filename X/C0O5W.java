package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O5W, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O5W extends RecyclerView.Adapter<C0O5X> {
    public final Context a;
    public final List<String> b;
    public final boolean c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d0aaa, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0O5X(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        ConstraintLayout constraintLayout;
        C0O5X holder = (C0O5X) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!this.b.isEmpty()) {
            String url = this.b.get(i);
            holder.getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            SimpleDraweeView simpleDraweeView = holder.a;
            if (holder.b.c) {
                str = "H,3:4";
            } else {
                str = "H,4:3";
            }
            ViewParent parent = simpleDraweeView.getParent();
            if (parent instanceof ConstraintLayout) {
                constraintLayout = (ConstraintLayout) parent;
            } else {
                constraintLayout = null;
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(constraintLayout);
            constraintSet.setDimensionRatio(simpleDraweeView.getId(), str);
            constraintSet.applyTo(constraintLayout);
            simpleDraweeView.setImageURI(Uri.parse(url));
        }
    }

    public C0O5W(Context context, List<String> imageUrls, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        this.a = context;
        this.b = imageUrls;
        this.c = z;
    }
}
