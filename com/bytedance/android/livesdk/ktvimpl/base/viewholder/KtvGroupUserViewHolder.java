package com.bytedance.android.livesdk.ktvimpl.base.viewholder;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.ktv.common.model.api.GroupUser;
import com.bytedance.android.live.ktv.common.model.api.OwnRoom;
import com.bytedance.android.live.ktv.common.view.LiveOnlineAvatarView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.ALambdaS104S1000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class KtvGroupUserViewHolder extends RecyclerView.ViewHolder {
    public final LiveOnlineAvatarView a;
    public final TextView b;
    public final TextView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvGroupUserViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (LiveOnlineAvatarView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n0g);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n0i);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n0h);
    }

    public final void h2(GroupUser user) {
        List<String> room_ids_str;
        Intrinsics.checkNotNullParameter(user, "user");
        String nickname = user.getNickname();
        if (nickname != null) {
            this.b.setText(nickname);
        }
        String text = user.getText();
        if (text != null) {
            this.c.setText(text);
        }
        IImageModel avatar_thumb = user.getAvatar_thumb();
        if (avatar_thumb != null) {
            LiveOnlineAvatarView liveOnlineAvatarView = this.a;
            liveOnlineAvatarView.getClass();
            ImageUtil.LJIIL(liveOnlineAvatarView.a, avatar_thumb);
        }
        OwnRoom own_room = user.getOwn_room();
        if (own_room == null || (room_ids_str = own_room.getRoom_ids_str()) == null || room_ids_str.size() == 0) {
            return;
        }
        String str = room_ids_str.get(0);
        this.a.setRoomId(str);
        this.a.setOnClickAvatarCb(new ALambdaS104S1000000_6(str, 2));
    }
}
