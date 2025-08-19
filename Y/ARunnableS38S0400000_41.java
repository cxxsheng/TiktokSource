package Y;

import X.C205113157s;
import android.os.Message;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.bean.FollowTabNoticeEvent;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS160S0400000_41;

/* loaded from: classes37.dex */
public class ARunnableS38S0400000_41 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    public static final void run$0(ARunnableS38S0400000_41 aRunnableS38S0400000_41) {
        ALambdaS160S0400000_41.m3123lambda$semisugar$invoke$lambda0$0$0((DBServiceImplV4) aRunnableS38S0400000_41.l0, (List) aRunnableS38S0400000_41.l1, (List) aRunnableS38S0400000_41.l2, (List) aRunnableS38S0400000_41.l3);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS38S0400000_41 aRunnableS38S0400000_41) {
        RedPointManager redPointManager = (RedPointManager) aRunnableS38S0400000_41.l0;
        Message message = (Message) aRunnableS38S0400000_41.l1;
        NoticeList noticeList = (NoticeList) aRunnableS38S0400000_41.l2;
        FollowTabNoticeEvent followTabNoticeEvent = (FollowTabNoticeEvent) aRunnableS38S0400000_41.l3;
        redPointManager.getClass();
        RedPointManager.LJIILL(message, noticeList, followTabNoticeEvent);
    }

    public static final void run$2(ARunnableS38S0400000_41 aRunnableS38S0400000_41) {
        RedPointManager redPointManager = (RedPointManager) aRunnableS38S0400000_41.l0;
        Message message = (Message) aRunnableS38S0400000_41.l1;
        NoticeList noticeList = (NoticeList) aRunnableS38S0400000_41.l2;
        FollowTabNoticeEvent followTabNoticeEvent = (FollowTabNoticeEvent) aRunnableS38S0400000_41.l3;
        redPointManager.getClass();
        PlatformAbility.LIZIZ.getPerfOpt().LJFF(new C205113157s(redPointManager, message, noticeList, followTabNoticeEvent));
    }

    public ARunnableS38S0400000_41(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
