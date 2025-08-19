package Y;

import X.C0SXI;
import X.C0SXL;
import X.C3167014o;
import X.C714470Rta;
import X.C727060SXd;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEEditor;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.Iterator;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class ACallableS9S1100000_17 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS9S1100000_17 aCallableS9S1100000_17) {
        String str;
        if (((VideoPublishEditModel) aCallableS9S1100000_17.l1).isMvThemeVideoType()) {
            str = ((VideoPublishEditModel) aCallableS9S1100000_17.l1).mvCreateVideoData.videoCoverImgPath;
        } else {
            str = ((VideoPublishEditModel) aCallableS9S1100000_17.l1).multiEditVideoRecordData.coverImagePath;
        }
        FileUtils.LJFF(str, aCallableS9S1100000_17.s0);
        return null;
    }

    public static final Object call$2(ACallableS9S1100000_17 aCallableS9S1100000_17) {
        C714470Rta c714470Rta = ((VEVideoEditor) aCallableS9S1100000_17.l1).LJIIJ;
        Intrinsics.checkNotNull(c714470Rta);
        return VEEditor.detectAudioLoudness(new String[]{aCallableS9S1100000_17.s0}, new int[]{c714470Rta.LIZIZ}, new int[]{c714470Rta.LIZJ});
    }

    public static final Object call$1(ACallableS9S1100000_17 aCallableS9S1100000_17) {
        int videoLength;
        C0SXI c0sxi = (C0SXI) aCallableS9S1100000_17.l1;
        String str = aCallableS9S1100000_17.s0;
        C0SXL c0sxl = c0sxi.LJIIJJI;
        if (c0sxl.LIZIZ != null) {
            FileHelper.LIZJ(str, true);
            c0sxl.LIZIZ.LJJLIIIJLJLI(str);
        }
        C727060SXd c727060SXd = c0sxi.LJIILIIL;
        c727060SXd.getClass();
        if (FileHelper.LIZ(str)) {
            if (!c727060SXd.LIZ.hasInfoStickers()) {
                c727060SXd.LIZ.infoStickerModel = new InfoStickerModel(c727060SXd.LIZ.workDir());
            }
            Iterator<StickerItemModel> it = c727060SXd.LIZ.infoStickerModel.stickers.iterator();
            int i = 1;
            while (it.hasNext()) {
                int i2 = it.next().layerWeight;
                if (i2 < i) {
                    i = i2;
                }
            }
            if (c727060SXd.LIZ.getEditContextModel().getVideoType() == 9) {
                videoLength = C3167014o.LIZ();
            } else {
                videoLength = c727060SXd.LIZ.getVideoLength();
            }
            StickerItemModel stickerItemModel = new StickerItemModel("", str, "", i - 1, false, 0, videoLength, 6);
            stickerItemModel.isImageStickerLayer = true;
            c727060SXd.LIZ.infoStickerModel.stickers.add(stickerItemModel);
        }
        return Boolean.TRUE;
    }

    public ACallableS9S1100000_17(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
