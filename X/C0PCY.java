package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PCY {
    public static final String LJFF = "LiveCrashTagRecorder";
    public static final String LJI = "fastboot";
    public final Activity LIZ;
    public final AbstractC904960ZVj LIZIZ;
    public final Keva LIZJ;
    public String LIZLLL;
    public long LJ;

    public C0PCY(Activity context, AbstractC904960ZVj roomSession) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomSession, "roomSession");
        this.LIZ = context;
        this.LIZIZ = roomSession;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(LJI, 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this.LIZJ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        this.LIZLLL = "";
        this.LJ = System.currentTimeMillis();
    }
}
