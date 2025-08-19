package X;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0iCR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237520iCR {
    @JvmStatic
    public static final void LIZ() {
        LegoExecutor.INSTANCE.workExecutor(true).submit(new Runnable() { // from class: X.0i4V
            public CallbackRunnable _d_p;
            public final /* synthetic */ int a = 5;
            public final /* synthetic */ String b = "block SpanClick event -> FeedLiveShareService.getManageRoomService().disableClickEvent";

            @Override // java.lang.Runnable
            public final void run() {
                CrashlyticsWrapper.log(this.a, "DescLegacySpanClick", this.b);
            }
        });
    }
}
