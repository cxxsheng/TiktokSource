package Y;

import X.C1754050vdY;
import X.C20460614v3;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.model.RebootMiscModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor;
import io.reactivex.functions.Function;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class AFunctionS239S0000000_41 implements Function {
    public final int $t;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS239S0000000_41(int i) {
        this.$t = i;
    }

    public AFunctionS239S0000000_41(boolean z, int i) {
        this.$t = i;
    }

    public static final Object apply$1(AFunctionS239S0000000_41 aFunctionS239S0000000_41, Object noticeList) {
        try {
            NoticeSessionProcessor noticeSessionProcessor = C20460614v3.a;
            Intrinsics.checkNotNullParameter(noticeList, "noticeList");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.uti.not49", "lam15mulnotdat3", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (C20460614v3.a == null) {
            return noticeList;
        }
        return noticeList;
    }

    public static final Object apply$0(AFunctionS239S0000000_41 aFunctionS239S0000000_41, Object obj) {
        RebootMiscModel rebootMiscModel = (RebootMiscModel) obj;
        if (rebootMiscModel != null) {
            if (rebootMiscModel.isActiveX() && !C1754050vdY.LJ().LIZ.getBoolean("user_x_active", false)) {
                C1754050vdY.LJ().LIZ.storeBoolean("user_x_active", true);
            }
            Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
            rebootMiscModel.getRecHelloTime().longValue();
        }
        return rebootMiscModel;
    }
}
