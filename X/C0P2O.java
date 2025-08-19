package X;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0P2O, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2O {
    public final InterfaceC642470P1u LIZ;
    public final String LIZIZ;
    public final Context LIZJ;
    public final AtomicInteger LIZLLL;
    public final C0P2N LJ;

    public final String LIZ() {
        String str;
        C0P2M c0p2m;
        C0P2N c0p2n = this.LJ;
        if (c0p2n != null && (c0p2m = c0p2n.LIZJ) != null) {
            str = c0p2m.LIZIZ;
        } else {
            str = null;
        }
        return String.valueOf(str);
    }

    public C0P2O(InterfaceC642470P1u linkService, Context context) {
        C0P2N c0p2n;
        Intrinsics.checkNotNullParameter(linkService, "linkService");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = linkService;
        this.LIZIZ = "RtcPhoneStateListener";
        this.LIZLLL = new AtomicInteger(0);
        C0P35 c0p35LIZJ = linkService.LIZJ();
        if (c0p35LIZJ != null) {
            c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class));
        } else {
            c0p2n = null;
        }
        this.LJ = c0p2n;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.LIZJ = applicationContext;
    }
}
