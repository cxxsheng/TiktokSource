package X;

import android.util.Log;
import androidx.lifecycle.Observer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zqa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1915890zqa<T> implements Observer<T> {
    public final Observer<? super T> a;
    public final String b;
    public final InterfaceC1910930zia c;
    public Long d;
    public Long e;
    public String f;

    public final long LIZ() {
        Long l;
        if (this.d != null && (l = this.e) != null) {
            Intrinsics.checkNotNull(l);
            long jLongValue = l.longValue();
            Long l2 = this.d;
            Intrinsics.checkNotNull(l2);
            return jLongValue - l2.longValue();
        }
        return 0L;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(T t2) throws Throwable {
        Object objCreateFailure;
        try {
            this.d = Long.valueOf(System.currentTimeMillis());
            InterfaceC1910930zia interfaceC1910930zia = this.c;
            if (interfaceC1910930zia != null) {
                interfaceC1910930zia.LIZ(this);
            }
            this.a.onChanged(t2);
            this.e = Long.valueOf(System.currentTimeMillis());
            InterfaceC1910930zia interfaceC1910930zia2 = this.c;
            if (interfaceC1910930zia2 != null) {
                interfaceC1910930zia2.LIZIZ(this);
            }
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("originObserver:$");
            sb.append(this.f);
            sb.append(",method ");
            sb.append(this.b);
            sb.append(" cost:");
            sb.append(LIZ());
            c1916670zrq.d("DitoDataObserver", StringBuilderCache.release(sb));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ev.DitoDataObserver", "ocha1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl == null) {
            return;
        }
        C1916670zrq c1916670zrq2 = C1916670zrq.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DitoDataObserver error:");
        sb2.append(this.a.getClass());
        sb2.append(",e:");
        sb2.append(thM1869exceptionOrNullimpl.getMessage());
        sb2.append(",stack:");
        sb2.append(Log.getStackTraceString(thM1869exceptionOrNullimpl));
        sb2.append(',');
        c1916670zrq2.e("DitoDataObserver", StringBuilderCache.release(sb2));
        throw thM1869exceptionOrNullimpl;
    }

    public C1915890zqa(Observer<? super T> originObserver, String str, InterfaceC1910930zia interfaceC1910930zia) {
        Intrinsics.checkNotNullParameter(originObserver, "originObserver");
        this.a = originObserver;
        this.b = str;
        this.c = interfaceC1910930zia;
    }
}
