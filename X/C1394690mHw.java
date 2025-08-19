package X;

import android.content.Context;
import android.graphics.Paint;
import android.net.Uri;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.Consumer;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.io.File;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394690mHw {
    public final Paint LIZ;
    public final Paint LIZIZ;
    public final int LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public final int LJFF;
    public float LJI;
    public final boolean LJII;

    public C1394690mHw(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.LIZ = paint;
        Paint paint2 = new Paint();
        this.LIZIZ = paint2;
        this.LIZJ = ResourcesCompat.getColor(context.getResources(), R.color.__res_0x7f060b9f, context.getTheme());
        this.LJFF = (int) UIUtils.dip2Px(context, 8.0f);
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setShadowLayer(5.0f, 0.0f, 0.0f, ResourcesCompat.getColor(context.getResources(), R.color.__res_0x7f0612d8, context.getTheme()));
        boolean zLIZ = C0RKJ.LIZ(context);
        this.LJII = zLIZ;
        if (zLIZ) {
            paint.setTextAlign(Paint.Align.RIGHT);
        } else {
            paint.setTextAlign(Paint.Align.LEFT);
        }
        paint2.setAntiAlias(true);
    }

    public static void LIZ(String str, final Function1 function1) {
        int[] iArrLIZLLL = C540660L2f.LIZLLL(str);
        if (iArrLIZLLL == null) {
            function1.invoke(null);
        } else {
            AVFrescoHelper.loadBitmapSynchronized(C1389750m9y.LIZLLL(Uri.parse(Uri.fromFile(new File(str)).toString())), iArrLIZLLL[0], iArrLIZLLL[1], new Consumer() { // from class: X.0BmP
                @Override // androidx.core.util.Consumer
                public final void accept(Object obj) {
                    function1.invoke(obj);
                }
            });
        }
    }
}
