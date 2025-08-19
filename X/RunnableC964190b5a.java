package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.feed.exp.AdScreenBrightnessOpt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.a2;
import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0b5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC964190b5a implements Runnable {
    public static final RunnableC964190b5a a = new RunnableC964190b5a();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Activity activity;
        WeakReference<Activity> weakReference = C964210b5c.LIZJ;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            float scale = AdScreenBrightnessOpt.LIZ().getScale();
            float scaleAdjust = AdScreenBrightnessOpt.LIZ().getScaleAdjust();
            a2.LJI(activity);
            if (!AdScreenBrightnessOpt.LIZ().getNeedFilterStandard() || a2.LIZIZ == 255) {
                try {
                    Float fLIZLLL = a2.LIZLLL(activity);
                    if (fLIZLLL != null) {
                        a2.LJII(activity, Float.valueOf(RangesKt___RangesKt.coerceIn(Float.valueOf(fLIZLLL.floatValue() * scale * scaleAdjust).floatValue(), fLIZLLL.floatValue(), 1.0f)));
                        Float fLIZLLL2 = a2.LIZLLL(activity);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setWindowBrightness lastBrightness:");
                        sb.append(fLIZLLL2);
                        StringBuilderCache.release(sb);
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
