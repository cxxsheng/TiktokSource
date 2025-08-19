package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05vr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1553205vr extends GameAbsInteractionDelegate {
    @Override // com.bytedance.android.livesdk.chatroom.game.GameAbsInteractionDelegate
    public final void LIZLLL(View rootView, Bundle bundle) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LIZLLL(rootView, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1553205vr(RoomContext roomContext, DataCenter dataCenter, InterfaceC1546405ul fragmentCallback) {
        super(roomContext, dataCenter, fragmentCallback);
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(fragmentCallback, "fragmentCallback");
    }
}
