package X;

import Y.AFunctionS469S0100000_37;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.profit.lottery.plugin.VCDLotteryPlugin$onLoad$1;
import com.bytedance.android.live.profit.lottery.plugin.VCDLotteryPlugin$onLoad$2;
import com.bytedance.android.livesdk.revenue.user.RevVcdAuthorizationSource;
import io.reactivex.Single;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21069917Qo implements InterfaceC21069517Qk {
    public final Context LIZ;
    public final InterfaceC1642330sjM LIZIZ;

    @Override // X.InterfaceC21069517Qk
    public final void onUnload() {
    }

    public final Single LIZLLL() {
        Single<Boolean> singleJust;
        IBaseUser owner;
        if (!this.LIZIZ.isAnchor() && C1641000shD.LIZ()) {
            if (C1641000shD.LIZ() && C17R6.LIZJ() != null && C17R6.LIZJ().LIZ() && (owner = this.LIZIZ.k6().getOwner()) != null && owner.isVcdAdversaryContentAuthorized()) {
                singleJust = Single.just(Boolean.TRUE);
                Intrinsics.checkNotNull(singleJust);
            } else if (this.LIZ instanceof FragmentActivity) {
                singleJust = ((C17PT) C658270Pl8.LIZ(C17PT.class)).U90((FragmentActivity) this.LIZ, RevVcdAuthorizationSource.LotteryParticipate);
            } else {
                singleJust = Single.just(Boolean.FALSE);
                Intrinsics.checkNotNull(singleJust);
            }
        } else {
            singleJust = Single.just(Boolean.TRUE);
            Intrinsics.checkNotNull(singleJust);
        }
        Single<R> map = singleJust.map(new AFunctionS469S0100000_37((Function1) AFLambdaS356S0000000_4.get$arr$(74), 2));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC21069517Qk
    public final void LIZIZ(Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
    }

    @Override // X.InterfaceC21069517Qk
    public final boolean LIZJ(InterfaceC1476180oPN lottery) {
        Intrinsics.checkNotNullParameter(lottery, "lottery");
        return false;
    }

    @Override // X.InterfaceC21069517Qk
    public final void LIZ(C21070117Qq lotteryContext) {
        Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
        lotteryContext.gj0().LIZJ().LIZIZ(new VCDLotteryPlugin$onLoad$1(this));
        lotteryContext.al1().LIZJ().LIZIZ(new VCDLotteryPlugin$onLoad$2(this));
    }

    public C21069917Qo(Context context, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.LIZ = context;
        this.LIZIZ = roomDataService;
    }
}
