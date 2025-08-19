package Y;

import X.C0TUQ;
import X.C540660L2f;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes11.dex */
public class ACallableS10S1100000_18 implements Callable {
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
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS10S1100000_18 aCallableS10S1100000_18) {
        FileUtils.LJFF(((VideoPublishEditModel) aCallableS10S1100000_18.l1).getVideoImageMixFastImportData().getCoverPath(), aCallableS10S1100000_18.s0);
        return null;
    }

    public static final Object call$1(ACallableS10S1100000_18 aCallableS10S1100000_18) {
        ExtractFramesModel extractFramesModel;
        C0TUQ c0tuq = (C0TUQ) aCallableS10S1100000_18.l1;
        String str = aCallableS10S1100000_18.s0;
        c0tuq.getClass();
        Bitmap bitmapLIZIZ = C540660L2f.LIZIZ(str, ExtractFrameConfig.LIZ, Bitmap.Config.ARGB_4444);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c0tuq.LJI);
        sb.append("extract-frame-new_cover_edit-");
        sb.append(System.currentTimeMillis());
        sb.append(".png");
        String strRelease = StringBuilderCache.release(sb);
        C540660L2f.LJII(70, Bitmap.CompressFormat.PNG, bitmapLIZIZ, new File(strRelease));
        if (FileUtils.LIZJ(strRelease) && (extractFramesModel = ((C0TUQ) aCallableS10S1100000_18.l1).LJFF.extractFramesModel) != null) {
            String extractFramesDir = extractFramesModel.getExtractFramesDir();
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            if (!StringsKt__StringsJVMKt.endsWith$default(extractFramesDir, separator, false, 2, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(extractFramesDir);
                sb2.append(separator);
                extractFramesDir = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(extractFramesDir);
            sb3.append("brush_pic.png");
            String strRelease2 = StringBuilderCache.release(sb3);
            FileUtils.LJFF(strRelease, strRelease2);
            ((C0TUQ) aCallableS10S1100000_18.l1).LJFF.extractFramesModel.addFrameAtLastSegment(new FrameItem(strRelease2, 1, -1, false, null, null));
            FileUtils.LJIJ(((C0TUQ) aCallableS10S1100000_18.l1).LJI);
        }
        return Unit.INSTANCE;
    }

    public ACallableS10S1100000_18(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
