package X;

import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15oc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20675515oc {
    @JvmStatic
    public static final boolean LIZ(ShareParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.getEpisodeId() != 0 && !params.isMergeVS()) {
            return true;
        }
        return false;
    }
}
