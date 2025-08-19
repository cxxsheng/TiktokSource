package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MWH {
    public static void LIZ(RemoteImageView remoteImageView, String str, String callerId) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        if (str != null && str.length() != 0 && remoteImageView != null) {
            FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView);
            frescoLoadParams.LIZLLL = str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cause_");
            sb.append(callerId);
            frescoLoadParams.setCallerId(StringBuilderCache.release(sb));
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }
}
