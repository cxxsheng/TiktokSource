package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.10xW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19456710xW {
    public static String LIZ() {
        int iLJ;
        String strValueOf;
        if (C1115400f1T.LIZJ()) {
            strValueOf = "adapt_unread";
        } else {
            C1115390f1S c1115390f1S = C1115400f1T.LIZ;
            if (c1115390f1S != null) {
                iLJ = c1115390f1S.LJ();
            } else {
                iLJ = 0;
            }
            strValueOf = String.valueOf(iLJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("special_follow_guide_");
        sb.append(strValueOf);
        sb.append(".mp4");
        String strRelease = StringBuilderCache.release(sb);
        C0XL3 c0xl3LJJLIIIJLJLI = C2397141Ilx.LIZIZ.LJJLIIIJLJLI();
        if (c0xl3LJJLIIIJLJLI != null) {
            return c0xl3LJJLIIIJLJLI.LIZIZ(strRelease);
        }
        return null;
    }
}
