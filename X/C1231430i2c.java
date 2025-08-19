package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.mob.dispatcher.C2MobEventName;
import com.ss.android.ugc.aweme.c2page.common.model.FeedDislikeParam;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DppAIPanelExp;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelViewModel;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedNewShowMobExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0i2c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231430i2c extends C1231650i2y {
    public final DetailPagePanelParams g;
    public final int h;
    public final String i;

    public /* synthetic */ C1231430i2c(DetailPagePanelParams detailPagePanelParams) {
        this(null, 0, detailPagePanelParams);
    }

    @Override // X.C1231650i2y
    public final Map<String, String> LIZIZ(C1BBY pageMobInfo) {
        String aid;
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("process_id", this.g.n);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.g.d);
        eventMapBuilderNewBuilder.appendParam("enter_from", "recommend_page");
        Aweme aweme = this.g.getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", aid);
        LJFF(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder.builder();
    }

    public final void LJFF(EventMapBuilder eventMapBuilder) {
        if (DppAIPanelExp.LIZLLL()) {
            if (StringExtKt.isNotNullOrEmpty(this.i)) {
                eventMapBuilder.appendParam("key_word", this.i);
            } else {
                eventMapBuilder.appendParam("key_word", "全部推荐");
            }
            eventMapBuilder.appendParam("key_word_num", String.valueOf(this.h + 1));
        }
    }

    @Override // X.C1231650i2y
    public final Map<String, String> LIZ(C1BBI cardMobInfo) {
        String aid;
        String string;
        Intrinsics.checkNotNullParameter(cardMobInfo, "cardMobInfo");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String eventType = this.g.b.getEventType();
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("previous_page", eventType);
        Aweme aweme = this.g.getAweme();
        String requestId = null;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", aid);
        eventMapBuilderNewBuilder.appendParam("group_id", C16EO.LIZIZ(cardMobInfo.LIZ));
        eventMapBuilderNewBuilder.appendParam("author_id", C16EO.LIZJ(cardMobInfo.LIZ));
        Aweme aweme2 = cardMobInfo.LIZ;
        if (aweme2 != null && (string = Integer.valueOf(aweme2.getAwemeType()).toString()) != null) {
            str = string;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", str);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = cardMobInfo.LIZ;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        if (StringExtKt.isNotNullOrEmpty(this.g.q)) {
            eventMapBuilderNewBuilder.appendParam("recommend_type_content", this.g.q);
        }
        LJFF(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder.builder();
    }

    @Override // X.C1231650i2y
    public final boolean LJ(String eventName, C1BBY pageMobInfo) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pageMobInfo, "pageMobInfo");
        if (DppAIPanelExp.LIZLLL()) {
            if ((Intrinsics.areEqual("enter_dual_scene", eventName) || Intrinsics.areEqual("exit_dual_scene", eventName)) && this.h > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1231430i2c(final String str, final int i, final DetailPagePanelParams dppParams) {
        super(MapsKt__MapsKt.mapOf(TuplesKt.to(C2MobEventName.ENTER_DUAL_SCENE, new AbstractC20294214Mf(dppParams) { // from class: X.0uEv
            public final Aweme LIZ;
            public final String LIZIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C2MobEventName.ENTER_DUAL_SCENE);
                Intrinsics.checkNotNullParameter(dppParams, "dppParams");
                Aweme aweme = dppParams.getAweme();
                Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
                String eventType = dppParams.getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                this.LIZ = aweme;
                this.LIZIZ = eventType;
            }

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj) {
                String aid;
                String authorUid;
                String str2;
                String str3;
                String str4;
                String str5;
                AlbumInfoStruct albumInfoStruct;
                AlbumInfoStruct albumInfoStruct2;
                AlbumInfoStruct albumInfoStruct3;
                AlbumInfoStruct albumInfoStruct4;
                EpisodeInfoStructNew episodeInfoStructNew;
                Pair[] pairArr = new Pair[4];
                Aweme aweme = this.LIZ;
                String str6 = null;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                String str7 = "";
                if (aid == null) {
                    aid = "";
                }
                pairArr[0] = TuplesKt.to("group_id", aid);
                Aweme aweme2 = this.LIZ;
                if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                    authorUid = "";
                }
                pairArr[1] = TuplesKt.to("author_id", authorUid);
                pairArr[2] = TuplesKt.to("enter_from", this.LIZIZ);
                if (C1700380uEz.LIZ(this.LIZ)) {
                    str7 = "playlet";
                } else if (C1080410e72.LIZ(this.LIZ)) {
                    str7 = "long_video";
                }
                pairArr[3] = TuplesKt.to("business_type", str7);
                Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                if (C1700380uEz.LIZ(this.LIZ) && TypeIntrinsics.isMutableMap(mapMapOf)) {
                    Map<String, String> mapLJII = C1697090u9g.LJII(this.LIZIZ, "", MapsKt__MapsKt.emptyMap(), this.LIZ, null, Boolean.FALSE);
                    if (mapLJII instanceof HashMap) {
                        HashMap map = (HashMap) mapLJII;
                        if (map.containsKey("enter_from")) {
                            map.remove("enter_from");
                        }
                    }
                    if (mapLJII != null) {
                        mapMapOf.putAll(mapLJII);
                    }
                }
                if (C1080410e72.LIZ(this.LIZ) && TypeIntrinsics.isMutableMap(mapMapOf)) {
                    LVideoBriefStruct lVideoBriefStruct = this.LIZ.lvideoBrief;
                    if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                        str2 = episodeInfoStructNew.episodeId;
                    } else {
                        str2 = null;
                    }
                    mapMapOf.put("from_episode_id", String.valueOf(str2));
                    LVideoBriefStruct lVideoBriefStruct2 = this.LIZ.lvideoBrief;
                    if (lVideoBriefStruct2 != null && (albumInfoStruct4 = lVideoBriefStruct2.albumInfo) != null) {
                        str3 = albumInfoStruct4.albumId;
                    } else {
                        str3 = null;
                    }
                    mapMapOf.put("from_album_id", String.valueOf(str3));
                    LVideoBriefStruct lVideoBriefStruct3 = this.LIZ.lvideoBrief;
                    if (lVideoBriefStruct3 != null && (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) != null) {
                        str4 = albumInfoStruct3.compassId;
                    } else {
                        str4 = null;
                    }
                    mapMapOf.put("from_ysz_cid", String.valueOf(str4));
                    LVideoBriefStruct lVideoBriefStruct4 = this.LIZ.lvideoBrief;
                    if (lVideoBriefStruct4 != null && (albumInfoStruct2 = lVideoBriefStruct4.albumInfo) != null) {
                        str5 = albumInfoStruct2.title;
                    } else {
                        str5 = null;
                    }
                    mapMapOf.put("from_ysz_name", String.valueOf(str5));
                    LVideoBriefStruct lVideoBriefStruct5 = this.LIZ.lvideoBrief;
                    if (lVideoBriefStruct5 != null && (albumInfoStruct = lVideoBriefStruct5.albumInfo) != null) {
                        str6 = albumInfoStruct.albumType;
                    }
                    mapMapOf.put("from_ysz_type", String.valueOf(str6));
                }
                return mapMapOf;
            }
        }), TuplesKt.to(C2MobEventName.EXIT_DUAL_SCENE, new AbstractC20294214Mf(dppParams) { // from class: X.0uEw
            public final DetailPagePanelParams LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C2MobEventName.EXIT_DUAL_SCENE);
                Intrinsics.checkNotNullParameter(dppParams, "dppParams");
                this.LIZ = dppParams;
            }

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj) {
                String value;
                String str2;
                String str3;
                String str4;
                String str5;
                AlbumInfoStruct albumInfoStruct;
                AlbumInfoStruct albumInfoStruct2;
                AlbumInfoStruct albumInfoStruct3;
                AlbumInfoStruct albumInfoStruct4;
                EpisodeInfoStructNew episodeInfoStructNew;
                QArchLiveData<String> qArchLiveData;
                Pair[] pairArr = new Pair[2];
                DetailPagePanelViewModel detailPagePanelViewModelLLIIJI = this.LIZ.LLIIJI();
                String str6 = "";
                if (detailPagePanelViewModelLLIIJI == null || (qArchLiveData = detailPagePanelViewModelLLIIJI.c) == null || (value = qArchLiveData.getValue()) == null) {
                    value = "";
                }
                pairArr[0] = TuplesKt.to("exit_method", value);
                if (C1700380uEz.LIZ(this.LIZ.getAweme())) {
                    str6 = "playlet";
                } else if (C1080410e72.LIZ(this.LIZ.getAweme())) {
                    str6 = "long_video";
                }
                pairArr[1] = TuplesKt.to("business_type", str6);
                Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                if (C1700380uEz.LIZ(this.LIZ.getAweme()) && TypeIntrinsics.isMutableMap(mapMapOf)) {
                    Map<String, String> mapLJII = C1697090u9g.LJII(this.LIZ.getEventType(), "", MapsKt__MapsKt.emptyMap(), this.LIZ.getAweme(), null, Boolean.FALSE);
                    if (mapLJII instanceof HashMap) {
                        HashMap map = (HashMap) mapLJII;
                        if (map.containsKey("enter_from")) {
                            map.remove("enter_from");
                        }
                    }
                    if (mapLJII != null) {
                        mapMapOf.putAll(mapLJII);
                    }
                }
                if (C1080410e72.LIZ(this.LIZ.getAweme()) && TypeIntrinsics.isMutableMap(mapMapOf)) {
                    LVideoBriefStruct lVideoBriefStruct = this.LIZ.getAweme().lvideoBrief;
                    String str7 = null;
                    if (lVideoBriefStruct != null && (episodeInfoStructNew = lVideoBriefStruct.episodeInfo) != null) {
                        str2 = episodeInfoStructNew.episodeId;
                    } else {
                        str2 = null;
                    }
                    mapMapOf.put("from_episode_id", String.valueOf(str2));
                    LVideoBriefStruct lVideoBriefStruct2 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct2 != null && (albumInfoStruct4 = lVideoBriefStruct2.albumInfo) != null) {
                        str3 = albumInfoStruct4.albumId;
                    } else {
                        str3 = null;
                    }
                    mapMapOf.put("from_album_id", String.valueOf(str3));
                    LVideoBriefStruct lVideoBriefStruct3 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct3 != null && (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) != null) {
                        str4 = albumInfoStruct3.compassId;
                    } else {
                        str4 = null;
                    }
                    mapMapOf.put("from_ysz_cid", String.valueOf(str4));
                    LVideoBriefStruct lVideoBriefStruct4 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct4 != null && (albumInfoStruct2 = lVideoBriefStruct4.albumInfo) != null) {
                        str5 = albumInfoStruct2.title;
                    } else {
                        str5 = null;
                    }
                    mapMapOf.put("from_ysz_name", String.valueOf(str5));
                    LVideoBriefStruct lVideoBriefStruct5 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct5 != null && (albumInfoStruct = lVideoBriefStruct5.albumInfo) != null) {
                        str7 = albumInfoStruct.albumType;
                    }
                    mapMapOf.put("from_ysz_type", String.valueOf(str7));
                }
                return mapMapOf;
            }
        }), TuplesKt.to(C2MobEventName.DISLIKE, new AbstractC20294014Md(str, dppParams) { // from class: X.0i2d
            public final DetailPagePanelParams LIZ;
            public final String LIZIZ;

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj) {
                Aweme aweme;
                String aid;
                FeedDislikeParam feedDislikeParam;
                String aid2 = null;
                if ((obj instanceof FeedDislikeParam) && (feedDislikeParam = (FeedDislikeParam) obj) != null) {
                    aweme = feedDislikeParam.LIZ;
                } else {
                    aweme = null;
                }
                Aweme aweme2 = this.LIZ.b.getAweme();
                if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                    aid = "";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("rec_from_group_id", aid);
                DetailPagePanelParams detailPagePanelParams = this.LIZ;
                if (aweme != null) {
                    aid2 = aweme.getAid();
                }
                eventMapBuilderNewBuilder.appendParam("recommend_rank", String.valueOf(detailPagePanelParams.LLIILII(aid2, this.LIZIZ)));
                eventMapBuilderNewBuilder.appendParam("is_outer", 1);
                eventMapBuilderNewBuilder.appendParam("enter_method", "outer_long_press");
                return eventMapBuilderNewBuilder.builder();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C2MobEventName.DISLIKE);
                Intrinsics.checkNotNullParameter(dppParams, "dppParams");
                this.LIZ = dppParams;
                this.LIZIZ = str;
            }
        }), TuplesKt.to(C2MobEventName.FEED_CLIENT_SHOW, new AbstractC20294014Md(dppParams) { // from class: X.0uEx
            public final DetailPagePanelParams LIZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C2MobEventName.FEED_CLIENT_SHOW);
                Intrinsics.checkNotNullParameter(dppParams, "dppParams");
                this.LIZ = dppParams;
            }

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj) {
                C1BBI c1bbi;
                int i2;
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                String str9;
                String str10;
                String str11;
                LVideoBriefStruct lVideoBriefStruct;
                AlbumInfoStruct albumInfoStruct;
                LVideoBriefStruct lVideoBriefStruct2;
                AlbumInfoStruct albumInfoStruct2;
                LVideoBriefStruct lVideoBriefStruct3;
                AlbumInfoStruct albumInfoStruct3;
                LVideoBriefStruct lVideoBriefStruct4;
                AlbumInfoStruct albumInfoStruct4;
                LVideoBriefStruct lVideoBriefStruct5;
                EpisodeInfoStructNew episodeInfoStructNew;
                AlbumInfoStruct albumInfoStruct5;
                AlbumInfoStruct albumInfoStruct6;
                AlbumInfoStruct albumInfoStruct7;
                AlbumInfoStruct albumInfoStruct8;
                EpisodeInfoStructNew episodeInfoStructNew2;
                Map<String, String> mapLJII;
                String str12 = null;
                if (!(obj instanceof C1BBI) || (c1bbi = (C1BBI) obj) == null) {
                    return null;
                }
                int i3 = c1bbi.LJ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str13 = ProfileManager.VERSION;
                if (i3 == 0) {
                    int i4 = this.LIZ.k;
                    if (i4 > 0) {
                        if (i4 < 100) {
                            str13 = "0";
                        }
                        linkedHashMap.put("recommend_first_screen_complete_show", str13);
                    }
                } else if (i3 == 1 && (i2 = this.LIZ.l) > 0) {
                    if (i2 < 100) {
                        str13 = "0";
                    }
                    linkedHashMap.put("recommend_first_screen_complete_show", str13);
                }
                if (C1700380uEz.LIZ(this.LIZ.getAweme())) {
                    str2 = "playlet";
                } else if (C1080410e72.LIZ(this.LIZ.getAweme())) {
                    str2 = "long_video";
                } else {
                    str2 = "";
                }
                linkedHashMap.put("business_type", str2);
                if (C1700380uEz.LIZ(this.LIZ.getAweme()) && (mapLJII = C1697090u9g.LJII(this.LIZ.getEventType(), "", MapsKt__MapsKt.emptyMap(), c1bbi.LIZ, null, Boolean.FALSE)) != null) {
                    if (mapLJII instanceof HashMap) {
                        HashMap map = (HashMap) mapLJII;
                        if (map.containsKey("enter_from")) {
                            map.remove("enter_from");
                        }
                    }
                    linkedHashMap.putAll(mapLJII);
                }
                if (C1080410e72.LIZ(this.LIZ.getAweme())) {
                    LVideoBriefStruct lVideoBriefStruct6 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct6 != null && (episodeInfoStructNew2 = lVideoBriefStruct6.episodeInfo) != null) {
                        str3 = episodeInfoStructNew2.episodeId;
                    } else {
                        str3 = null;
                    }
                    linkedHashMap.put("from_episode_id", String.valueOf(str3));
                    LVideoBriefStruct lVideoBriefStruct7 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct7 != null && (albumInfoStruct8 = lVideoBriefStruct7.albumInfo) != null) {
                        str4 = albumInfoStruct8.albumId;
                    } else {
                        str4 = null;
                    }
                    linkedHashMap.put("from_album_id", String.valueOf(str4));
                    LVideoBriefStruct lVideoBriefStruct8 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct8 != null && (albumInfoStruct7 = lVideoBriefStruct8.albumInfo) != null) {
                        str5 = albumInfoStruct7.compassId;
                    } else {
                        str5 = null;
                    }
                    linkedHashMap.put("from_ysz_cid", String.valueOf(str5));
                    LVideoBriefStruct lVideoBriefStruct9 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct9 != null && (albumInfoStruct6 = lVideoBriefStruct9.albumInfo) != null) {
                        str6 = albumInfoStruct6.title;
                    } else {
                        str6 = null;
                    }
                    linkedHashMap.put("from_ysz_name", String.valueOf(str6));
                    LVideoBriefStruct lVideoBriefStruct10 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct10 != null && (albumInfoStruct5 = lVideoBriefStruct10.albumInfo) != null) {
                        str7 = albumInfoStruct5.albumType;
                    } else {
                        str7 = null;
                    }
                    linkedHashMap.put("from_ysz_type", String.valueOf(str7));
                    Aweme aweme = c1bbi.LIZ;
                    if (aweme != null && (lVideoBriefStruct5 = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct5.episodeInfo) != null) {
                        str8 = episodeInfoStructNew.episodeId;
                    } else {
                        str8 = null;
                    }
                    linkedHashMap.put("episode_id", String.valueOf(str8));
                    Aweme aweme2 = c1bbi.LIZ;
                    if (aweme2 != null && (lVideoBriefStruct4 = aweme2.lvideoBrief) != null && (albumInfoStruct4 = lVideoBriefStruct4.albumInfo) != null) {
                        str9 = albumInfoStruct4.albumId;
                    } else {
                        str9 = null;
                    }
                    linkedHashMap.put("album_id", String.valueOf(str9));
                    Aweme aweme3 = c1bbi.LIZ;
                    if (aweme3 != null && (lVideoBriefStruct3 = aweme3.lvideoBrief) != null && (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) != null) {
                        str10 = albumInfoStruct3.compassId;
                    } else {
                        str10 = null;
                    }
                    linkedHashMap.put("ysz_cid", String.valueOf(str10));
                    Aweme aweme4 = c1bbi.LIZ;
                    if (aweme4 != null && (lVideoBriefStruct2 = aweme4.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null) {
                        str11 = albumInfoStruct2.title;
                    } else {
                        str11 = null;
                    }
                    linkedHashMap.put("ysz_name", String.valueOf(str11));
                    Aweme aweme5 = c1bbi.LIZ;
                    if (aweme5 != null && (lVideoBriefStruct = aweme5.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                        str12 = albumInfoStruct.albumType;
                    }
                    linkedHashMap.put("ysz_type", String.valueOf(str12));
                }
                return linkedHashMap;
            }
        }), TuplesKt.to(C2MobEventName.FEED_CLIENT_CLICK, new AbstractC20294014Md(dppParams, i) { // from class: X.0uEy
            public final DetailPagePanelParams LIZ;
            public final int LIZIZ;

            @Override // X.AbstractC20294114Me
            public final Map<String, String> LIZIZ(Object obj) {
                C1BBI c1bbi;
                int i2;
                Object obj2;
                boolean zAreEqual;
                String str2;
                String strValueOf;
                Integer num;
                String str3;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                String str9;
                String str10;
                String str11;
                LVideoBriefStruct lVideoBriefStruct;
                AlbumInfoStruct albumInfoStruct;
                LVideoBriefStruct lVideoBriefStruct2;
                AlbumInfoStruct albumInfoStruct2;
                LVideoBriefStruct lVideoBriefStruct3;
                AlbumInfoStruct albumInfoStruct3;
                LVideoBriefStruct lVideoBriefStruct4;
                AlbumInfoStruct albumInfoStruct4;
                LVideoBriefStruct lVideoBriefStruct5;
                EpisodeInfoStructNew episodeInfoStructNew;
                AlbumInfoStruct albumInfoStruct5;
                AlbumInfoStruct albumInfoStruct6;
                AlbumInfoStruct albumInfoStruct7;
                AlbumInfoStruct albumInfoStruct8;
                EpisodeInfoStructNew episodeInfoStructNew2;
                Map<String, String> mapLJII;
                QArchLiveData<Boolean> qArchLiveData;
                String str12 = null;
                if (obj instanceof C1BBI) {
                    c1bbi = (C1BBI) obj;
                } else {
                    c1bbi = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (c1bbi == null) {
                    return null;
                }
                int i3 = c1bbi.LJ;
                String str13 = ProfileManager.VERSION;
                boolean z = true;
                if (i3 == 0 || i3 == 1) {
                    DetailPagePanelParams detailPagePanelParams = this.LIZ;
                    if (i3 == 1) {
                        i2 = detailPagePanelParams.l;
                    } else {
                        i2 = detailPagePanelParams.k;
                    }
                    if (i2 < 100) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("recommend_first_screen_complete_show", obj2);
                }
                DetailPagePanelViewModel detailPagePanelViewModelLLIIJI = this.LIZ.LLIIJI();
                int iIntValue = 0;
                if (detailPagePanelViewModelLLIIJI != null && (qArchLiveData = detailPagePanelViewModelLLIIJI.o) != null) {
                    zAreEqual = Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual) {
                    linkedHashMap.put("recommend_if_title_toast_slide", ProfileManager.VERSION);
                } else {
                    linkedHashMap.put("recommend_if_title_toast_slide", "0");
                }
                if (C1700380uEz.LIZ(this.LIZ.getAweme())) {
                    str2 = "playlet";
                } else if (C1080410e72.LIZ(this.LIZ.getAweme())) {
                    str2 = "long_video";
                } else {
                    str2 = "";
                }
                linkedHashMap.put("business_type", str2);
                if (C1700380uEz.LIZ(this.LIZ.getAweme()) && (mapLJII = C1697090u9g.LJII(this.LIZ.getEventType(), "", MapsKt__MapsKt.emptyMap(), c1bbi.LIZ, null, Boolean.FALSE)) != null) {
                    if (mapLJII instanceof HashMap) {
                        HashMap map = (HashMap) mapLJII;
                        if (map.containsKey("enter_from")) {
                            map.remove("enter_from");
                        }
                    }
                    linkedHashMap.putAll(mapLJII);
                }
                if (C1080410e72.LIZ(this.LIZ.getAweme())) {
                    LVideoBriefStruct lVideoBriefStruct6 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct6 != null && (episodeInfoStructNew2 = lVideoBriefStruct6.episodeInfo) != null) {
                        str3 = episodeInfoStructNew2.episodeId;
                    } else {
                        str3 = null;
                    }
                    linkedHashMap.put("from_episode_id", String.valueOf(str3));
                    LVideoBriefStruct lVideoBriefStruct7 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct7 != null && (albumInfoStruct8 = lVideoBriefStruct7.albumInfo) != null) {
                        str4 = albumInfoStruct8.albumId;
                    } else {
                        str4 = null;
                    }
                    linkedHashMap.put("from_album_id", String.valueOf(str4));
                    LVideoBriefStruct lVideoBriefStruct8 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct8 != null && (albumInfoStruct7 = lVideoBriefStruct8.albumInfo) != null) {
                        str5 = albumInfoStruct7.compassId;
                    } else {
                        str5 = null;
                    }
                    linkedHashMap.put("from_ysz_cid", String.valueOf(str5));
                    LVideoBriefStruct lVideoBriefStruct9 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct9 != null && (albumInfoStruct6 = lVideoBriefStruct9.albumInfo) != null) {
                        str6 = albumInfoStruct6.title;
                    } else {
                        str6 = null;
                    }
                    linkedHashMap.put("from_ysz_name", String.valueOf(str6));
                    LVideoBriefStruct lVideoBriefStruct10 = this.LIZ.getAweme().lvideoBrief;
                    if (lVideoBriefStruct10 != null && (albumInfoStruct5 = lVideoBriefStruct10.albumInfo) != null) {
                        str7 = albumInfoStruct5.albumType;
                    } else {
                        str7 = null;
                    }
                    linkedHashMap.put("from_ysz_type", String.valueOf(str7));
                    Aweme aweme = c1bbi.LIZ;
                    if (aweme != null && (lVideoBriefStruct5 = aweme.lvideoBrief) != null && (episodeInfoStructNew = lVideoBriefStruct5.episodeInfo) != null) {
                        str8 = episodeInfoStructNew.episodeId;
                    } else {
                        str8 = null;
                    }
                    linkedHashMap.put("episode_id", String.valueOf(str8));
                    Aweme aweme2 = c1bbi.LIZ;
                    if (aweme2 != null && (lVideoBriefStruct4 = aweme2.lvideoBrief) != null && (albumInfoStruct4 = lVideoBriefStruct4.albumInfo) != null) {
                        str9 = albumInfoStruct4.albumId;
                    } else {
                        str9 = null;
                    }
                    linkedHashMap.put("album_id", String.valueOf(str9));
                    Aweme aweme3 = c1bbi.LIZ;
                    if (aweme3 != null && (lVideoBriefStruct3 = aweme3.lvideoBrief) != null && (albumInfoStruct3 = lVideoBriefStruct3.albumInfo) != null) {
                        str10 = albumInfoStruct3.compassId;
                    } else {
                        str10 = null;
                    }
                    linkedHashMap.put("ysz_cid", String.valueOf(str10));
                    Aweme aweme4 = c1bbi.LIZ;
                    if (aweme4 != null && (lVideoBriefStruct2 = aweme4.lvideoBrief) != null && (albumInfoStruct2 = lVideoBriefStruct2.albumInfo) != null) {
                        str11 = albumInfoStruct2.title;
                    } else {
                        str11 = null;
                    }
                    linkedHashMap.put("ysz_name", String.valueOf(str11));
                    Aweme aweme5 = c1bbi.LIZ;
                    if (aweme5 != null && (lVideoBriefStruct = aweme5.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
                        str12 = albumInfoStruct.albumType;
                    }
                    linkedHashMap.put("ysz_type", String.valueOf(str12));
                }
                if (DPPC2FeedNewShowMobExp.LIZ()) {
                    Set set = (Set) ((LinkedHashMap) this.LIZ.u).get(Integer.valueOf(this.LIZIZ));
                    if (set == null || !set.contains(Integer.valueOf(i3))) {
                        z = false;
                        str13 = "0";
                    }
                    linkedHashMap.put("is_client_all", str13);
                    if (z) {
                        strValueOf = "100";
                    } else {
                        Map map2 = (Map) ((LinkedHashMap) this.LIZ.v).get(Integer.valueOf(this.LIZIZ));
                        if (map2 != null && (num = (Integer) map2.get(Integer.valueOf(i3))) != null) {
                            iIntValue = num.intValue();
                        }
                        strValueOf = String.valueOf(iIntValue);
                    }
                    linkedHashMap.put("card_percent", strValueOf);
                }
                return linkedHashMap;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(C2MobEventName.FEED_CLIENT_CLICK);
                Intrinsics.checkNotNullParameter(dppParams, "dppParams");
                this.LIZ = dppParams;
                this.LIZIZ = i;
            }
        })), i, 14);
        Intrinsics.checkNotNullParameter(dppParams, "dppParams");
        this.g = dppParams;
        this.h = i;
        this.i = str;
    }
}
