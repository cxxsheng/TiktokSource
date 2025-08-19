package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Trace;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.service.FamiliarServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D8m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255171D8m implements InterfaceC689180Qtt {
    public static final C2255171D8m LIZ = new C2255171D8m();
    public static final TransmitHandler LIZIZ;

    @Override // X.InterfaceC689180Qtt
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.InterfaceC689180Qtt
    public final void LIZLLL(Activity activity, Pair<String, String>[] mobParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mobParam, "mobParam");
    }

    @Override // X.InterfaceC689180Qtt
    public final void endSection() {
        Trace.endSection();
    }

    public final boolean LIZ() {
        return C2255181D8n.LIZIZ.getTaskStatus();
    }

    @Override // X.InterfaceC689180Qtt
    public final boolean LIZJ() {
        return ComplianceServiceProvider.teenModeService().isTeenModeON();
    }

    public final Keva LJ() {
        Keva repo = Keva.getRepo("DEFAULT_FAMILIAR_SOCIAL_REPO");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FamiliarUtil_<clinit>_mainHandler");
        LIZIZ = transmitHandler;
    }

    public final void LJIIIIZZ(boolean z) {
        C2255181D8n.LIZIZ.LJ(z);
    }

    public final int LJFF(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return FamiliarServiceImpl.LJIJ().LJIILJJIL(bitmap, null, true);
    }

    public final int LJI(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return FamiliarServiceImpl.LJIJ().LJIILJJIL(bitmap, null, false);
    }

    @Override // X.InterfaceC689180Qtt
    public final void beginSection(String sectionName) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Trace.beginSection(sectionName);
    }

    public final int[] LJII(Bitmap bitmap, boolean z) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return FamiliarServiceImpl.LJIJ().LJIIIZ(bitmap, z);
    }
}
