package X;

import Y.ATListenerS616S0100000_6;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0B3L, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B3L extends C0BF6<FeedItem> {
    public final RecyclerView c;
    public List<FeedItem> d;
    public final Context e;

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        FeedItem feedItem2 = feedItem;
        if (feedItem2 instanceof C0B3M) {
            this.d = ((C0B3M) feedItem2).LIZ;
            this.c.setAdapter(new RecyclerView.Adapter<C0BF6>() { // from class: X.0B2M
                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final int getItemCount() {
                    return this.a.d.size();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
                    String idStr;
                    String str;
                    String str2;
                    String str3;
                    super.onViewAttachedToWindow(viewHolder);
                    int position = viewHolder.getPosition();
                    if (position >= 0 && position < this.a.d.size() && this.a.d.get(position) != null && (this.a.d.get(position).item instanceof Room)) {
                        Room room = (Room) this.a.d.get(position).item;
                        if (room.getOwner() == null) {
                            idStr = "0";
                        } else {
                            idStr = room.getOwner().getIdStr();
                        }
                        HashMap map = new HashMap();
                        map.put("log_pb", room.getLog_pb());
                        map.put("anchor_id", String.valueOf(idStr));
                        map.put("request_id", room.getRequestId());
                        map.put("room_id", String.valueOf(room.getId()));
                        map.put("show_type", "stay");
                        if (room.isLiveTypeAudio()) {
                            str = "voice_live";
                        } else {
                            str = "video_live";
                        }
                        map.put("live_type", str);
                        if (room.isThirdParty) {
                            str2 = "thirdparty";
                        } else {
                            str2 = "general";
                        }
                        map.put("streaming_type", str2);
                        map.put("enter_from_merge", "live_merge");
                        map.put("enter_method", "follow_live");
                        map.put("event_belong", "live_view");
                        map.put("event_page", "live");
                        map.put("event_type", "core");
                        map.put("event_module", "live");
                        map.put("action_type", "click");
                        map.putAll(C0C7G.LIZIZ(room));
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                        if ((filter instanceof C274770Aj2) && (str3 = ((C274770Aj2) filter).LJIIIIZZ) != null) {
                            map.put("distribute_source", str3);
                        }
                        C921700Zz3.LJFF(map);
                        C0B3N.LIZLLL("livesdk_live_show", map);
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
                    return new C0B4L(this.a, viewGroup);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
                    C0BF6 c0bf6 = (C0BF6) viewHolder;
                    if (i2 >= 0 && i2 < this.a.d.size() && this.a.d.get(i2) != null) {
                        c0bf6.bind(this.a.d.get(i2), i2);
                    }
                }
            });
        }
    }

    public C0B3L(View view, C0B8Y c0b8y) {
        super(view);
        Context context = view.getContext();
        this.e = context;
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0_y_res_0x7f0ab196);
        this.c = recyclerView;
        recyclerView.setLayoutManager(new SSLinearLayoutManager(context, 0));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(recyclerView, new ATListenerS616S0100000_6(this, 15));
        c0b8y.LIZIZ(recyclerView);
    }
}
