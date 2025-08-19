package X;

import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976690bPk {
    public final C976700bPl LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;

    public C976690bPk(C976700bPl commonParams, int i, String sessionId, String str, String enterFrom, int i2) {
        String str2;
        C976390bPG c976390bPG = NearbyPageConfig.Companion;
        NearbyPageType nearbyPageTypeLIZJ = C979750bUg.LIZJ(Integer.valueOf(i));
        c976390bPG.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageTypeLIZJ);
        String strDiamondTransParam = nearbyPageConfigLIZ != null ? nearbyPageConfigLIZ.diamondTransParam() : null;
        String str3 = "";
        strDiamondTransParam = strDiamondTransParam == null ? "" : strDiamondTransParam;
        C993790brK c993790brKLJIIL = C989900bl3.LJIIL(C979750bUg.LIZJ(Integer.valueOf(i)));
        if (c993790brKLJIIL != null && (str2 = c993790brKLJIIL.LIZLLL) != null) {
            str3 = str2;
        }
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = commonParams;
        this.LIZIZ = i;
        this.LIZJ = sessionId;
        this.LIZLLL = str;
        this.LJ = enterFrom;
        this.LJFF = i2;
        this.LJI = strDiamondTransParam;
        this.LJII = str3;
    }
}
