package X;

import java.util.List;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1CoX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245861CoX {
    public static String LIZIZ(String str) {
        if (str == null || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "<b>", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "</b>", false, 2, (Object) null)) {
            return str;
        }
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "</b>", "", false, 4, (Object) null);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strReplace$default, new String[]{"<b>"}, false, 0, 6, (Object) null);
        if (!(!listSplit$default.isEmpty())) {
            return strReplace$default;
        }
        return StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(0)).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x032e A[PHI: r11
      0x032e: PHI (r11v4 java.util.List) = (r11v3 java.util.List), (r11v8 java.util.List), (r11v8 java.util.List) binds: [B:163:0x032d, B:50:0x0114, B:52:0x0120] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0334 A[PHI: r2
      0x0334: PHI (r2v12 'name' java.lang.String) = (r2v11 'name' java.lang.String), (r2v14 'name' java.lang.String) binds: [B:165:0x0330, B:55:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0129 A[PHI: r2 r11
      0x0129: PHI (r2v14 'name' java.lang.String) = (r2v11 'name' java.lang.String), (r2v16 'name' java.lang.String) binds: [B:165:0x0330, B:53:0x0122] A[DONT_GENERATE, DONT_INLINE]
      0x0129: PHI (r11v7 java.util.List) = (r11v4 java.util.List), (r11v8 java.util.List) binds: [B:165:0x0330, B:53:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent LIZ(com.ss.android.ugc.aweme.im.service.model.NoticePushMessage r59, boolean r60, boolean r61) {
        /*
            Method dump skipped, instructions count: 1020
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2245861CoX.LIZ(com.ss.android.ugc.aweme.im.service.model.NoticePushMessage, boolean, boolean):com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent");
    }
}
