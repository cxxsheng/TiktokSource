package Y;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.ImInnerPush;
import com.ss.android.ugc.aweme.im.ImOuterPush;
import com.ss.android.ugc.aweme.im.OuterPush;
import com.ss.android.ugc.aweme.im.PushType;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class ACallableS1S2101000_19 implements Callable {
    public final int $t;
    public int i3;
    public Object l2;
    public String s0;
    public String s1;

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

    public static final Object call$0(ACallableS1S2101000_19 aCallableS1S2101000_19) {
        String str;
        String str2;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("error_info", aCallableS1S2101000_19.i3);
        String str3 = aCallableS1S2101000_19.s0;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilder.appendParam("from_account", str3);
        String str5 = aCallableS1S2101000_19.s1;
        if (str5 != null) {
            str4 = str5;
        }
        eventMapBuilder.appendParam("to_account", str4);
        PushType pushType = (PushType) aCallableS1S2101000_19.l2;
        if (pushType != null) {
            if (!Intrinsics.areEqual(pushType, ImOuterPush.INSTANCE) && !Intrinsics.areEqual(pushType, ImInnerPush.INSTANCE)) {
                str = "interaction";
            } else {
                str = "message";
            }
            eventMapBuilder.appendParam("push_type", str);
            if (pushType instanceof OuterPush) {
                str2 = "multi_account_push";
            } else {
                str2 = "multi_account_inner_push";
            }
            eventMapBuilder.appendParam("enter_from", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_account_switch_fail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager", "com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager$logPushSwitchAccountFail$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS1S2101000_19 aCallableS1S2101000_19) {
        String str;
        String str2;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("account_cnt", aCallableS1S2101000_19.i3);
        eventMapBuilder.appendParam("from_account", aCallableS1S2101000_19.s0);
        eventMapBuilder.appendParam("to_account", aCallableS1S2101000_19.s1);
        eventMapBuilder.appendParam("from_account_platform", AccountProxyService.loginService().LJJJJ(aCallableS1S2101000_19.s0));
        eventMapBuilder.appendParam("to_account_platform", AccountProxyService.loginService().LJJJJ(aCallableS1S2101000_19.s1));
        if (!Intrinsics.areEqual((PushType) aCallableS1S2101000_19.l2, ImOuterPush.INSTANCE) && !Intrinsics.areEqual((PushType) aCallableS1S2101000_19.l2, ImInnerPush.INSTANCE)) {
            str = "interaction";
        } else {
            str = "message";
        }
        eventMapBuilder.appendParam("push_type", str);
        if (((PushType) aCallableS1S2101000_19.l2) instanceof OuterPush) {
            str2 = "multi_account_push";
        } else {
            str2 = "multi_account_inner_push";
        }
        eventMapBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_account_switch", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager", "com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager$mobSwitchAccount$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public ACallableS1S2101000_19(int i, PushType pushType, String str, String str2, int i2) {
        this.$t = i2;
        this.i3 = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = pushType;
    }
}
