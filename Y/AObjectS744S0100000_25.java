package Y;

import X.C1105510elW;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.ss.android.ugc.aweme.contact.ui.ContactFollowTaskView;
import com.ss.android.ugc.aweme.contact.ui.ContactsActivity;
import com.ss.android.ugc.aweme.task.core.impl.TaskServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function2;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public class AObjectS744S0100000_25 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS744S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(final AObjectS744S0100000_25 aObjectS744S0100000_25, Object obj, Object obj2) {
        final C1105510elW c1105510elW = (C1105510elW) obj2;
        if (((Boolean) obj).booleanValue() && c1105510elW != null) {
            TimonTransmit.android_app_Activity_runOnUiThread((ContactsActivity) aObjectS744S0100000_25.l0, new Runnable() { // from class: X.0enX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ContactFollowTaskView contactFollowTaskView = ((ContactsActivity) this.b.l0).r;
                    C1105510elW c1105510elW2 = c1105510elW;
                    int i = c1105510elW2.LJFF;
                    int i2 = c1105510elW2.LJI;
                    contactFollowTaskView.E1(i, i2);
                    if (i == i2) {
                        contactFollowTaskView.setVisibility(8);
                        TaskServiceImpl.LJJII().LJIIJ("mole_address_book_follow", null);
                    }
                    ((ContactsActivity) this.b.l0).p = c1105510elW;
                }
            });
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS744S0100000_25 aObjectS744S0100000_25, Object obj, Object obj2) {
        SceneStrategyData sceneStrategyData = (SceneStrategyData) obj2;
        if (sceneStrategyData != null && sceneStrategyData.LIZ() != null && sceneStrategyData.LIZ().LIZIZ() != null) {
            ((Function2) aObjectS744S0100000_25.l0).invoke(obj, sceneStrategyData.LIZ().LIZIZ().LIZLLL());
            return null;
        }
        ((Function2) aObjectS744S0100000_25.l0).invoke(obj, null);
        return null;
    }
}
