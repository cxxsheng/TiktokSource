package X;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.profile.model.FollowerDetail;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.widget.FansCardViewHolder_ViewBinding;

/* renamed from: X.15xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20732915xs extends RecyclerView.ViewHolder {
    public TextView a;
    public CircleImageView b;
    public TextView c;
    public ImageView d;
    public final Context e;
    public FollowerDetail f;
    public int g;
    public final View h;
    public boolean i;
    public final C19574811bT j;
    public User k;

    public C20732915xs(View view) {
        super(view);
        new FansCardViewHolder_ViewBinding(this, view);
        this.e = view.getContext();
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_w_res_0x7f0a395c);
        this.j = new C19574811bT();
    }
}
