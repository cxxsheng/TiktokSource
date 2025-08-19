package X;

import Y.AConsumerS119S0100000_32;
import android.os.SystemClock;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep;
import io.reactivex.Single;
import io.reactivex.SingleSource;
import io.reactivex.SingleTransformer;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0sSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1632160sSx<Upstream, Downstream> implements SingleTransformer {
    public final /* synthetic */ VoiceChatTraceStep a;

    public C1632160sSx(VoiceChatTraceStep voiceChatTraceStep) {
        this.a = voiceChatTraceStep;
    }

    @Override // io.reactivex.SingleTransformer
    public final SingleSource<Object> apply(final Single<Object> upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        final VoiceChatTraceStep voiceChatTraceStep = this.a;
        return Single.defer(new Callable() { // from class: X.0r3K
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                long jUptimeMillis = SystemClock.uptimeMillis();
                C21233017wL.LIZIZ(voiceChatTraceStep, new JSONObject(), UtilityKotlinExtentionsKt.json(), 0);
                return upstream.doOnSuccess(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(voiceChatTraceStep, jUptimeMillis, 3), 46)).doOnError(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(voiceChatTraceStep, jUptimeMillis, 4), 46));
            }
        });
    }
}
