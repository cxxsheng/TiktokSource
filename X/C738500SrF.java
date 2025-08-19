package X;

import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738500SrF {
    public static final /* synthetic */ int LIZ = 0;

    public static StickerItemModel LIZ(KtvRecordParam param, C738490SrE titleParam) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(titleParam, "titleParam");
        if (param.isPgc()) {
            StickerItemModel stickerItemModel = new StickerItemModel(titleParam.LIZ, titleParam.LIZIZ, titleParam.LIZJ, titleParam.LIZLLL, false, 0, titleParam.LJ, titleParam.LJI);
            stickerItemModel.currentOffsetY = titleParam.LJFF;
            stickerItemModel.deletable = false;
            String str = titleParam.LJII;
            if (str != null) {
                stickerItemModel.mLyricFontPath = str;
            }
            stickerItemModel.layerWeight = 100;
            stickerItemModel.setId(-1);
            return stickerItemModel;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0130  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r10, java.lang.String r11, java.lang.String r12, int r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C738500SrF.LIZIZ(java.lang.String, java.lang.String, java.lang.String, int, boolean):java.lang.String");
    }
}
