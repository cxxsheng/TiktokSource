package X;

import com.ss.android.ugc.aweme.im.business.chat.root.RipsGroupRootImComponent;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import com.ss.android.ugc.aweme.im.sdk.components.common.LiveDataComponent;
import com.ss.android.ugc.aweme.im.sdk.components.panel.BaseChatPanelComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ujV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719300ujV {
    public static final BaseChatPanelComponent.BaseChatLiveData LIZ(BaseImComponent baseImComponent) {
        BaseChatPanelComponent.BaseChatLiveData baseChatLiveData;
        Intrinsics.checkNotNullParameter(baseImComponent, "<this>");
        LiveDataComponent liveDataComponent = (LiveDataComponent) baseImComponent.LJIILJJIL(BaseChatPanelComponent.class);
        if (liveDataComponent != null && (baseChatLiveData = (BaseChatPanelComponent.BaseChatLiveData) liveDataComponent.LJIJ()) != null) {
            return baseChatLiveData;
        }
        LiveDataComponent liveDataComponent2 = (LiveDataComponent) baseImComponent.LJIILJJIL(RipsGroupRootImComponent.class);
        if (liveDataComponent2 == null) {
            return null;
        }
        return (BaseChatPanelComponent.BaseChatLiveData) liveDataComponent2.LJIJ();
    }
}
