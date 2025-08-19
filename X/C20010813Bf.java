package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ml.Utils;
import java.io.File;
import java.lang.reflect.Type;

/* renamed from: X.13Bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20010813Bf {
    public static final C20007713Aa LIZ = new C13AX() { // from class: X.13Aa
    };
    public static volatile boolean LIZIZ = false;

    /* JADX WARN: Type inference failed for: r0v12, types: [X.139x] */
    public static void LIZ(Context context) {
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        Utils.LIZ = false;
        C13AU.LIZ = LIZ;
        String absolutePath = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "client_ai").getAbsolutePath();
        C20010913Bg c20010913Bg = new C20010913Bg();
        c20010913Bg.LIZ = absolutePath;
        c20010913Bg.LIZIZ = new InterfaceC200076139z() { // from class: X.13C8
            @Override // X.InterfaceC200076139z
            public final boolean LIZ(String str, String str2, String str3) {
                try {
                    return NetworkUtils.downloadFile(-1, str, str2, null, str3, null, null, null, null, null, null);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.inf1.ml_.fil59", "dow", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }
        };
        c20010913Bg.LIZJ = new InterfaceC20011313Bk() { // from class: X.13Bj
            @Override // X.InterfaceC20011313Bk
            public final <T> T fromJSON(String str, Type type) {
                return (T) C13C9.LIZ(str, type);
            }
        };
        c20010913Bg.LIZLLL = new C13A2() { // from class: X.13C3
            @Override // X.C13A2
            public final void LIZ(int i, String str, String str2) {
            }
        };
        c20010913Bg.LJ = new C13C5() { // from class: X.13C4
        };
        c20010913Bg.LJFF = new C13AW() { // from class: X.13Bl
            public static final /* synthetic */ int LIZ = 0;

            @Override // X.C13AW
            public final void ensureNotReachHere(Throwable th, String str) {
                EnsureManager.ensureNotReachHere(th, str);
            }
        };
        c20010913Bg.LJI = new C13JF();
        C20010713Be c20010713Be = new C20010713Be(c20010913Bg);
        C13A3 c13a3LIZ = C13A3.LIZ();
        if (!C13A3.LIZIZ) {
            C13A3.LIZIZ = true;
            c13a3LIZ.LIZ = c20010713Be;
        }
        C200073139w.LIZ = new Object() { // from class: X.139x
        };
    }
}
