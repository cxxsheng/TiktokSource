package X;

import Y.ACListenerS19S0200000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.live.RoomStats;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B4U, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B4U extends RecyclerView.Adapter<C0B4V> {
    public final String a;
    public final String b;
    public final String c;
    public final List<FeedItem> d = new ArrayList();
    public int e;
    public Context f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        LLLLIL(holder.getAdapterPosition());
    }

    public final void LLLLIL(int i) {
        Room room;
        String str;
        FeedItem feedItem = (FeedItem) CollectionsKt___CollectionsKt.getOrNull(this.d, i);
        if (feedItem != null && (room = feedItem.getRoom()) != null) {
            int i2 = this.e;
            String str2 = "";
            if (i2 != 1) {
                if (i2 != 2) {
                    str = "";
                } else {
                    str = "live_game_game";
                }
            } else {
                str = "live_game_all";
            }
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("enter_from_merge", "discover_page");
            pairArr[1] = TuplesKt.to("enter_method", str);
            pairArr[2] = TuplesKt.to("first_game_live_tab", String.valueOf(this.c));
            pairArr[3] = TuplesKt.to("second_game_live_tab", String.valueOf(this.b));
            pairArr[4] = TuplesKt.to("anchor_id", room.getOwnerUserIdString());
            pairArr[5] = TuplesKt.to("room_id", room.getIdStr());
            int i3 = C04PX.LIZ[room.getStreamType().ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 == 4) {
                            str2 = "third_party";
                        }
                    } else {
                        str2 = "game";
                    }
                } else {
                    str2 = "voice";
                }
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
            pairArr[6] = TuplesKt.to("live_type", str2);
            pairArr[7] = TuplesKt.to("action_type", "click");
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            if (UserIdCompat.Companion.isValidUid(currentUserIdStr)) {
                currentUserIdStr.toString();
                mapMutableMapOf.put("user_id", currentUserIdStr);
            }
            C2359291HGy.LIZLLL().sendLogAsync("livesdk_live_show", mapMutableMapOf, new Object[0]);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3f18, parent, false);
        this.f = parent.getContext();
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0B4V(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String nickName;
        C0B4V holder = (C0B4V) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Room room = ((FeedItem) ((ArrayList) this.d).get(i)).getRoom();
        if (room != null) {
            TextView textView = holder.f;
            RoomStats stats = room.getStats();
            ImageModel avatarMedium = null;
            if (stats != null) {
                str = stats.userCountStr;
            } else {
                str = null;
            }
            textView.setText(str);
            TextView textView2 = holder.e;
            User owner = room.getOwner();
            if (owner != null) {
                nickName = owner.getNickName();
            } else {
                nickName = null;
            }
            textView2.setText(nickName);
            holder.c.setText(room.getTitle());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.b, new ACListenerS19S0200000_6(this, room, 12));
            ImageLoader.LJFF(holder.a, ImageModel.genBy(room.getCoverUrl()));
            HSImageView hSImageView = holder.d;
            User owner2 = room.getOwner();
            if (owner2 != null) {
                avatarMedium = owner2.getAvatarMedium();
            }
            ImageLoader.LJFF(hSImageView, avatarMedium);
        }
    }

    public C0B4U(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }
}
