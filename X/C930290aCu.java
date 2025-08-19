package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.base.component.monitor.LiveComponentShowMonitorExp;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.live.NewLiveRoomStruct;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930290aCu implements C197Z {
    public final String LIZIZ;
    public AwemeRawAd LIZJ;
    public Long LIZLLL;

    public C930290aCu(String widgetName) {
        Intrinsics.checkNotNullParameter(widgetName, "widgetName");
        this.LIZIZ = widgetName;
    }

    @Override // X.C197Z
    public final void LIZIZ(Aweme aweme) {
        Long lValueOf;
        NewLiveRoomStruct newRoomStruct;
        this.LIZJ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (aweme != null && (newRoomStruct = aweme.getNewRoomStruct()) != null) {
            lValueOf = Long.valueOf(newRoomStruct.id);
        } else {
            lValueOf = null;
        }
        this.LIZLLL = lValueOf;
    }

    @Override // X.C197Z
    public final boolean LIZ(Aweme aweme) {
        NewLiveRoomStruct newRoomStruct;
        Long l = this.LIZLLL;
        Long lValueOf = null;
        if (l == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.LIZIZ);
            sb.append("] step: component render data is not record");
            AdALogHelper.LIZIZ("LiveAdWidgetShowMonitor", StringBuilderCache.release(sb));
            Lazy lazy = ComponentTraceHelper.LIZ;
            String componentName = this.LIZIZ;
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            ComponentTraceHelper.LIZLLL.post(new RunnableC929270aBG(1, aweme, null, componentName));
            return true;
        }
        if (aweme != null && (newRoomStruct = aweme.getNewRoomStruct()) != null) {
            lValueOf = Long.valueOf(newRoomStruct.id);
        }
        if (!Intrinsics.areEqual(l, lValueOf)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(this.LIZIZ);
            sb2.append("] step: component render data is not playing");
            AdALogHelper.LIZIZ("LiveAdWidgetShowMonitor", StringBuilderCache.release(sb2));
            Lazy lazy2 = ComponentTraceHelper.LIZ;
            String componentName2 = this.LIZIZ;
            AwemeRawAd awemeRawAd = this.LIZJ;
            Intrinsics.checkNotNullParameter(componentName2, "componentName");
            ComponentTraceHelper.LIZLLL.post(new RunnableC929270aBG(3, aweme, awemeRawAd, componentName2));
            if (((Boolean) LiveComponentShowMonitorExp.LIZ.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
