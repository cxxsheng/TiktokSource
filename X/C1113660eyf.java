package X;

import com.bytedance.ies.cutsame.cut_android.TemplateSDK;
import com.bytedance.ies.cutsameconsumer.templatemodel.Crop;
import com.bytedance.ies.cutsameconsumer.templatemodel.VideoSegment;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113660eyf {
    public static final /* synthetic */ int LIZ = 0;

    static {
        TemplateSDK templateSDK = TemplateSDK.LIZ;
        if (TemplateSDK.LIZJ == null) {
            TemplateSDK.LIZJ = new C1113730eym();
        }
        C1113730eym c1113730eym = TemplateSDK.LIZJ;
        if (c1113730eym != null) {
            c1113730eym.LIZ("CutSameJni");
        }
    }

    public static List LIZ(String extra) {
        List<C1113670eyg> listLIZIZ;
        long jLIZIZ;
        String strLIZLLL;
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(extra, "extra");
        C432680Gr9 c432680Gr9 = (C432680Gr9) GsonProtectorUtils.fromJson(new Gson(), extra, C432680Gr9.class);
        ArrayList arrayList = new ArrayList();
        if (c432680Gr9 != null && (listLIZIZ = c432680Gr9.LIZIZ()) != null) {
            for (C1113670eyg c1113670eyg : listLIZIZ) {
                VideoSegment videoSegment = new VideoSegment();
                String strLJ = c1113670eyg.LJ();
                videoSegment.LIZ();
                VideoSegment.setMaterialIdNative(videoSegment.LIZ, strLJ);
                videoSegment.LIZ();
                VideoSegment.setPathNative(videoSegment.LIZ, "");
                videoSegment.LIZ();
                VideoSegment.setSourceStartTimeNative(videoSegment.LIZ, 0L);
                long jLIZJ = c1113670eyg.LIZJ() * 1000;
                videoSegment.LIZ();
                VideoSegment.setDurationNative(videoSegment.LIZ, jLIZJ);
                videoSegment.LIZ();
                VideoSegment.setIsMutableNative(videoSegment.LIZ, true);
                String strLIZ = c432680Gr9.LIZ();
                videoSegment.LIZ();
                VideoSegment.setAlignModeNative(videoSegment.LIZ, strLIZ);
                long jLJII = c1113670eyg.LJII();
                videoSegment.LIZ();
                VideoSegment.setWidthNative(videoSegment.LIZ, jLJII);
                long jLJI = c1113670eyg.LJI();
                videoSegment.LIZ();
                VideoSegment.setHeightNative(videoSegment.LIZ, jLJI);
                videoSegment.LIZ();
                VideoSegment.setIsReverseNative(videoSegment.LIZ, false);
                videoSegment.LIZ();
                VideoSegment.setIsSubVideoNative(videoSegment.LIZ, false);
                boolean zLJIIIIZZ = c1113670eyg.LJIIIIZZ();
                videoSegment.LIZ();
                VideoSegment.setIsCartoonNative(videoSegment.LIZ, zLJIIIIZZ);
                if (c1113670eyg.LJIIIIZZ()) {
                    jLIZIZ = 1;
                } else {
                    jLIZIZ = c1113670eyg.LIZIZ();
                }
                videoSegment.LIZ();
                VideoSegment.setCartoonTypeNative(videoSegment.LIZ, jLIZIZ);
                if (c1113670eyg.LIZLLL().length() > 0) {
                    strLIZLLL = c1113670eyg.LIZLLL();
                } else {
                    strLIZLLL = "Comic-cut";
                    if (!c1113670eyg.LJIIIIZZ() && (iLIZIZ = c1113670eyg.LIZIZ()) != 1) {
                        strLIZLLL = iLIZIZ != 2 ? iLIZIZ != 4 ? iLIZIZ != 8 ? "" : "jzcartoon" : "tccartoon" : "hkcartoon";
                    }
                }
                videoSegment.LIZ();
                VideoSegment.setGameplayAlgorithmNative(videoSegment.LIZ, strLIZLLL);
                videoSegment.LIZ();
                VideoSegment.setCropScaleNative(videoSegment.LIZ, 1.0d);
                videoSegment.LIZ();
                VideoSegment.setTypeNative(videoSegment.LIZ, "");
                Crop cropLIZIZ = videoSegment.LIZIZ();
                cropLIZIZ.LIZ();
                Crop.setUpperLeftXNative(cropLIZIZ.LIZ, 0.0d);
                Crop cropLIZIZ2 = videoSegment.LIZIZ();
                cropLIZIZ2.LIZ();
                Crop.setUpperLeftYNative(cropLIZIZ2.LIZ, 0.0d);
                Crop cropLIZIZ3 = videoSegment.LIZIZ();
                cropLIZIZ3.LIZ();
                Crop.setUpperRightXNative(cropLIZIZ3.LIZ, 1.0d);
                Crop cropLIZIZ4 = videoSegment.LIZIZ();
                cropLIZIZ4.LIZ();
                Crop.setUpperRightYNative(cropLIZIZ4.LIZ, 0.0d);
                Crop cropLIZIZ5 = videoSegment.LIZIZ();
                cropLIZIZ5.LIZ();
                Crop.setLowerLeftXNative(cropLIZIZ5.LIZ, 0.0d);
                Crop cropLIZIZ6 = videoSegment.LIZIZ();
                cropLIZIZ6.LIZ();
                Crop.setLowerLeftYNative(cropLIZIZ6.LIZ, 1.0d);
                Crop cropLIZIZ7 = videoSegment.LIZIZ();
                cropLIZIZ7.LIZ();
                Crop.setLowerRightXNative(cropLIZIZ7.LIZ, 1.0d);
                Crop cropLIZIZ8 = videoSegment.LIZIZ();
                cropLIZIZ8.LIZ();
                Crop.setLowerRightYNative(cropLIZIZ8.LIZ, 1.0d);
                long jLIZ = c1113670eyg.LIZ();
                videoSegment.LIZ();
                VideoSegment.setAiMattingNative(videoSegment.LIZ, jLIZ);
                arrayList.add(videoSegment);
            }
        }
        return arrayList;
    }
}
