package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0vAX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736060vAX {
    public static final String LIZIZ(SpecialInfo specialInfo) {
        String strLIZJ;
        String name = specialInfo.getName();
        if (name == null || (strLIZJ = specialInfo.LIZJ()) == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(name);
        sb.append('_');
        sb.append(StringsKt__StringsJVMKt.replace$default(strLIZJ, ".", "_", false, 4, (Object) null));
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo r5, boolean r6) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r5.LJ()
            r2 = 0
            java.lang.String r4 = ""
            if (r0 == 0) goto L36
            java.lang.String r3 = LIZIZ(r5)
            int r0 = r3.length()
            if (r0 == 0) goto L4a
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            com.ss.android.ugc.aweme.utils.ConcurrentHashSet<java.lang.String> r0 = com.ss.android.ugc.aweme.im.sdk.chat.MagicTextResourceDownloadManager.LIZ
            java.lang.String r0 = "special_magic_text"
            java.lang.String r1 = X.C1737230vCQ.LIZJ(r0)
            java.lang.String r0 = "getResourcesFatherDir(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.append(r1)
            r2.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
        L33:
            if (r6 == 0) goto L4c
            return r1
        L36:
            java.lang.String r1 = r5.getName()
            if (r1 == 0) goto L4a
            com.ss.android.ugc.aweme.emoji.service.IEmojiService r0 = com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy.get()
            r0.LJJIL()
            X.0vCR r0 = X.C1737240vCR.LIZ
            java.lang.String r1 = r0.LJIIIIZZ(r1, r6, r2)
            goto L33
        L4a:
            r1 = r4
            goto L33
        L4c:
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r0 = r0.exists()
            if (r0 == 0) goto L58
            return r1
        L58:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1736060vAX.LIZ(com.ss.android.ugc.aweme.im.sdk.resource.SpecialInfo, boolean):java.lang.String");
    }
}
