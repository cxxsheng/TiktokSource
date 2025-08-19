package Y;

import X.C10W6;
import X.C21629519e6;
import X.C381440Eqh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.storage.util.LocalBasicUserStorage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ACallableS23S1100000_38 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS23S1100000_38 aCallableS23S1100000_38) {
        try {
            LocalBasicUserStorage localBasicUserStorage = LocalBasicUserStorage.LIZ;
            LocalBasicUserStorage.LIZJ(aCallableS23S1100000_38.s0, (SceneType) aCallableS23S1100000_38.l1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto1.uti.SearchLocalBasicUserManager$deleteUserBySecUid$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS23S1100000_38 aCallableS23S1100000_38) {
        ArrayList arrayList;
        User userM949clone;
        String str = aCallableS23S1100000_38.s0;
        ArrayList arrayList2 = null;
        if (Intrinsics.areEqual(str, "feed")) {
            List list = (List) aCallableS23S1100000_38.l1;
            arrayList = new ArrayList();
            for (Object obj : list) {
                Aweme aweme = (Aweme) obj;
                if (aweme.isFamiliar() && !C21629519e6.LJJJJLL(aweme) && !C10W6.LJIIL(aweme) && RelationService.INSTANCE.tagService().LIZ(aweme)) {
                    arrayList.add(obj);
                }
            }
        } else {
            if (Intrinsics.areEqual(str, "familiar_feed")) {
                List list2 = (List) aCallableS23S1100000_38.l1;
                arrayList = new ArrayList();
                for (Object obj2 : list2) {
                    Aweme aweme2 = (Aweme) obj2;
                    if (!C10W6.LJIIL(aweme2) && !C21629519e6.LJJJJLL(aweme2) && RelationService.INSTANCE.tagService().LIZ(aweme2)) {
                        arrayList.add(obj2);
                    }
                }
            }
            C381440Eqh.LJ(aCallableS23S1100000_38.s0, arrayList2);
            return Unit.INSTANCE;
        }
        arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Aweme aweme3 = (Aweme) it.next();
            User author = aweme3.getAuthor();
            if (author != null && (userM949clone = author.m949clone()) != null) {
                String strLIZJ = RelationService.INSTANCE.tagService().LIZJ(aweme3);
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                userM949clone.setRecommendReason(strLIZJ);
                userM949clone.recommendTemplate = aweme3.recommendTemplate;
                arrayList2.add(userM949clone);
            }
        }
        C381440Eqh.LJ(aCallableS23S1100000_38.s0, arrayList2);
        return Unit.INSTANCE;
    }

    public ACallableS23S1100000_38(String str, Object obj, int i) {
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }
}
