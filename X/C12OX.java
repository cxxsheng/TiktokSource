package X;

import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.12OX, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12OX implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C12OU a;

    public C12OX(C12OU c12ou) {
        this.a = c12ou;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C19790412Ol c19790412Ol = C19790412Ol.LIZ;
        LunaAPKInstallScene lunaAPKInstallScene = LunaAPKInstallScene.AUTO_DEFAULT;
        LunaDownloadDelegate lunaDownloadDelegate = this.a.a;
        c19790412Ol.LIZ(lunaAPKInstallScene, true, lunaDownloadDelegate.LIZ, true, lunaDownloadDelegate.LIZIZ);
    }
}
