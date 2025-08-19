package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.IOException;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0LeS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552210LeS extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ C2FeedAbsFlow a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C552210LeS(CoroutineExceptionHandler.Key key, C2FeedAbsFlow c2FeedAbsFlow) {
        super(key);
        this.a = c2FeedAbsFlow;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext context, Throwable throwable) throws JSONException {
        String message;
        if ((throwable instanceof IOException) && throwable != null && (message = throwable.getMessage()) != null && StringsKt__StringsKt.contains$default((CharSequence) message, (CharSequence) "request canceled", false, 2, (Object) null)) {
            return;
        }
        this.a.xl1();
        this.a.Tl1(throwable);
        String eventType = this.a.getEventType();
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" crashed when loadmore data ");
        sb.append(throwable.getCause());
        sb.append(' ');
        sb.append(throwable.getMessage());
        CrashlyticsWrapper.log(6, "C2NetWorkMonitor", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        C555730Lk8.LIZ(eventType, jSONObject, throwable);
        ApmAgent.monitorEvent("fall_feed_success_monitor", jSONObject, null, null);
    }
}
