package X;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualPicTimeDiffEvent;
import com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideHelper;
import java.math.BigInteger;
import java.security.MessageDigest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0gMM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166790gMM {
    public static boolean LIZIZ() {
        Boolean bool = VisualSearchImageGuideHelper.LJIILIIL;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = VisualSearchImageGuideHelper.LJIILJJIL.getValue().getBoolean("switch_state", true);
        VisualSearchImageGuideHelper.LJIILIIL = Boolean.valueOf(z);
        return z;
    }

    public static String LIZ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        byte[] bytes = path.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String string = new BigInteger(1, messageDigest.digest(bytes)).toString(16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt__StringsKt.padStart(string, 32, '0');
    }

    public static boolean LIZJ(Context context, String permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (context != null && ContextCompat.checkSelfPermission(context, permission) == -1) {
            return true;
        }
        return false;
    }

    public static void LIZLLL(long j, String picGuideId, String str) {
        Intrinsics.checkNotNullParameter(picGuideId, "picGuideId");
        VisualPicTimeDiffEvent visualPicTimeDiffEvent = new VisualPicTimeDiffEvent();
        visualPicTimeDiffEvent.LJLJLLL(picGuideId);
        long j2 = 1000;
        visualPicTimeDiffEvent.LJLL(Long.valueOf((System.currentTimeMillis() - (j * j2)) / j2));
        if (str != null) {
            visualPicTimeDiffEvent.LJJIII = str;
        }
        Intrinsics.checkNotNull(visualPicTimeDiffEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.visualsearch.imageguide.VisualSearchImageGuideEvent");
        visualPicTimeDiffEvent.post();
    }
}
