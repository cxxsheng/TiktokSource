package Y;

import X.C1114704Hm;
import X.C1116204Ib;
import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleTopicDialog;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopic;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AObjectS461S0200000_2 implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public AObjectS461S0200000_2(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final Object invoke$1(AObjectS461S0200000_2 aObjectS461S0200000_2, Object obj, Object obj2) {
        C1114704Hm c1114704Hm = (C1114704Hm) aObjectS461S0200000_2.l0;
        final C1116204Ib c1116204Ib = (C1116204Ib) aObjectS461S0200000_2.l1;
        final Function0 function0 = (Function0) obj;
        final Function0 function02 = (Function0) obj2;
        c1114704Hm.getClass();
        c1116204Ib.LJIILLIIL.post(new Runnable() { // from class: X.04JN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1116204Ib c1116204Ib2 = c1116204Ib;
                Activity activity = c1116204Ib2.LJIIIZ;
                if (activity != null) {
                    if (c1116204Ib2.LJIL) {
                        if (ServiceManager.getService(IHostBusiness.class) != null) {
                            ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).forceStopLiveMixRoom();
                        }
                    } else {
                        activity.finish();
                    }
                    Function0 function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                        return;
                    }
                    return;
                }
                Function0 function04 = function02;
                if (function04 == null) {
                    return;
                }
                function04.invoke();
            }
        });
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object invoke$0(AObjectS461S0200000_2 aObjectS461S0200000_2, Object obj, Object obj2) {
        List list;
        AIDoubleTopic p1 = (AIDoubleTopic) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(p1, "p1");
        BaseAdapter baseAdapter = (BaseAdapter) ((RecyclerView) aObjectS461S0200000_2.l0).getAdapter();
        if (baseAdapter != null) {
            list = baseAdapter.mItems;
        } else {
            list = null;
        }
        p1.setSelected(zBooleanValue);
        ((AIDoubleTopicDialog) aObjectS461S0200000_2.l1).updateBtnState(list);
        return Boolean.TRUE;
    }
}
