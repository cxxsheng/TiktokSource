package Y;

import X.InterfaceC1804590wx4;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.closefriends.runtime.util.ImgResizer;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class ACallableS1S1002000_35 implements Callable {
    public final int $t;
    public int i1;
    public int i2;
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

    public static final Object call$0(ACallableS1S1002000_35 aCallableS1S1002000_35) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(aCallableS1S1002000_35.s0, options);
        ImgResizer.Builder builder = new ImgResizer.Builder();
        builder.LIZIZ = aCallableS1S1002000_35.i1;
        builder.LIZJ = aCallableS1S1002000_35.i2;
        String originPath = aCallableS1S1002000_35.s0;
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        builder.LIZ = originPath;
        builder.LJ = new InterfaceC1804590wx4() { // from class: X.0wx1
            @Override // X.InterfaceC1804590wx4
            public final Matrix LIZ(Rect containerRect, Rect originRect) {
                Intrinsics.checkNotNullParameter(containerRect, "containerRect");
                Intrinsics.checkNotNullParameter(originRect, "originRect");
                Matrix matrix = new Matrix();
                matrix.postScale(containerRect.width() / originRect.width(), containerRect.height() / originRect.height());
                return matrix;
            }
        };
        ImgResizer imgResizer = new ImgResizer(builder);
        ImgResizer.LIZIZ(imgResizer);
        imgResizer.LIZ();
        return imgResizer.LJI;
    }

    public static final Object call$1(ACallableS1S1002000_35 aCallableS1S1002000_35) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(aCallableS1S1002000_35.s0, options);
        ImgResizer.Builder builder = new ImgResizer.Builder();
        builder.LIZIZ = aCallableS1S1002000_35.i1;
        builder.LIZJ = aCallableS1S1002000_35.i2;
        String originPath = aCallableS1S1002000_35.s0;
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        builder.LIZ = originPath;
        builder.LJ = new InterfaceC1804590wx4() { // from class: X.0wx2
            @Override // X.InterfaceC1804590wx4
            public final Matrix LIZ(Rect containerRect, Rect originRect) {
                Intrinsics.checkNotNullParameter(containerRect, "containerRect");
                Intrinsics.checkNotNullParameter(originRect, "originRect");
                Matrix matrix = new Matrix();
                matrix.postScale(containerRect.width() / originRect.width(), containerRect.width() / originRect.width());
                return matrix;
            }
        };
        ImgResizer imgResizer = new ImgResizer(builder);
        ImgResizer.LIZIZ(imgResizer);
        imgResizer.LIZ();
        return imgResizer.LJI;
    }

    public ACallableS1S1002000_35(String str, int i, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.i1 = 1080;
        this.i2 = i;
    }

    public ACallableS1S1002000_35(String str, int i, int i2, int i3) {
        this.$t = i3;
        this.s0 = str;
        this.i1 = i;
        this.i2 = i2;
    }
}
