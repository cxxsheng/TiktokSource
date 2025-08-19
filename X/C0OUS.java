package X;

import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OUS, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OUS {
    public final String LIZ;

    public C0OUS(String innerTag) {
        IECHostAppInfo iECHostAppInfo;
        Intrinsics.checkNotNullParameter(innerTag, "innerTag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Card");
        sb.append(innerTag);
        this.LIZ = StringBuilderCache.release(sb);
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null && (iECHostAppInfo = iECHostService.getIECHostAppInfo()) != null && !iECHostAppInfo.isDebug()) {
            iECHostAppInfo.isLocalTest();
        }
    }
}
