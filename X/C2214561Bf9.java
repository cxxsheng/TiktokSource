package X;

import android.view.View;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bf9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2214561Bf9 {
    public static void LIZ(View view) {
        IECLiveHybridComponent iECLiveHybridComponent;
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(R.id.gyx);
        if ((tag instanceof IECLiveHybridComponent) && (iECLiveHybridComponent = (IECLiveHybridComponent) tag) != null) {
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LigoViewManager");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("id: ");
            sb.append(view.getId());
            sb.append(" release component success");
            eCLoggerTag.i(StringBuilderCache.release(sb));
            iECLiveHybridComponent.release();
        }
    }
}
