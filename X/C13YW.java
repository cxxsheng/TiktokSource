package X;

import X.C1348280l55;
import X.C1348290l56;
import X.C1348300l57;
import X.C20070213Yb;
import X.InterfaceC1348010l4e;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.PlayerCommand;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.StringList;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.math.Matrix3x3d;
import com.ss.texturerender.math.Quaternion;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.TTVideoEngine;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13YW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13YW {
    public static final int LIZIZ(Boolean bool) {
        return Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v100 */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v103 */
    /* JADX WARN: Type inference failed for: r3v104 */
    /* JADX WARN: Type inference failed for: r3v105 */
    /* JADX WARN: Type inference failed for: r3v106 */
    /* JADX WARN: Type inference failed for: r3v107 */
    /* JADX WARN: Type inference failed for: r3v108 */
    /* JADX WARN: Type inference failed for: r3v109 */
    /* JADX WARN: Type inference failed for: r3v110 */
    /* JADX WARN: Type inference failed for: r3v111 */
    /* JADX WARN: Type inference failed for: r3v112 */
    /* JADX WARN: Type inference failed for: r3v113 */
    /* JADX WARN: Type inference failed for: r3v114 */
    /* JADX WARN: Type inference failed for: r3v115 */
    /* JADX WARN: Type inference failed for: r3v116 */
    /* JADX WARN: Type inference failed for: r3v117 */
    /* JADX WARN: Type inference failed for: r3v118 */
    /* JADX WARN: Type inference failed for: r3v40, types: [T] */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r3v81 */
    /* JADX WARN: Type inference failed for: r3v82 */
    /* JADX WARN: Type inference failed for: r3v83 */
    /* JADX WARN: Type inference failed for: r3v84 */
    /* JADX WARN: Type inference failed for: r3v85 */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87 */
    /* JADX WARN: Type inference failed for: r3v88 */
    /* JADX WARN: Type inference failed for: r3v89 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r3v95 */
    /* JADX WARN: Type inference failed for: r3v96 */
    /* JADX WARN: Type inference failed for: r3v97 */
    /* JADX WARN: Type inference failed for: r3v98 */
    /* JADX WARN: Type inference failed for: r3v99 */
    public static final <T> T LIZ(C20066913Wu c20066913Wu, PlayerCommand<T> command) {
        VideoSurface textureSurface;
        VideoSurface textureSurface2;
        InterfaceC1685930trg interfaceC1685930trg;
        Surface surface;
        Integer numValueOf;
        C13XJ c13xj;
        VideoSurface textureSurface3;
        VideoSurface textureSurface4;
        VideoSurface textureSurface5;
        VideoSurface textureSurface6;
        float speed;
        PlaybackParams playbackParams;
        VideoSurface textureSurface7;
        int currentPlaybackTime;
        ?? r3;
        Intrinsics.checkNotNullParameter(c20066913Wu, "<this>");
        Intrinsics.checkNotNullParameter(command, "command");
        boolean z = false;
        Integer num = (T) null;
        if (command instanceof PlayerCommand.Getter) {
            PlayerCommand.Getter getter = (PlayerCommand.Getter) command;
            Intrinsics.checkNotNullParameter(getter, "getter");
            try {
                if (getter instanceof C20070313Yc) {
                    r3 = (T) Boolean.valueOf(Intrinsics.areEqual(c20066913Wu.i, ((C20070313Yc) getter).e));
                } else if (getter instanceof C20072213Yv) {
                    if (Intrinsics.areEqual(c20066913Wu.i, ((C20072213Yv) getter).e) && c20066913Wu.isPlaying()) {
                        z = true;
                    }
                    r3 = (T) Boolean.valueOf(z);
                } else if (getter instanceof C20071013Yj) {
                    C13XJ c13xj2 = c20066913Wu.e;
                    Integer num2 = num;
                    if (c13xj2 != null) {
                        num2 = (T) c13xj2.getTextureSurface();
                    }
                    if (num2 != null) {
                        z = true;
                    }
                    r3 = (T) Boolean.valueOf(z);
                } else if (getter instanceof C20070713Yg) {
                    C13XJ c13xj3 = c20066913Wu.e;
                    Integer num3 = num;
                    if (c13xj3 != null) {
                        num3 = (T) Integer.valueOf(c13xj3.getIntOption(1403));
                    }
                    r3 = (T) C13YD.LIZJ(num3);
                } else if (getter instanceof C20068613Xl) {
                    C13XJ c13xj4 = c20066913Wu.e;
                    r3 = num;
                    if (c13xj4 != null) {
                        r3 = (T) Long.valueOf(c13xj4.getLongOption(64));
                    }
                } else if (getter instanceof PlayerCommand.Getter.PlayTimeSync) {
                    C13XJ c13xj5 = c20066913Wu.e;
                    if (c13xj5 != null) {
                        currentPlaybackTime = c13xj5.getCurrentPlaybackTime();
                    } else {
                        currentPlaybackTime = -1;
                    }
                    r3 = (T) Integer.valueOf(currentPlaybackTime);
                } else if (getter instanceof C20071513Yo) {
                    C13XJ c13xj6 = c20066913Wu.e;
                    r3 = num;
                    if (c13xj6 != null) {
                        r3 = (T) Long.valueOf(c13xj6.getLongOption(60));
                    }
                } else if (getter instanceof C20068813Xn) {
                    C13XJ c13xj7 = c20066913Wu.e;
                    r3 = num;
                    if (c13xj7 != null) {
                        r3 = (T) Integer.valueOf(c13xj7.getIntOption(44));
                    }
                } else if (getter instanceof C20068913Xo) {
                    C13XJ c13xj8 = c20066913Wu.e;
                    Integer num4 = num;
                    if (c13xj8 != null) {
                        num4 = (T) Integer.valueOf(c13xj8.getIntOption(44));
                    }
                    if (num4 != null && num4.intValue() == 4096) {
                        r3 = (T) "AAC";
                    } else {
                        r3 = (T) ((String) getter.c);
                    }
                } else if (getter instanceof C20068713Xm) {
                    C13XJ c13xj9 = c20066913Wu.e;
                    r3 = num;
                    if (c13xj9 != null) {
                        r3 = (T) Integer.valueOf(c13xj9.getIntOption(59));
                    }
                } else if (getter instanceof C20069413Xt) {
                    C13XJ c13xj10 = c20066913Wu.e;
                    Integer num5 = num;
                    if (c13xj10 != null) {
                        num5 = (T) Integer.valueOf(c13xj10.getIntOption(59));
                    }
                    r3 = (T) C13YD.LIZ(num5);
                } else if (getter instanceof PlayerCommand.Getter.AudioVolume) {
                    r3 = (T) Float.valueOf(c20066913Wu.W.d);
                } else if (getter instanceof C13QB) {
                    r3 = (T) Boolean.valueOf(c20066913Wu.e.isLooping());
                } else if (getter instanceof C20047013Pd) {
                    C13XJ c13xj11 = c20066913Wu.e;
                    r3 = num;
                    if (c13xj11 != null) {
                        VideoSurface textureSurface8 = c13xj11.getTextureSurface();
                        r3 = num;
                        if (textureSurface8 != null) {
                            r3 = (T) Float.valueOf(textureSurface8.getFloatOption(125));
                        }
                    }
                } else if (getter instanceof C20072313Yw) {
                    C13XJ c13xj12 = c20066913Wu.e;
                    r3 = num;
                    if (c13xj12 != null) {
                        VideoSurface textureSurface9 = c13xj12.getTextureSurface();
                        r3 = num;
                        if (textureSurface9 != null) {
                            r3 = (T) Integer.valueOf(textureSurface9.getIntOption(126, 5));
                        }
                    }
                } else if (getter instanceof C20072413Yx) {
                    C13XJ c13xj13 = c20066913Wu.e;
                    r3 = num;
                    if (c13xj13 != null) {
                        VideoSurface textureSurface10 = c13xj13.getTextureSurface();
                        r3 = num;
                        if (textureSurface10 != null) {
                            r3 = (T) textureSurface10.getStringOption(NitaOptAB.OPEN_ALL, 5);
                        }
                    }
                } else if (getter instanceof C20047713Pk) {
                    r3 = (T) Float.valueOf(c20066913Wu.LJJI(12));
                } else if (getter instanceof C13PM) {
                    HashMap map = (T) new HashMap();
                    map.putAll(c20066913Wu.LJJJJLL());
                    r3 = map;
                } else if (getter instanceof C20072513Yy) {
                    HashMap map2 = (T) new HashMap();
                    map2.putAll(c20066913Wu.LJIIJ());
                    r3 = map2;
                } else if (getter instanceof C13QV) {
                    HashMap map3 = (T) new HashMap();
                    map3.putAll(c20066913Wu.LJIIIIZZ());
                    r3 = map3;
                } else if (getter instanceof C20070113Ya) {
                    HashMap map4 = (T) new HashMap();
                    map4.putAll(c20066913Wu.LJIL());
                    r3 = map4;
                } else if (getter instanceof C20072613Yz) {
                    HashMap map5 = (T) new HashMap();
                    map5.putAll(c20066913Wu.LJJJJJ());
                    r3 = map5;
                } else if (getter instanceof C20047913Pm) {
                    r3 = (T) C13YD.LIZIZ(c20066913Wu);
                } else if (getter instanceof C20070613Yf) {
                    C13XJ c13xj14 = c20066913Wu.e;
                    r3 = num;
                    if (c13xj14 != null) {
                        r3 = (T) c13xj14.getStringOption(1001);
                    }
                } else if (getter instanceof C20070513Ye) {
                    r3 = (T) c20066913Wu.i;
                } else if (getter instanceof C13QD) {
                    C13XJ c13xj15 = c20066913Wu.e;
                    if (c13xj15 != null && (textureSurface7 = c13xj15.getTextureSurface()) != null && textureSurface7.getIntOption(137) == 1) {
                        z = true;
                    }
                    r3 = (T) Boolean.valueOf(z);
                } else if (getter instanceof C13Z1) {
                    C13XJ c13xj16 = c20066913Wu.e;
                    if (c13xj16 != null && (playbackParams = c13xj16.getPlaybackParams()) != null) {
                        speed = playbackParams.getSpeed();
                    } else {
                        speed = 1.0f;
                    }
                    r3 = (T) Float.valueOf(speed);
                } else {
                    r3 = getter.c;
                }
                return r3 == 0 ? getter.c : (T) r3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.sd.im.get56", "exe1get27", "java/lang/Throwable", ProfileManager.VERSION);
                String.valueOf(th);
                return getter.c;
            }
        }
        if (command instanceof C13YX) {
            final C13YX c13yx = (C13YX) command;
            if (c13yx instanceof C20070213Yb) {
                C13XJ c13xj17 = c20066913Wu.e;
                if (c13xj17 != null && (textureSurface6 = c13xj17.getTextureSurface()) != null) {
                    textureSurface6.saveFrame(new Bundle(), new VideoSurface.SaveFrameCallback() { // from class: com.ss.android.ugc.aweme.player.sdk.impl.PlayerCommandUtilKt$execSet$1$1
                        @Override // com.ss.texturerender.VideoSurface.SaveFrameCallback
                        public final int onFrame(ByteBuffer byteBuffer, int i, int i2) {
                            ((C20070213Yb) c13yx).d.onFrame(byteBuffer, i, i2);
                            return 0;
                        }
                    });
                } else {
                    ((C20070213Yb) c13yx).d.onFrame(null, 0, 0);
                    return null;
                }
            } else if (c13yx instanceof C1685800trT) {
                C13XJ c13xj18 = c20066913Wu.e;
                if (c13xj18 != null && (textureSurface5 = c13xj18.getTextureSurface()) != null) {
                    textureSurface5.onTouchEvent(((C1685800trT) c13yx).d);
                    return null;
                }
            } else if (c13yx instanceof C1282340jMj) {
                C13XJ c13xj19 = c20066913Wu.e;
                if (c13xj19 != null && (textureSurface4 = c13xj19.getTextureSurface()) != null) {
                    textureSurface4.setIntOption(106, LIZIZ(Boolean.valueOf(((C1282340jMj) c13yx).d)));
                    return null;
                }
            } else if (c13yx instanceof C1282350jMk) {
                C13XJ c13xj20 = c20066913Wu.e;
                if (c13xj20 != null && (textureSurface3 = c13xj20.getTextureSurface()) != null) {
                    textureSurface3.setIntOption(137, ((C1282350jMk) c13yx).d ? 1 : 0);
                    return null;
                }
            } else if (c13yx instanceof C20070413Yd) {
                C20071313Ym c20071313Ym = ((C20070413Yd) c13yx).d;
                if (c20071313Ym != null) {
                    surface = c20071313Ym.LIZ;
                } else {
                    surface = null;
                }
                if (c20071313Ym != null) {
                    numValueOf = Integer.valueOf(c20071313Ym.LIZIZ);
                } else {
                    numValueOf = null;
                }
                if (surface != null && numValueOf != null && (c13xj = c20066913Wu.e) != null) {
                    c13xj.setExtraSurface(surface, numValueOf.intValue());
                    return null;
                }
            } else if (c13yx instanceof C1348290l56) {
                C13XJ c13xj21 = c20066913Wu.e;
                if (c13xj21 != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("action", 21);
                    bundle.putInt("effect_type", 29);
                    bundle.putInt("use_effect", 1);
                    C1348300l57 c1348300l57 = ((C1348290l56) c13yx).d;
                    if (c1348300l57 != null) {
                        bundle.putParcelable("plate_rotation_bitmap", c1348300l57.LIZ);
                        bundle.putFloat("plate_bitmap_ypos_ratio", c1348300l57.LIZLLL);
                        bundle.putFloat("plate_bitmap_xpos_ratio", c1348300l57.LIZJ);
                        bundle.putFloat("plate_bitmap_scale_ratio", c1348300l57.LIZIZ);
                        bundle.putInt("plate_rotation_speed", c1348300l57.LJ);
                        bundle.putFloat("plate_alpha_change_target", c1348300l57.LJFF);
                        bundle.putInt("plate_alpha_change_times", c1348300l57.LJI);
                        bundle.putSerializable("plate_rotation_state", new VideoSurface.NotifyUIAnimationState() { // from class: com.ss.android.ugc.aweme.player.sdk.impl.PlayerCommandUtilKt$execSet$2$1$1
                            @Override // com.ss.texturerender.VideoSurface.NotifyUIAnimationState
                            public final void onAnimationState(int i) {
                                C1348280l55 c1348280l55;
                                InterfaceC1348010l4e interfaceC1348010l4e;
                                C1348300l57 c1348300l572 = ((C1348290l56) c13yx).d;
                                if (c1348300l572 != null && (c1348280l55 = c1348300l572.LJII) != null && (interfaceC1348010l4e = c1348280l55.d) != null) {
                                    interfaceC1348010l4e.onAnimationState(i);
                                }
                            }
                        });
                    }
                    c13xj21.setEffect(bundle);
                    return null;
                }
            } else if (c13yx instanceof C1685840trX) {
                StringList surfaceControlSnapshotSupportScenes = PlayerSettingCenter.getSurfaceControlSnapshotSupportScenes();
                if (surfaceControlSnapshotSupportScenes == null || surfaceControlSnapshotSupportScenes.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    C13XJ c13xj22 = c20066913Wu.e;
                    if (c13xj22 != null) {
                        c13xj22.snapshot2(new InterfaceC469190ILi() { // from class: X.0trh
                            @Override // X.InterfaceC469190ILi
                            public final void LIZ(int i, int i2, Bitmap bitmap) {
                                InterfaceC1685930trg interfaceC1685930trg2;
                                C1685830trW c1685830trW = ((C1685840trX) c13yx).d;
                                if (c1685830trW != null && (interfaceC1685930trg2 = c1685830trW.d) != null) {
                                    interfaceC1685930trg2.LIZ(bitmap);
                                }
                            }
                        });
                        return null;
                    }
                } else {
                    C1685830trW c1685830trW = ((C1685840trX) c13yx).d;
                    if (c1685830trW != null && (interfaceC1685930trg = c1685830trW.d) != null) {
                        interfaceC1685930trg.LIZ(null);
                        return null;
                    }
                }
            } else {
                if (c13yx instanceof C1282190jMU) {
                    InterfaceC199987136o interfaceC199987136o = C548780LXl.LIZ;
                    C548780LXl.LIZ = new InterfaceC199987136o() { // from class: X.0jMV
                        @Override // X.InterfaceC199987136o
                        public final float LIZ() {
                            return (float) ((C1282160jMR) ((C1282190jMU) c13yx).d).LIZ.LJIIIZ();
                        }

                        @Override // X.InterfaceC199987136o
                        public final void refresh() {
                            C1282160jMR c1282160jMR = (C1282160jMR) ((C1282190jMU) c13yx).d;
                            c1282160jMR.LIZ.LJIJJLI(null);
                            c1282160jMR.LIZ.LJIIJJI();
                        }
                    };
                    return null;
                }
                if (c13yx instanceof C1282180jMT) {
                    TTVideoEngine.setNativeThreadInterface(new InterfaceC1095060eUf() { // from class: X.0jMQ
                        @Override // X.InterfaceC1095060eUf
                        public final void LIZIZ(List<Integer> list) {
                            C1282160jMR c1282160jMR = (C1282160jMR) ((C1282180jMT) c13yx).d;
                            c1282160jMR.LIZ.LJIJJLI(list);
                            c1282160jMR.LIZ.LJIIJJI();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
                        @Override // X.InterfaceC1095060eUf
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final float LIZ(int r4) {
                            /*
                                r3 = this;
                                X.13YX<java.lang.Object> r0 = r1
                                X.0jMT r0 = (X.C1282180jMT) r0
                                X.0jMS r0 = r0.d
                                X.0jMR r0 = (X.C1282160jMR) r0
                                X.0jM6 r0 = r0.LIZ
                                X.0jM5 r1 = r0.LIZLLL
                                X.0jCh r0 = r1.LIZ
                                X.0jM8 r0 = r0.getConfig()
                                boolean r0 = r0.LIZIZ
                                if (r0 == 0) goto L20
                                X.0jCh r0 = r1.LIZ
                                X.0jM8 r0 = r0.getConfig()
                                boolean r0 = r0.LJ
                                if (r0 != 0) goto L34
                            L20:
                                X.0jCh r0 = r1.LIZ
                                X.0jM8 r0 = r0.getConfig()
                                boolean r0 = r0.LIZJ
                                if (r0 == 0) goto L49
                                X.0jCh r0 = r1.LIZ
                                X.0jM8 r0 = r0.getConfig()
                                boolean r0 = r0.LJFF
                                if (r0 == 0) goto L49
                            L34:
                                java.util.Map<java.lang.Long, X.0jMB> r2 = r1.LJIIL
                                long r0 = (long) r4
                                java.lang.Long r0 = java.lang.Long.valueOf(r0)
                                java.util.HashMap r2 = (java.util.HashMap) r2
                                java.lang.Object r0 = r2.get(r0)
                                X.0jM4 r0 = (X.C1281930jM4) r0
                                if (r0 == 0) goto L49
                                double r1 = r0.LJIILL
                            L47:
                                float r0 = (float) r1
                                return r0
                            L49:
                                r1 = 0
                                goto L47
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1282150jMQ.LIZ(int):float");
                        }
                    });
                    return null;
                }
                if (c13yx instanceof C1685850trY) {
                    C13XJ c13xj23 = c20066913Wu.e;
                    if (c13xj23 != null) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("action", 134);
                        bundle2.putInt("effect_type", 8);
                        c13xj23.setEffect(bundle2);
                        return null;
                    }
                } else if (c13yx instanceof C1685780trR) {
                    C13XJ c13xj24 = c20066913Wu.e;
                    if (c13xj24 != null && (textureSurface2 = c13xj24.getTextureSurface()) != null) {
                        textureSurface2.setOnHeadposeChangedListener(new VideoSurface.OnHeadposeChangedListener() { // from class: X.13YZ
                            @Override // com.ss.texturerender.VideoSurface.OnHeadposeChangedListener
                            public final void onHeadposeChanged(Quaternion quaternion) {
                                ((C1685780trR) c13yx).e.accept(Double.valueOf(Matrix3x3d.rotationMatrix3x3(quaternion).toEulerYaw()));
                            }
                        });
                    }
                    C13XJ c13xj25 = c20066913Wu.e;
                    if (c13xj25 != null && (textureSurface = c13xj25.getTextureSurface()) != null) {
                        textureSurface.setIntOption(135, ((C1685780trR) c13yx).d);
                        return null;
                    }
                } else if (c13yx instanceof C1282240jMZ) {
                    C13XJ c13xj26 = c20066913Wu.e;
                    if (c13xj26 != null) {
                        c13xj26.setIntOption(499, LIZIZ(Boolean.valueOf(((C1282240jMZ) c13yx).d)));
                        return null;
                    }
                } else {
                    if (c13yx instanceof C1282250jMa) {
                        c20066913Wu.setPlaySpeed(((C1282250jMa) c13yx).d);
                        return null;
                    }
                    if (c13yx instanceof C13YY) {
                        C13XJ c13xj27 = c20066913Wu.e;
                        if (c13xj27 != null) {
                            c13xj27.setDecryptionKey(((C13YY) c13yx).d);
                            return null;
                        }
                    } else {
                        if (c13yx instanceof C20070813Yh) {
                            c20066913Wu.setLooping(true);
                            return null;
                        }
                        if (c13yx instanceof C20071113Yk) {
                            c20066913Wu.setLooping(false);
                            return null;
                        }
                    }
                }
            }
            return null;
        }
        if (command instanceof AbstractC1298370jma) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
