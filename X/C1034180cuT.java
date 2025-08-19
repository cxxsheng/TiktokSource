package X;

import com.ss.android.ugc.aweme.profile.model.CardEntry;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cuT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1034180cuT {
    public static String LIZ(List list) {
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                sb.append(((CardEntry) it.next()).type);
                sb.append('-');
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
