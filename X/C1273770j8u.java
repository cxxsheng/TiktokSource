package X;

import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.IOOMCallback;
import com.bytedance.crash.Npth;
import com.bytedance.libcore.datastore.SCrashType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273770j8u implements InterfaceC1273820j8z {
    @Override // X.InterfaceC1273820j8z
    public final boolean isInit() {
        return Npth.isInit();
    }

    @Override // X.InterfaceC1273820j8z
    public final void LIZ(final C1273780j8v callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Npth.registerOOMCallback(new IOOMCallback() { // from class: X.0j8x
            @Override // com.bytedance.crash.IOOMCallback
            public final void onCrash(CrashType p0, Throwable th, Thread thread, long j) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                InterfaceC1273840j91 interfaceC1273840j91 = callback;
                this.getClass();
                interfaceC1273840j91.LIZ(C1273770j8u.LIZJ(p0), j);
            }
        });
    }

    @Override // X.InterfaceC1273820j8z
    public final void LIZIZ(final C1273760j8t callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0j8y
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType type, String str, Thread thread) {
                Intrinsics.checkNotNullParameter(type, "type");
                InterfaceC1273830j90 interfaceC1273830j90 = callback;
                this.getClass();
                interfaceC1273830j90.LIZ(C1273770j8u.LIZJ(type), str);
            }
        }, CrashType.ALL);
    }

    public static SCrashType LIZJ(CrashType crashType) {
        int i = C1264280itb.LIZ[crashType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return SCrashType.UnknownCrash;
                        }
                        return SCrashType.OOMCrash;
                    }
                    return SCrashType.NativeCrash;
                }
                return SCrashType.AnrCrash;
            }
            return SCrashType.JavaCrash;
        }
        return SCrashType.LauncherCrash;
    }
}
