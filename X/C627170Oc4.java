package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0Oc4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C627170Oc4 {

    @Serialized("level_1")
    public C0OZG level1 = new C0OZG(1, 480, 864, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 320000, 800000, 1260000, 15, 1300000, 300000);

    @Serialized("level_2")
    public C0OZG level2 = new C0OZG(2, 544, 960, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 500000, 1000000, 1520000, 15, 1600000, 500000);

    @Serialized("level_3")
    public C0OZG level3 = new C0OZG(3, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 800000, 1200000, 1805000, 18, 1900000, 800000);

    @Serialized("level_4")
    public C0OZG level4;

    @Serialized("level_5")
    public C0OZG level5;

    @Serialized("level_6")
    public C0OZG level6;

    public C627170Oc4() {
        C0OZG c0ozg = new C0OZG(4, 1088, 1920, 1088, 1920, 1000000, 2500000, 3610000, 20, 4000000, 1200000);
        this.level4 = c0ozg;
        if (this.level5 == null) {
            this.level5 = C0OZG.LIZ(c0ozg, 5);
        }
        if (this.level6 == null) {
            this.level6 = C0OZG.LIZ(this.level4, 6);
        }
    }

    public final C0OZG LIZ(int i) {
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to(1, this.level1);
        pairArr[1] = TuplesKt.to(2, this.level2);
        pairArr[2] = TuplesKt.to(3, this.level3);
        pairArr[3] = TuplesKt.to(4, this.level4);
        C0OZG c0ozgLIZ = this.level5;
        if (c0ozgLIZ == null) {
            c0ozgLIZ = C0OZG.LIZ(this.level4, 5);
        }
        pairArr[4] = TuplesKt.to(5, c0ozgLIZ);
        C0OZG c0ozgLIZ2 = this.level6;
        if (c0ozgLIZ2 == null) {
            c0ozgLIZ2 = C0OZG.LIZ(this.level4, 6);
        }
        pairArr[5] = TuplesKt.to(6, c0ozgLIZ2);
        return (C0OZG) MapsKt__MapsKt.mapOf(pairArr).get(Integer.valueOf(i));
    }
}
