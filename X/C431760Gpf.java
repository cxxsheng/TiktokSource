package X;

import android.os.Bundle;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431760Gpf implements C0RVP {
    public final int a;
    public final Integer b;
    public final C0RVP c;
    public final InterfaceC431800Gpj d;
    public final Function2<Boolean, Effect, Unit> e;
    public final Stopwatch f;

    @Override // X.C0RVP
    public final void onDownloading(Effect effect, Bundle bundle) {
        C0RVP c0rvp = this.c;
        if (c0rvp != null) {
            c0rvp.onDownloading(effect, null);
        }
    }

    @Override // X.C0RVP
    public final void onSuccess(Effect effect, Bundle bundle) {
        long jElapsed = this.f.elapsed(TimeUnit.MILLISECONDS);
        this.e.invoke(Boolean.TRUE, effect);
        C0RVP c0rvp = this.c;
        if ((c0rvp instanceof InterfaceC431510GpG) && this.a == 1) {
            ((InterfaceC431510GpG) c0rvp).LJIIIZ(effect);
        } else if (c0rvp != null) {
            c0rvp.onSuccess(effect, null);
        }
        InterfaceC431800Gpj interfaceC431800Gpj = this.d;
        if (interfaceC431800Gpj != null) {
            interfaceC431800Gpj.LIZ(jElapsed, this.b, effect, this.a);
        }
    }

    @Override // X.C0RVP
    public final void onProgress(Effect effect, int i, Bundle bundle) {
        C0RVP c0rvp = this.c;
        if (c0rvp != null) {
            c0rvp.onProgress(effect, i, null);
        }
    }

    @Override // X.C0RVP
    public final void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle) {
        long jElapsed = this.f.elapsed(TimeUnit.MILLISECONDS);
        this.e.invoke(Boolean.FALSE, effect);
        C0RVP c0rvp = this.c;
        if (c0rvp != null) {
            c0rvp.onFailed(effect, exceptionResult, null);
        }
        InterfaceC431800Gpj interfaceC431800Gpj = this.d;
        if (interfaceC431800Gpj != null) {
            interfaceC431800Gpj.LIZIZ(jElapsed, this.b, effect, exceptionResult, this.a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C431760Gpf(int i, Integer num, C0RVP c0rvp, InterfaceC431800Gpj interfaceC431800Gpj, Function2<? super Boolean, ? super Effect, Unit> downloadPropEnd) {
        Intrinsics.checkNotNullParameter(downloadPropEnd, "downloadPropEnd");
        this.a = i;
        this.b = num;
        this.c = c0rvp;
        this.d = interfaceC431800Gpj;
        this.e = downloadPropEnd;
        this.f = Stopwatch.createStarted();
    }
}
