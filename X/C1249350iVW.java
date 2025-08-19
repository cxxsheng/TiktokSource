package X;

import com.bytedance.ies.im.core.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iVW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249350iVW {
    public static void LIZ(final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ThreadUtils.LIZ.getValue().submit(new Runnable(block) { // from class: X.0iVX
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(block, "function");
                this.a = block;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
    }
}
