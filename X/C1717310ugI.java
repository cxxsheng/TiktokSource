package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.AnchorType;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.ChatPopStrategy;
import com.ss.android.ugc.aweme.im.business.chat.root.components.panel.PopTipComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ugI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717310ugI extends BaseImComponent implements InterfaceC1719600ujz {
    public final SessionInfo g;

    @Override // X.InterfaceC1719600ujz
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent
    public final void LJIILL() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1719600ujz
    public final AnchorType LIZLLL() {
        return AnchorType.CameraChannel;
    }

    @Override // X.InterfaceC1719600ujz
    public final String LJII() {
        return C0FEA.LIZ(R.string.__res_0x7f1145dd);
    }

    @Override // X.InterfaceC1719600ujz
    public final int getPriority() {
        return ChatPopStrategy.SeeOnce.getPriority();
    }

    @Override // X.InterfaceC1719600ujz
    public final void LJIIJJI() {
        C1754050vdY.LJ().LIZ.storeBoolean("only_see_once_tips", true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onCreate() {
        super.onCreate();
        PopTipComponent popTipComponent = (PopTipComponent) LJIILJJIL(PopTipComponent.class);
        if (popTipComponent != null) {
            popTipComponent.LJIJI(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.components.common.BaseImComponent, X.AbstractC1719810ukK
    public final void onDestroy() {
        super.onDestroy();
        PopTipComponent popTipComponent = (PopTipComponent) LJIILJJIL(PopTipComponent.class);
        if (popTipComponent != null) {
            popTipComponent.LJIJJ(this);
        }
    }

    @Override // X.InterfaceC1719600ujz
    public final C1717330ugK canShow() {
        boolean zLIZ = C1712670uYo.LIZ(this.g);
        Map<String, C1705260uMr> map = C1705250uMq.LIZ;
        SessionInfo sessionInfo = this.g;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isDisableSendRecordMedia:");
        sb.append(zLIZ);
        sb.append(", showOnlySeeOnceBubble:");
        sb.append(false);
        return new C1717330ugK(false, StringBuilderCache.release(sb));
    }

    public C1717310ugI(GroupSessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.g = sessionInfo;
    }
}
