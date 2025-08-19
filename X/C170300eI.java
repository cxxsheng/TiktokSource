package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;

@ABKey("recommend_feed_duplicate_consumption_record_count")
/* renamed from: X.00eI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C170300eI {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "recommend_feed_duplicate_consumption_record_count", 31744, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
}
