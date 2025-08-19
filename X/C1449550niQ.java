package X;

import android.net.Uri;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0niQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1449550niQ implements InterfaceC1241640iJ5 {
    @Override // X.InterfaceC1241640iJ5
    public final String getLiveCoreVersion() {
        return "19.3.0.6";
    }

    @Override // X.InterfaceC1241640iJ5
    public final boolean predicateCanHandle(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (LiveInitAssistant.INSTANCE.optimizeConfig().getHandleSchemaOpt()) {
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
            if (iBaseLiveActionHandler == null) {
                return false;
            }
            return iBaseLiveActionHandler.predicateCanHandle(uri);
        }
        IBaseLiveActionHandler iBaseLiveActionHandler2 = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
        if (iBaseLiveActionHandler2 == null) {
            return false;
        }
        return iBaseLiveActionHandler2.canHandle(uri);
    }
}
