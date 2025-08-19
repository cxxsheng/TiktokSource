package X;

import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309190BxS extends AbstractC309220BxV {
    public final IGuestBattleInfo LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C309190BxS(IGuestBattleInfo battleInfo) {
        super("GetInfo");
        Intrinsics.checkNotNullParameter(battleInfo, "battleInfo");
        this.LIZIZ = battleInfo;
    }
}
