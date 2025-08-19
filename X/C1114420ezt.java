package X;

import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.INLEListenerCompile;
import com.bytedance.ies.nle.editor_jni.NLEAudioCompileEncodeSettings;
import com.bytedance.ies.nle.editor_jni.NLECompileResult;
import com.bytedance.ies.nle.editor_jni.NLEExporterController;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEPlayer;
import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ezt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114420ezt extends C1097570eYi implements INLEExporter {
    public final NLEMediaConfig LJ;
    public INLEListenerCompile LJFF;
    public C1099150ebG LJI;
    public C1098550eaI LJII;

    @Override // com.bytedance.ies.nle.editor_jni.INLEExporter
    public final int LJJZZIII() {
        int iLJFF;
        synchronized (this.LIZ) {
            NLEExporterController nLEExporterControllerLLF = LLF();
            if (nLEExporterControllerLLF != null) {
                iLJFF = nLEExporterControllerLLF.LJFF();
            } else {
                iLJFF = -1;
            }
        }
        return iLJFF;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEExporter
    public final int LJLLJ() {
        int iLIZ;
        synchronized (this.LIZ) {
            NLEExporterController nLEExporterControllerLLF = LLF();
            if (nLEExporterControllerLLF != null) {
                iLIZ = nLEExporterControllerLLF.LIZ();
            } else {
                iLIZ = -1;
            }
        }
        return iLIZ;
    }

    public final NLECompileResult LLD() {
        NLECompileResult nLECompileResultLJI;
        synchronized (this.LIZ) {
            NLEExporterController nLEExporterControllerLLF = LLF();
            if (nLEExporterControllerLLF != null) {
                nLECompileResultLJI = nLEExporterControllerLLF.LJI();
            } else {
                nLECompileResultLJI = null;
            }
        }
        return nLECompileResultLJI;
    }

    public final NLEExporterController LLF() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LIZ;
        if (nLEMediaSessionWrapper.LIZ == null) {
            return null;
        }
        return (NLEExporterController) nLEMediaSessionWrapper.LJI.getValue();
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEExporter
    public final int LJLJLJ(NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        int iLJII;
        synchronized (this.LIZ) {
            NLEExporterController nLEExporterControllerLLF = LLF();
            if (nLEExporterControllerLLF != null) {
                iLJII = nLEExporterControllerLLF.LJII(nLEVideoEncodeSettings);
            } else {
                iLJII = -1;
            }
        }
        return iLJII;
    }

    public final boolean LLFF(NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        boolean zLJIIIIZZ;
        synchronized (this.LIZ) {
            NLEExporterController nLEExporterControllerLLF = LLF();
            if (nLEExporterControllerLLF != null) {
                zLJIIIIZZ = nLEExporterControllerLLF.LJIIIIZZ(nLEVideoEncodeSettings);
            } else {
                zLJIIIIZZ = false;
            }
        }
        return zLJIIIIZZ;
    }

    public final void LLFFF(String str) {
        synchronized (this.LIZ) {
            NLEExporterController nLEExporterControllerLLF = LLF();
            if (nLEExporterControllerLLF != null) {
                nLEExporterControllerLLF.LJIIIZ(str);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0eaI, java.lang.Object] */
    public final void LLFII(INLEListenerCompile iNLEListenerCompile) {
        if (iNLEListenerCompile != null) {
            this.LJFF = iNLEListenerCompile;
            synchronized (this) {
                if (this.LJII == null) {
                    if (this.LJI == null) {
                        C1099150ebG c1099150ebG = new C1099150ebG(this.LJ.LIZIZ());
                        NLEPlayer nLEPlayerLIZJ = this.LIZ.LIZJ();
                        if (nLEPlayerLIZJ != null) {
                            nLEPlayerLIZJ.LIZ(c1099150ebG);
                        }
                        this.LJI = c1099150ebG;
                    }
                    ?? r1 = new InterfaceC1099160ebH() { // from class: X.0eaI
                        public AsyncContext _async_context;

                        @Override // X.InterfaceC1099160ebH
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC1099160ebH
                        public final void LIZIZ(final int i, final int i2, final float f, final String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            C1114420ezt c1114420ezt = this.LIZ;
                            final INLEListenerCompile iNLEListenerCompile2 = c1114420ezt.LJFF;
                            if (iNLEListenerCompile2 != null) {
                                c1114420ezt.LJLZ().post(new Runnable() { // from class: X.0eaK
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        INLEListenerCompile this_apply = iNLEListenerCompile2;
                                        int i3 = i;
                                        int i4 = i2;
                                        float f2 = f;
                                        String msg2 = msg;
                                        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                                        Intrinsics.checkNotNullParameter(msg2, "$msg");
                                        this_apply.onCompileError(i3, i4, f2, msg2);
                                    }
                                });
                            }
                        }

                        @Override // X.InterfaceC1099160ebH
                        public final void LIZJ(int i, final long j, final float f, final String str) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                if (i != 4103) {
                                    if (i == 4105) {
                                        C1114420ezt c1114420ezt = this.LIZ;
                                        final INLEListenerCompile iNLEListenerCompile2 = c1114420ezt.LJFF;
                                        if (iNLEListenerCompile2 != null) {
                                            c1114420ezt.LJLZ().post(new Runnable() { // from class: X.0eaL
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    INLEListenerCompile this_apply = iNLEListenerCompile2;
                                                    float f2 = f;
                                                    Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                                                    this_apply.onCompileProgress(f2);
                                                }
                                            });
                                        }
                                    }
                                }
                                final C1114420ezt c1114420ezt2 = this.LIZ;
                                final INLEListenerCompile iNLEListenerCompile3 = c1114420ezt2.LJFF;
                                if (iNLEListenerCompile3 != null) {
                                    c1114420ezt2.LJLZ().post(new Runnable() { // from class: X.0eaJ
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1114420ezt this$0 = c1114420ezt2;
                                            long j2 = j;
                                            INLEListenerCompile this_apply = iNLEListenerCompile3;
                                            String str2 = str;
                                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                                            Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                                            this$0.LJFF = null;
                                            if (j2 < 0) {
                                                int i2 = (int) j2;
                                                if (str2 == null) {
                                                    str2 = "";
                                                }
                                                this_apply.onCompileError(i2, i2, 0.0f, str2);
                                                return;
                                            }
                                            this_apply.onCompileDone();
                                        }
                                    });
                                }
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }
                    };
                    C1099150ebG c1099150ebG2 = this.LJI;
                    if (c1099150ebG2 != null) {
                        CallbackContextCarrier.captureAndSet(r1);
                        ((ArrayList) c1099150ebG2.LIZIZ).add(r1);
                    }
                    this.LJII = r1;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1114420ezt(NLEMediaSessionWrapper session, NLEMediaConfig mediaConfig) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        this.LJ = mediaConfig;
    }

    public final boolean LJZI(String str, NLEVideoEncodeSettings nLEVideoEncodeSettings) {
        boolean zLIZIZ = false;
        if (this.LIZ.LIZLLL.get()) {
            return false;
        }
        synchronized (this.LIZ) {
            NLEExporterController nLEExporterControllerLLF = LLF();
            if (nLEExporterControllerLLF != null) {
                zLIZIZ = nLEExporterControllerLLF.LIZIZ(str, nLEVideoEncodeSettings);
            }
        }
        return zLIZIZ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEExporter
    public final boolean LJJLIIIJLJLI(String str, NLEVideoEncodeSettings nLEVideoEncodeSettings, INLEListenerCompile iNLEListenerCompile) {
        if (this.LIZ.LIZLLL.get()) {
            return false;
        }
        LLFII(iNLEListenerCompile);
        NLEExporterController nLEExporterControllerLLF = LLF();
        if (nLEExporterControllerLLF == null) {
            return false;
        }
        return nLEExporterControllerLLF.LIZIZ(str, nLEVideoEncodeSettings);
    }

    public final boolean LL(String str, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings, INLEListenerCompile iNLEListenerCompile) {
        boolean zLIZLLL = false;
        if (this.LIZ.LIZLLL.get()) {
            return false;
        }
        LLFII(iNLEListenerCompile);
        synchronized (this.LIZ) {
            NLEExporterController nLEExporterControllerLLF = LLF();
            if (nLEExporterControllerLLF != null) {
                zLIZLLL = nLEExporterControllerLLF.LIZLLL(str, nLEAudioCompileEncodeSettings);
            }
        }
        return zLIZLLL;
    }

    public final boolean LJZL(String str, String str2, NLEVideoEncodeSettings nLEVideoEncodeSettings, INLEListenerCompile iNLEListenerCompile) {
        boolean zLIZJ = false;
        if (this.LIZ.LIZLLL.get()) {
            return false;
        }
        LLFII(iNLEListenerCompile);
        synchronized (this.LIZ) {
            NLEExporterController nLEExporterControllerLLF = LLF();
            if (nLEExporterControllerLLF != null) {
                zLIZJ = nLEExporterControllerLLF.LIZJ(str, str2, nLEVideoEncodeSettings);
            }
        }
        return zLIZJ;
    }
}
