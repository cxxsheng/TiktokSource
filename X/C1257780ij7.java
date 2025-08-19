package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ij7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257780ij7 implements Function2<String, Boolean, Unit> {
    public final /* synthetic */ AtomicBoolean a;
    public final /* synthetic */ C2332321GBf b;
    public final /* synthetic */ C2332391GBm c;
    public final /* synthetic */ C02IK d;
    public final /* synthetic */ Function2<String, Boolean, Unit> e;

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool) {
        LIZ(str, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void LIZ(String html, boolean z) {
        Intrinsics.checkNotNullParameter(html, "html");
        if (this.a.compareAndSet(false, true)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[NSR] Run nsr success. (URL: ");
            sb.append(this.b.LIZ);
            sb.append(')');
            C1GBK.LJI(6, StringBuilderCache.release(sb), null);
            C2332331GBg c2332331GBg = C2332331GBg.LIZ;
            C2332391GBm c2332391GBm = this.c;
            String string = this.b.LIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "manifest.uri.toString()");
            C02IK c02ik = this.d;
            c2332331GBg.getClass();
            C2332331GBg.LIZIZ(c2332391GBm, string, true, c02ik);
            Function2<String, Boolean, Unit> function2 = this.e;
            if (function2 != null) {
                function2.invoke(html, Boolean.valueOf(z));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1257780ij7(AtomicBoolean atomicBoolean, C2332321GBf c2332321GBf, C2332391GBm c2332391GBm, C02IK c02ik, Function2<? super String, ? super Boolean, Unit> function2) {
        this.a = atomicBoolean;
        this.b = c2332321GBf;
        this.c = c2332391GBm;
        this.d = c02ik;
        this.e = function2;
    }
}
