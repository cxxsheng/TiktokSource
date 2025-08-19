package X;

import Y.ACallableS407S0100000_20;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor.SharkMobHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0WNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826540WNt extends C0WXG {
    public final String d;
    public final String e;

    @Override // X.C0WXG
    public final String LIZ() {
        return this.d;
    }

    @Override // X.C0WXG
    public final void LIZIZ() {
        String str = this.e;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            Task.call(new ACallableS407S0100000_20(this, 35), Task.UI_THREAD_EXECUTOR);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.d);
        sb.append(": content is null");
        SharkMobHelper.LIZJ("event_handle_failed", "", StringBuilderCache.release(sb), null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C826540WNt(C993480bqp params) {
        super(params, null);
        Intrinsics.checkNotNullParameter(params, "params");
        this.d = "showToast";
        this.e = params.LIZIZ();
    }
}
