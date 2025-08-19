package X;

import android.graphics.BitmapFactory;
import com.GlobalProxyLancet;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542490L9g {
    public static Pair LIZIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
        C542520L9j c542520L9jLIZ = C0LLV.LIZ(C542540L9l.LIZ(options.outWidth, options.outHeight), TuplesKt.to(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight)), C0LLV.LIZIZ(), true);
        return TuplesKt.to(Integer.valueOf(c542520L9jLIZ.LIZ), Integer.valueOf(c542520L9jLIZ.LIZIZ));
    }

    public static Pair LIZ(Pair screenSize, Pair pair) {
        Intrinsics.checkNotNullParameter(screenSize, "screenSize");
        if (pair == null) {
            return screenSize;
        }
        float fFloatValue = ((Number) screenSize.getFirst()).floatValue() / ((Number) screenSize.getSecond()).intValue();
        float fFloatValue2 = ((Number) pair.getFirst()).floatValue() / ((Number) pair.getSecond()).intValue();
        if (fFloatValue2 > fFloatValue) {
            return TuplesKt.to(screenSize.getFirst(), Integer.valueOf((int) (((Number) screenSize.getFirst()).floatValue() / fFloatValue2)));
        }
        return TuplesKt.to(Integer.valueOf((int) (((Number) screenSize.getSecond()).floatValue() * fFloatValue2)), screenSize.getSecond());
    }
}
