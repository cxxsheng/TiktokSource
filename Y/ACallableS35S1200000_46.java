package Y;

import X.C0SDB;
import X.C0SDR;
import X.C0SFQ;
import X.C0SFR;
import X.C2182981AOv;
import X.C765500Tth;
import android.graphics.Rect;
import android.graphics.RectF;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ugc.aweme.adjust.ui.PinchImageView;
import com.ss.android.ugc.aweme.adjust.utils.ImgResizer;
import com.ss.android.ugc.aweme.manager.VEImageBufferManager;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.cover.MvChooseCoverBitmapCreator;
import com.ss.android.vesdk.bean.VECuttorParams;
import io.reactivex.functions.Function;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes42.dex */
public class ACallableS35S1200000_46 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    public static final Object call$1(ACallableS35S1200000_46 aCallableS35S1200000_46) {
        return ((MvChooseCoverBitmapCreator) aCallableS35S1200000_46.l1).lambda$onCoverSeekDone$5((Function) aCallableS35S1200000_46.l2, aCallableS35S1200000_46.s0);
    }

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

    public static final Object call$0(ACallableS35S1200000_46 aCallableS35S1200000_46) {
        int i;
        int i2;
        int iWidth;
        int iHeight;
        PinchImageView pinchImageView = (PinchImageView) aCallableS35S1200000_46.l1;
        RectF rectFLIZJ = C2182981AOv.LIZIZ.LIZJ();
        Intrinsics.checkNotNull(rectFLIZJ);
        RectF rectFLJIIIIZZ = pinchImageView.LJIIIIZZ(rectFLIZJ);
        Rect rect = new Rect();
        rectFLJIIIIZZ.roundOut(rect);
        int i3 = rect.left;
        if (i3 <= 0) {
            int iAbs = Math.abs(i3);
            Rect rect2 = ((PinchImageView) aCallableS35S1200000_46.l1).b;
            Intrinsics.checkNotNull(rect2);
            i = iAbs + rect2.left;
        } else {
            Rect rect3 = ((PinchImageView) aCallableS35S1200000_46.l1).b;
            Intrinsics.checkNotNull(rect3);
            i = rect3.left - rect.left;
        }
        int i4 = rect.top;
        if (i4 <= 0) {
            int iAbs2 = Math.abs(i4);
            Rect rect4 = ((PinchImageView) aCallableS35S1200000_46.l1).b;
            Intrinsics.checkNotNull(rect4);
            i2 = iAbs2 + rect4.top;
        } else {
            Rect rect5 = ((PinchImageView) aCallableS35S1200000_46.l1).b;
            Intrinsics.checkNotNull(rect5);
            i2 = rect5.top - rect.top;
        }
        Rect rect6 = ((PinchImageView) aCallableS35S1200000_46.l1).b;
        Intrinsics.checkNotNull(rect6);
        if (rect6.width() > rect.width()) {
            iWidth = rect.width();
        } else {
            Rect rect7 = ((PinchImageView) aCallableS35S1200000_46.l1).b;
            Intrinsics.checkNotNull(rect7);
            iWidth = rect7.width();
        }
        Rect rect8 = ((PinchImageView) aCallableS35S1200000_46.l1).b;
        Intrinsics.checkNotNull(rect8);
        if (rect8.height() > rect.height()) {
            iHeight = rect.height();
        } else {
            Rect rect9 = ((PinchImageView) aCallableS35S1200000_46.l1).b;
            Intrinsics.checkNotNull(rect9);
            iHeight = rect9.height();
        }
        if (C765500Tth.LJFF()) {
            if (iWidth + i > rect.width()) {
                iWidth = rect.width() - i;
            }
            if (iHeight + i2 > rect.height()) {
                iHeight = rect.height();
                iHeight -= i2;
            }
        } else {
            if (iWidth + i > rect.width()) {
                iWidth -= i;
            }
            if (iHeight + i2 > rect.height()) {
                iHeight -= i2;
            }
        }
        C0SDR c0sdr = C0SDR.LIZ;
        String tmpPath = C0SDR.LIZJ(aCallableS35S1200000_46.s0);
        ImgResizer imgResizer = ((PinchImageView) aCallableS35S1200000_46.l1).l;
        if (imgResizer != null) {
            float f = i;
            float f2 = iHeight;
            float f3 = iWidth;
            float f4 = i2;
            Intrinsics.checkNotNullParameter(tmpPath, "tmpPath");
            int i5 = 0;
            int i6 = 2;
            if (imgResizer.LJ != 0 && imgResizer.LJFF != 0) {
                float fWidth = rect.width() / imgResizer.LJ;
                C0SFR c0sfr = C0SFR.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("top: ");
                sb.append(f4);
                sb.append(" left: ");
                sb.append(f);
                sb.append(" cutWidth: ");
                sb.append(f3);
                sb.append(" cutHeight: ");
                sb.append(f2);
                sb.append("  bitmapWidth: ");
                sb.append(rect.width());
                sb.append(" bitmapHeight: ");
                sb.append(rect.height());
                sb.append("  scale: ");
                sb.append(fWidth);
                StringBuilderCache.release(sb);
                c0sfr.LIZJ();
                VECuttorParams vECuttorParams = new VECuttorParams();
                VEImageBufferManager vEImageBufferManager = VEImageBufferManager.LIZ;
                String imagePath = imgResizer.LIZ;
                Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                if (VEImageBufferManager.LIZIZ.containsKey(imagePath)) {
                    C0SDB c0sdbLIZJ = VEImageBufferManager.LIZJ(imgResizer.LIZ);
                    String str = c0sdbLIZJ.LIZ;
                    int i7 = c0sdbLIZJ.LIZIZ;
                    int i8 = c0sdbLIZJ.LIZJ;
                    String[] strArr = {str, imgResizer.LIZ};
                    StringBuilder sb2 = new StringBuilder();
                    do {
                        sb2.append(strArr[i5]);
                        if (i5 < 1) {
                            sb2.append(";");
                        }
                        i5++;
                        i6 = 2;
                    } while (i5 < 2);
                    vECuttorParams.sourceinfo_width = i7;
                    vECuttorParams.sourceinfo_height = i8;
                    vECuttorParams.sourceinfo_path = sb2.toString();
                } else {
                    vECuttorParams.sourceinfo_path = imgResizer.LIZ;
                }
                vECuttorParams.sourceinfo_rot = imgResizer.LJIIIZ;
                vECuttorParams.destinfo_path = tmpPath;
                float f5 = imgResizer.LJ;
                vECuttorParams.cutparam_startX = (f / f5) / fWidth;
                float f6 = imgResizer.LJFF;
                vECuttorParams.cutparam_startY = (f4 / f6) / fWidth;
                vECuttorParams.cutparam_cutwidth = (f3 / f5) / fWidth;
                float f7 = (f2 / f6) / fWidth;
                vECuttorParams.cutparam_cutheight = f7;
                vECuttorParams.cutparam_scaleratio = 1920.0f / RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(1920.0f, f6 * f7), imgResizer.LJ * vECuttorParams.cutparam_cutwidth);
                Function1 function1 = (Function1) aCallableS35S1200000_46.l2;
                int[] iArrCutImageToLocalPathStatic = TEImageInterface.cutImageToLocalPathStatic(vECuttorParams);
                if (iArrCutImageToLocalPathStatic != null && iArrCutImageToLocalPathStatic.length == i6 && iArrCutImageToLocalPathStatic[0] != 0) {
                    C0SFR c0sfr2 = C0SFR.LIZJ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("cut success width: ");
                    sb3.append(iArrCutImageToLocalPathStatic[0]);
                    sb3.append(" height: ");
                    sb3.append(iArrCutImageToLocalPathStatic[1]);
                    c0sfr2.LJIIJ(StringBuilderCache.release(sb3));
                    return function1.invoke(new C0SFQ(iArrCutImageToLocalPathStatic[0], iArrCutImageToLocalPathStatic[1], tmpPath));
                }
            } else {
                C0SFR.LIZJ.LJ("origin image decode error");
            }
        }
        C0SFR.LIZJ.LJ("cut error");
        return ((Function1) aCallableS35S1200000_46.l2).invoke(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS35S1200000_46(Object obj, PinchImageView pinchImageView, String str, Function1<? super C0SFQ, Boolean> function1) {
        this.$t = function1;
        this.l1 = obj;
        this.s0 = pinchImageView;
        this.l2 = str;
    }
}
