package X;

import android.content.Context;
import com.ss.android.ugc.aweme.sticker.dispatcher.inteceptor.InterceptResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC692340Qyz implements InterfaceC692370Qz2 {
    public final Context LIZ;
    public final Function1<C0RVK<?>, Unit> LIZIZ;
    public C0RVK LIZJ;
    public String LIZLLL;
    public Boolean LJ;

    public abstract boolean LIZIZ(C700680RTr c700680RTr);

    public void LIZJ() {
    }

    @Override // X.InterfaceC692370Qz2
    public <T> InterceptResult LIZ(C0RVK<T> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!Intrinsics.areEqual(this.LIZJ, request) && (request instanceof C700680RTr)) {
            this.LIZJ = request;
            C700680RTr c700680RTr = (C700680RTr) request;
            if (LIZIZ(c700680RTr)) {
                LIZJ();
                this.LJ = Boolean.TRUE;
                return new InterceptResult(true, null);
            }
            this.LJ = Boolean.FALSE;
            this.LIZLLL = c700680RTr.LIZ.getEffectId();
            Function1<C0RVK<?>, Unit> function1 = this.LIZIZ;
            if (function1 == null) {
                return new InterceptResult(false, null);
            }
            function1.invoke(request);
            return new InterceptResult(true, null);
        }
        this.LJ = Boolean.FALSE;
        return new InterceptResult(false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC692340Qyz(Context context, Function1<? super C0RVK<?>, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = function1;
        this.LJ = Boolean.TRUE;
    }
}
