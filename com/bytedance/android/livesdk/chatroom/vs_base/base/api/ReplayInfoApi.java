package com.bytedance.android.livesdk.chatroom.vs_base.base.api;

import X.C07WH;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2517309my;
import X.C2517709n2;
import X.C941030aUE;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes34.dex */
public interface ReplayInfoApi {

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IEpisodeInfoResponseData extends FlexModel<IEpisodeInfoResponseData> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);
    }

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface IMainEpisodeInfoResponseData extends InterfaceC21248217yn<IEpisodeInfoResponseData>, IEpisodeInfoResponseData {
        public static final C2517309my Companion = C2517309my.LIZ;

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayInfoApi.IEpisodeInfoResponseData, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayInfoApi.IEpisodeInfoResponseData, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        @Override // X.InterfaceC21248217yn
        /* synthetic */ Object getFlexInstance();

        Long getLongVideoId();

        void setLongVideoId(Long l);
    }

    @GET("/webcast/show/episode/room_to_replay/")
    Observable<C941030aUE<EpisodeInfoResponseData>> getReplayInfoByRoomId(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) String str);

    @GET("/webcast/show/episode/room_to_replay/")
    Observable<C941030aUE<EpisodeInfoResponseData>> getReplayInfoByRoomIdWithMatch(@Query("room_id") long j, @Query("match_id") long j2, @Query(Scene.SCENE_SERVICE) String str);

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    /* loaded from: classes51.dex */
    public static final class EpisodeInfoResponseData extends FlexModelBase<IEpisodeInfoResponseData> implements IEpisodeInfoResponseData, InterfaceC2508409lX, C07WH {
        public static final C2517709n2 Companion = new Object() { // from class: X.09n2
        };
        public static final InterfaceC21248117ym<EpisodeInfoResponseData> META;
        public static final InterfaceC21252217zR meta_episode;
        public static final InterfaceC21252217zR meta_episodes;

        @SerializedName("episode")
        public Episode episode;
        public NullableCachedModelProperty<Episode> episodeDelegate;

        @SerializedName("episodes")
        public List<? extends Episode> episodeList;

        public final Episode getEpisode() {
            return this.episodeDelegate.getValue();
        }

        public final List<Episode> getEpisodeList() {
            return (List) getDataNode().get(meta_episodes, new ArrayList());
        }

        public final void setEpisode(Episode episode) {
            this.episodeDelegate.setValue(episode);
        }

        public final void setEpisodeList(List<? extends Episode> list) {
            getDataNode().set(meta_episodes, list);
        }

        public EpisodeInfoResponseData() {
            super(IEpisodeInfoResponseData.class);
            this.episodeDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_episode, null);
        }

        public final Long getLongVideoId() {
            IMainEpisodeInfoResponseData iMainEpisodeInfoResponseData = (IMainEpisodeInfoResponseData) castToOrNull(IMainEpisodeInfoResponseData.class);
            if (iMainEpisodeInfoResponseData != null) {
                return iMainEpisodeInfoResponseData.getLongVideoId();
            }
            return null;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [X.09n2] */
        static {
            C21247917yk c21247917yk = new C21247917yk("episode", 1, new C21247617yh("webcast.data.Episode"), AFLambdaS301S0000000_5.get$arr$(1010));
            meta_episode = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("episodes", 2, new C1607280rop(new C21247617yh("webcast.data.Episode")), AFLambdaS301S0000000_5.get$arr$(1011));
            meta_episodes = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EpisodeInfoResponseData.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.show.EpisodeInfoResponse.ResponseData");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247817yj(EpisodeInfoResponseData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public EpisodeInfoResponseData(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.episodeDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_episode, null);
            getDataNode().initWith(reader, META);
        }
    }
}
