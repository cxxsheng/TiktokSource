package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.link.model.IUser;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.179E, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C179E extends RecyclerView.Adapter<C179H> {
    public List<? extends IUser> a;
    public final LayoutInflater b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends IUser> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C179E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = null;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
        this.b = layoutInflaterFrom;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.b, R.layout.__res_0x7f0d3d20, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C179H(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        IUser iUser;
        String nickName;
        List<IBattleRivalTag> tagList;
        IBaseUserInfo userInfo;
        IBaseUserInfo userInfo2;
        C179H holder = (C179H) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends IUser> list = this.a;
        if (list != null && (iUser = list.get(i)) != null) {
            holder.getClass();
            TextView textView = holder.a;
            IBattleUserInfo user = iUser.getUser();
            IImageModel avatarThumb = null;
            if (user != null && (userInfo2 = user.getUserInfo()) != null) {
                nickName = userInfo2.getNickName();
            } else {
                nickName = null;
            }
            textView.setText(nickName);
            VHeadView vHeadView = holder.c;
            IBattleUserInfo user2 = iUser.getUser();
            if (user2 != null && (userInfo = user2.getUserInfo()) != null) {
                avatarThumb = userInfo.getAvatarThumb();
            }
            LiveImageUtils.LJIJJLI(vHeadView, avatarThumb, R.drawable.__res_0x7f086941);
            UtilityKotlinExtentionsKt.LJIJI(holder.d);
            IBattleUserInfo user3 = iUser.getUser();
            if (user3 != null && (tagList = user3.getTagList()) != null && tagList.size() > 0) {
                holder.d.setText(tagList.get(0).getContent());
                UtilityKotlinExtentionsKt.LJIL(holder.d);
            }
            holder.b.setText(iUser.getDesc());
        }
    }
}
