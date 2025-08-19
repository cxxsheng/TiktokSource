package X;

import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameStrategyInfo;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GetGameFeedResponse;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.09UY, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09UY extends AbstractC21246917ya {
    public static final C09UV LJ;
    public static final C09UY LJFF = new C09UY();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{GameFeedItem.class, C2454809ct.class, GameFeedTabInfo.class, GameStrategyInfo.class, GetGameFeedResponse.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.data.GameFeedItem", "webcast.data.GameAwemeStruct", "webcast.data.GameFeedTabInfo", "webcast.gamecp.api.GameStrategyInfo", "webcast.game_distribute.api.GetGameFeedResponse.Data"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09UV] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09UV
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C09UY.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(GameFeedItem.class, GameFeedItem.g), TuplesKt.to(C2454809ct.class, C2454809ct.e), TuplesKt.to(GameFeedTabInfo.class, GameFeedTabInfo.h), TuplesKt.to(GameStrategyInfo.class, GameStrategyInfo.d), TuplesKt.to(GetGameFeedResponse.class, GetGameFeedResponse.h));
    }
}
