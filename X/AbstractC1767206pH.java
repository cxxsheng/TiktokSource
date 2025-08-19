package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06pH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1767206pH extends LiveRecyclableWidget {
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public static void Ig(boolean z) {
        Float fValueOf = Float.valueOf(15.0f);
        if (z) {
            Object objProvideService = VSScopeUtil.INSTANCE.provideService(InterfaceC1767406pJ.class);
            Intrinsics.checkNotNull(objProvideService);
            ((InterfaceC1767406pJ) objProvideService).LIZ(true, null, Float.valueOf(36.0f), fValueOf, null);
        } else {
            Object objProvideService2 = VSScopeUtil.INSTANCE.provideService(InterfaceC1767406pJ.class);
            Intrinsics.checkNotNull(objProvideService2);
            ((InterfaceC1767406pJ) objProvideService2).LIZ(true, null, Float.valueOf(0.0f), fValueOf, null);
        }
    }
}
