package X;

import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12f5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19852012f5 extends AbstractC1384530m1Y {
    public static final String LJIIIZ;
    public static final String LJIIJ;
    public static String LJIIJJI;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    static {
        C19840312dC c19840312dC;
        SparseArray<C19840312dC> sparseArray = C19840212dB.LIZ;
        C19840312dC c19840312dC2 = null;
        if (sparseArray != null) {
            c19840312dC = sparseArray.get(5);
        } else {
            c19840312dC = null;
        }
        String str = c19840312dC.LIZ;
        LJIIIZ = str;
        if (sparseArray != null) {
            c19840312dC2 = sparseArray.get(6);
        }
        LJIIJ = c19840312dC2.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(File.separator);
        sb.append(str);
        LJIIJJI = StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19852012f5(String root, int i) {
        String str;
        super(root, LJIIJJI);
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZLLL = "";
        this.LJ = "";
        this.LJFF = "";
        this.LJI = "";
        this.LJII = "";
        this.LJIIIIZZ = "";
        StringBuilder sb = StringBuilderCache.get();
        sb.append(File.separator);
        if (i == 6) {
            str = LJIIJ;
        } else {
            str = LJIIIZ;
        }
        sb.append(str);
        LJIIJJI = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(root);
        sb2.append(LJIIJJI);
        sb2.append(".zip");
        this.LIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(root);
        sb3.append(LJIIJJI);
        sb3.append("/coupon");
        String strRelease = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(root);
        sb4.append(LJIIJJI);
        sb4.append("/couponhide");
        String strRelease2 = StringBuilderCache.release(sb4);
        this.LIZLLL = strRelease2;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(root);
        sb5.append(LJIIJJI);
        sb5.append("/happy");
        String strRelease3 = StringBuilderCache.release(sb5);
        this.LJ = strRelease3;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(root);
        sb6.append(LJIIJJI);
        sb6.append("/ttlive_bottom_front_coupon_view.png");
        String strRelease4 = StringBuilderCache.release(sb6);
        this.LJFF = strRelease4;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(root);
        sb7.append(LJIIJJI);
        sb7.append("/ttlive_bottom_behind_coupon_view.png");
        String strRelease5 = StringBuilderCache.release(sb7);
        this.LJI = strRelease5;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(root);
        sb8.append(LJIIJJI);
        sb8.append("/ttlive_yellow_double_coupon_view.png");
        this.LJII = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(root);
        sb9.append(LJIIJJI);
        sb9.append("/ttlive_yellow_coupon_bg.png");
        String strRelease6 = StringBuilderCache.release(sb9);
        this.LJIIIIZZ = strRelease6;
        ((ArrayList) this.LIZJ).add(strRelease4);
        ((ArrayList) this.LIZJ).add(strRelease5);
        ((ArrayList) this.LIZJ).add(strRelease6);
        ((ArrayList) this.LIZJ).add(strRelease);
        ((ArrayList) this.LIZJ).add(strRelease2);
        ((ArrayList) this.LIZJ).add(strRelease3);
    }
}
