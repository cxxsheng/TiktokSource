package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ca0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021490ca0 {
    public static final boolean LIZJ(C1021350cZm c1021350cZm) {
        Intrinsics.checkNotNullParameter(c1021350cZm, "<this>");
        String strLJII = c1021350cZm.LJII();
        if (strLJII != null && strLJII.length() != 0 && (Intrinsics.areEqual(c1021350cZm.LJII(), "0") || !TextUtils.equals(C1BXN.LIZIZ.getServerDeviceId(), c1021350cZm.LJII()))) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(C1021350cZm c1021350cZm) {
        Intrinsics.checkNotNullParameter(c1021350cZm, "<this>");
        if (!C1021620caD.LIZ(c1021350cZm.LJIIZILJ()) || c1021350cZm.LJIILIIL() == 0 || c1021350cZm.LJIILIIL() > System.currentTimeMillis() / 1000) {
            return true;
        }
        return false;
    }

    public static final boolean LJ(C1021350cZm c1021350cZm) {
        Intrinsics.checkNotNullParameter(c1021350cZm, "<this>");
        if (c1021350cZm.LJIJJ() != 0 && c1021350cZm.LJIJJ() <= System.currentTimeMillis() / 1000) {
            return false;
        }
        return true;
    }

    public static final boolean LJFF(C1021350cZm c1021350cZm) {
        Intrinsics.checkNotNullParameter(c1021350cZm, "<this>");
        String strLJIIIIZZ = c1021350cZm.LJIIIIZZ();
        if (strLJIIIIZZ != null && strLJIIIIZZ.length() != 0 && (Intrinsics.areEqual(c1021350cZm.LJIIIIZZ(), "0") || !TextUtils.equals(C1BXN.LIZIZ.getCurUserId(), c1021350cZm.LJIIIIZZ()))) {
            return false;
        }
        return true;
    }

    public static final void LIZIZ(C409410Fui c409410Fui, String str, List list) {
        String strLIZLLL;
        if (c409410Fui == null || (strLIZLLL = c409410Fui.LIZLLL()) == null || strLIZLLL.length() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("text is null or empty, not a valid text for ");
            sb.append(str);
            ((ArrayList) list).add(StringBuilderCache.release(sb));
        }
    }

    public static final void LIZ(C409410Fui c409410Fui, String str, List list) {
        List<UrlStruct> listLIZIZ;
        List<UrlStruct> listLIZIZ2;
        String uriImpl;
        List<String> urlListImpl;
        if (c409410Fui != null && (listLIZIZ2 = c409410Fui.LIZIZ()) != null) {
            if ((listLIZIZ2 instanceof Collection) && listLIZIZ2.isEmpty()) {
                return;
            }
            for (UrlStruct urlStruct : listLIZIZ2) {
                if (urlStruct != null && (uriImpl = urlStruct.getUriImpl()) != null && !StringsKt__StringsKt.isBlank(uriImpl) && (urlListImpl = urlStruct.getUrlListImpl()) != null && !urlListImpl.isEmpty()) {
                    List<String> urlListImpl2 = urlStruct.getUrlListImpl();
                    if (urlListImpl2 != null && (!(urlListImpl2 instanceof Collection) || !urlListImpl2.isEmpty())) {
                        Iterator<T> it = urlListImpl2.iterator();
                        while (it.hasNext()) {
                            if (StringsKt__StringsKt.isBlank((String) it.next())) {
                            }
                        }
                    }
                }
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("images ");
        if (c409410Fui != null) {
            listLIZIZ = c409410Fui.LIZIZ();
        } else {
            listLIZIZ = null;
        }
        sb.append(listLIZIZ);
        sb.append(" is not a valid images for ");
        sb.append(str);
        ((ArrayList) list).add(StringBuilderCache.release(sb));
    }
}
