package X;

import android.os.Build;
import android.os.Trace;
import com.bytedance.highperformanceview.fps.unify.FpsConfig;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1CRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2234531CRc implements InterfaceC2234551CRe {
    public final /* synthetic */ C2234541CRd LIZ;

    public C2234531CRc(C2234541CRd c2234541CRd) {
        this.LIZ = c2234541CRd;
    }

    @Override // X.InterfaceC2234551CRe
    public final void LIZ(FpsConfig fpsConfig) {
        C2234541CRd c2234541CRd = this.LIZ;
        InterfaceC2220551Boo interfaceC2220551Boo = c2234541CRd.LIZIZ;
        if (interfaceC2220551Boo == null) {
            return;
        }
        c2234541CRd.LIZIZ = null;
        C2220541Bon c2220541Bon = (C2220541Bon) interfaceC2220551Boo;
        if (Build.VERSION.SDK_INT >= 26) {
            C1CRX c1crx = c2220541Bon.LIZ;
            c1crx.LIZ(c1crx.LIZ, c1crx.LIZIZ);
        } else {
            c2220541Bon.getClass();
        }
        boolean z = C2370111HjS.LIZ;
        if (C2370111HjS.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("alignFps ");
            sb.append(fpsConfig.name());
            sb.append(" ");
            sb.append(((C2220541Bon) interfaceC2220551Boo).LIZ());
            Trace.beginSection(StringBuilderCache.release(sb));
            Trace.endSection();
        }
    }
}
