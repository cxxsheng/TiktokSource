package Y;

import X.C1433305cW;
import X.C580650MjE;
import com.bytedance.android.livehostapi.business.depend.livead.model.LiveFeedbackParams;
import com.ss.android.ugc.aweme.feed.services.ICommonFeedService;
import com.ss.android.ugc.aweme.im.business.cleanstoragepage.model.AttachmentType;
import com.ss.android.ugc.aweme.live_ad.feedback.LiveFeedbackManagerImpl;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;

/* loaded from: classes23.dex */
public class ACallableS102S0200000_2 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object call$0(ACallableS102S0200000_2 aCallableS102S0200000_2) {
        ArrayList arrayList = new ArrayList();
        List<C1433305cW> list = ((C580650MjE) aCallableS102S0200000_2.l0).LIZ;
        AttachmentType attachmentType = (AttachmentType) aCallableS102S0200000_2.l1;
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C1433305cW c1433305cW = (C1433305cW) it.next();
            if (c1433305cW.LIZIZ(attachmentType)) {
                arrayList.add(c1433305cW);
            }
        }
        AttachmentType attachmentType2 = (AttachmentType) aCallableS102S0200000_2.l1;
        if (arrayList.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS789S0100000_2(attachmentType2, 0));
        }
        return arrayList;
    }

    public static final Object call$1(ACallableS102S0200000_2 aCallableS102S0200000_2) {
        ICommonFeedService iCommonFeedServiceLJJJ = CommonFeedServiceImpl.LJJJ();
        if (iCommonFeedServiceLJJJ != null) {
            LiveFeedbackParams liveFeedbackParams = ((LiveFeedbackManagerImpl) aCallableS102S0200000_2.l0).LIZ;
            return iCommonFeedServiceLJJJ.LJJIIZI(liveFeedbackParams.LJ, liveFeedbackParams.LIZIZ, liveFeedbackParams.LIZJ, liveFeedbackParams.LIZLLL, liveFeedbackParams.LIZ, (List) aCallableS102S0200000_2.l1);
        }
        return null;
    }

    public ACallableS102S0200000_2(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
