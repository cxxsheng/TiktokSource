package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.ss.android.ugc.aweme.ad.bridge.api.annotation.AdBridge;
import kotlin.jvm.internal.Intrinsics;

@AdBridge(desc = "打开六九分屏，支持h5&lynx", group = {1}, name = "openPopup", owner = "chenlong.sytm")
/* renamed from: X.0qPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553310qPm extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "openPopup";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1553310qPm(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x0175  */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.bytedance.ies.android.rifle.loader.IRifleContainerPopUpHandler] */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r14, X.InterfaceC537170KvI r15) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1553310qPm.handle(org.json.JSONObject, X.0KvI):void");
    }
}
