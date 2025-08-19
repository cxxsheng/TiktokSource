package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.internal.Intrinsics;

@ABKey("search_snapboost_config_filename")
/* renamed from: X.00pk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C241300pk {
    public static final String LIZ;

    static {
        String stringValue = ABManager.getInstance().getStringValue(true, "search_snapboost_config_filename", 31744, "snapboost_search_brief.txt");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        LIZ = stringValue;
    }
}
