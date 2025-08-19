package com.bytedance.android.livesdk.chatroom.vs_base.api;

import X.C0A2Z;
import X.C12M5;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C2517509n0;
import X.C2517609n1;
import X.C260360A2d;
import X.C260390A2g;
import X.C941030aUE;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayListExtra;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.SeriesReplayInfo;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes34.dex */
public interface ReplayListApi {
    @GET("/webcast/show/episode/more_replay/")
    Observable<C12M5<GetMoreReplayListResponse>> getMorePlayList(@Query("season_id") long j, @Query("episode_id") long j2, @Query("reverse") boolean z, @Query("cursor") long j3, @Query("page_size") int i, @Query("relation_type") long j4, @Query("uid") String str, @Query("open_id") String str2, @Query("season_type") Integer num, @Query("room_id") Long l);

    @GET("/webcast/show/episode/replay_list/")
    Observable<C941030aUE<ReplayListData>> getReplayList(@Query("room_id") long j, @Query("episode_id") long j2);

    @GET("/webcast/show/episode/series_replay_list/")
    Observable<C12M5<GetSeriesReplayListResponse>> getSeriesReplayList(@Query("room_id") long j, @Query("ticket_id") long j2, @Query("parent_ticket_id") long j3);

    /* loaded from: classes51.dex */
    public static final class GetSeriesReplayListResponse implements InterfaceC2508409lX {
        public static final C21247717yi e;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("all_replay")
        public List<SeriesReplayInfo> b;

        @SerializedName("type_name")
        public String c;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public ReplayListExtra d;

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public GetSeriesReplayListResponse() {
            this.a = new ReflectiveFlexDataNode(this);
            this.c = "";
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("type_name", 2, C260390A2g.LIZJ, null), new C21247917yk(MiPushMessage.KEY_EXTRA, 3, new C21247617yh("webcast.api.show.ReplayListExtra"), AFLambdaS301S0000000_5.get$arr$(1008)), new C21247917yk("all_replay", 1, new C1607280rop(new C21247617yh("webcast.api.show.GetSeriesReplayListResponse.ResponseData.ReplayInfo")), AFLambdaS301S0000000_5.get$arr$(1007))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetSeriesReplayListResponse.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.show.GetSeriesReplayListResponse.ResponseData");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            e = new C21247717yi(GetSeriesReplayListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public GetSeriesReplayListResponse(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            this.c = "";
            reflectiveFlexDataNode.initWith(reader, e);
            if (this.b == null) {
                this.b = new ArrayList();
            }
        }
    }

    /* loaded from: classes51.dex */
    public static final class ReplayListData implements InterfaceC2508409lX {
        public static final C2517609n1 Companion = new Object() { // from class: X.09n1
        };
        public static final InterfaceC21248117ym<ReplayListData> META;
        public static final InterfaceC21252217zR meta_all_replay;

