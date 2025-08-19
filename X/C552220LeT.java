package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0LeT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552220LeT extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C2FeedAbsFlow a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C552220LeT(CoroutineExceptionHandler.Key key, C2FeedAbsFlow c2FeedAbsFlow) {
        super(key);
        this.a = c2FeedAbsFlow;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext context, Throwable throwable) throws JSONException {
        Throwable th;
        Function0<Unit> function0;
        String message;
        if (throwable instanceof IOException) {
            th = throwable;
        } else {
            th = null;
        }
        if (th != null && (message = th.getMessage()) != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "request canceled", false, 2, (Object) null)) {
            return;
        }
        C2FeedAbsFlow c2FeedAbsFlow = this.a;
        C552230LeU c552230LeU = c2FeedAbsFlow.A.LIZIZ;
        if (c552230LeU.LIZIZ && c2FeedAbsFlow.D != 0) {
            c2FeedAbsFlow.bC0();
        } else {
            int i = c2FeedAbsFlow.B;
            int i2 = c552230LeU.LIZ;
            if (i < i2 && i2 > 0) {
                c2FeedAbsFlow.B = i + 1;
                C552240LeV c552240LeV = (C552240LeV) context.get(C552240LeV.b);
                if (c552240LeV != null && (function0 = c552240LeV.a) != null) {
                    function0.invoke();
                }
            } else {
                c2FeedAbsFlow.B = 0;
                c2FeedAbsFlow.bC0();
            }
        }
        this.a.Tl1(throwable);
        String eventType = this.a.getEventType();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" crashed when refresh data ");
        sb.append(throwable.getCause());
        sb.append(' ');
        sb.append(throwable.getMessage());
        CrashlyticsWrapper.log(6, "C2NetWorkMonitor", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        C555730Lk8.LIZ(eventType, jSONObject, throwable);
        ApmAgent.monitorEvent("fall_feed_success_monitor", jSONObject, null, null);
    }
}
