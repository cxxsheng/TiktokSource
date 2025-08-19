package Y;

import X.C0SEB;
import X.C0SFO;
import X.C0SVY;
import X.C0SVZ;
import X.C0T1R;
import X.C540660L2f;
import X.C631960Ojn;
import X.C715310Ruw;
import X.C728650SbM;
import X.C733310Sis;
import X.C733480Sj9;
import X.InterfaceC732900SiD;
import android.graphics.Bitmap;
import android.view.View;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.edit.pin.PinHelper;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AContinuationS92S1100000_17 implements Continuation {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            default:
                return null;
        }
    }

    public static final Object then$4(AContinuationS92S1100000_17 aContinuationS92S1100000_17, Task task) {
        C0T1R c0t1r;
        String str = aContinuationS92S1100000_17.s0;
        View view = (View) aContinuationS92S1100000_17.l1;
        if (C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, ((C728650SbM) task.getResult()).LIZ, new File(str))) {
            c0t1r = new C0T1R(str, ((C728650SbM) task.getResult()).LIZIZ.intValue(), view.hashCode());
        } else {
            c0t1r = null;
        }
        C540660L2f.LJI(((C728650SbM) task.getResult()).LIZ);
        return c0t1r;
    }

    public static final Object then$0(AContinuationS92S1100000_17 aContinuationS92S1100000_17, Task task) {
        String str;
        StickerItemModel stickerItemModel;
        StickerItemModel stickerItemModel2;
        String str2;
        StickerItemModel stickerItemModel3;
        PinHelper pinHelper = (PinHelper) aContinuationS92S1100000_17.l1;
        String str3 = aContinuationS92S1100000_17.s0;
        C0SVY c0svy = pinHelper.LJFF;
        String str4 = null;
        if (c0svy == null || (stickerItemModel3 = c0svy.c) == null || (str = stickerItemModel3.pinAlgorithmFile) == null) {
            str = null;
        }
        if (FileUtils.LIZJ(str)) {
            C0SVY c0svy2 = pinHelper.LJFF;
            if (c0svy2 != null && (stickerItemModel2 = c0svy2.c) != null && (str2 = stickerItemModel2.pinAlgorithmFile) != null) {
                str4 = str2;
            }
            FileUtils.LJIJI(str4);
        }
        String strLIZ = C631960Ojn.LIZ(str3);
        pinHelper.LJ = strLIZ;
        FileUtils.LJII(strLIZ, true);
        String str5 = pinHelper.LJ;
        C0SVY c0svy3 = pinHelper.LJFF;
        if (c0svy3 != null && (stickerItemModel = c0svy3.c) != null) {
            stickerItemModel.setPinAlgorithmFile(str5);
        }
        PinHelper pinHelper2 = (PinHelper) aContinuationS92S1100000_17.l1;
        pinHelper2.LJIIIIZZ = pinHelper2.LIZIZ.getCurPosition();
        PinHelper pinHelper3 = (PinHelper) aContinuationS92S1100000_17.l1;
        C715310Ruw.LIZLLL("", pinHelper3.LIZIZ, new ALambdaS901S0100000_17(pinHelper3, 154));
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS92S1100000_17 aContinuationS92S1100000_17, Task task) {
        String str;
        StickerItemModel stickerItemModel;
        StickerItemModel stickerItemModel2;
        StickerItemModel stickerItemModel3;
        com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper pinHelper = (com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper) aContinuationS92S1100000_17.l1;
        String pinCacheDir = aContinuationS92S1100000_17.s0;
        C0SVZ c0svz = pinHelper.LJ;
        String str2 = null;
        if (c0svz != null && (stickerItemModel3 = c0svz.c) != null) {
            str = stickerItemModel3.pinAlgorithmFile;
        } else {
            str = null;
        }
        if (FileUtils.LIZJ(str)) {
            C0SVZ c0svz2 = pinHelper.LJ;
            if (c0svz2 != null && (stickerItemModel2 = c0svz2.c) != null) {
                str2 = stickerItemModel2.pinAlgorithmFile;
            }
            FileUtils.LJIJI(str2);
        }
        Intrinsics.checkNotNullParameter(pinCacheDir, "pinCacheDir");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(pinCacheDir);
        sb.append(File.separator);
        sb.append(System.currentTimeMillis());
        sb.append("-pin.json");
        String strRelease = StringBuilderCache.release(sb);
        pinHelper.LIZLLL = strRelease;
        FileUtils.LJII(strRelease, true);
        C0SVZ c0svz3 = pinHelper.LJ;
        if (c0svz3 != null && (stickerItemModel = c0svz3.c) != null) {
            stickerItemModel.setPinAlgorithmFile(pinHelper.LIZLLL);
        }
        com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper pinHelper2 = (com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper) aContinuationS92S1100000_17.l1;
        pinHelper2.LJIIIIZZ = pinHelper2.LIZIZ.getCurPosition();
        com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper pinHelper3 = (com.ss.android.ugc.aweme.teen.edit.sticker.utils.PinHelper) aContinuationS92S1100000_17.l1;
        C0SEB.LIZ("", pinHelper3.LIZIZ, new ALambdaS901S0100000_17(pinHelper3, 266));
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS92S1100000_17 aContinuationS92S1100000_17, Task task) {
        String pinAlgorithmFile;
        int iLJJJLZIJ;
        int iLJJIIZI;
        C0SFO c0sfo;
        InfoStickerBizModel infoStickerBizModel;
        C0SFO c0sfo2;
        InfoStickerBizModel infoStickerBizModel2;
        C0SFO c0sfo3;
        InfoStickerBizModel infoStickerBizModel3;
        C733310Sis c733310Sis = (C733310Sis) aContinuationS92S1100000_17.l1;
        String str = aContinuationS92S1100000_17.s0;
        C733480Sj9 c733480Sj9 = c733310Sis.LJI;
        String pinAlgorithmFile2 = null;
        if (c733480Sj9 != null && (c0sfo3 = c733480Sj9.L) != null && (infoStickerBizModel3 = c0sfo3.LIZIZ) != null) {
            pinAlgorithmFile = infoStickerBizModel3.getPinAlgorithmFile();
        } else {
            pinAlgorithmFile = null;
        }
        if (FileUtils.LIZJ(pinAlgorithmFile)) {
            C733480Sj9 c733480Sj92 = c733310Sis.LJI;
            if (c733480Sj92 != null && (c0sfo2 = c733480Sj92.L) != null && (infoStickerBizModel2 = c0sfo2.LIZIZ) != null) {
                pinAlgorithmFile2 = infoStickerBizModel2.getPinAlgorithmFile();
            }
            FileUtils.LJIJI(pinAlgorithmFile2);
        }
        String strLIZ = C631960Ojn.LIZ(str);
        c733310Sis.LJFF = strLIZ;
        FileUtils.LJII(strLIZ, true);
        String str2 = c733310Sis.LJFF;
        C733480Sj9 c733480Sj93 = c733310Sis.LJI;
        if (c733480Sj93 != null && (c0sfo = c733480Sj93.L) != null && (infoStickerBizModel = c0sfo.LIZIZ) != null) {
            infoStickerBizModel.setPinAlgorithmFile(str2);
        }
        C733310Sis c733310Sis2 = (C733310Sis) aContinuationS92S1100000_17.l1;
        c733310Sis2.LJIIIZ = c733310Sis2.LIZIZ.LJLLL(c733310Sis2.LIZJ.invoke());
        C733310Sis c733310Sis3 = (C733310Sis) aContinuationS92S1100000_17.l1;
        InterfaceC732900SiD interfaceC732900SiD = c733310Sis3.LIZIZ;
        String str3 = c733310Sis3.LJ;
        C733480Sj9 c733480Sj94 = c733310Sis3.LJI;
        if (c733480Sj94 != null) {
            iLJJJLZIJ = c733480Sj94.LJJJLZIJ();
        } else {
            iLJJJLZIJ = 0;
        }
        long j = iLJJJLZIJ;
        C733480Sj9 c733480Sj95 = ((C733310Sis) aContinuationS92S1100000_17.l1).LJI;
        if (c733480Sj95 != null) {
            iLJJIIZI = c733480Sj95.LJJIIZI();
        } else {
            iLJJIIZI = -2;
        }
        interfaceC732900SiD.LJLJJI(j, iLJJIIZI, str3, ((C733310Sis) aContinuationS92S1100000_17.l1).LIZJ.invoke());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$1(Y.AContinuationS92S1100000_17 r16, bolts.Task r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS92S1100000_17.then$1(Y.AContinuationS92S1100000_17, bolts.Task):java.lang.Object");
    }

    public AContinuationS92S1100000_17(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
