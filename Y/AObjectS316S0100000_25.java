package Y;

import X.C1103180ehl;
import X.C1105510elW;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public class AObjectS316S0100000_25 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            default:
                return null;
        }
    }

    public AObjectS316S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS316S0100000_25 aObjectS316S0100000_25, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(101, new ARunnableS361S0100000_25((Map) aObjectS316S0100000_25.l0, 0));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$1(final AObjectS316S0100000_25 aObjectS316S0100000_25, Object obj) {
        final C1105510elW c1105510elW = (C1105510elW) obj;
        if (c1105510elW != null) {
            ContactsActivity contactsActivity = (ContactsActivity) aObjectS316S0100000_25.l0;
            contactsActivity.p = c1105510elW;
            TimonTransmit.android_app_Activity_runOnUiThread(contactsActivity, new Runnable() { // from class: X.0enY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ContactsActivity contactsActivity2 = (ContactsActivity) this.b.l0;
                    contactsActivity2.r.D1(c1105510elW);
                }
            });
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS316S0100000_25 aObjectS316S0100000_25, Object obj) {
        ITask iTask = (ITask) obj;
        if (iTask != null) {
            C1103180ehl c1103180ehl = (C1103180ehl) aObjectS316S0100000_25.l0;
            c1103180ehl.getClass();
            ALog.i("AllowanceVideoPlayerManager", "startTask successful");
            c1103180ehl.LIZLLL = iTask;
        }
        ((C1103180ehl) aObjectS316S0100000_25.l0).LJFF = false;
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS316S0100000_25 aObjectS316S0100000_25, Object obj) {
        UserProfileActivity userProfileActivity = (UserProfileActivity) aObjectS316S0100000_25.l0;
        CallScope callScope = (CallScope) obj;
        userProfileActivity.getClass();
        callScope.on(2, new ARunnableS361S0100000_25(userProfileActivity, 17));
        callScope.on(3, new ARunnableS361S0100000_25(userProfileActivity, 18));
        return callScope.onDefault(new ARunnableS154S0000000_25(3));
    }
}
