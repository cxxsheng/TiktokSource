package X;

import android.os.Bundle;
import com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker;
import com.bytedance.android.live.room.api.screenrotation.entrance.judge.JudgeInit;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Qp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1902807Qp extends EntranceChecker {
    public final Bundle LJI;

    @Override // com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker
    public final void LJ() {
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker
    public final void LJFF() {
    }

    @Override // com.bytedance.android.live.room.api.screenrotation.entrance.EntranceChecker
    public final List<InterfaceC1903107Qs> LJI() {
        return JudgeInit.LIZIZ(this.LIZ, this.LIZIZ, this.LJI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1902807Qp(RoomContext roomContext, DataCenter dataCenter, Bundle playFragArgs) {
        super(roomContext, dataCenter);
        Intrinsics.checkNotNullParameter(playFragArgs, "playFragArgs");
        this.LJI = playFragArgs;
    }
}
