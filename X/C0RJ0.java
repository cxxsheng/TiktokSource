package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJ0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJ0 {
    public static final void LIZ(EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (shortVideoContext == null) {
            return;
        }
        eventMapBuilder.appendParam("effect_lazy_load", Intrinsics.areEqual(shortVideoContext.getEditReportModel().getEffectLazyLoad(), Boolean.TRUE) ? 1 : 0);
        Long effectLazyLoadTime = shortVideoContext.getEditReportModel().getEffectLazyLoadTime();
        if (effectLazyLoadTime != null && effectLazyLoadTime.longValue() > 0) {
            jLongValue = effectLazyLoadTime.longValue();
        } else {
            jLongValue = -1;
        }
        eventMapBuilder.appendParam("effect_lazy_load_duration", jLongValue);
    }
}
