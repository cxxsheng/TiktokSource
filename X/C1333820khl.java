package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0khl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333820khl {
    @JvmStatic
    public static final void LIZ(final Object obj, final String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        QExecutor.INSTANCE.LIZIZ().post(new Runnable() { // from class: X.01aT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("from", from));
                Object obj2 = obj;
                if (obj2 != null) {
                    mapMutableMapOf.put("type", obj2.toString());
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_label_monitor", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.base.ui.TagLayoutRecord", "com.ss.android.ugc.aweme.base.ui.TagLayoutRecord$record$1", "run", "()V", "0");
            }
        });
    }
}
