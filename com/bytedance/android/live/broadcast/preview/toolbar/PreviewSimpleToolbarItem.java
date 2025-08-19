package com.bytedance.android.live.broadcast.preview.toolbar;

import X.C1441520nVT;
import X.C16005068i;
import X.C1621630sBy;
import X.C2238741Cd3;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C944660aa5;
import Y.AComparatorS57S0000000_3;
import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonBubble;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class PreviewSimpleToolbarItem extends BasePreviewToolbarItem {
    public void onEvent() {
    }

    public Map<String, String> LJIJJLI() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, String> LJIL() {
        return MapsKt__MapsKt.emptyMap();
    }

    public void LJIJI() {
        if (this.f5626t && C1441520nVT.LJIIIZ(false, false)) {
            return;
        }
        LJIILIIL(true);
        LJIIZILJ();
    }

    public void LJIJJ() {
        if (!this.f5626t && C1441520nVT.LJIIIZ(false, false)) {
            return;
        }
        LJIILIIL(false);
        LJIIZILJ();
    }

    public void LJJIFFI() {
        String str;
        ILiveService liveService;
        RoomCreateInfo.ConfigItem configItem = this.h;
        if (configItem.i == 2 && (str = configItem.g) != null && (liveService = TTLiveService.getLiveService()) != null) {
            liveService.handleSchema(C1621630sBy.LJI(), Uri.parse(str));
        }
        if (!this.f5625m) {
            LJJ();
        }
    }

    public void LJJ() throws JSONException {
        String str;
        String lowerCase;
        String lowerCase2;
        String str2;
        String str3;
        String str4;
        int i = this.k;
        if (i == 1) {
            str = "livesdk_takepage_first_entrance_click";
        } else if (i == 2 || i == 3) {
            str = "livesdk_takepage_second_entrance_click";
        } else {
            return;
        }
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("user_id", C1441520nVT.LIZLLL());
        pairArr[1] = TuplesKt.to("live_type", C1441520nVT.LJII(this.d));
        String str5 = this.h.a;
        if (str5 != null) {
            lowerCase = str5.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        pairArr[2] = TuplesKt.to("entrance_name", lowerCase);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (Intrinsics.areEqual(str, "livesdk_takepage_second_entrance_click")) {
            if (this.k == 3) {
                str3 = "more_operate";
            } else {
                str3 = "more_function";
            }
            mapMutableMapOf.put("panel_from", str3);
            if (this.x) {
                str4 = "on";
            } else {
                str4 = "off";
            }
            mapMutableMapOf.put("click_status", str4);
        }
        mapMutableMapOf.putAll(LJIJJLI());
        C2359291HGy.LIZLLL().sendLog(str, mapMutableMapOf, Room.class, new RemoveStagingFlagLog(), new C274780Aj3(), C16005068i.class);
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GUIDE_TOOLBAR_CLICK, null, this.d, null);
        c944660aa5LIZJ.LJIILIIL(0);
        String str6 = this.h.a;
        if (str6 != null) {
            lowerCase2 = str6.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        } else {
            lowerCase2 = "";
        }
        c944660aa5LIZJ.LIZJ(lowerCase2);
        if (Intrinsics.areEqual(str, "livesdk_takepage_first_entrance_click")) {
            str2 = "first_entrance";
        } else {
            str2 = "second_entrance";
        }
        c944660aa5LIZJ.LIZLLL(str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.h.i);
        c944660aa5LIZJ.LIZIZ(jSONObject);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    public void LJJI() throws JSONException {
        String str;
        String lowerCase;
        String str2;
        String lowerCase2;
        String str3;
        String str4;
        int i = this.k;
        if (i == 1) {
            str = "livesdk_takepage_first_entrance_show";
        } else if (i == 2 || i == 3) {
            str = "livesdk_takepage_second_entrance_show";
        } else {
            return;
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("user_id", C1441520nVT.LIZLLL());
        pairArr[1] = TuplesKt.to("live_type", C1441520nVT.LJII(this.d));
        String str5 = this.h.a;
        if (str5 != null) {
            lowerCase = str5.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        pairArr[2] = TuplesKt.to("entrance_name", lowerCase);
        if (this.w) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        pairArr[3] = TuplesKt.to("if_yellow_dot", str2);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (Intrinsics.areEqual(str, "livesdk_takepage_second_entrance_show")) {
            if (this.k == 3) {
                str4 = "more_operate";
            } else {
                str4 = "more_function";
            }
            mapMutableMapOf.put("panel_from", str4);
        }
        mapMutableMapOf.putAll(LJIL());
        C2359291HGy.LIZLLL().sendLogAsync(str, mapMutableMapOf, Room.class, new RemoveStagingFlagLog(), new C274780Aj3(), C16005068i.class);
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GUIDE_TOOLBAR_SHOW, null, this.d, null);
        c944660aa5LIZJ.LJIILIIL(0);
        String str6 = this.h.a;
        if (str6 != null) {
            lowerCase2 = str6.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        } else {
            lowerCase2 = "";
        }
        c944660aa5LIZJ.LIZJ(lowerCase2);
        if (Intrinsics.areEqual(str, "livesdk_takepage_first_entrance_show")) {
            str3 = "first_entrance";
        } else {
            str3 = "second_entrance";
        }
        c944660aa5LIZJ.LIZLLL(str3);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", this.h.i);
        c944660aa5LIZJ.LIZIZ(jSONObject);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewSimpleToolbarItem(RoomCreateInfo.ConfigItem config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public void LJJIIJ(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.B) {
            this.B = false;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C2238741Cd3.LIZ(itemView, new ALambdaS555S0200000_30(this, holder, 4));
            return;
        }
        LJJIII(holder);
    }

    public final void LJJIII(RecyclerView.ViewHolder holder) {
        ItemBubbleInfo itemBubbleInfo;
        List<CommonBubble> bubble;
        List<CommonBubble> bubble2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!this.E && (itemBubbleInfo = this.h.f5578t) != null && (bubble = itemBubbleInfo.getBubble()) != null && (!bubble.isEmpty())) {
            this.E = true;
            ItemBubbleInfo itemBubbleInfo2 = this.h.f5578t;
            if (itemBubbleInfo2 != null && (bubble2 = itemBubbleInfo2.getBubble()) != null) {
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(bubble2, new AComparatorS57S0000000_3(3));
                View itemView = holder.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                C2238741Cd3.LIZ(itemView, new ALambdaS528S0200000_3(listSortedWith, (List<CommonBubble>) holder, (RecyclerView.ViewHolder) 1));
            }
        }
    }
}
