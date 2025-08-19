package Y;

import X.C14RR;
import X.C20334314ag;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS315S0300000_41;

/* loaded from: classes37.dex */
public class ARunnableS91S0300000_41 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void run$0(ARunnableS91S0300000_41 aRunnableS91S0300000_41) {
        ALambdaS315S0300000_41.m3128lambda$semisugar$invoke$lambda0$0$0((DBServiceImplV4) aRunnableS91S0300000_41.l0, (ArrayList) aRunnableS91S0300000_41.l1, (C20334314ag) aRunnableS91S0300000_41.l2);
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException {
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

    public static final void run$2(ARunnableS91S0300000_41 aRunnableS91S0300000_41) throws IllegalAccessException, IllegalArgumentException {
        try {
            ((Field) aRunnableS91S0300000_41.l0).set(aRunnableS91S0300000_41.l1, aRunnableS91S0300000_41.l2);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gc.inp2", "repinmai", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            C14RR.LIZ = -1;
        }
        if (C14RR.LIZ != -1) {
            C14RR.LIZ = 0;
        }
    }

    public static final void run$1(ARunnableS91S0300000_41 aRunnableS91S0300000_41) {
        RedPointManager redPointManager = (RedPointManager) aRunnableS91S0300000_41.l0;
        NoticeList noticeList = (NoticeList) aRunnableS91S0300000_41.l1;
        NoticeCount noticeCount = (NoticeCount) aRunnableS91S0300000_41.l2;
        redPointManager.getClass();
        if (noticeList.getResponseFrom() == 1) {
            int group = noticeCount.getGroup();
            if (group != 40 && group != 41) {
                if (noticeCount.getGroup() == 53) {
                    PlatformAbility.LIZIZ.getFollowFeed().LJIILLIIL(noticeCount.getCount());
                    return;
                }
                return;
            }
            PlatformAbility.LIZIZ.getFollowFeed().LJIJI(noticeCount.getCount());
        }
    }

    public ARunnableS91S0300000_41(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
