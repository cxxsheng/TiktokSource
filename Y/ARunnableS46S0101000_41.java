package Y;

import X.C157O;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import java.util.List;

/* loaded from: classes37.dex */
public class ARunnableS46S0101000_41 implements Runnable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS46S0101000_41 aRunnableS46S0101000_41) {
        ((C157O) aRunnableS46S0101000_41.l0).LJII(aRunnableS46S0101000_41.i1);
    }

    public static final void run$1(ARunnableS46S0101000_41 aRunnableS46S0101000_41) {
        NoticeList noticeList = (NoticeList) aRunnableS46S0101000_41.l0;
        int i = aRunnableS46S0101000_41.i1;
        noticeList.setResponseFrom(1);
        List<NoticeCount> items = noticeList.getItems();
        if (items != null) {
            for (NoticeCount noticeCount : items) {
                if (noticeCount != null) {
                    noticeCount.setNoticeCountPullType(i);
                }
            }
        }
    }

    public ARunnableS46S0101000_41(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
