package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("ai_search_post_entry_text")
/* renamed from: X.00zT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C301600zT {
    public static final String LIZ;

    static {
        String stringValue = ABManager.getInstance().getStringValue(true, "ai_search_post_entry_text", 31744, "发布");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
