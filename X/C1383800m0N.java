package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m0N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383800m0N extends RecyclerView.Adapter<C1383790m0M<User>> {
    public User a;
    public List<? extends User> b;
    public C2080007yd c;
    public TrackingContext d;
    public String e;
    public String f;
    public String g = "video_edit_page";
    public boolean h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends User> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        C1383780m0L c1383780m0L;
        User user;
        C1383790m0M holder = (C1383790m0M) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C1383780m0L) && (c1383780m0L = (C1383780m0L) holder) != null && (user = c1383780m0L.f) != null) {
            C1383850m0S.LIZ(1, c1383780m0L.getAdapterPosition() + 1, user, "");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1db9, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1383780m0L(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1383780m0L c1383780m0L;
        TextView textView;
        C1383780m0L c1383780m0L2;
        TextView textView2;
        C1383780m0L c1383780m0L3;
        C1383790m0M holder = (C1383790m0M) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof C1383780m0L) && (c1383780m0L3 = (C1383780m0L) holder) != null) {
            c1383780m0L3.e = this.a;
        }
        List<? extends User> list = this.b;
        Intrinsics.checkNotNull(list);
        holder.bind(list.get(i), i);
        if (this.h) {
            if ((holder instanceof C1383780m0L) && (c1383780m0L2 = (C1383780m0L) holder) != null && (textView2 = c1383780m0L2.d) != null) {
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView2.getResources(), R.color.TextReverse));
                return;
            }
            return;
        }
        if (!(holder instanceof C1383780m0L) || (c1383780m0L = (C1383780m0L) holder) == null || (textView = c1383780m0L.d) == null) {
            return;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.ConstTextInverse));
    }
}
