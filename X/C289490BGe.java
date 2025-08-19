package X;

import com.bytedance.android.live.core.setting.LIVE_OFF_WEBCAST_TAB_API;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289490BGe extends C2284821EOn {
    public static final boolean LIZLLL;

    static {
        Boolean value = LIVE_OFF_WEBCAST_TAB_API.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZLLL = value.booleanValue();
    }
}
