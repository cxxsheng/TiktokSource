package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16m1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20914216m1 {
    public ISwitchSceneData LIZ;
    public IAnchorLinkUser LIZIZ;
    public boolean LIZJ;
    public final C20916416mN LIZLLL;
    public final int LJ;
    public String LJFF;
    public String LJI;
    public int LJII;
    public final IBattleShellConfig LJIIIIZZ;
    public long LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final boolean LJIIL;
    public final IBattleConfigSetting LJIILIIL;
    public String LJIILJJIL;
    public IBattleAttachedInfo LJIILL;

    public C20914216m1(ISwitchSceneData iSwitchSceneData, boolean z, C20916416mN c20916416mN, int i, IBattleShellConfig iBattleShellConfig, boolean z2, IBattleConfigSetting iBattleConfigSetting, IBattleAttachedInfo iBattleAttachedInfo, int i2) {
        String linkmicID;
        iSwitchSceneData = (i2 & 1) != 0 ? null : iSwitchSceneData;
        z = (i2 & 4) != 0 ? false : z;
        c20916416mN = (i2 & 8) != 0 ? null : c20916416mN;
        i = (i2 & 16) != 0 ? 0 : i;
        if ((i2 & 32) != 0) {
            linkmicID = "";
        } else {
            linkmicID = null;
        }
        String linkConnectionType = (i2 & 64) == 0 ? null : "";
        iBattleShellConfig = (i2 & 256) != 0 ? null : iBattleShellConfig;
        z2 = (i2 & 4096) != 0 ? false : z2;
        iBattleConfigSetting = (i2 & 8192) != 0 ? null : iBattleConfigSetting;
        iBattleAttachedInfo = (i2 & 32768) != 0 ? null : iBattleAttachedInfo;
        Intrinsics.checkNotNullParameter(linkmicID, "linkmicID");
        Intrinsics.checkNotNullParameter(linkConnectionType, "linkConnectionType");
        this.LIZ = iSwitchSceneData;
        this.LIZIZ = null;
        this.LIZJ = z;
        this.LIZLLL = c20916416mN;
        this.LJ = i;
        this.LJFF = linkmicID;
        this.LJI = linkConnectionType;
        this.LJII = 0;
        this.LJIIIIZZ = iBattleShellConfig;
        this.LJIIIZ = 0L;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        this.LJIIL = z2;
        this.LJIILIIL = iBattleConfigSetting;
        this.LJIILJJIL = null;
        this.LJIILL = iBattleAttachedInfo;
    }
}
