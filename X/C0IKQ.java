package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.ttvideoengine.EngineGlobalConfig;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.0IKQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IKQ {
    public final HashMap<Integer, InterfaceC469050IKu> LIZ = new HashMap<>();

    public final boolean LIZIZ() {
        InterfaceC469050IKu interfaceC469050IKu = this.LIZ.get(1);
        if (interfaceC469050IKu != null) {
            return interfaceC469050IKu.LIZJ();
        }
        return false;
    }

    public final boolean LIZJ() {
        InterfaceC469050IKu interfaceC469050IKu = this.LIZ.get(1);
        if (interfaceC469050IKu != null) {
            return interfaceC469050IKu.LJFF();
        }
        return false;
    }

    public final boolean LIZ(EffectConfig effectConfig) {
        Iterator<InterfaceC469050IKu> it = this.LIZ.values().iterator();
        boolean z = false;
        while (it.hasNext()) {
            boolean zLJ = it.next().LJ(effectConfig);
            if (zLJ) {
                z = zLJ;
            }
        }
        return z;
    }

    public final void LIZLLL(Bundle bundle, VideoSurface videoSurface) {
        int i = bundle.getInt("effect_type");
        InterfaceC469050IKu interfaceC469050IKu = this.LIZ.get(Integer.valueOf(i));
        if (interfaceC469050IKu == null) {
            if (bundle.getInt("action") == 21 && i == 1) {
                interfaceC469050IKu = new InterfaceC469050IKu() { // from class: X.0HKS
                    public boolean LIZ;
                    public boolean LIZIZ;
                    public boolean LIZJ;
                    public boolean LIZLLL;
                    public Bundle LJ;

                    @Override // X.InterfaceC469050IKu
                    public final boolean LIZJ() {
                        return this.LIZ;
                    }

                    @Override // X.InterfaceC469050IKu
                    public final boolean LJFF() {
                        return this.LIZJ;
                    }

                    @Override // X.InterfaceC469050IKu
                    public final void LJII(boolean z) {
                        this.LIZ = z;
                    }

                    @Override // X.InterfaceC469050IKu
                    public final boolean LJ(EffectConfig effectConfig) {
                        this.LIZJ = this.LIZ;
                        if (this.LIZLLL) {
                            effectConfig.setEffectOpen(1, 1);
                        }
                        return this.LIZLLL;
                    }

                    @Override // X.InterfaceC469050IKu
                    public final void LIZLLL(VideoSurface videoSurface2) {
                        this.LJ.putInt("enable_bmf", EngineGlobalConfig.getInstance().getEnableBmf());
                        this.LJ.putString("moduleName", "");
                        videoSurface2.setEffect(this.LJ);
                    }

                    @Override // X.InterfaceC469050IKu
                    public final void LIZ(VideoSurface videoSurface2, boolean z) {
                        LJIIIIZZ(false, videoSurface2, z);
                        this.LIZ = false;
                        this.LIZIZ = false;
                        this.LIZJ = false;
                        this.LIZLLL = false;
                        this.LJ = null;
                    }

                    @Override // X.InterfaceC469050IKu
                    public final void LIZIZ(Bundle bundle2, VideoSurface videoSurface2) {
                        if (bundle2.getInt("action") == 21) {
                            this.LIZ = true;
                            this.LIZIZ = bundle2.getBoolean("use_effect");
                            this.LIZLLL = bundle2.getBoolean("asyncInit");
                            bundle2.remove("use_effect");
                            this.LJ = bundle2;
                            return;
                        }
                        if (bundle2.getInt("action") != 19) {
                            return;
                        }
                        this.LIZIZ = bundle2.getBoolean("use_effect");
                        LJIIIIZZ(this.LIZIZ, videoSurface2, bundle2.getBoolean("HasFirstFrameShown"));
                    }

                    public final void LJIIIIZZ(boolean z, VideoSurface videoSurface2, boolean z2) {
                        this.LIZIZ = z;
                        if (videoSurface2 != null && z2) {
                            try {
                                Bundle bundle2 = new Bundle();
                                bundle2.putInt("action", 19);
                                int i2 = 1;
                                bundle2.putInt("effect_type", 1);
                                if (!this.LIZIZ) {
                                    i2 = 0;
                                }
                                bundle2.putInt("int_value", i2);
                                videoSurface2.setEffect(bundle2);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.tt.tex67", "opsha13", "java/lang/Exception", ProfileManager.VERSION);
                                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                    TTVideoEngineLog.i("[SALog]", "[SALog]doOpenSharpen catch exception e=" + e);
                                }
                            }
                        }
                    }

                    @Override // X.InterfaceC469050IKu
                    public final void LJI(float f, VideoSurface videoSurface2, boolean z, boolean z2) {
                        boolean z3 = this.LIZIZ;
                        boolean z4 = false;
                        if (f >= 31.0f || f <= 0.0f) {
                            z3 = false;
                        }
                        if (!z2) {
                            z4 = z3;
                        }
                        this.LIZIZ = z4;
                        LJIIIIZZ(z4, videoSurface2, z);
                    }
                };
                this.LIZ.put(1, interfaceC469050IKu);
            } else {
                return;
            }
        }
        interfaceC469050IKu.LIZIZ(bundle, videoSurface);
    }
}
