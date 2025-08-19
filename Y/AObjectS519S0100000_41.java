package Y;

import X.AbstractC1861480yQp;
import X.C20446214sj;
import X.C20460614v3;
import android.os.Message;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.message.redPoint.RedPointManager;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class AObjectS519S0100000_41 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS519S0100000_41 aObjectS519S0100000_41) {
        return ((Message) aObjectS519S0100000_41.l0).obj;
    }

    public static final Object invoke$1(AObjectS519S0100000_41 aObjectS519S0100000_41) {
        C20460614v3.LJII((AbstractC1861480yQp) aObjectS519S0100000_41.l0);
        return null;
    }

    public static final Object invoke$2(AObjectS519S0100000_41 aObjectS519S0100000_41) {
        C20460614v3.LJII((AbstractC1861480yQp) aObjectS519S0100000_41.l0);
        return null;
    }

    public static final Object invoke$3(AObjectS519S0100000_41 aObjectS519S0100000_41) {
        ((RedPointManager) aObjectS519S0100000_41.l0).l.LJI();
        C20460614v3.LJFF();
        return null;
    }

    public static final Object invoke$4(AObjectS519S0100000_41 aObjectS519S0100000_41) {
        C20460614v3.LJII((AbstractC1861480yQp) aObjectS519S0100000_41.l0);
        return null;
    }

    public static final Object invoke$5(AObjectS519S0100000_41 aObjectS519S0100000_41) {
        C20446214sj c20446214sj = (C20446214sj) aObjectS519S0100000_41.l0;
        c20446214sj.getClass();
        ImTask.postWorkHandlerDelay(new ARunnableS377S0100000_41(c20446214sj, 11), TimeUnit.SECONDS.toMillis(60L));
        return null;
    }

    public AObjectS519S0100000_41(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
