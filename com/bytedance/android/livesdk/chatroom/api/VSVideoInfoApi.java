package com.bytedance.android.livesdk.chatroom.api;

import X.C0ABJ;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C941030aUE;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public interface VSVideoInfoApi {
    @GET("/webcast/show/episode/info/")
    Observable<C941030aUE<Episode>> getCastScreenInfo(@Query("episode_id") long j, @Query(Scene.SCENE_SERVICE) String str, @Query("enter_type") String str2, @Query("live_reason") String str3, @Query("enter_source") String str4, @Query("enter_source_extra") String str5);

    @GET("/webcast/show/episode/preload/")
    Observable<C941030aUE<EpisodeInfoResponseData>> preGetEpisode(@Query("episode_id") Long l, @Query(Scene.SCENE_SERVICE) String str, @Query("enter_type") String str2, @Query("live_reason") String str3, @Query("enter_source") String str4, @Query("enter_source_extra") String str5, @Query("episode_ids") String str6);

    @PbRequest("room")
    @GET("/webcast/show/schema_info/preload/")
    Observable<C941030aUE<C0ABJ>> preQueryVSRoomData(@Query("user_id") long j, @Query("enter_source") String str);

    @ProtoMessage("webcast.api.show.EpisodeInfoResponse.ResponseData")
    public static final class EpisodeInfoResponseData implements InterfaceC2508409lX {
        public static final C21247717yi d;
        public final transient ReflectiveFlexDataNode a;

        @SerializedName("episode")
        public Episode b;

        @SerializedName("episodes")
        public List<? extends Episode> c;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public EpisodeInfoResponseData(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.a = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, d);
            if (this.c == null) {
                this.c = new ArrayList();
            }
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.a;
        }

        public EpisodeInfoResponseData() {
            this.a = new ReflectiveFlexDataNode(this);
        }

        static {
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("episode", 1, new C21247617yh("webcast.data.Episode"), AFLambdaS301S0000000_5.get$arr$(707)), new C21247917yk("episodes", 2, new C1607280rop(new C21247617yh("webcast.data.Episode")), AFLambdaS301S0000000_5.get$arr$(708))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(EpisodeInfoResponseData.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.api.show.EpisodeInfoResponse.ResponseData");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            d = new C21247717yi(EpisodeInfoResponseData.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }
}
