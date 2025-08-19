package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Atj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281400Atj {
    public Integer LIZ;
    public final C281380Ath LIZIZ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Ath] */
    public C281400Atj(final Function0<Integer> h, final Function0<String> idStr) {
        Intrinsics.checkNotNullParameter(h, "h");
        Intrinsics.checkNotNullParameter(idStr, "idStr");
        this.LIZIZ = new Observer<C860990XjK>() { // from class: X.0Ath
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                Integer numInvoke = h.invoke();
                this.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[playCompleted] playCompletedAwemeHashCode:");
                sb.append(numInvoke);
                sb.append(' ');
                sb.append(idStr.invoke());
                C1181120gjT.LIZ("BindNewChecker", StringBuilderCache.release(sb));
            }
        };
    }
}
