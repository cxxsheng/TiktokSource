package X;

import Y.AObjectS166S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.panel.BaseChatPanelComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ujY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719330ujY extends AbstractC1719350uja implements InterfaceC1719380ujd {
    @Override // X.InterfaceC1719380ujd
    public final void LIZ(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // X.AbstractC1719350uja, com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        LiveData liveData;
        super.onCreate();
        BaseChatPanelComponent.BaseChatLiveData baseChatLiveDataLIZ = C1719300ujV.LIZ(this);
        if (baseChatLiveDataLIZ != null && (liveData = (LiveData) baseChatLiveDataLIZ.LIZ.getValue()) != null) {
            liveData.observe(this, new AObjectS166S0100000_29(this, 289));
        }
    }
}
