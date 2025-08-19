package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CNQ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CNQ {
    public static final float LJFF;
    public static final double LJI;
    public static final double LJII;
    public static final double LJIIIIZZ;
    public final Bitmap LIZ = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f086fed);
    public final Bitmap LIZIZ = BitmapFactory.decodeResource(C1621630sBy.LJIJI(), R.drawable.__res_0x7f087000);
    public final HashMap<String, Bitmap> LIZJ = new HashMap<>();
    public final CompositeDisposable LIZLLL = new CompositeDisposable();
    public final C0CO8 LJ;

    public final void LIZJ() {
        C20933116p4 c20933116p4LJLJLJ;
        CompositeDisposable compositeDisposable = this.LIZLLL;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        C0CPA.LIZ.getClass();
        C0CPA c0cpaLIZ = C0CPB.LIZ();
        if (c0cpaLIZ != null && (c20933116p4LJLJLJ = c0cpaLIZ.LJLJLJ()) != null) {
            c20933116p4LJLJLJ.LJJIIJZLJL();
        }
    }

    static {
        Float value = C0PCR.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LJFF = value.floatValue() + 0.17f;
        LJI = 0.25d;
        LJII = 0.40625d;
        LJIIIIZZ = (360 * 0.25d) / 640;
    }

    public C0CNQ() {
        C0CO8 c0co8 = new C0CO8();
        c0co8.LIZ = 288;
        c0co8.LIZIZ = 288;
        this.LJ = c0co8;
    }

    public static String LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C267220ASn.LJ());
        sb.append('_');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    public static void LIZLLL(int i) {
        C20933116p4 c20933116p4LJLJLJ;
        C20933116p4 c20933116p4LJLJLJ2;
        C0CPA.LIZ.getClass();
        C0CPA c0cpaLIZ = C0CPB.LIZ();
        if (c0cpaLIZ != null && (c20933116p4LJLJLJ2 = c0cpaLIZ.LJLJLJ()) != null) {
            c20933116p4LJLJLJ2.LJJIIZ(LIZ(i));
        }
        C0CPA c0cpaLIZ2 = C0CPB.LIZ();
        if (c0cpaLIZ2 != null && (c20933116p4LJLJLJ = c0cpaLIZ2.LJLJLJ()) != null) {
            c20933116p4LJLJLJ.LJIILLIIL();
        }
    }

    public static void LIZIZ(int i, Bitmap bitmap) {
        C20933116p4 c20933116p4LJLJLJ;
        C20933116p4 c20933116p4LJLJLJ2;
        Client.RTCWaterMarkRegion rTCWaterMarkRegion = new Client.RTCWaterMarkRegion();
        new C641740OzZ();
        double d = LJI;
        double d2 = LJIIIIZZ;
        double d3 = (LJFF + LJII) - d2;
        rTCWaterMarkRegion.LIZ = (float) (i * d);
        rTCWaterMarkRegion.LIZJ = (float) d;
        rTCWaterMarkRegion.LIZIZ = (float) d3;
        rTCWaterMarkRegion.LIZLLL = (float) d2;
        rTCWaterMarkRegion.LJ = 0;
        rTCWaterMarkRegion.LJII = bitmap;
        C0CPA.LIZ.getClass();
        C0CPA c0cpaLIZ = C0CPB.LIZ();
        if (c0cpaLIZ != null && (c20933116p4LJLJLJ2 = c0cpaLIZ.LJLJLJ()) != null) {
            c20933116p4LJLJLJ2.LJIILL(LIZ(i), rTCWaterMarkRegion, System.currentTimeMillis() * 1000);
        }
        C0CPA c0cpaLIZ2 = C0CPB.LIZ();
        if (c0cpaLIZ2 != null && (c20933116p4LJLJLJ = c0cpaLIZ2.LJLJLJ()) != null) {
            c20933116p4LJLJLJ.LJIILLIIL();
        }
    }
}
