package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20283714Ie {
    public final C101N LIZ;
    public final ConcurrentHashMap<String, InterfaceC20283814If> LIZIZ;
    public InterfaceC20283814If LIZJ;
    public AbstractC20284114Ii LIZLLL;
    public C14J1 LJ;

    public C20283714Ie(C101N sceneConfig) {
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        this.LIZ = sceneConfig;
        this.LIZIZ = new ConcurrentHashMap<>();
    }

    public final void LIZ(String key) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            InterfaceC20283814If interfaceC20283814If = this.LIZIZ.get(key);
            if (interfaceC20283814If != null) {
                interfaceC20283814If.pause();
                interfaceC20283814If.release();
            }
            this.LIZIZ.remove(key);
            AbstractC20284114Ii abstractC20284114Ii = this.LIZLLL;
            if (abstractC20284114Ii != null) {
                strLIZ = abstractC20284114Ii.LIZ();
            } else {
                strLIZ = null;
            }
            if (Intrinsics.areEqual(key, strLIZ)) {
                this.LIZLLL = null;
                this.LIZJ = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.abi.uniplayer.man.UniMusicPlayerManager", "rel", "java/lang/Exception", ProfileManager.VERSION);
            C20285214It.LIZIZ(O.C("[UniMusicPlayerManager] bizScene: ", this.LIZ.LIZ, " | release: ", key, ", e: ", e.getMessage()));
        }
    }
}
