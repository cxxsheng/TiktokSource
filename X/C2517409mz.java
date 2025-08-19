package X;

import com.bytedance.android.livesdk.chatroom.vs_base.api.ReplayListApi;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayInfoApi;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayVideoInfoApi;
import com.bytedance.android.livesdk.chatroom.vs_base.model.message.VSMatchHighLightMessage;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2517409mz extends AbstractC21246917ya {
    public static final C09TD LJ = new AbstractC21247017yb(0) { // from class: X.09TD
        @Override // X.AbstractC21247017yb
        public final AbstractC21246917ya LIZ() {
            return C2517409mz.LJFF;
        }
    };
    public static final C2517409mz LJFF = new C2517409mz();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{ReplayInfoApi.IMainEpisodeInfoResponseData.class, VSMatchHighLightMessage.class, ReplayListApi.ReplayListData.class, ReplayListApi.GetMoreReplayListResponse.class, ReplayListApi.GetSeriesReplayListResponse.class, ReplayInfoApi.IEpisodeInfoResponseData.class, ReplayInfoApi.EpisodeInfoResponseData.class, ReplayVideoInfoApi.EpisodeInfoResponseData.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.show.EpisodeInfoResponse.ResponseData", "webcast.im.MatchHighLightPointMessage", "webcast.api.show.GetReplayListResponse.ResponseData", "webcast.api.show.GetMoreReplayListResponse.ResponseData", "webcast.api.show.GetSeriesReplayListResponse.ResponseData"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        ReplayInfoApi.IMainEpisodeInfoResponseData.Companion.getClass();
        VSMatchHighLightMessage.Companion.getClass();
        ReplayListApi.ReplayListData.Companion.getClass();
        ReplayListApi.GetMoreReplayListResponse.Companion.getClass();
        ReplayInfoApi.EpisodeInfoResponseData.Companion.getClass();
        InterfaceC21248117ym<ReplayInfoApi.EpisodeInfoResponseData> interfaceC21248117ym = ReplayInfoApi.EpisodeInfoResponseData.META;
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(ReplayInfoApi.IMainEpisodeInfoResponseData.class, C2517309my.LIZJ), TuplesKt.to(VSMatchHighLightMessage.class, VSMatchHighLightMessage.Companion.LIZJ), TuplesKt.to(ReplayListApi.ReplayListData.class, ReplayListApi.ReplayListData.META), TuplesKt.to(ReplayListApi.GetMoreReplayListResponse.class, ReplayListApi.GetMoreReplayListResponse.META), TuplesKt.to(ReplayListApi.GetSeriesReplayListResponse.class, ReplayListApi.GetSeriesReplayListResponse.e), TuplesKt.to(ReplayInfoApi.IEpisodeInfoResponseData.class, interfaceC21248117ym), TuplesKt.to(ReplayInfoApi.EpisodeInfoResponseData.class, interfaceC21248117ym), TuplesKt.to(ReplayVideoInfoApi.EpisodeInfoResponseData.class, ReplayVideoInfoApi.EpisodeInfoResponseData.d));
    }
}
