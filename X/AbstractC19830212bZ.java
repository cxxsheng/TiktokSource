package X;

import com.bytedance.android.livesdkapi.room.controller.ILiveMergeRoomController;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12bZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC19830212bZ implements ILiveMergeRoomController {
    public IRoomState a;

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onEnterRoomPrepared() {
        ILiveMergeRoomController.DefaultImpls.onEnterRoomPrepared(this);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onP0WidgetLoadFinished() {
        ILiveMergeRoomController.DefaultImpls.onP0WidgetLoadFinished(this);
    }

    public final boolean LJIIIIZZ() {
        if (this.a != null) {
            return true;
        }
        return false;
    }

    public final IRoomState LJI() {
        IRoomState iRoomState = this.a;
        if (iRoomState != null) {
            return iRoomState;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentRoomState");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificViewAttached(String str) {
        ILiveMergeRoomController.DefaultImpls.onSpecificViewAttached(this, str);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificWidgetLoadFinished(String str) {
        ILiveMergeRoomController.DefaultImpls.onSpecificWidgetLoadFinished(this, str);
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    @Deprecated(message = "请使用onSpecificBehaviorLoad，extraData 为上车消息携带业务参数", replaceWith = @ReplaceWith(expression = "onSpecificBehaviorLoad(behaviorClassName, isFold, isFromMsg, \"\")", imports = {"com.bytedance.android.livesdkapi.room.controller.ILiveRoomController.onSpecificBehaviorLoad"}))
    public void LJ(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public void onSpecificBehaviorUnload(String behaviorClassName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.ILiveRoomController
    public final void onSpecificBehaviorLoad(String behaviorClassName, boolean z, boolean z2, String extraData) {
        Intrinsics.checkNotNullParameter(behaviorClassName, "behaviorClassName");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        LJ(behaviorClassName, z, z2);
    }
}
