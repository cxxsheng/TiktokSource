package X;

import com.bytedance.android.anniex.solutions.card.AirActionConstant$AirSolutionLifecycle;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.lynx.tasm.TemplateData;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527710pkU {
    public final AnnieXLynxView LIZ;
    public final C1518800pW7 LIZIZ;
    public final C1518780pW5 LIZJ;
    public C1527720pkV LIZLLL;
    public volatile boolean LJ;

    public final void LIZ(AirActionConstant$AirSolutionLifecycle lifecycle) {
        C781480UeN c781480UeNLJ;
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        C1527700pkT c1527700pkT = C1527700pkT.LIZ;
        AnnieXLynxView annieXLynxView = this.LIZ;
        c1527700pkT.getClass();
        C1527700pkT.LIZIZ(annieXLynxView, this);
        int i = C1527740pkX.LIZ[lifecycle.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C1527720pkV c1527720pkV = this.LIZLLL;
                    if (c1527720pkV != null) {
                        c781480UeNLJ = c1527720pkV.LJFF();
                    } else {
                        return;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                C1527720pkV c1527720pkV2 = this.LIZLLL;
                if (c1527720pkV2 == null) {
                    return;
                } else {
                    c781480UeNLJ = c1527720pkV2.LIZLLL();
                }
            }
        } else {
            C1527720pkV c1527720pkV3 = this.LIZLLL;
            if (c1527720pkV3 == null) {
                return;
            } else {
                c781480UeNLJ = c1527720pkV3.LJ();
            }
        }
        if (c781480UeNLJ != null) {
            this.LIZJ.LIZ(null, c781480UeNLJ, this.LIZIZ);
        }
    }

    public C1527710pkU(AnnieXLynxView lynxView, LynxBDXBridge lynxBDXBridge) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(lynxBDXBridge, "lynxBDXBridge");
        this.LIZ = lynxView;
        this.LIZIZ = new C1518800pW7();
        this.LIZJ = new C1518780pW5(lynxView, lynxBDXBridge);
    }

    public final void LIZIZ(TemplateData templateData, boolean z) {
        if (templateData != null && templateData.isEmpty()) {
            return;
        }
        Map<? extends String, ? extends Object> map = null;
        if (templateData != null) {
            map = templateData.toMap();
        }
        if ((map instanceof Map) && map != null) {
            if (z) {
                ((LinkedHashMap) this.LIZIZ.LIZJ.LIZ).clear();
            }
            this.LIZIZ.LIZJ.LIZ.putAll(map);
        }
    }

    public final void LIZJ(Map<String, ? extends Object> templateData, boolean z) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        if (templateData.isEmpty()) {
            return;
        }
        if (z) {
            ((LinkedHashMap) this.LIZIZ.LIZJ.LIZ).clear();
        }
        this.LIZIZ.LIZJ.LIZ.putAll(templateData);
    }
}
