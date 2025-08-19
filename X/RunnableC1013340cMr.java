package X;

import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1013340cMr implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C1670050tS4 c;
    public final /* synthetic */ Aweme d;

    public RunnableC1013340cMr(String str, String str2, C1670050tS4 c1670050tS4, Aweme aweme) {
        this.a = str;
        this.b = str2;
        this.c = c1670050tS4;
        this.d = aweme;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int awemeType;
        if (Intrinsics.areEqual(this.a, "homepage_fresh") && !StringUtilsKt.isNonNullOrEmpty(this.b) && this.c.getVisibility() == 0) {
            DmtTextView dmtTextView = this.c.a;
            CharSequence text = null;
            if (dmtTextView != null) {
                CharSequence text2 = dmtTextView.getText();
                int i2 = 0;
                if (text2 != null && text2.length() != 0) {
                    if (Intrinsics.areEqual("dual", C2401111IsM.LIZIZ.LLJILJILJ())) {
                        i = 7;
                        i2 = 1;
                    } else {
                        i = 1;
                    }
                    DmtTextView dmtTextView2 = this.c.a;
                    if (dmtTextView2 != null) {
                        text = dmtTextView2.getText();
                    }
                    int i3 = !C0XWY.LIZ(String.valueOf(text)) ? 1 : 0;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_fresh");
                    eventMapBuilderNewBuilder.appendParam("dual", i2);
                    Aweme aweme = this.d;
                    if (aweme != null) {
                        awemeType = aweme.getAwemeType();
                    } else {
                        awemeType = -1;
                    }
                    eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
                    eventMapBuilderNewBuilder.appendParam("label_type", i);
                    eventMapBuilderNewBuilder.appendParam("is_district", i3);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNull(mapBuilder);
                    C1002310c54.LIZJ("nearby_feed_distance_show", mapBuilder);
                }
            }
        }
    }
}
