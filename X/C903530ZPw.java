package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZPw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903530ZPw {
    public final ILivePlayerClient LIZ;
    public final C0ZP4 LIZIZ;
    public C0ZP4 LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public C902110ZKk LJI;
    public C1573505z8 LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public Boolean LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public C0ZUV LJIILIIL;
    public List<String> LJIILJJIL;
    public long LJIILL;

    public final boolean LIZ() {
        return !Intrinsics.areEqual(this.LIZIZ, this.LIZJ);
    }

    public final void LIZIZ(C0ZP4 value) {
        Intrinsics.checkNotNullParameter(value, "value");
        C0ZP4 c0zp4 = this.LIZJ;
        this.LIZJ = value;
        if (!Intrinsics.areEqual(c0zp4, value)) {
            this.LIZ.getEventHub().getSceneChange().setValue(value);
            IPlayerLogger iPlayerLoggerLogger = this.LIZ.logger();
            if (iPlayerLoggerLogger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scene change : ");
                sb.append(c0zp4);
                sb.append(" -> ");
                sb.append(value);
                iPlayerLoggerLogger.logLifeCycle(StringBuilderCache.release(sb), null, false);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJIIIIZZ);
            sb2.append("->");
            sb2.append(value);
            this.LJIIIIZZ = StringBuilderCache.release(sb2);
        }
    }

    public C903530ZPw(ILivePlayerClient client, C903750ZQs config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(client, "client");
        this.LIZ = client;
        C0ZP4 c0zp4 = config.LIZ;
        this.LIZIZ = c0zp4;
        this.LIZJ = c0zp4;
        this.LJIIIIZZ = c0zp4.LIZ();
        this.LJIIIZ = true;
        this.LJIIJJI = "";
        this.LJIILL = -1L;
    }
}
