package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C273050AgG implements IAutoPageChangeManager {
    public static final C273050AgG a = new C273050AgG();
    public static boolean b = true;

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final boolean isAutoPageChange() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final void reset() {
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final int triggerAutoPageChange(Context context, Bundle bundle, String reason, AbstractC904960ZVj abstractC904960ZVj, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return 3;
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final boolean isSlideUp() {
        return b;
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final void notifyPageChange(boolean z) {
        b = z;
    }

    @Override // com.bytedance.android.livesdk.chatroom.IAutoPageChangeManager
    public final void setSlideUp(boolean z) {
        b = z;
    }
}
