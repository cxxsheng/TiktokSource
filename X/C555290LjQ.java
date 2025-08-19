package X;

import android.content.Context;
import android.content.Intent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LjQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555290LjQ {
    /* JADX WARN: Removed duplicated region for block: B:33:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3 A[Catch: Exception -> 0x00f0, TRY_LEAVE, TryCatch #0 {Exception -> 0x00f0, blocks: (B:6:0x000b, B:9:0x0012, B:13:0x004d, B:14:0x0051, B:27:0x0075, B:29:0x007b, B:35:0x0088, B:36:0x008c, B:38:0x00a3, B:42:0x00ae, B:43:0x00b6, B:45:0x00bc, B:47:0x00c2, B:48:0x00c9, B:49:0x00cc, B:55:0x00de, B:19:0x0060, B:21:0x0066, B:23:0x006c), top: B:63:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(int r10, android.content.Context r11) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C555290LjQ.LIZIZ(int, android.content.Context):void");
    }

    public static Intent LIZ(Context context, String str, String str2, String str3) {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/im/widget_splash");
        smartRouteBuildRoute.withParam("show_type", "");
        smartRouteBuildRoute.withParam("to_user_id", str);
        smartRouteBuildRoute.withParam("enter_from_widget", "streak_pet_elf_widget_22");
        smartRouteBuildRoute.withParam("streak_status", str2);
        smartRouteBuildRoute.withParam("streak_monster_status", str3);
        Intent intentAddFlags = smartRouteBuildRoute.buildIntent().setFlags(268435456).addFlags(67108864);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        return intentAddFlags;
    }
}
