package X;

import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V5V, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V5V {
    public static final void LIZ(String str, Function1<? super String, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (ILiveSplitEnterRoomUtils.Utils.INSTANCE.isNotNullOrEmpty(str) && str != null) {
            block.invoke(str);
        }
    }
}
