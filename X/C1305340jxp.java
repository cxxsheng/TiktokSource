package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.teen.base.utils.TeenPopoverHelper;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0jxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305340jxp {
    public static void LIZ() {
        Integer numValueOf;
        TeenPopoverHelper teenPopoverHelper = TeenPopoverHelper.LJ;
        if (teenPopoverHelper != null) {
            EventBus eventBus = EventBus.getDefault();
            if (eventBus.isRegistered(teenPopoverHelper)) {
                eventBus.unregister(teenPopoverHelper);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reset currentPopover?.popoverTag:");
        TeenPopoverHelper teenPopoverHelper2 = TeenPopoverHelper.LJ;
        if (teenPopoverHelper2 != null) {
            numValueOf = Integer.valueOf(teenPopoverHelper2.LIZIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append('\n');
        sb.append(Log.getStackTraceString(new Exception()));
        CrashlyticsWrapper.log(4, "TeenPopoverHelper", StringBuilderCache.release(sb));
        TeenPopoverHelper.LJ = null;
    }
}
