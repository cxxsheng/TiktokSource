package X;

import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FileOutputStream;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315301FdF {
    public final C2315311FdG LIZ;
    public final C2317631Fh0<boolean[]> LIZIZ;
    public final C2317631Fh0<Boolean> LIZJ;
    public final C2317631Fh0<Boolean> LIZLLL;
    public final /* synthetic */ C2315251FdA LJ;

    public final void LIZ() {
        this.LJ.LIZLLL(this, false);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [V, java.lang.Boolean] */
    public final void LIZIZ() {
        if (this.LIZJ.LIZ.booleanValue()) {
            this.LJ.LIZLLL(this, false);
            this.LJ.LJIJ(this.LIZ.LIZ);
        } else {
            this.LJ.LIZLLL(this, true);
        }
        this.LIZLLL.LIZ = Boolean.TRUE;
    }

    public final C2315451FdU LIZJ() {
        String str;
        C2315251FdA c2315251FdA = this.LJ;
        if (c2315251FdA.LIZJ > 0) {
            C2315741Fdx c2315741Fdx = c2315251FdA.LJIILJJIL;
            c2315741Fdx.LIZ();
            try {
                if (Intrinsics.areEqual(this.LIZ.LIZLLL.LIZ, this)) {
                    if (!this.LIZ.LIZJ.LIZ.booleanValue()) {
                        boolean[] zArr = new boolean[c2315251FdA.LIZJ];
                        zArr[0] = true;
                        this.LIZIZ.LIZ = zArr;
                    }
                    C2315371FdM c2315371FdMLIZIZ = this.LIZ.LIZIZ(0);
                    final C2315451FdU c2315451FdULJIIJJI = null;
                    try {
                        FileManager.LIZ.getClass();
                        if (c2315371FdMLIZIZ != null && (str = c2315371FdMLIZIZ.LIZ) != null) {
                            c2315451FdULJIIJJI = FileManager.LJIIJJI(str, false);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.u.eff1.ca.dis3.dis18", "neoutstr1", "java/lang/Exception", ProfileManager.VERSION);
                        FileManager fileManager = FileManager.LIZ;
                        String str2 = c2315251FdA.LIZ;
                        fileManager.getClass();
                        FileManager.LJIIIIZZ(str2);
                        if (c2315371FdMLIZIZ != null) {
                            try {
                                String str3 = c2315371FdMLIZIZ.LIZ;
                                if (str3 != null) {
                                    c2315451FdULJIIJJI = FileManager.LJIIJJI(str3, false);
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.u.eff1.ca.dis3.dis18", "neoutstr1", "java/lang/Exception", ProfileManager.VERSION);
                                C2315451FdU c2315451FdU = new C2315451FdU() { // from class: X.1FeM
                                    @Override // X.C2315451FdU
                                    public final void LIZ() {
                                    }

                                    @Override // X.C2315451FdU
                                    public final void LIZJ(byte[] buffer, int i) {
                                        Intrinsics.checkNotNullParameter(buffer, "buffer");
                                    }

                                    @Override // X.C2315451FdU, X.InterfaceC2316301Fer
                                    public final void close() {
                                    }
                                };
                                c2315741Fdx.LIZIZ();
                                return c2315451FdU;
                            }
                        }
                    }
                    Intrinsics.checkNotNull(c2315451FdULJIIJJI);
                    final ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(this, 460);
                    C2315451FdU c2315451FdU2 = new C2315451FdU(c2315451FdULJIIJJI, aLambdaS881S0100000_50) { // from class: X.1FdL
                        public final C2315451FdU LIZIZ;
                        public final Function0<Unit> LIZJ;

                        @Override // X.C2315451FdU
                        public final void LIZ() {
                            try {
                                this.LIZIZ.LIZ();
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.u.eff1.ca.dis3.FaultHidingOutputStream", "flu", "java/lang/Exception", ProfileManager.VERSION);
                                this.LIZJ.invoke();
                            }
                        }

                        @Override // X.C2315451FdU, X.InterfaceC2316301Fer
                        public final void close() {
                            try {
                                this.LIZIZ.close();
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.u.eff1.ca.dis3.FaultHidingOutputStream", "clo", "java/lang/Exception", ProfileManager.VERSION);
                                this.LIZJ.invoke();
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(c2315451FdULJIIJJI, "out");
                            Intrinsics.checkNotNullParameter(aLambdaS881S0100000_50, "hasErrorCallback");
                            this.LIZIZ = c2315451FdULJIIJJI;
                            this.LIZJ = aLambdaS881S0100000_50;
                            FileOutputStream fileOutputStreamLIZIZ = c2315451FdULJIIJJI.LIZIZ();
                            Intrinsics.checkNotNullParameter(fileOutputStreamLIZIZ, "<set-?>");
                            this.LIZ = fileOutputStreamLIZIZ;
                        }

                        @Override // X.C2315451FdU
                        public final void LIZJ(byte[] buffer, int i) {
                            Intrinsics.checkNotNullParameter(buffer, "buffer");
                            try {
                                this.LIZIZ.LIZJ(buffer, i);
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.u.eff1.ca.dis3.FaultHidingOutputStream", "wr", "java/lang/Exception", ProfileManager.VERSION);
                                this.LIZJ.invoke();
                            }
                        }
                    };
                    c2315741Fdx.LIZIZ();
                    return c2315451FdU2;
                }
                "Check failed.".toString();
                throw new IllegalStateException("Check failed.");
            } catch (Throwable th) {
                c2315741Fdx.LIZIZ();
                throw th;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected index ");
        sb.append(0);
        sb.append(" to be greater than 0 and less than the maximum value count of ");
        sb.append(c2315251FdA.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public C2315301FdF(C2315251FdA this$0, C2315311FdG entry) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.LJ = this$0;
        this.LIZ = entry;
        this.LIZIZ = new C2317631Fh0<>(new boolean[this$0.LIZJ]);
        Boolean bool = Boolean.FALSE;
        this.LIZJ = new C2317631Fh0<>(bool);
        this.LIZLLL = new C2317631Fh0<>(bool);
    }
}
