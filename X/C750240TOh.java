package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.live.LiveModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750240TOh {
    public static CommerceModel LIZ(AwemeDraft awemeDraft) {
        String commerceData;
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        CommerceModel commerce = awemeDraft.LJJIJ().getCommerce();
        LiveModel live = awemeDraft.LJJIJ().getLive();
        if (commerce != null) {
            commerceData = commerce.getCommerceData();
        } else {
            commerceData = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[buildTransferData]: commerceData = ");
        sb.append(commerceData);
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (commerceData != null && commerceData.length() != 0) {
            return C2317371Fga.LJIIJJI.buildCommerceModel(commerceData, live);
        }
        return commerce;
    }
}
