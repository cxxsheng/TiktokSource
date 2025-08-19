package X;

import com.bytedance.android.live.profit.miniplay.SupportLiveMode;
import com.bytedance.android.livesdk.revenue.room.RevLiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0snA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644690snA implements InterfaceC1951207dr, C07VH {
    public final InterfaceC1605870rmY a;
    public final InterfaceC1642330sjM b;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1605870rmY interfaceC1605870rmY = this.a;
        interfaceC1605870rmY.LIZJ(interfaceC1605870rmY.getScope(), InterfaceC1951207dr.class);
    }

    @Override // X.InterfaceC1951207dr
    public final int bW0() {
        int value;
        int iIntValue;
        C0QIV interactAudienceService;
        C17NH liveMode = this.b.getLiveMode();
        DataCenter dataCenter = this.b.getDataCenter();
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        String sceneName = liveMode.getSceneName();
        if (Intrinsics.areEqual(sceneName, RevLiveMode.VIDEO.getSceneName())) {
            value = SupportLiveMode.VIDEO.getValue();
        } else if (Intrinsics.areEqual(sceneName, RevLiveMode.THIRD_PARTY.getSceneName())) {
            value = SupportLiveMode.OBS.getValue();
        } else if (Intrinsics.areEqual(sceneName, RevLiveMode.AUDIO.getSceneName())) {
            value = SupportLiveMode.AUDIO.getValue();
        } else if (Intrinsics.areEqual(sceneName, RevLiveMode.SCREEN_RECORD.getSceneName())) {
            value = SupportLiveMode.SCREEN_RECORD.getValue();
        } else if (Intrinsics.areEqual(sceneName, RevLiveMode.MEDIA.getSceneName())) {
            value = SupportLiveMode.MEDIA.getValue();
        } else {
            value = SupportLiveMode.UNKNOWN.getValue();
        }
        int currentScene = 0;
        Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0().LIZ();
        if (C270180Abd.LIZ(iIntValue, 4)) {
            currentScene = 1;
        } else {
            ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0().LJII();
            if (C270180Abd.LIZ(iIntValue, 2) && (interactAudienceService = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getInteractAudienceService()) != null && interactAudienceService.LIZ()) {
                currentScene = 4;
            } else {
                ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0().LJ();
                if (C270180Abd.LIZ(iIntValue, 16)) {
                    currentScene = 3;
                } else {
                    ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0().LJIIIIZZ();
                    if (C270180Abd.LIZ(iIntValue, 32)) {
                        currentScene = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene();
                    } else {
                        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0().LJIIJ();
                        if (C270180Abd.LIZ(iIntValue, 8)) {
                            currentScene = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene();
                        } else {
                            ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0().LJFF();
                            if (C270180Abd.LIZ(iIntValue, 64)) {
                                currentScene = 7;
                            } else {
                                ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0().LIZLLL();
                                if (C270180Abd.LIZ(iIntValue, 128)) {
                                    currentScene = 14;
                                } else {
                                    ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0().LIZJ();
                                    if (C270180Abd.LIZ(iIntValue, 256)) {
                                        currentScene = 17;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        int iLIZ = C1485710oek.LIZ(value, currentScene);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveMode: ");
        sb.append(value);
        sb.append(", linkmicScene: ");
        sb.append(currentScene);
        sb.append(", miniPlayScene: ");
        sb.append(iLIZ);
        C21223317um.LIZ("MiniPlayScene", StringBuilderCache.release(sb));
        return iLIZ;
    }

    @Override // X.InterfaceC1951207dr
    public final int BH(int i, int i2) {
        return C1485710oek.LIZ(i, i2);
    }

    public C1644690snA(InterfaceC1605870rmY inst, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = inst;
        this.b = roomDataService;
    }
}
