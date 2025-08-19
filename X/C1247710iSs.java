package X;

import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iSs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247710iSs implements InterfaceC1247570iSe {
    public InterfaceC1248130iTY LIZ;

    @Override // X.InterfaceC1247570iSe
    public final String LIZ() {
        return "ApmEvent";
    }

    @Override // X.InterfaceC1247570iSe
    public final void LIZIZ(InterfaceC1247650iSm interfaceC1247650iSm) {
        if (interfaceC1247650iSm instanceof C1247720iSt) {
            C1247720iSt c1247720iSt = (C1247720iSt) interfaceC1247650iSm;
            HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
            double dLJIIIIZZ = heliosEnvImpl.LJIIL.LJJIFFI().LJIIIIZZ();
            if (Intrinsics.areEqual(c1247720iSt.a, "sky_eye_apm_log") || Intrinsics.areEqual(c1247720iSt.a, "timon_pipeline_apm")) {
                Calendar calendar = C1247690iSq.LIZ;
                if (!C1247690iSq.LJ(dLJIIIIZZ)) {
                    c1247720iSt.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("APM config disabled for ");
                    sb.append(c1247720iSt.a);
                    C1247770iSy.LJ("ApmConsumer", StringBuilderCache.release(sb));
                    return;
                }
            }
            InterfaceC1248130iTY interfaceC1248130iTY = this.LIZ;
            if (interfaceC1248130iTY != null) {
                String name = c1247720iSt.a;
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                interfaceC1248130iTY.LIZ(name, c1247720iSt.b, c1247720iSt.c, c1247720iSt.d);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1247720iSt.a);
            sb2.append(' ');
            sb2.append(c1247720iSt.b);
            sb2.append(' ');
            sb2.append(c1247720iSt.c);
            sb2.append(' ');
            sb2.append(c1247720iSt.d);
            C1247770iSy.LJ("Helios-Apm-Monitor-Event", StringBuilderCache.release(sb2));
            c1247720iSt.LJ();
        }
    }
}
