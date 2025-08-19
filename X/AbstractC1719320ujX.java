package X;

import X.AbstractC1719310ujW;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ujX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1719320ujX<T extends AbstractC1719310ujW> extends LiveDataComponent<T> implements InterfaceC1719380ujd {
    public abstract void LJIJJ(GroupSessionInfo groupSessionInfo);

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1719380ujd
    public final void LIZ(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        LJIJJ((GroupSessionInfo) sessionInfo);
    }
}
