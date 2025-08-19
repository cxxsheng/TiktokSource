package X;

import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogALogHelper;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g4T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155700g4T {
    public static final C1155670g4Q LIZ;

    static {
        C1155670g4Q c1155670g4Q = new C1155670g4Q();
        c1155670g4Q.LIZIZ("deeplink", "deeplink");
        LIZ = c1155670g4Q;
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Gson gson = C1155680g4R.LIZ;
        String strLIZIZ = C1155680g4R.LIZIZ(msg, null, LIZ);
        LuckyDogALogHelper.LJI.getClass();
        LuckyDogALogHelper.LIZ(3, "UGLog_deeplink", strLIZIZ, null);
    }
}
