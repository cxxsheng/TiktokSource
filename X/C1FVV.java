package X;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.creativex.mediaimport.view.internal.viewholder.MediaItemViewHoldersKt;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVV, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1FVV {
    public final boolean LIZ;
    public final Bitmap.Config LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final ImageView.ScaleType LJ;
    public final boolean LJFF;
    public final Function2<? super Integer, ? super Integer, Pair<Integer, Integer>> LJI;

    public C1FVV(int i) {
        Bitmap.Config bitmapConfig = Bitmap.Config.RGB_565;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        Function2<Integer, Integer, Pair<Integer, Integer>> resizer = MediaItemViewHoldersKt.LIZ;
        Intrinsics.checkNotNullParameter(bitmapConfig, "bitmapConfig");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        Intrinsics.checkNotNullParameter(resizer, "resizer");
        this.LIZ = true;
        this.LIZIZ = bitmapConfig;
        this.LIZJ = R.drawable.__res_0x7f085f1f;
        this.LIZLLL = 10;
        this.LJ = scaleType;
        this.LJFF = false;
        this.LJI = resizer;
    }
}
