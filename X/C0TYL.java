package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TYL, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TYL {
    public static int LIZ;

    public static C757540Tgr LIZ(String str, String str2) {
        int length;
        if (str2 == null) {
            str2 = "";
        }
        C757540Tgr c757540Tgr = new C757540Tgr();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('#');
        sb.append(str2);
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        if (str != null) {
            length = str.length();
        } else {
            length = 0;
        }
        c757540Tgr.LIZ = length;
        c757540Tgr.LIZJ = strRelease;
        c757540Tgr.LIZIZ = length + strRelease.length();
        return c757540Tgr;
    }

    public static boolean LIZIZ(String tagName, String curString, Set set) {
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        Intrinsics.checkNotNullParameter(curString, "curString");
        String tagStr = LIZ(null, tagName).LIZJ;
        Intrinsics.checkNotNullExpressionValue(tagStr, "tagStr");
        String string = StringsKt__StringsKt.trim((CharSequence) tagStr).toString();
        Iterator it = ((ArrayList) HashTagMentionEditText.LJIILIIL(curString, set)).iterator();
        while (it.hasNext()) {
            if (((C757540Tgr) it.next()).LIZJ.equals(string)) {
                return true;
            }
        }
        return false;
    }
}
