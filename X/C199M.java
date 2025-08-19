package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.EditHint;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.199M, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199M {
    public static C199L LIZ;
    public static C199L LIZIZ;
    public static List<C199L> LIZJ;
    public static List<? extends EditHint> LIZLLL;
    public static String LJ;
    public static boolean LJFF;
    public static int[] LJI;
    public static int LJII;

    public static String LIZ(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            EditHint editHint = (EditHint) it.next();
            if (TextUtils.equals("zh-Hans", editHint.getLanguage())) {
                return editHint.getHint();
            }
        }
        return null;
    }
}
