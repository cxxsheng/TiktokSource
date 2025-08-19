package X;

import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.model.SecretChatMeta;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.widget.roundcorner.RoundCornerImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581750r9e extends RecyclerView.Adapter<C1581760r9f> {
    public final List<SecretChatMeta> a = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d414e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1581760r9f(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String nickName;
        ImageModel avatarThumb;
        String secUid;
        String secUid2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        C1581760r9f holder = (C1581760r9f) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        SecretChatMeta data = (SecretChatMeta) ((ArrayList) this.a).get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        User user = data.g;
        String str = "";
        if (user == null || (nickName = user.getNickName()) == null) {
            nickName = "";
        }
        User user2 = data.g;
        if (user2 != null) {
            avatarThumb = user2.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        String str2 = data.c;
        if (str2 != null) {
            str = str2;
        }
        User user3 = data.g;
        if (user3 != null) {
            secUid = user3.getSecUid();
        } else {
            secUid = null;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
            secUid2 = currentUser.getSecUid();
        } else {
            secUid2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(secUid, secUid2);
        C1586890rHw c1586890rHw = new C1586890rHw();
        c1586890rHw.LIZIZ(C1596190rWw.LJFF(str));
        c1586890rHw.LIZIZ = holder.f;
        TextView textView = holder.b;
        if (textView != null) {
            textView.setText(nickName);
        }
        ImageLoader.LJFF(holder.a, avatarThumb);
        RoundCornerImageView roundCornerImageView = holder.a;
        if (roundCornerImageView != null) {
            roundCornerImageView.setImportantForAccessibility(1);
            roundCornerImageView.setFocusable(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(nickName);
            sb.append("头像");
            LiveAccessibilityHelper.LIZIZ(roundCornerImageView, StringBuilderCache.release(sb), true);
        }
        SpannableString spannableStringLIZLLL = C1589500rM9.LIZLLL(c1586890rHw, null);
        if (zAreEqual) {
            TextView textView2 = holder.c;
            if (textView2 != null) {
                textView2.setBackgroundResource(R.drawable.__res_0x7f086660);
            }
        } else {
            TextView textView3 = holder.c;
            if (textView3 != null) {
                textView3.setBackgroundResource(R.drawable.__res_0x7f08665f);
            }
        }
        TextView textView4 = holder.c;
        if (textView4 != null) {
            textView4.setTextSize(1, holder.e);
        }
        TextView textView5 = holder.c;
        if (textView5 != null) {
            C1585130rF6.LJFF(spannableStringLIZLLL, holder.d);
            textView5.setText(spannableStringLIZLLL);
        }
    }
}
