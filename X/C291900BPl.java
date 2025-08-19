package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C291900BPl extends RecyclerView.Adapter<C291910BPm> {
    public final List<User> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C291910BPm.b;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d227a, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C291910BPm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<String> urls;
        GenericDraweeHierarchy hierarchy;
        C291910BPm holder = (C291910BPm) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        User user = (User) ((ArrayList) this.a).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(user, "user");
        UrlModel urlModel = new UrlModel();
        ImageModel avatarThumb = user.getAvatarThumb();
        if (avatarThumb != null) {
            urls = avatarThumb.getUrls();
        } else {
            urls = null;
        }
        urlModel.setUrlList(urls);
        CircleImageView circleImageView = holder.a;
        if (circleImageView != null && (hierarchy = circleImageView.getHierarchy()) != null) {
            hierarchy.setPlaceholderImage(R.drawable.__res_0x7f081861);
        }
        FrescoHelper.LIZIZ(holder.a, AppImageUri.LJ(urlModel), null);
    }
}
