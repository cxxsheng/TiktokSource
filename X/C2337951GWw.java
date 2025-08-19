package X;

import com.bytedance.android.monitorV2.base.BaseNativeInfo;
import com.bytedance.android.monitorV2.event.CommonEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2337951GWw {
    public static CommonEvent LIZ(String eventType, BaseNativeInfo baseNativeInfo) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return LIZIZ(eventType, baseNativeInfo, null);
    }

    public static CommonEvent LIZIZ(String eventType, BaseNativeInfo baseNativeInfo, Function1 function1) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        CommonEvent commonEvent = new CommonEvent(eventType);
        commonEvent.LJIILL = baseNativeInfo;
        if (function1 != null) {
            function1.invoke(commonEvent);
        }
        commonEvent.LIZIZ();
        return commonEvent;
    }
}
