package X;

import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309140BxN extends AbstractC309220BxV {
    public final IGuestBattleInfo LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C309140BxN(IGuestBattleInfo battleInfo) {
        super("PauseMsg");
        Intrinsics.checkNotNullParameter(battleInfo, "battleInfo");
        this.LIZIZ = battleInfo;
    }
}
