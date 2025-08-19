package com.bytedance.android.live.liveinteract.plantform.spatial;

import X.C0CBY;
import X.C0PP1;
import X.C0PPB;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C314360CDv;
import X.C641800Ozf;
import X.C641880Ozn;
import X.InterfaceC658770Plw;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.model.SpatialAudioListenerPositionConfig;
import com.bytedance.android.livesdk.model.SpatialPosition;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class SpatialAudioStrategyManager implements InterfaceC658770Plw {
    public static final C314360CDv LIZIZ = new C314360CDv();
    public static SpatialAudioStrategyManager LIZJ;
    public final HashMap<Integer, C0PPB> LIZ;

    @Override // X.InterfaceC658770Plw
    public final boolean LIZLLL() {
        return C0PP1.LJ(9);
    }

    public SpatialAudioStrategyManager() {
        HashMap<Integer, C0PPB> map = new HashMap<>();
        this.LIZ = map;
        map.put(1, new C0PPB() { // from class: X.0PPA
            @Override // X.C0PPB
            public final String LIZLLL() {
                return "video_float_1v6_window_spatial_enable";
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZ() {
                return C0PP1.LIZIZ(1);
            }

            @Override // X.C0PPB
            public final C641880Ozn LIZIZ() {
                return C0PP1.LIZ(1);
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZJ(int i, int i2) {
                SpatialPosition spatialPosition;
                HashMap map2 = (HashMap) C0PP1.LIZJ(1);
                if (map2 != null && (spatialPosition = (SpatialPosition) map2.get(Integer.valueOf(i))) != null) {
                    return spatialPosition;
                }
                int iLLIILZL = C0Q6W.LLIILZL();
                switch (i) {
                    case 0:
                        return new SpatialPosition(0, -iLLIILZL, 0);
                    case 1:
                        return new SpatialPosition(iLLIILZL * 3, iLLIILZL, 0);
                    case 2:
                        return new SpatialPosition(iLLIILZL * 2, iLLIILZL, 0);
                    case 3:
                        return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                    case 4:
                        return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                    case 5:
                        return new SpatialPosition(-(iLLIILZL * 2), iLLIILZL, 0);
                    case 6:
                        return new SpatialPosition(-(iLLIILZL * 3), iLLIILZL, 0);
                    default:
                        return new SpatialPosition(0, 0, 0);
                }
            }
        });
        map.put(2, new C0PPB() { // from class: X.0PP6
            @Override // X.C0PPB
            public final String LIZLLL() {
                return "video_dynamic_equal_window_spatial_enable";
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZ() {
                return C0PP1.LIZIZ(2);
            }

            @Override // X.C0PPB
            public final C641880Ozn LIZIZ() {
                return C0PP1.LIZ(2);
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZJ(int i, int i2) {
                HashMap map2;
                SpatialPosition spatialPosition;
                HashMap map3 = (HashMap) C0PP1.LIZJ(2);
                if (map3 != null && (map2 = (HashMap) map3.get(Integer.valueOf(i2))) != null && (spatialPosition = (SpatialPosition) map2.get(Integer.valueOf(i))) != null) {
                    return spatialPosition;
                }
                int iLLIILZL = C0Q6W.LLIILZL();
                switch (i2) {
                    case 1:
                    case 2:
                        if (i != 0) {
                            if (i != 1) {
                                return new SpatialPosition(0, 0, 0);
                            }
                            return new SpatialPosition(0, iLLIILZL, 0);
                        }
                        return new SpatialPosition(0, -iLLIILZL, 0);
                    case 3:
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    return new SpatialPosition(0, iLLIILZL, 0);
                                }
                                return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                            }
                            return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                        }
                        return new SpatialPosition(0, -iLLIILZL, 0);
                    case 4:
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        return new SpatialPosition(0, 0, 0);
                                    }
                                    return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                                }
                                int i3 = -iLLIILZL;
                                return new SpatialPosition(i3, i3, 0);
                            }
                            return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                        }
                        return new SpatialPosition(iLLIILZL, -iLLIILZL, 0);
                    case 5:
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i != 4) {
                                            return new SpatialPosition(0, 0, 0);
                                        }
                                        return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                                    }
                                    int i4 = -iLLIILZL;
                                    return new SpatialPosition(i4, i4, 0);
                                }
                                return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                            }
                            return new SpatialPosition(iLLIILZL, 0, 0);
                        }
                        return new SpatialPosition(iLLIILZL, -iLLIILZL, 0);
                    case 6:
                        if (i != 0) {
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        if (i != 4) {
                                            if (i != 5) {
                                                return new SpatialPosition(0, 0, 0);
                                            }
                                            return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                                        }
                                        return new SpatialPosition(-iLLIILZL, 0, 0);
                                    }
                                    int i5 = -iLLIILZL;
                                    return new SpatialPosition(i5, i5, 0);
                                }
                                return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                            }
                            return new SpatialPosition(iLLIILZL, 0, 0);
                        }
                        return new SpatialPosition(iLLIILZL, -iLLIILZL, 0);
                    case 7:
                        switch (i) {
                            case 0:
                                return new SpatialPosition(iLLIILZL, -iLLIILZL, 0);
                            case 1:
                                return new SpatialPosition(iLLIILZL, 0, 0);
                            case 2:
                                return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                            case 3:
                                return new SpatialPosition(0, -iLLIILZL, 0);
                            case 4:
                                return new SpatialPosition(0, 0, 0);
                            case 5:
                                return new SpatialPosition(0, iLLIILZL, 0);
                            case 6:
                                return new SpatialPosition(-iLLIILZL, 0, 0);
                            default:
                                return new SpatialPosition(0, 0, 0);
                        }
                    case 8:
                        switch (i) {
                            case 0:
                                return new SpatialPosition(iLLIILZL, -iLLIILZL, 0);
                            case 1:
                                return new SpatialPosition(iLLIILZL, 0, 0);
                            case 2:
                                return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                            case 3:
                                return new SpatialPosition(0, -iLLIILZL, 0);
                            case 4:
                                return new SpatialPosition(0, 0, 0);
                            case 5:
                                return new SpatialPosition(0, iLLIILZL, 0);
                            case 6:
                                int i6 = -iLLIILZL;
                                return new SpatialPosition(i6, i6, 0);
                            case 7:
                                return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                            default:
                                return new SpatialPosition(0, 0, 0);
                        }
                    case 9:
                        switch (i) {
                            case 0:
                                return new SpatialPosition(iLLIILZL, -iLLIILZL, 0);
                            case 1:
                                return new SpatialPosition(iLLIILZL, 0, 0);
                            case 2:
                                return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                            case 3:
                                return new SpatialPosition(0, -iLLIILZL, 0);
                            case 4:
                                return new SpatialPosition(0, 0, 0);
                            case 5:
                                return new SpatialPosition(0, iLLIILZL, 0);
                            case 6:
                                int i7 = -iLLIILZL;
                                return new SpatialPosition(i7, i7, 0);
                            case 7:
                                return new SpatialPosition(-iLLIILZL, 0, 0);
                            case 8:
                                return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                            default:
                                return new SpatialPosition(0, 0, 0);
                        }
                    default:
                        return new SpatialPosition(0, 0, 0);
                }
            }
        });
        map.put(3, new C0PPB() { // from class: X.0PP8
            @Override // X.C0PPB
            public final String LIZLLL() {
                return "video_equal_left_1v8_spatial_enable";
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZ() {
                return C0PP1.LIZIZ(3);
            }

            @Override // X.C0PPB
            public final C641880Ozn LIZIZ() {
                return C0PP1.LIZ(3);
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZJ(int i, int i2) {
                SpatialPosition spatialPosition;
                HashMap map2 = (HashMap) C0PP1.LIZJ(3);
                if (map2 != null && (spatialPosition = (SpatialPosition) map2.get(Integer.valueOf(i))) != null) {
                    return spatialPosition;
                }
                int iLLIILZL = C0Q6W.LLIILZL();
                switch (i) {
                    case 0:
                        return new SpatialPosition(0, -iLLIILZL, 0);
                    case 1:
                        return new SpatialPosition(iLLIILZL * 2, 0, 0);
                    case 2:
                        return new SpatialPosition(iLLIILZL * 2, iLLIILZL, 0);
                    case 3:
                        return new SpatialPosition(iLLIILZL, 0, 0);
                    case 4:
                        return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                    case 5:
                        return new SpatialPosition(-iLLIILZL, 0, 0);
                    case 6:
                        return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                    case 7:
                        return new SpatialPosition(-(iLLIILZL * 2), 0, 0);
                    case 8:
                        return new SpatialPosition(-(iLLIILZL * 2), iLLIILZL, 0);
                    default:
                        return new SpatialPosition(0, 0, 0);
                }
            }
        });
        map.put(4, new C0PPB() { // from class: X.0PP9
            @Override // X.C0PPB
            public final String LIZLLL() {
                return "video_top_1v8_spatial_enable";
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZ() {
                return C0PP1.LIZIZ(4);
            }

            @Override // X.C0PPB
            public final C641880Ozn LIZIZ() {
                return C0PP1.LIZ(4);
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZJ(int i, int i2) {
                SpatialPosition spatialPosition;
                HashMap map2 = (HashMap) C0PP1.LIZJ(4);
                if (map2 != null && (spatialPosition = (SpatialPosition) map2.get(Integer.valueOf(i))) != null) {
                    return spatialPosition;
                }
                int iLLIILZL = C0Q6W.LLIILZL();
                switch (i) {
                    case 0:
                        return new SpatialPosition(iLLIILZL, 0, 0);
                    case 1:
                        return new SpatialPosition(0, -(iLLIILZL * 2), 0);
                    case 2:
                        return new SpatialPosition(0, -iLLIILZL, 0);
                    case 3:
                        return new SpatialPosition(0, iLLIILZL, 0);
                    case 4:
                        return new SpatialPosition(0, iLLIILZL * 2, 0);
                    case 5:
                        return new SpatialPosition(-iLLIILZL, -(iLLIILZL * 2), 0);
                    case 6:
                        int i3 = -iLLIILZL;
                        return new SpatialPosition(i3, i3, 0);
                    case 7:
                        return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                    case 8:
                        return new SpatialPosition(-iLLIILZL, iLLIILZL * 2, 0);
                    default:
                        return new SpatialPosition(0, 0, 0);
                }
            }
        });
        map.put(5, new C0PPB() { // from class: X.0PP7
            @Override // X.C0PPB
            public final String LIZLLL() {
                return "video_equal_window_3v3_spatial_enable";
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZ() {
                return C0PP1.LIZIZ(5);
            }

            @Override // X.C0PPB
            public final C641880Ozn LIZIZ() {
                return C0PP1.LIZ(5);
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZJ(int i, int i2) {
                SpatialPosition spatialPosition;
                int iLLIILZL = C0Q6W.LLIILZL();
                HashMap map2 = (HashMap) C0PP1.LIZJ(5);
                if (map2 != null && (spatialPosition = (SpatialPosition) map2.get(Integer.valueOf(i))) != null) {
                    return spatialPosition;
                }
                switch (i) {
                    case 0:
                        return new SpatialPosition(iLLIILZL, -iLLIILZL, 0);
                    case 1:
                        return new SpatialPosition(iLLIILZL, 0, 0);
                    case 2:
                        return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                    case 3:
                        return new SpatialPosition(0, -iLLIILZL, 0);
                    case 4:
                        return new SpatialPosition(0, 0, 0);
                    case 5:
                        return new SpatialPosition(0, iLLIILZL, 0);
                    case 6:
                        int i3 = -iLLIILZL;
                        return new SpatialPosition(i3, i3, 0);
                    case 7:
                        return new SpatialPosition(-iLLIILZL, 0, 0);
                    case 8:
                        return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                    default:
                        return new SpatialPosition(0, 0, 0);
                }
            }
        });
        map.put(6, new C0PPB() { // from class: X.0PP5
            @Override // X.C0PPB
            public final String LIZLLL() {
                return "video_dynamic_1v6_spatial_enable";
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZ() {
                return C0PP1.LIZIZ(6);
            }

            @Override // X.C0PPB
            public final C641880Ozn LIZIZ() {
                return C0PP1.LIZ(6);
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZJ(int i, int i2) {
                HashMap map2;
                SpatialPosition spatialPosition;
                HashMap map3 = (HashMap) C0PP1.LIZJ(6);
                if (map3 != null && (map2 = (HashMap) map3.get(Integer.valueOf(i2))) != null && (spatialPosition = (SpatialPosition) map2.get(Integer.valueOf(i))) != null) {
                    return spatialPosition;
                }
                int iLLIILZL = C0Q6W.LLIILZL();
                switch (i) {
                    case 0:
                        return new SpatialPosition(0, -iLLIILZL, 0);
                    case 1:
                        return new SpatialPosition(-(iLLIILZL * 3), iLLIILZL, 0);
                    case 2:
                        return new SpatialPosition(-(iLLIILZL * 2), iLLIILZL, 0);
                    case 3:
                        return new SpatialPosition(-iLLIILZL, iLLIILZL, 0);
                    case 4:
                        return new SpatialPosition(iLLIILZL, iLLIILZL, 0);
                    case 5:
                        return new SpatialPosition(iLLIILZL * 2, iLLIILZL, 0);
                    case 6:
                        return new SpatialPosition(iLLIILZL * 3, iLLIILZL, 0);
                    default:
                        return new SpatialPosition(0, 0, 0);
                }
            }
        });
        map.put(7, new C0PPB() { // from class: X.0PP3
            @Override // X.C0PPB
            public final String LIZLLL() {
                return "voice_chat_1v8_spatial_enable";
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZ() {
                return C0PP1.LIZIZ(7);
            }

            @Override // X.C0PPB
            public final C641880Ozn LIZIZ() {
                return C0PP1.LIZ(7);
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZJ(int i, int i2) {
                SpatialPosition spatialPosition;
                HashMap map2 = (HashMap) C0PP1.LIZJ(7);
                if (map2 != null && (spatialPosition = (SpatialPosition) map2.get(Integer.valueOf(i))) != null) {
                    return spatialPosition;
                }
                int iLLIL = C0Q6W.LLIL();
                switch (i) {
                    case 0:
                        return new SpatialPosition(iLLIL, 0, 0);
                    case 1:
                        return new SpatialPosition(0, -(iLLIL * 2), 0);
                    case 2:
                        return new SpatialPosition(0, -iLLIL, 0);
                    case 3:
                        return new SpatialPosition(0, iLLIL, 0);
                    case 4:
                        return new SpatialPosition(0, iLLIL * 2, 0);
                    case 5:
                        return new SpatialPosition(-iLLIL, -(iLLIL * 2), 0);
                    case 6:
                        int i3 = -iLLIL;
                        return new SpatialPosition(i3, i3, 0);
                    case 7:
                        return new SpatialPosition(-iLLIL, iLLIL, 0);
                    case 8:
                        return new SpatialPosition(-iLLIL, iLLIL * 2, 0);
                    default:
                        return new SpatialPosition(0, 0, 0);
                }
            }
        });
        map.put(8, new C0PPB() { // from class: X.0PP4
            @Override // X.C0PPB
            public final String LIZLLL() {
                return "voice_chat_3v3_spatial_enable";
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZ() {
                return C0PP1.LIZIZ(8);
            }

            @Override // X.C0PPB
            public final C641880Ozn LIZIZ() {
                return C0PP1.LIZ(8);
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZJ(int i, int i2) {
                SpatialPosition spatialPosition;
                int iLLIL = C0Q6W.LLIL();
                HashMap map2 = (HashMap) C0PP1.LIZJ(8);
                if (map2 != null && (spatialPosition = (SpatialPosition) map2.get(Integer.valueOf(i))) != null) {
                    return spatialPosition;
                }
                switch (i) {
                    case 0:
                        return new SpatialPosition(iLLIL, -iLLIL, 0);
                    case 1:
                        return new SpatialPosition(iLLIL, 0, 0);
                    case 2:
                        return new SpatialPosition(iLLIL, iLLIL, 0);
                    case 3:
                        return new SpatialPosition(0, -iLLIL, 0);
                    case 4:
                        return new SpatialPosition(0, 0, 0);
                    case 5:
                        return new SpatialPosition(0, iLLIL, 0);
                    case 6:
                        int i3 = -iLLIL;
                        return new SpatialPosition(i3, i3, 0);
                    case 7:
                        return new SpatialPosition(-iLLIL, 0, 0);
                    case 8:
                        return new SpatialPosition(-iLLIL, iLLIL, 0);
                    default:
                        return new SpatialPosition(0, 0, 0);
                }
            }
        });
        map.put(9, new C0PPB() { // from class: X.0PP2
            @Override // X.C0PPB
            public final String LIZLLL() {
                return "voice_ktv_spatial_enable";
            }

            @Override // X.C0PPB
            public final C641880Ozn LIZIZ() {
                return C0PP1.LIZ(9);
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZ() {
                SpatialPosition spatialPositionLIZIZ = C0PP1.LIZIZ(9);
                String ktvRoomCurrentSingerIdStr = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvRoomCurrentSingerIdStr();
                SpatialPosition spatialPosition = new SpatialPosition(spatialPositionLIZIZ.getX(), spatialPositionLIZIZ.getY(), spatialPositionLIZIZ.getZ());
                if (KtExtFunsKt.isValidUserId(ktvRoomCurrentSingerIdStr)) {
                    spatialPosition.setZ((int) ((SpatialAudioListenerPositionConfig) C0Q6W.x0.getValue(null, C0Q6W.LIZ[307])).getAudioKtvListenerZ());
                }
                return spatialPosition;
            }

            @Override // X.C0PPB
            public final SpatialPosition LIZJ(int i, int i2) {
                SpatialPosition spatialPosition;
                HashMap map2 = (HashMap) C0PP1.LIZJ(9);
                int iLLIL = C0Q6W.LLIL();
                if (map2 != null) {
                    spatialPosition = (SpatialPosition) map2.get(Integer.valueOf(i));
                } else {
                    spatialPosition = null;
                }
                if (spatialPosition != null) {
                    SpatialPosition spatialPosition2 = new SpatialPosition(spatialPosition.getX(), spatialPosition.getY(), spatialPosition.getZ());
                    if (!KtExtFunsKt.isValidUserId(((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).getKtvRoomCurrentSingerIdStr())) {
                        spatialPosition2.setX(0);
                    }
                    return spatialPosition2;
                }
                switch (i) {
                    case 0:
                        return new SpatialPosition(0, -(iLLIL * 3), 0);
                    case 1:
                        return new SpatialPosition(0, -(iLLIL * 2), 0);
                    case 2:
                        return new SpatialPosition(0, -iLLIL, 0);
                    case 3:
                        return new SpatialPosition(0, iLLIL, 0);
                    case 4:
                        return new SpatialPosition(0, iLLIL * 2, 0);
                    case 5:
                        return new SpatialPosition(0, iLLIL * 3, 0);
                    case 6:
                        return new SpatialPosition(0, iLLIL * 4, 0);
                    case 7:
                        return new SpatialPosition(0, iLLIL * 5, 0);
                    case 8:
                        return new SpatialPosition(0, iLLIL * 6, 0);
                    default:
                        return new SpatialPosition(0, 0, 0);
                }
            }
        });
        C183Q.LIZ(C0CBY.class, (C1627510sLS) C183P.LIZ(SpatialAudioStrategyManager$pair$1.INSTANCE).getFirst());
    }

    @Override // X.InterfaceC658770Plw
    public final SpatialPosition LIZ(int i) {
        C0PPB c0ppb = this.LIZ.get(Integer.valueOf(i));
        if (c0ppb != null) {
            return c0ppb.LIZ();
        }
        return new SpatialPosition(0, 0, 0);
    }

    @Override // X.InterfaceC658770Plw
    public final C641880Ozn LIZIZ(int i) {
        C0PPB c0ppb = this.LIZ.get(Integer.valueOf(i));
        if (c0ppb != null) {
            return c0ppb.LIZIZ();
        }
        C641880Ozn c641880Ozn = new C641880Ozn();
        c641880Ozn.LIZ = new C641800Ozf(1.0f, 0.0f, 0.0f);
        c641880Ozn.LIZIZ = new C641800Ozf(0.0f, 1.0f, 0.0f);
        c641880Ozn.LIZJ = new C641800Ozf(0.0f, 0.0f, 1.0f);
        return c641880Ozn;
    }

    @Override // X.InterfaceC658770Plw
    public final SpatialPosition LIZJ(HashMap map, int i, int i2, int i3) {
        C0PPB c0ppb = this.LIZ.get(Integer.valueOf(i));
        if (c0ppb != null) {
            return c0ppb.LIZJ(i2, i3);
        }
        return new SpatialPosition(0, 0, 0);
    }
}
