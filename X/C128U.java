package X;

import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.128U, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C128U extends AbstractC1410340mhB<C0PDU, Object> {
    public final WeakReference<C19758012Bz> a;

    public C128U(WeakReference<C19758012Bz> runtime) {
        Intrinsics.checkNotNullParameter(runtime, "runtime");
        this.a = runtime;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C197438126n c197438126n;
        C19758012Bz c19758012Bz;
        C197438126n c197438126n2;
        C0PDU params = (C0PDU) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XplayRotateEventMethod ");
        sb.append(params.LIZ());
        C197347123a.LIZLLL("XplayRotateEventMethod", StringBuilderCache.release(sb));
        String strLIZ = params.LIZ();
        if (strLIZ != null) {
            int iHashCode = strLIZ.hashCode();
            if (iHashCode != -2022952606) {
                if (iHashCode != 729267099) {
                    if (iHashCode != 1718639649 || !strLIZ.equals("landscapeRight")) {
                        return;
                    }
                } else {
                    if (!strLIZ.equals("portrait") || (c19758012Bz = this.a.get()) == null || (c197438126n2 = (C197438126n) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(C197438126n.class))) == null) {
                        return;
                    }
                    c197438126n2.LJJJJZI(new ALambdaS923S0100000_39(this, 420), false);
                    return;
                }
            } else if (!strLIZ.equals("landscapeLeft")) {
                return;
            }
            C19758012Bz c19758012Bz2 = this.a.get();
            if (c19758012Bz2 == null || (c197438126n = (C197438126n) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(C197438126n.class))) == null) {
                return;
            }
            c197438126n.LJJJJZI(new ALambdaS923S0100000_39(this, 421), true);
        }
    }
}
