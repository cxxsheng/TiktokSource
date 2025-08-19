package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.relation.Story24BlurStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0zTF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901420zTF {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(List list) {
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C1901410zTE) it.next()).LIZIZ != null) {
                return true;
            }
        }
        return false;
    }

    public static List LIZIZ(User user) {
        List list;
        ArrayList arrayList = new ArrayList();
        if (user != null) {
            List<Aweme> awemeList = user.getAwemeList();
            if (awemeList != null) {
                Iterator<T> it = awemeList.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C1901410zTE((Aweme) it.next(), null));
                }
            }
            Object obj = user.getValueContainer().get("lock_post");
            if ((obj instanceof List) && (list = (List) obj) != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new C1901410zTE(null, (Story24BlurStruct) it2.next()));
                }
            }
        }
        return arrayList;
    }
}
