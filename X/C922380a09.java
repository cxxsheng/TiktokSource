package X;

import android.os.Bundle;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.MetricTrackerData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0a09, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922380a09 extends BaseRoomParamsProducer {
    public final String LJFF;
    public final String LJI;

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final String LIZJ() {
        return "live_event_params";
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIJJI() throws JSONException {
        LJIILIIL();
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIL() throws JSONException {
        LJIILIIL();
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIIZ() throws JSONException {
        LJIILL(this.LJ);
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJII() throws JSONException {
        String string;
        Bundle bundle = this.LJ;
        if (bundle != null && (string = bundle.getString("together_live_uid")) != null) {
            LIZ("first_show", this.LJFF, string);
        }
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJI() throws JSONException {
        String string;
        String string2;
        String string3;
        Bundle bundle = this.LJ;
        if (bundle != null && (string3 = bundle.getString("enter_component")) != null) {
            LIZ("common", "enter_component", string3);
        }
        Bundle bundle2 = this.LJ;
        if (bundle2 != null && (string2 = bundle2.getString("together_live_uid")) != null) {
            LIZ("first_show", this.LJFF, string2);
        }
        Bundle bundle3 = this.LJ;
        if (bundle3 != null) {
            string = bundle3.getString("window_tag_second_type");
        } else {
            string = null;
        }
        LIZ("first_show", "window_tag_second_type", String.valueOf(string));
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIIIZZ() throws JSONException {
        Aweme aweme;
        Aweme aweme2;
        String str;
        User author;
        String uid;
        Object obj = this.LIZ;
        if (obj instanceof Aweme) {
            aweme = (Aweme) obj;
        } else {
            aweme = null;
        }
        if (aweme != null && (author = aweme.getAuthor()) != null && (uid = author.getUid()) != null && author.liveStatus == 7) {
            LIZ("first_show", this.LJFF, uid);
        }
        Object obj2 = this.LIZ;
        if ((obj2 instanceof Aweme) && (aweme2 = (Aweme) obj2) != null && (str = aweme2.respFrom) != null) {
            LIZ("first_show", "resp_from", str);
        }
    }

    public final void LJIILIIL() throws JSONException {
        User user;
        String uid;
        User user2;
        Object obj = this.LIZ;
        User user3 = null;
        if (obj instanceof User) {
            user = (User) obj;
        } else {
            user = null;
        }
        if ((obj instanceof User) && (user2 = (User) obj) != null) {
            uid = user2.getUid();
        } else {
            uid = null;
        }
        if (user != null && uid != null) {
            if (user.liveStatus == 7) {
                user3 = user;
            }
            if (user3 != null) {
                LIZ("first_show", this.LJFF, uid);
            }
            if (C928740aAP.LIZJ(user)) {
                LIZ("first_show", this.LJI, uid);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJ() {
        Room room;
        String string;
        String string2;
        String string3;
        String string4;
        User author;
        Object obj = this.LIZ;
        Room room2 = null;
        if (obj instanceof Aweme) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.Aweme");
            Aweme aweme = (Aweme) obj;
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom != null || ((author = aweme.getAuthor()) != null && (liveRoom = author.getRoom()) != null)) {
                room2 = AwemeUtilsKt.toRoom(liveRoom);
            }
            LJIILLIIL(room2);
            return;
        }
        if (obj instanceof Room) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
            LJIILLIIL((Room) obj);
            return;
        }
        if (!(obj instanceof User)) {
            return;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
        IRoom room3 = ((User) obj).getRoom();
        if (room3 != null) {
            room = AwemeUtilsKt.toRoom(room3);
        } else {
            room = null;
        }
        LJIILLIIL(room);
        Bundle bundle = this.LJ;
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"livesdk_rec_live_play", "livesdk_live_play", "livesdk_watch_onemin", "livesdk_live_duration"});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (String str : listListOf) {
            MetricTrackerData metricTrackerData = new MetricTrackerData();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            metricTrackerData.c = str;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (bundle != null) {
                string = bundle.getString("extra_live_tag_name");
            } else {
                string = null;
            }
            linkedHashMap.put("tag_name", String.valueOf(string));
            if (bundle != null) {
                string2 = bundle.getString("extra_live_tag_id");
            } else {
                string2 = null;
            }
            linkedHashMap.put("topic_tag_id", String.valueOf(string2));
            if (bundle != null) {
                string3 = bundle.getString("extra_live_shoot_way");
            } else {
                string3 = null;
            }
            linkedHashMap.put("shoot_way", String.valueOf(string3));
            if (bundle != null) {
                string4 = bundle.getString("extra_live_highlight_id");
            } else {
                string4 = null;
            }
            linkedHashMap.put("highlights_content_id", String.valueOf(string4));
            metricTrackerData.f = linkedHashMap;
            arrayList.add(metricTrackerData);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJIILJJIL((MetricTrackerData) it.next());
        }
    }

    @Override // com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer
    public final void LJIIJ() throws JSONException {
        Aweme aweme;
        String str;
        Aweme aweme2;
        String str2;
        IRoom liveRoom;
        ILiveStatusInfo liveStatusInfo;
        IBaseUser liveUser;
        String idString;
        String string;
        Bundle bundle = this.LJ;
        if (bundle != null && (string = bundle.getString("enter_component")) != null) {
            LIZ("common", "enter_component", string);
        }
        Object obj = this.LIZ;
        String string2 = null;
        if (obj instanceof Aweme) {
            aweme = (Aweme) obj;
        } else {
            aweme = null;
        }
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null && (liveStatusInfo = liveRoom.getLiveStatusInfo()) != null && liveStatusInfo.getLiveStatus() == 7 && (liveUser = liveStatusInfo.getLiveUser()) != null && (idString = liveUser.getIdString()) != null) {
            LIZ("first_show", this.LJFF, idString);
        }
        Object obj2 = this.LIZ;
        if ((obj2 instanceof Aweme) && (aweme2 = (Aweme) obj2) != null && (str2 = aweme2.respFrom) != null) {
            LIZ("first_show", "resp_from", str2);
        }
        Bundle bundle2 = this.LJ;
        if (bundle2 != null) {
            string2 = bundle2.getString("live.intent.extra.sub_tab_unique_label");
        }
        C933920aIl.LIZ.getClass();
        String strLIZIZ = C933920aIl.LIZIZ(string2);
        boolean z = false;
        if (strLIZIZ.length() > 0) {
            LIZ("common", "tab_name", strLIZIZ);
        }
        LJIILL(bundle2);
        Bundle bundle3 = this.LJ;
        if (bundle3 != null) {
            z = bundle3.getBoolean("is_preview_danmaku_showed", false);
        }
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"livesdk_rec_live_play", "livesdk_live_play", "livesdk_watch_onemin"});
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        for (String str3 : listListOf) {
            MetricTrackerData metricTrackerData = new MetricTrackerData();
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            metricTrackerData.c = str3;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            linkedHashMap.put("is_bullet_comment", str);
            metricTrackerData.f = linkedHashMap;
            arrayList.add(metricTrackerData);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            LJIILJJIL((MetricTrackerData) it.next());
        }
    }

    public C922380a09(Object obj) {
        super(obj);
        this.LJFF = "group_member_id";
        this.LJI = "link_user_id";
    }

    public final void LJIILLIIL(Room room) {
        RoomOthersData roomOthersData;
        List<MetricTrackerData> metricTrackerData;
        if (room != null && (roomOthersData = room.others) != null && (metricTrackerData = roomOthersData.getMetricTrackerData()) != null) {
            this.LIZJ.addAll(metricTrackerData);
        }
    }

    public final void LJIILJJIL(MetricTrackerData metricTrackerData) {
        MetricTrackerData next;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        Iterator<MetricTrackerData> it = this.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getEventName().equals(metricTrackerData.getEventName())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        MetricTrackerData metricTrackerData2 = next;
        if (metricTrackerData2 == null) {
            this.LIZJ.add(metricTrackerData);
            return;
        }
        Map<String, String> map4 = metricTrackerData.g;
        if (map4 != null && (map3 = metricTrackerData2.g) != null) {
            map3.putAll(map4);
        }
        Map<String, String> map5 = metricTrackerData.f;
        if (map5 != null && (map2 = metricTrackerData2.f) != null) {
            map2.putAll(map5);
        }
        Map<String, String> map6 = metricTrackerData.e;
        if (map6 == null || (map = metricTrackerData2.e) == null) {
            return;
        }
        map.putAll(map6);
    }

    public final void LJIILL(Bundle bundle) throws JSONException {
        String string;
        String string2 = null;
        if (bundle != null) {
            string2 = bundle.getString("sub_tab_unique_label_pre_enter_from");
        }
        if (string2 != null) {
            LIZ("common", "pre_enter_from", string2);
        }
        if (bundle != null) {
            String string3 = bundle.getString("sub_tab_unique_label_pre_enter_from_tag");
            if (string3 != null) {
                LIZ("common", "pre_enter_from_tag", string3);
            }
            if (bundle != null) {
                String string4 = bundle.getString("live_tab_skylight_tag_type");
                if (string4 != null) {
                    LIZ("common", "tag_type", string4);
                }
                if (bundle != null) {
                    String string5 = bundle.getString("live_tab_skylight_sub_tag_type");
                    if (string5 != null) {
                        LIZ("common", "sub_tag_type", string5);
                    }
                    if (bundle != null && (string = bundle.getString("live_tab_tablive_feed_guide_scene")) != null && string.length() > 0) {
                        LIZ("common", "tablive_feed_guide_scene", string);
                    }
                }
            }
        }
    }
}