        @SerializedName("all_replay")
        public List<? extends EpisodeGroup> _allReplayGroup;
        public transient FlexDataNode dataNode;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ReplayListData(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
            if (this._allReplayGroup == null) {
                this._allReplayGroup = new ArrayList();
            }
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        public final List<EpisodeGroup> getAllReplayGroup() {
            return this._allReplayGroup;
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public final List<EpisodeGroup> get_allReplayGroup() {
            return this._allReplayGroup;
        }

        public final void setAllReplayGroup(List<? extends EpisodeGroup> list) {
            this._allReplayGroup = list;
        }

        public final void set_allReplayGroup(List<? extends EpisodeGroup> list) {
            this._allReplayGroup = list;
        }

        public ReplayListData() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.09n1] */
        static {
            C21247917yk c21247917yk = new C21247917yk("all_replay", 1, new C1607280rop(new C21247617yh("webcast.api.show.GetReplayListResponse.ResponseData.ReplayInfo")), AFLambdaS301S0000000_5.get$arr$(1009));
            meta_all_replay = c21247917yk;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ReplayListData.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.show.GetReplayListResponse.ResponseData");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            META = new C21247717yi(ReplayListData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    /* loaded from: classes51.dex */
    public static final class GetMoreReplayListResponse implements InterfaceC2508409lX {
        public static final C2517509n0 Companion = new Object() { // from class: X.09n0
        };
        public static final InterfaceC21248117ym<GetMoreReplayListResponse> META;
        public static final InterfaceC21252217zR meta_cursor;
        public static final InterfaceC21252217zR meta_extra;
        public static final InterfaceC21252217zR meta_has_more;
        public static final InterfaceC21252217zR meta_info_list;
        public static final InterfaceC21252217zR meta_type_name;

        @SerializedName("cursor")
        public Long _cursor;

        @SerializedName(MiPushMessage.KEY_EXTRA)
        public ReplayListExtra _extra;

        @SerializedName("has_more")
        public boolean _hasMore;

        @SerializedName("info_list")
        public List<? extends Episode> _moreEpisodes;

        @SerializedName("type_name")
        public String _typeName;
        public transient FlexDataNode dataNode;

        public static /* synthetic */ void getDataNode$annotations() {
        }

        public final Long getCursor() {
            return this._cursor;
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public final ReplayListExtra getExtra() {
            return this._extra;
        }

        public final boolean getHasMore() {
            return this._hasMore;
        }

        public final List<Episode> getMoreEpisodes() {
            return this._moreEpisodes;
        }

        public final String getTypeName() {
            return this._typeName;
        }

        public final Long get_cursor() {
            return this._cursor;
        }

        public final ReplayListExtra get_extra() {
            return this._extra;
        }

        public final boolean get_hasMore() {
            return this._hasMore;
        }

        public final List<Episode> get_moreEpisodes() {
            return this._moreEpisodes;
        }

        public final String get_typeName() {
            return this._typeName;
        }

        public final void setCursor(Long l) {
            this._cursor = l;
        }

        public final void setExtra(ReplayListExtra replayListExtra) {
            this._extra = replayListExtra;
        }

        public final void setHasMore(boolean z) {
            this._hasMore = z;
        }

        public final void setMoreEpisodes(List<? extends Episode> list) {
            this._moreEpisodes = list;
        }

        public final void setTypeName(String str) {
            this._typeName = str;
        }

        public final void set_cursor(Long l) {
            this._cursor = l;
        }

        public final void set_extra(ReplayListExtra replayListExtra) {
            this._extra = replayListExtra;
        }

        public final void set_hasMore(boolean z) {
            this._hasMore = z;
        }

        public final void set_moreEpisodes(List<? extends Episode> list) {
            this._moreEpisodes = list;
        }

        public final void set_typeName(String str) {
            this._typeName = str;
        }

        public GetMoreReplayListResponse() {
            this.dataNode = new ReflectiveFlexDataNode(this);
            this._cursor = 0L;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.09n0] */
        static {
            C21247917yk c21247917yk = new C21247917yk("info_list", 2, new C1607280rop(new C21247617yh("webcast.data.Episode")), AFLambdaS301S0000000_5.get$arr$(1006));
            meta_info_list = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("type_name", 1, C260390A2g.LIZJ, null);
            meta_type_name = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("has_more", 3, C260360A2d.LIZJ, null);
            meta_has_more = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("cursor", 4, C0A2Z.LIZJ, null);
            meta_cursor = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, new C21247617yh("webcast.api.show.ReplayListExtra"), AFLambdaS301S0000000_5.get$arr$(1005));
            meta_extra = c21247917yk5;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk5, c21247917yk, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetMoreReplayListResponse.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.show.GetMoreReplayListResponse.ResponseData");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 5);
            META = new C21247717yi(GetMoreReplayListResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public GetMoreReplayListResponse(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            this._cursor = 0L;
            getDataNode().initWith(reader, META);
            if (this._moreEpisodes == null) {
                this._moreEpisodes = new ArrayList();
            }
        }
    }
}
