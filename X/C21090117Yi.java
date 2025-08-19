package X;

import com.bytedance.android.live.profit.lottery.model.LotteryCandidateState__ProtoDecoder;
import com.bytedance.android.live.profit.lottery.model.LotteryConfigInfo__ProtoDecoder;
import com.bytedance.android.live.profit.lottery.model.LotteryGetConfigResult__ProtoDecoder;
import com.bytedance.android.live.profit.lottery.model.LotteryInfoSyncData;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.17Yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21090117Yi extends AbstractC21246917ya {
    public static final C2418109Su LJ;
    public static final C21090117Yi LJFF = new C21090117Yi();
    public final Set<Class<?>> LIZJ = SetsKt__SetsKt.setOf((Object[]) new Class[]{C21080817Ut.class, C21090317Yk.class, C21090517Ym.class, LotteryInfoSyncData.class});
    public final Set<String> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new String[]{"webcast.api.lottery.GetCandidateStateResult.Data", "webcast.api.lottery.GetLotteryConfigResult.Data", "webcast.data.LotteryConfig", "webcast.im.LotteryInfoSyncData"});

    @Override // X.AbstractC21246917ya
    public final Set<String> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC21246917ya
    public final Set<Class<?>> LIZJ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.09Su] */
    static {
        final int i = 0;
        LJ = new AbstractC21247017yb(i) { // from class: X.09Su
            @Override // X.AbstractC21247017yb
            public final AbstractC21246917ya LIZ() {
                return C21090117Yi.LJFF;
            }
        };
    }

    @Override // X.AbstractC21246917ya
    public final Map<Class<?>, InterfaceC21248117ym<?>> LIZ() {
        LotteryCandidateState__ProtoDecoder.Companion.getClass();
        LotteryGetConfigResult__ProtoDecoder.Companion.getClass();
        LotteryConfigInfo__ProtoDecoder.Companion.getClass();
        LotteryInfoSyncData.Companion.getClass();
        return MapsKt__MapsKt.hashMapOf(TuplesKt.to(C21080817Ut.class, LotteryCandidateState__ProtoDecoder.META), TuplesKt.to(C21090317Yk.class, LotteryGetConfigResult__ProtoDecoder.META), TuplesKt.to(C21090517Ym.class, LotteryConfigInfo__ProtoDecoder.META), TuplesKt.to(LotteryInfoSyncData.class, LotteryInfoSyncData.META));
    }
}
