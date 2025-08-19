package X;

import Y.ACListenerS19S0200000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ui.CenterScrollLayoutManager;
import com.bytedance.android.live.ui.FadingEdgeRecyclerview;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenConfig;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C285810B2a extends RecyclerView.Adapter<C285820B2b> {
    public static final /* synthetic */ int i = 0;
    public final RecyclerView a;
    public final CenterScrollLayoutManager b;
    public final C275840Akl c;
    public final List<Room> d;
    public int e;
    public int f;
    public final float g;
    public int h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        String str;
        String str2;
        String idString;
        String idStr;
        String requestId;
        String log_pb;
        User owner;
        Map<String, String> map;
        Map<String, String> map2;
        C285820B2b holder = (C285820B2b) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        holder.getClass();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str3 = "";
        if (filter == null || (map2 = filter.getMap()) == null || (str = map2.get("enter_from_merge")) == null) {
            str = "";
        }
        if (filter == null || (map = filter.getMap()) == null || (str2 = map.get("enter_method")) == null) {
            str2 = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Room room = holder.f;
        if (room == null || (owner = room.getOwner()) == null || (idString = owner.getIdString()) == null) {
            idString = "";
        }
        linkedHashMap.put("anchor_id", idString);
        Room room2 = holder.f;
        if (room2 == null || (idStr = room2.getIdStr()) == null) {
            idStr = "";
        }
        linkedHashMap.put("room_id", idStr);
        linkedHashMap.put("enter_from_merge", str);
        linkedHashMap.put("enter_method", str2);
        C275840Akl c275840Akl = holder.g;
        if (c275840Akl != null && c275840Akl.f) {
            linkedHashMap.put("is_similar", ProfileManager.VERSION);
        }
        linkedHashMap.put("action_type", "click");
        Room room3 = holder.f;
        if (room3 == null || (requestId = room3.getRequestId()) == null) {
            requestId = "";
        }
        linkedHashMap.put("request_id", requestId);
        Room room4 = holder.f;
        if (room4 != null && (log_pb = room4.getLog_pb()) != null) {
            str3 = log_pb;
        }
        linkedHashMap.put("log_pb", str3);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_show", linkedHashMap, new Object[0]);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_cover_info", linkedHashMap, new Object[0]);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i3 = C285820B2b.h;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3a29, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        C285820B2b c285820B2b = new C285820B2b(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c285820B2b.a, new ACListenerS19S0200000_6(this, c285820B2b, 150));
        return c285820B2b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i2) {
        String remarkNameOrRealNickName;
        C285820B2b holder = (C285820B2b) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Room room = (Room) ((ArrayList) this.d).get(i2);
        holder.getClass();
        Intrinsics.checkNotNullParameter(room, "room");
        holder.f = room;
        Lighten.init(LightenConfig.newBuilder(C1621630sBy.LJI()).build());
        holder.d.setText(room.getTitle());
        TextView textView = holder.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        User owner = room.getOwner();
        List<String> list = null;
        if (owner != null) {
            remarkNameOrRealNickName = owner.getRemarkNameOrRealNickName();
        } else {
            remarkNameOrRealNickName = null;
        }
        sb.append(remarkNameOrRealNickName);
        textView.setText(StringBuilderCache.release(sb));
        holder.b.setVisibility(8);
        ImageModel cover = room.getCover();
        if (cover != null) {
            list = cover.mUrls;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(list));
        lightenImageRequestBuilderLoad.into(holder.a);
        lightenImageRequestBuilderLoad.display();
        UtilityKotlinExtentionsKt.LJIJI(holder.c);
        UtilityKotlinExtentionsKt.LJIJI(holder.b);
        holder.c.pauseAnimation();
        holder.g = this.c;
        if (i2 == this.e) {
            holder.onSelect();
        }
    }

    public C285810B2a(FadingEdgeRecyclerview recyclerView, CenterScrollLayoutManager layoutManager, C275840Akl c275840Akl) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(layoutManager, "layoutManager");
        this.a = recyclerView;
        this.b = layoutManager;
        this.c = c275840Akl;
        this.d = new ArrayList();
        this.e = -1;
        this.f = -1;
        this.g = 135.0f;
    }
}
