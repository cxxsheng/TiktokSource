package X;

import com.bytedance.android.live.recharge.model.NoPasswordFansConfigType;
import com.bytedance.android.live.recharge.nopassword.NoPasswordScene;
import com.bytedance.android.live.recharge.utils.ChargeScene;
import java.util.HashSet;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17io, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21149117io {
    public final C21149617it LIZ;
    public final HashSet<NoPasswordScene> LIZIZ;

    public C21149117io(C21149617it settingStrategy) {
        Intrinsics.checkNotNullParameter(settingStrategy, "settingStrategy");
        this.LIZ = settingStrategy;
        this.LIZIZ = SetsKt__SetsKt.hashSetOf(NoPasswordScene.SCENE_PK, NoPasswordScene.SCENE_FANS_CLUB_JOIN, NoPasswordScene.SCENE_FANS_CLUB_SEND_GIFT);
    }

    public final NoPasswordScene LIZ(C21155217jn params) {
        long j;
        C21150017ix c21150017ix;
        Intrinsics.checkNotNullParameter(params, "params");
        if (C17QO.LIZIZ() && Intrinsics.areEqual(ChargeScene.GIFT_NO_BALANCE.getValue(), params.LJII) && (c21150017ix = params.LJIIIZ) != null && c21150017ix.LJFF > 0 && c21150017ix != null && c21150017ix.LJII != null) {
            return NoPasswordScene.SCENE_PK;
        }
        if (C17QO.LIZJ(params)) {
            getClass();
            C21149217ip c21149217ip = C21146917iS.LIZ;
            if (c21149217ip.LJFF.getType() == NoPasswordFansConfigType.TYPE_PAY_AND_JOIN.getValue() || c21149217ip.LJFF.getType() == NoPasswordFansConfigType.TYPE_AUTO_SEND_PANEL_LIGHT_BOARD.getValue()) {
                return NoPasswordScene.SCENE_FANS_CLUB_JOIN;
            }
        }
        if (C17QO.LIZ(params)) {
            C21150017ix c21150017ix2 = params.LJIIIZ;
            if (c21150017ix2 != null) {
                j = c21150017ix2.LJ;
            } else {
                j = 0;
            }
            getClass();
            C21149217ip c21149217ip2 = C21146917iS.LIZ;
            if (c21149217ip2.LJFF.getType() == NoPasswordFansConfigType.TYPE_AUTO_SEND_PANEL_LIGHT_BOARD.getValue() && j > 0 && c21149217ip2.LJFF.getGiftIds().contains(Long.valueOf(j))) {
                return NoPasswordScene.SCENE_FANS_CLUB_SEND_GIFT;
            }
        }
        return NoPasswordScene.SCENE_UNKNOWN;
    }
}
