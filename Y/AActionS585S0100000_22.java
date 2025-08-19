package Y;

import X.C0ZSP;
import X.C0ZSR;
import X.C0ZW0;
import X.C926040a63;
import X.C956040asR;
import X.C956670atS;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import X.InterfaceC905110ZVy;
import X.InterfaceC956240asl;
import com.bytedance.android.livesdk.feedback.light.context.LightFeedbackContext;
import com.ss.android.ugc.aweme.feed.viewmodel.FeedLiveTreasureViewModel;
import com.ss.android.ugc.aweme.feed.widget.PreviewReplaceViewModel;
import io.reactivex.functions.Action;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes16.dex */
public class AActionS585S0100000_22 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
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
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
        }
    }

    public static final void run$1(AActionS585S0100000_22 aActionS585S0100000_22) {
        ((C956670atS) aActionS585S0100000_22.l0).LIZIZ = false;
    }

    public static final void run$2(AActionS585S0100000_22 aActionS585S0100000_22) {
        ((BehaviorSubject) aActionS585S0100000_22.l0).onComplete();
    }

    public static final void run$7(AActionS585S0100000_22 aActionS585S0100000_22) {
        ((FeedLiveTreasureViewModel) aActionS585S0100000_22.l0).b.dispose();
    }

    public static final void run$8(AActionS585S0100000_22 aActionS585S0100000_22) {
        ((PreviewReplaceViewModel) aActionS585S0100000_22.l0).b.dispose();
    }

    public static final void run$0(AActionS585S0100000_22 aActionS585S0100000_22) {
        Iterator<InterfaceC956240asl> it = ((C956040asR) aActionS585S0100000_22.l0).LJI.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
    }

    public static final void run$3(AActionS585S0100000_22 aActionS585S0100000_22) {
        ((ConcurrentHashMap) ((C0ZSP) aActionS585S0100000_22.l0).b).clear();
        ((C0ZSP) aActionS585S0100000_22.l0).c.dispose();
    }

    public static final void run$4(AActionS585S0100000_22 aActionS585S0100000_22) {
        ((ConcurrentHashMap) ((C0ZSR) aActionS585S0100000_22.l0).b).clear();
        ((C0ZSR) aActionS585S0100000_22.l0).c.dispose();
    }

    public static final void run$6(AActionS585S0100000_22 aActionS585S0100000_22) {
        ((C926040a63) aActionS585S0100000_22.l0).b.dispose();
        ((C926040a63) aActionS585S0100000_22.l0).c.clear();
    }

    public static final void run$5(AActionS585S0100000_22 aActionS585S0100000_22) {
        InterfaceC905110ZVy value;
        C0ZW0 value2;
        LightFeedbackContext lightFeedbackContext = (LightFeedbackContext) aActionS585S0100000_22.l0;
        lightFeedbackContext.q = false;
        lightFeedbackContext.f6446t = null;
        lightFeedbackContext.r.dispose();
        InterfaceC1702306eo<C0ZW0> interfaceC1702306eo = ((LightFeedbackContext) aActionS585S0100000_22.l0).s;
        if (interfaceC1702306eo != null && (value2 = interfaceC1702306eo.getValue()) != null) {
            value2.release();
        }
        InterfaceC1162704Zy<InterfaceC905110ZVy> interfaceC1162704ZyZk1 = ((LightFeedbackContext) aActionS585S0100000_22.l0).Zk1();
        if (interfaceC1162704ZyZk1 != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
            value.cancel();
        }
    }

    public AActionS585S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
