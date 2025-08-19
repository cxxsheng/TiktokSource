package X;

import android.os.SystemClock;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oFI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1469930oFI implements Consumer<Throwable> {
    public final Function0<Unit> a;

    public C1469930oFI(Function0<Unit> function0) {
        this.a = function0;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Throwable th) {
        boolean z;
        Throwable th2 = th;
        if (th2 instanceof ApiServerException) {
            String prompt = ((ApiServerException) th2).getPrompt();
            if (prompt != null && !StringsKt__StringsKt.isBlank(prompt)) {
                z = false;
            } else {
                z = true;
            }
            if ((true ^ z) && prompt != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (!Intrinsics.areEqual(prompt, C1469940oFJ.LIZ) || jUptimeMillis - C1469940oFJ.LIZIZ >= 3500) {
                    C1469940oFJ.LIZ = prompt;
                    C1469940oFJ.LIZIZ = jUptimeMillis;
                    ToastUtil.centerToast(prompt);
                    Function0<Unit> function0 = this.a;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
            if (th2 instanceof CustomApiServerException) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("url: ");
                CustomApiServerException customApiServerException = (CustomApiServerException) th2;
                String url = customApiServerException.getUrl();
                String str = "null";
                if (url == null) {
                    url = "null";
                }
                sb.append(url);
                sb.append(", logId: ");
                String xTtLogId = customApiServerException.getXTtLogId();
                if (xTtLogId != null) {
                    str = xTtLogId;
                }
                sb.append(str);
                C268930AZc.LIZIZ("ApiErrorHandler", StringBuilderCache.release(sb), null);
            }
        }
    }
}
