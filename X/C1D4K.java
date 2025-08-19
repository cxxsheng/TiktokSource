package X;

import com.ss.android.ugc.aweme.familiar.notice.FTDSimpleUser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.1D4K, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D4K {
    public static final /* synthetic */ int LJ = 0;
    public final int LIZ;
    public final C1D4I LIZIZ;
    public final FTDSimpleUser LIZJ;
    public final List<FTDSimpleUser> LIZLLL;

    public final String toString() {
        String uid;
        StringBuilder sb = new StringBuilder("FTDTriggerData(number=");
        sb.append(this.LIZ);
        sb.append(", text=null, bubble=");
        sb.append(this.LIZIZ);
        sb.append(", avatar=");
        FTDSimpleUser fTDSimpleUser = this.LIZJ;
        ArrayList arrayList = null;
        if (fTDSimpleUser != null) {
            uid = fTDSimpleUser.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", multiAvatar=");
        List<FTDSimpleUser> list = this.LIZLLL;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FTDSimpleUser) it.next()).getItemId());
            }
        }
        sb.append(arrayList);
        sb.append(')');
        return sb.toString();
    }

    public C1D4K(C1D4P c1d4p) {
        this.LIZ = c1d4p.LIZ;
        this.LIZIZ = c1d4p.LIZLLL;
        this.LIZJ = c1d4p.LIZIZ;
        this.LIZLLL = c1d4p.LIZJ;
    }
}
