package X;

import Y.ARunnableS159S0200000_25;
import android.graphics.Bitmap;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEListenerEncoder;
import com.bytedance.ies.nle.editor_jni.INLEListenerGetImage;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.INLESeekStuckInfoListener;
import com.bytedance.ies.nle.editor_jni.LogLevel;
import com.bytedance.ies.nle.editor_jni.NLEEncodeListenerWrapper;
import com.bytedance.ies.nle.editor_jni.NLEError;
import com.bytedance.ies.nle.editor_jni.NLEGlobalABConfig;
import com.bytedance.ies.nle.editor_jni.NLEListenerGetImageWrapper;
import com.bytedance.ies.nle.editor_jni.NLELoggerListener;
import com.bytedance.ies.nle.editor_jni.NLEMediaConfig;
import com.bytedance.ies.nle.editor_jni.NLEMediaRuntimeController;
import com.bytedance.ies.nle.editor_jni.NLEPlayerPreviewMode;
import com.bytedance.ies.nle.editor_jni.NLESeekStuckInfoCallbackWrapper;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLE_GET_FRAME_FLAGS;
import com.bytedance.ies.nle.mediapublic.NLEPlayerPublic;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper;
import com.bytedance.ies.nleeditor.NLE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.utils.SeekPrefMonitor$1$1$2;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEQualityScoreType;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f03, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1114520f03 extends C1097570eYi implements INLEMediaRuntime {
    public final NLEMediaSessionWrapper LJ;
    public final NLEMediaConfig LJFF;
    public final NLEPlayerPublic LJI;
    public C1098530eaG LJII;
    public C1114710f0M LJIIIIZZ;

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final Bitmap LJJI() {
        return LJJIFFI(-1);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJIILL() {
        int iLIZIZ;
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD != null) {
                iLIZIZ = nLEMediaRuntimeControllerLLD.LIZIZ();
            } else {
                iLIZIZ = -1;
            }
        }
        return iLIZIZ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final boolean LJJIII() {
        boolean zLJJI;
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD != null) {
                zLJJI = nLEMediaRuntimeControllerLLD.LJJI();
            } else {
                zLJJI = false;
            }
        }
        return zLJJI;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLIIIJ() {
        int iLJJJJLI;
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD != null) {
                iLJJJJLI = nLEMediaRuntimeControllerLLD.LJJJJLI();
            } else {
                iLJJJJLI = -1;
            }
        }
        return iLJJJJLI;
    }

    public final NLEMediaRuntimeController LLD() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        if (nLEMediaSessionWrapper.LIZ != null && !nLEMediaSessionWrapper.LIZLLL.get()) {
            return (NLEMediaRuntimeController) nLEMediaSessionWrapper.LJ.getValue();
        }
        return null;
    }

    public final float LLF() {
        float fLJIJI;
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD != null) {
                fLJIJI = nLEMediaRuntimeControllerLLD.LJIJI();
            } else {
                fLJIJI = 0.0f;
            }
        }
        return fLJIJI;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final Pair<Integer, Integer> LJII() {
        Pair<Integer, Integer> pair;
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD == null || (pair = nLEMediaRuntimeControllerLLD.LJJ()) == null) {
                pair = new Pair<>(0, 0);
            }
        }
        return pair;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJIJI() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJIL = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJIL = nLEMediaRuntimeControllerLLD.LJIL();
                }
            }
            return iLJIL;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJIJIL() {
        /*
            r2 = this;
            com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper r1 = r2.LJ
            com.bytedance.ies.nle.editor_jni.NLEGlobalABConfig r0 = com.bytedance.ies.nle.editor_jni.NLEGlobalABConfig.LIZIZ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L20
            monitor-enter(r1)
            com.bytedance.ies.nle.editor_jni.NLEMediaRuntimeController r0 = r2.LLD()     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L19
            java.lang.String r0 = r0.LJIJJ()     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L1b
        L19:
            java.lang.String r0 = ""
        L1b:
            monitor-exit(r1)
            return r0
        L1d:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L20:
            com.bytedance.ies.nle.editor_jni.NLEMediaRuntimeController r0 = r2.LLD()
            if (r0 == 0) goto L2c
            java.lang.String r0 = r0.LJIJJ()
            if (r0 != 0) goto L2e
        L2c:
            java.lang.String r0 = ""
        L2e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114520f03.LJJIJIL():java.lang.String");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final void LJJJLZIJ() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    nLEMediaRuntimeControllerLLD.LJJII();
                }
            }
            return;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 != null) {
            nLEMediaRuntimeControllerLLD2.LJJII();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final void LJJLIIIJILLIZJL() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    nLEMediaRuntimeControllerLLD.LIZJ();
                }
            }
            return;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 != null) {
            nLEMediaRuntimeControllerLLD2.LIZJ();
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLIIJ() {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJIJL = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJIJL = nLEMediaRuntimeControllerLLD.LJJIJL();
                }
            }
            return iLJJIJL;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJIJL();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LLFF() {
        /*
            r2 = this;
            com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper r1 = r2.LJ
            com.bytedance.ies.nle.editor_jni.NLEGlobalABConfig r0 = com.bytedance.ies.nle.editor_jni.NLEGlobalABConfig.LIZIZ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L20
            monitor-enter(r1)
            com.bytedance.ies.nle.editor_jni.NLEMediaRuntimeController r0 = r2.LLD()     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L19
            java.lang.String r0 = r0.LJIJJLI()     // Catch: java.lang.Throwable -> L1d
            if (r0 != 0) goto L1b
        L19:
            java.lang.String r0 = ""
        L1b:
            monitor-exit(r1)
            return r0
        L1d:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L20:
            com.bytedance.ies.nle.editor_jni.NLEMediaRuntimeController r0 = r2.LLD()
            if (r0 == 0) goto L2c
            java.lang.String r0 = r0.LJIJJLI()
            if (r0 != 0) goto L2e
        L2c:
            java.lang.String r0 = ""
        L2e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114520f03.LLFF():java.lang.String");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final Pair<Integer, Integer> getCanvasSize() {
        Pair<Integer, Integer> pairLJIIJ;
        Pair<Integer, Integer> pair;
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD == null || (pair = nLEMediaRuntimeControllerLLD.LJIIJ()) == null) {
                    pair = new Pair<>(0, 0);
                }
            }
            return pair;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null || (pairLJIIJ = nLEMediaRuntimeControllerLLD2.LJIIJ()) == null) {
            return new Pair<>(0, 0);
        }
        return pairLJIIJ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final Pair<Integer, Integer> LJJ() {
        Integer second;
        NLEPlayerPublic nLEPlayerPublic;
        Pair pair;
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD == null) {
                return new Pair<>(-1, -1);
            }
            Pair<Integer, Integer> pairLJIILL = nLEMediaRuntimeControllerLLD.LJIILL();
            Integer first = pairLJIILL.getFirst();
            if (((first != null && first.intValue() == 0) || ((second = pairLJIILL.getSecond()) != null && second.intValue() == 0)) && (nLEPlayerPublic = this.LJI) != null) {
                SurfaceView surfaceView = nLEPlayerPublic.LJIIZILJ;
                if (surfaceView == null) {
                    pair = new Pair(0, 0);
                } else {
                    pair = new Pair(Integer.valueOf(surfaceView.getWidth()), Integer.valueOf(surfaceView.getHeight()));
                }
                if (((Number) pair.getFirst()).intValue() > 0 && ((Number) pair.getSecond()).intValue() > 0) {
                    Pair<Integer, Integer> pairLL = LL(((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue());
                    pairLJIILL = new Pair<>(pairLL.getFirst(), pairLL.getSecond());
                }
            }
            return pairLJIILL;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x000f  */
    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIJ(java.lang.String r3) {
        /*
            r2 = this;
            com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper r1 = r2.LJ
            monitor-enter(r1)
            com.bytedance.ies.nle.editor_jni.NLEMediaRuntimeController r0 = r2.LLD()     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto Lf
            java.lang.String r0 = r0.LJIJ(r3)     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L11
        Lf:
            java.lang.String r0 = ""
        L11:
            monitor-exit(r1)
            return r0
        L13:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114520f03.LJIIJ(java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJIJIIJIL(String str) {
        int iLJJJJ;
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD != null) {
                iLJJJJ = nLEMediaRuntimeControllerLLD.LJJJJ(str);
            } else {
                iLJJJJ = -1;
            }
        }
        return iLJJJJ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final String LJJJJLI(String nleSlotUUID) {
        String strLJIIZILJ;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
        if (nLEMediaRuntimeControllerLLD == null || (strLJIIZILJ = nLEMediaRuntimeControllerLLD.LJIIZILJ(nleSlotUUID)) == null) {
            return "";
        }
        return strLJIIZILJ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJLILLLLZI(String nleSlotUUID) {
        int iLJJIFFI;
        Intrinsics.checkNotNullParameter(nleSlotUUID, "nleSlotUUID");
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD != null) {
                iLJJIFFI = nLEMediaRuntimeControllerLLD.LJJIFFI(nleSlotUUID);
            } else {
                iLJJIFFI = -1;
            }
        }
        return iLJJIFFI;
    }

    public final int LJZL(Boolean bool) {
        int iLJII;
        boolean zBooleanValue = bool.booleanValue();
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD != null) {
                iLJII = nLEMediaRuntimeControllerLLD.LJII(zBooleanValue);
            } else {
                iLJII = -1;
            }
        }
        return iLJII;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0f0M] */
    public final void LLFZ(final INLEListenerEncoder iNLEListenerEncoder) {
        synchronized (this.LJ) {
            if (LLD() == null) {
                return;
            }
            ?? r1 = new NLEEncodeListenerWrapper() { // from class: X.0f0M
                @Override // com.bytedance.ies.nle.editor_jni.NLEEncodeListenerWrapper
                public final int onCompressBuffer(byte[] bArr, long j, int i, boolean z) {
                    return iNLEListenerEncoder.onEncoderDataAvailable(bArr, j, i, z);
                }
            };
            this.LJIIIIZZ = r1;
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD != 0) {
                nLEMediaRuntimeControllerLLD.LJJIJIL(r1);
            }
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final void setBackgroundColor(int i) {
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD != null) {
                nLEMediaRuntimeControllerLLD.LJJIIJZLJL(i);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0GnH] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0GnH] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJIJL(final SeekPrefMonitor$1$1$2 seekPrefMonitor$1$1$2) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJJJJL = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != 0) {
                    iLJJJJJL = nLEMediaRuntimeControllerLLD.LJJJJJL(new NLESeekStuckInfoCallbackWrapper() { // from class: X.0GnH
                        @Override // com.bytedance.ies.nle.editor_jni.NLESeekStuckInfoCallbackWrapper
                        public final void onResult(HashMap<String, String> map) {
                            INLESeekStuckInfoListener iNLESeekStuckInfoListener = seekPrefMonitor$1$1$2;
                            if (iNLESeekStuckInfoListener != null) {
                                iNLESeekStuckInfoListener.LIZ(map);
                            }
                        }
                    });
                }
            }
            return iLJJJJJL;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == 0) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJJJJL(new NLESeekStuckInfoCallbackWrapper() { // from class: X.0GnH
            @Override // com.bytedance.ies.nle.editor_jni.NLESeekStuckInfoCallbackWrapper
            public final void onResult(HashMap<String, String> map) {
                INLESeekStuckInfoListener iNLESeekStuckInfoListener = seekPrefMonitor$1$1$2;
                if (iNLESeekStuckInfoListener != null) {
                    iNLESeekStuckInfoListener.LIZ(map);
                }
            }
        });
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final long LJJIZ(boolean z) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        long jLJIIL = 0;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    jLJIIL = nLEMediaRuntimeControllerLLD.LJIIL(z);
                }
            }
            return jLJIIL;
        }
        if (LLD() == null) {
            return 0L;
        }
        return r0.LJIIL(z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJJ(boolean z) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJI = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJI = nLEMediaRuntimeControllerLLD.LJI(z);
                }
            }
            return iLJI;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJI(z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJLL(long j) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJIZ = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJIZ = nLEMediaRuntimeControllerLLD.LJJIZ(j);
                }
            }
            return iLJJIZ;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJIZ(j);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJZ(boolean z) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJ = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJ = nLEMediaRuntimeControllerLLD.LJ(z);
                }
            }
            return iLJ;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJ(z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLIIIIJ(String str) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJJJL = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJJJL = nLEMediaRuntimeControllerLLD.LJJJJL(str);
                }
            }
            return iLJJJJL;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJJJL(str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLL(boolean z) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJIIZ = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJIIZ = nLEMediaRuntimeControllerLLD.LJJIIZ(z);
                }
            }
            return iLJJIIZ;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJIIZ(z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final NLEError LJJZ(NLEPlayerPreviewMode nLEPlayerPreviewMode) {
        NLEError nLEErrorLJJJ;
        NLEError nLEErrorLJJJ2;
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD == null || (nLEErrorLJJJ2 = nLEMediaRuntimeControllerLLD.LJJJ(nLEPlayerPreviewMode)) == null) {
                    nLEErrorLJJJ2 = NLEError.OPERATION_ILLEGAL;
                }
            }
            return nLEErrorLJJJ2;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null || (nLEErrorLJJJ = nLEMediaRuntimeControllerLLD2.LJJJ(nLEPlayerPreviewMode)) == null) {
            return NLEError.OPERATION_ILLEGAL;
        }
        return nLEErrorLJJJ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJZZI(long j) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJIIZI = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJIIZI = nLEMediaRuntimeControllerLLD.LJJIIZI(j);
                }
            }
            return iLJJIIZI;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJIIZI(j);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJLJI(String str) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJIIIIZZ = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJIIIIZZ = nLEMediaRuntimeControllerLLD.LJIIIIZZ(str);
                }
            }
            return iLJIIIIZZ;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJIIIIZZ(str);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJLL(int i) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJJJIZL = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJJJIZL = nLEMediaRuntimeControllerLLD.LJJJJIZL(i);
                }
            }
            return iLJJJJIZL;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJJJIZL(i);
    }

    public final int LLI(float f) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJIJLIJ = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJIJLIJ = nLEMediaRuntimeControllerLLD.LJJIJLIJ(f);
                }
            }
            return iLJJIJLIJ;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJIJLIJ(f);
    }

    public final int LLII(Bitmap bitmap) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJJIL = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJJIL = nLEMediaRuntimeControllerLLD.LJJJIL(bitmap);
                }
            }
            return iLJJJIL;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJJIL(bitmap);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final Bitmap LJJIFFI(int i) {
        int iIntValue;
        Integer numValueOf;
        VEQualityScoreType qualityScoreType = VEQualityScoreType.VQScoreNone;
        Intrinsics.checkNotNullParameter(qualityScoreType, "qualityScoreType");
        Pair<Integer, Integer> canvasSize = getCanvasSize();
        NLELoggerListener nLELoggerListener = NLE.LIZIZ;
        if (nLELoggerListener != null) {
            LogLevel logLevel = LogLevel.LEVEL_INFO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NLEVEPublic2: getCurrDisplayImage width:");
            sb.append(i);
            sb.append(", veSize:");
            sb.append(canvasSize.getFirst().intValue());
            sb.append('x');
            sb.append(canvasSize.getSecond().intValue());
            nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
        }
        if (canvasSize.getFirst().intValue() != 0 && canvasSize.getSecond().intValue() != 0) {
            if (i > 0 && i < canvasSize.getFirst().intValue()) {
                iIntValue = (canvasSize.getSecond().intValue() * i) / canvasSize.getFirst().intValue();
            } else {
                i = canvasSize.getFirst().intValue();
                iIntValue = canvasSize.getSecond().intValue();
            }
            if (!VEConfigCenter.getInstance().getValue("ve_editor_get_display_image_size_opt", false).booleanValue()) {
                if (i % 2 == 1) {
                    i++;
                }
                if (iIntValue % 2 == 1) {
                    iIntValue++;
                }
            }
            if (i != 0 && iIntValue != 0) {
                synchronized (this.LJ) {
                    try {
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, iIntValue, Bitmap.Config.ARGB_8888);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap == null) {
                            return null;
                        }
                        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                        if (nLEMediaRuntimeControllerLLD == null) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(nLEMediaRuntimeControllerLLD.LJIIJJI(qualityScoreType.ordinal(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                        }
                        int iSwigValue = NLEError.SUCCESS.swigValue();
                        if (numValueOf == null || numValueOf.intValue() != iSwigValue) {
                            NLELoggerListener nLELoggerListener2 = NLE.LIZIZ;
                            if (nLELoggerListener2 != null) {
                                nLELoggerListener2.onLog(LogLevel.LEVEL_ERROR, Intrinsics.stringPlus("NLEVEPublic2: getCurrDisplayImage getDisplayImage failed! ", numValueOf));
                            }
                            if (!bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.isRecycled()) {
                                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                                return null;
                            }
                        }
                        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.nl.med15.nle13.run3.NLEMediaRuntimeImplPublic", "getCurrDisplayImage", "java/lang/Throwable", ProfileManager.VERSION);
                        NLELoggerListener nLELoggerListener3 = NLE.LIZIZ;
                        if (nLELoggerListener3 != null) {
                            nLELoggerListener3.onLog(LogLevel.LEVEL_ERROR, Intrinsics.stringPlus("NLEVEPublic2: getCurrDisplayImage createBitmap failed! ", th.getMessage()));
                        }
                        return null;
                    }
                }
            }
        }
        return null;
    }

    public final int LJZI(String str, String str2) {
        int iLIZ;
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD != null) {
                iLIZ = nLEMediaRuntimeControllerLLD.LIZ(str, str2);
            } else {
                iLIZ = -1;
            }
        }
        return iLIZ;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJIJLIJ(int i, boolean z) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJFF = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJFF = nLEMediaRuntimeControllerLLD.LJFF(i, z);
                }
            }
            return iLJFF;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJFF(i, z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final void LJJJ(int i, int i2) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    nLEMediaRuntimeControllerLLD.LJJIJ(i, i2);
                }
            }
            return;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 != null) {
            nLEMediaRuntimeControllerLLD2.LJJIJ(i, i2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJJJI(java.lang.String r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "nleSlotUUID"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionWrapper r1 = r2.LJ
            com.bytedance.ies.nle.editor_jni.NLEGlobalABConfig r0 = com.bytedance.ies.nle.editor_jni.NLEGlobalABConfig.LIZIZ()
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L25
            monitor-enter(r1)
            com.bytedance.ies.nle.editor_jni.NLEMediaRuntimeController r0 = r2.LLD()     // Catch: java.lang.Throwable -> L22
            if (r0 == 0) goto L1e
            java.lang.String r0 = r0.LJIILIIL(r3, r4)     // Catch: java.lang.Throwable -> L22
            if (r0 != 0) goto L20
        L1e:
            java.lang.String r0 = ""
        L20:
            monitor-exit(r1)
            return r0
        L22:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L25:
            com.bytedance.ies.nle.editor_jni.NLEMediaRuntimeController r0 = r2.LLD()
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.LJIILIIL(r3, r4)
            if (r0 != 0) goto L33
        L31:
            java.lang.String r0 = ""
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1114520f03.LJJJI(java.lang.String, java.lang.String):java.lang.String");
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJJI(String str, boolean z) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJIIIZ = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJIIIZ = nLEMediaRuntimeControllerLLD.LJIIIZ(str, z);
                }
            }
            return iLJIIIZ;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJIIIZ(str, z);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJJL(String str, NLESegmentBrushSticker nleSegmentSticker) {
        Intrinsics.checkNotNullParameter(nleSegmentSticker, "nleSegmentSticker");
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJJJLL = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJJJLL = nLEMediaRuntimeControllerLLD.LJJJJLL(str, nleSegmentSticker);
                }
            }
            return iLJJJJLL;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJJJLL(str, nleSegmentSticker);
    }

    public final Pair<Integer, Integer> LL(int i, int i2) {
        Pair<Integer, Integer> pair;
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD == null || (pair = nLEMediaRuntimeControllerLLD.LJIILLIIL(i, i2)) == null) {
                pair = new Pair<>(-1, -1);
            }
        }
        return pair;
    }

    public final int LLFFF(long j, String str) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJIIJ = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJIIJ = nLEMediaRuntimeControllerLLD.LJJIIJ((int) j, (int) 0, str);
                }
            }
            return iLJJIIJ;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJIIJ((int) j, (int) 0, str);
    }

    public final int LLIFFJFJJ(long j, long j2) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJIL = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJIL = nLEMediaRuntimeControllerLLD.LJJIL(j, j2);
                }
            }
            return iLJJIL;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJIL(j, j2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1114520f03(NLEMediaSessionWrapper nleEditorPublic, NLEMediaConfig mediaConfig, NLEPlayerPublic nLEPlayerPublic) {
        super(nleEditorPublic);
        Intrinsics.checkNotNullParameter(nleEditorPublic, "nleEditorPublic");
        Intrinsics.checkNotNullParameter(mediaConfig, "mediaConfig");
        this.LJ = nleEditorPublic;
        this.LJFF = mediaConfig;
        this.LJI = nLEPlayerPublic;
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJJIZL(double d, double d2, double d3) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJJI = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJJI = nLEMediaRuntimeControllerLLD.LJJJI(d, d2, d3);
                }
            }
            return iLJJJI;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJJI(d, d2, d3);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJJJLL(double d, double d2, double d3) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJJJI = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJJJI = nLEMediaRuntimeControllerLLD.LJJJJI(d, d2, d3);
                }
            }
            return iLJJJJI;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJJJI(d, d2, d3);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJLLI(String str, String str2, boolean z) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJJJJ = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJJJJ = nLEMediaRuntimeControllerLLD.LJJJJJ(str, str2, z);
                }
            }
            return iLJJJJJ;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJJJJ(str, str2, z);
    }

    public final void LLFII(int i, int i2, int i3, int i4) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    nLEMediaRuntimeControllerLLD.LJJIJIIJI(i, i2, i3, i4);
                }
            }
            return;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 != null) {
            nLEMediaRuntimeControllerLLD2.LJJIJIIJI(i, i2, i3, i4);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLIIIJJIZ(ArrayList<Long> arrayList, int i, int i2, NLE_GET_FRAME_FLAGS nle_get_frame_flags, INLEListenerGetImage iNLEListenerGetImage) {
        return LJJLI(arrayList, i, i2, nle_get_frame_flags, false, iNLEListenerGetImage);
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final void LJJIIZ(float f, float f2, float f3, int i, int i2) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    nLEMediaRuntimeControllerLLD.LJJIJIIJIL(f, f2, f3, i, i2);
                }
            }
            return;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 != null) {
            nLEMediaRuntimeControllerLLD2.LJJIJIIJIL(f, f2, f3, i, i2);
        }
    }

    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJIIZI(int i, String str, long j, long j2, boolean z) {
        NLEMediaSessionWrapper nLEMediaSessionWrapper = this.LJ;
        int iLJJIII = -1;
        if (NLEGlobalABConfig.LIZIZ().LIZ()) {
            synchronized (nLEMediaSessionWrapper) {
                NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
                if (nLEMediaRuntimeControllerLLD != null) {
                    iLJJIII = nLEMediaRuntimeControllerLLD.LJJIII(i, (int) j, (int) j2, str, z);
                }
            }
            return iLJJIII;
        }
        NLEMediaRuntimeController nLEMediaRuntimeControllerLLD2 = LLD();
        if (nLEMediaRuntimeControllerLLD2 == null) {
            return -1;
        }
        return nLEMediaRuntimeControllerLLD2.LJJIII(i, (int) j, (int) j2, str, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0eaG] */
    @Override // com.bytedance.ies.nle.editor_jni.INLEMediaRuntime
    public final int LJJLI(ArrayList<Long> arrayList, int i, int i2, NLE_GET_FRAME_FLAGS nle_get_frame_flags, boolean z, final INLEListenerGetImage iNLEListenerGetImage) {
        final boolean zLIZIZ;
        synchronized (this.LJ) {
            NLEMediaRuntimeController nLEMediaRuntimeControllerLLD = LLD();
            if (nLEMediaRuntimeControllerLLD == 0) {
                return -1;
            }
            NLEMediaConfig nLEMediaConfig = this.LJFF;
            if (nLEMediaConfig == null) {
                zLIZIZ = true;
            } else {
                zLIZIZ = nLEMediaConfig.LIZIZ();
            }
            ?? r8 = new NLEListenerGetImageWrapper() { // from class: X.0eaG
                public final int LIZ(byte[] bArr, int i3, int i4, int i5, float f) {
                    if (bArr != null) {
                        INLEListenerGetImage iNLEListenerGetImage2 = iNLEListenerGetImage;
                        if (iNLEListenerGetImage2 == null) {
                            return 0;
                        }
                        return iNLEListenerGetImage2.LIZ(bArr, i3, i4, i5, f);
                    }
                    this.LJLZ().post(new ARunnableS159S0200000_25(iNLEListenerGetImage, this, 0));
                    return 0;
                }

                @Override // com.bytedance.ies.nle.editor_jni.NLEListenerGetImageWrapper
                public final int onGetImageDataCalled(byte[] bArr, int i3, int i4, int i5, float f) {
                    if (zLIZIZ) {
                        try {
                            return LIZ(bArr, i3, i4, i5, f);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.nl.med15.nle13.run3.NLEMediaRuntimeImplPublic$getImages$1$1", "onGetImageDataCalled", "java/lang/Throwable", ProfileManager.VERSION);
                            String strLIZJ = C1146840fqB.LIZJ(th);
                            NLE nle = NLE.LIZ;
                            NLELoggerListener nLELoggerListener = NLE.LIZIZ;
                            if (nLELoggerListener != null) {
                                LogLevel logLevel = LogLevel.LEVEL_ERROR;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("NLEVEPublic2: getImages onGetImageDataCalled exception! errorMsg: ");
                                sb.append((Object) th.getMessage());
                                sb.append(" stack: ");
                                sb.append(strLIZJ);
                                nLELoggerListener.onLog(logLevel, StringBuilderCache.release(sb));
                                return 0;
                            }
                            return 0;
                        }
                    }
                    return LIZ(bArr, i3, i4, i5, f);
                }
            };
            this.LJII = r8;
            return nLEMediaRuntimeControllerLLD.LJIILJJIL(arrayList, i, i2, nle_get_frame_flags, z, r8);
        }
    }
}
