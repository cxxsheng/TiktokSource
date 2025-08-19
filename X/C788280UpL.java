package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788280UpL {
    public static final C788280UpL LIZ = new C788280UpL();
    public static final C788270UpK LIZIZ = new C788270UpK();
    public static final List<String> LIZJ = new ArrayList();
    public static List<Aweme> LIZLLL = new ArrayList();
    public static final String LJ = "";
    public static final List<String> LJFF = new ArrayList();

    public static boolean LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (aweme.isHotSpotRankCard()) {
            return true;
        }
        List<String> list = LJFF;
        if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
            return false;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), aweme.getAid())) {
                return true;
            }
        }
        return false;
    }

    public static List LIZ(List itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        LIZIZ.LIZ();
        ((ArrayList) LIZJ).clear();
        LIZLLL = new ArrayList();
        Iterator it = itemList.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (aweme != null && !aweme.isAd()) {
                LIZ.getClass();
                if (!aweme.isRelieve() && !TextUtils.equals(aweme.getAid(), LJ) && !LIZIZ(aweme)) {
                    C788270UpK c788270UpK = LIZIZ;
                    String aid = aweme.getAid();
                    String str = "";
                    if (aid == null) {
                        aid = "";
                    }
                    c788270UpK.getClass();
                    if (c788270UpK.LJ.containsKey(aid) || c788270UpK.LJFF.containsKey(aid)) {
                        List<String> list = LIZJ;
                        String aid2 = aweme.getAid();
                        if (aid2 != null) {
                            str = aid2;
                        }
                        ((ArrayList) list).add(str);
                    }
                }
            }
            ((ArrayList) LIZLLL).add(aweme);
        }
        return LIZLLL;
    }
}
