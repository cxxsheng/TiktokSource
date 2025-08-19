package Y;

import X.C2317371Fga;
import X.C2382801I9j;
import X.C527200KfD;
import X.C540660L2f;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.social.util.ImageBitmapUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes5.dex */
public class ACallableS1S2400000_12 implements Callable {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;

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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.graphics.Bitmap, java.lang.Object] */
    public static final Object call$1(ACallableS1S2400000_12 aCallableS1S2400000_12) {
        T tLJ;
        if (((Bitmap) aCallableS1S2400000_12.l2).getWidth() != 340 || ((Bitmap) aCallableS1S2400000_12.l2).getHeight() != 340) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS1S2400000_12.l3;
            ?? LIZ = C527200KfD.LIZ((Bitmap) aCallableS1S2400000_12.l2, 340, 340);
            Intrinsics.checkNotNullExpressionValue(LIZ, "resizeImage(...)");
            objectRef.element = LIZ;
        }
        Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aCallableS1S2400000_12.l4;
        if (((MusicModel) aCallableS1S2400000_12.l5).isPgc()) {
            Bitmap origin = (Bitmap) ((Ref.ObjectRef) aCallableS1S2400000_12.l3).element;
            Intrinsics.checkNotNullParameter(origin, "origin");
            tLJ = ImageBitmapUtils.LIZJ(origin);
        } else {
            Lazy lazy = ImageBitmapUtils.LIZ;
            tLJ = ImageBitmapUtils.LJ((Bitmap) ((Ref.ObjectRef) aCallableS1S2400000_12.l3).element);
        }
        objectRef2.element = tLJ;
        if (!FileUtils.LIZJ(aCallableS1S2400000_12.s0)) {
            C2317371Fga.LJIILJJIL.LIZ();
            int i = C2382801I9j.LIZ;
            C2317371Fga.LJIILJJIL.LIZ();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, C2382801I9j.LIZIZ, Bitmap.Config.ARGB_8888);
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.setHasAlpha(true);
            new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawColor(0, PorterDuff.Mode.CLEAR);
            C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new File(aCallableS1S2400000_12.s0));
        }
        C540660L2f.LJII(60, Bitmap.CompressFormat.PNG, (Bitmap) ((Ref.ObjectRef) aCallableS1S2400000_12.l3).element, new File(aCallableS1S2400000_12.s1));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r9v0, types: [T, android.graphics.Bitmap, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS1S2400000_12 r13) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS1S2400000_12.call$0(Y.ACallableS1S2400000_12):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS1S2400000_12(Bitmap bitmap, Bitmap bitmap2, Ref.ObjectRef<Bitmap> objectRef, Ref.ObjectRef<Bitmap> objectRef2, MusicModel musicModel, String str, String str2) {
        this.$t = str2;
        this.l2 = bitmap;
        this.l3 = bitmap2;
        this.l4 = objectRef;
        this.l5 = objectRef2;
        this.s0 = musicModel;
        this.s1 = str;
    }
}
