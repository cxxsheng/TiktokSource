package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.profit.redpacket.RedPacketRushResult;
import com.bytedance.android.livesdk.chatroom.model.ILuckyBoxRushResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21074717Sk extends RedPacketRushResult {
    public final int LIZ;
    public final IImageModel LIZIZ;
    public final long LIZJ;
    public final ILuckyBoxRushResult.GiftGuide LIZLLL;

    public C21074717Sk(int i, String rewardName, IImageModel iImageModel, long j, ILuckyBoxRushResult.GiftGuide giftGuide, String dressId) {
        Intrinsics.checkNotNullParameter(rewardName, "rewardName");
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        this.LIZ = i;
        this.LIZIZ = iImageModel;
        this.LIZJ = j;
        this.LIZLLL = giftGuide;
    }
}
