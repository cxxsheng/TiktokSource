package X;

import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2336821GSn extends AbstractC2336811GSm {
    public final InterfaceC2336721GSd LIZIZ;

    @Override // X.AbstractC2336811GSm
    public final void LIZ() {
        ThreadUtils.LIZJ(this.LIZIZ.LIZJ(), new Runnable() { // from class: X.1GSp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2336731GSe.LIZ(this.a.LIZIZ);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2336821GSn(InterfaceC2336721GSd target) {
        super(target);
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZIZ = target;
    }
}
