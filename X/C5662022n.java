package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5662022n {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Integer num, final String str, final Integer num2, final String str2, final boolean z, final Integer num3) {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01yF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(z)));
                String str3 = str;
                String str4 = str2;
                Integer num4 = num2;
                Integer num5 = num3;
                Integer num6 = num;
                if (str3 != null) {
                    eventMapBuilderNewBuilder.appendParam("aweme_id", str3);
                }
                if (str4 != null) {
                    eventMapBuilderNewBuilder.appendParam("err_msg", str4);
                }
                if (num4 != null) {
                    eventMapBuilderNewBuilder.appendParam("expect_index", num4.intValue());
                }
                if (num5 != null) {
                    eventMapBuilderNewBuilder.appendParam("actual_index", num5.intValue());
                }
                if (num6 != null) {
                    eventMapBuilderNewBuilder.appendParam("aweme_type", num6.intValue());
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                C1002310c54.LIZJ("nearby_c2_feed_insert_result", mapBuilder);
            }
        });
    }
}
