package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ij8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257790ij8 implements Function1<String, Unit> {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ C2332391GBm b;
    public final /* synthetic */ C2332321GBf c;
    public final /* synthetic */ C02IK d;
    public final /* synthetic */ Function1<String, Unit> e;

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Unit invoke(String str) {
        LIZ(str);
        return Unit.INSTANCE;
    }

    public final void LIZ(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
        if (this.a.compareAndSet(false, true)) {
            this.b.LJIIIZ.LIZIZ("nsr_worker", 1009, error);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[NSR] Run nsr failed (URL: ");
            sb.append(this.c.LIZ);
            sb.append(", Reason: ");
            sb.append(error);
            sb.append(')');
            C1GBK.LJI(6, StringBuilderCache.release(sb), null);
            C2332331GBg c2332331GBg = C2332331GBg.LIZ;
            C2332391GBm c2332391GBm = this.b;
            String string = this.c.LIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "manifest.uri.toString()");
            C02IK c02ik = this.d;
            c2332331GBg.getClass();
            C2332331GBg.LIZIZ(c2332391GBm, string, false, c02ik);
            Function1<String, Unit> function1 = this.e;
            if (function1 != null) {
                function1.invoke(error);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1257790ij8(AtomicBoolean atomicBoolean, C2332391GBm c2332391GBm, C2332321GBf c2332321GBf, C02IK c02ik, Function1<? super String, Unit> function1) {
        this.a = atomicBoolean;
        this.b = c2332391GBm;
        this.c = c2332321GBf;
        this.d = c02ik;
        this.e = function1;
    }
}
