package Y;

import X.AbstractC21633419ej;
import X.C1653190t0s;
import X.C20192613sv;
import X.C2208721BPv;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import bolts.Task;
import com.ss.android.ugc.aweme.follow.tetris.component.MAFollowFeedComponent;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideObserver;
import com.ss.android.ugc.aweme.im.feedguide.util.PlayEvent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public class AObserverS403S0200000_48 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObserverS403S0200000_48 aObserverS403S0200000_48, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (((FeedImShareGuideObserver) aObserverS403S0200000_48.l0).LIZ(PlayEvent.PERSIST)) {
            long jLIZIZ = C1653190t0s.LIZIZ.LIZIZ();
            if (jLIZIZ > 0) {
                Task.delay(jLIZIZ).continueWith(new AContinuationS323S0200000_48((FeedImShareGuideObserver) aObserverS403S0200000_48.l0, (Ref.BooleanRef) aObserverS403S0200000_48.l1, 0), Task.UI_THREAD_EXECUTOR);
            }
        }
    }

    public static final void onChanged$0(AObserverS403S0200000_48 aObserverS403S0200000_48, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (TextUtils.isEmpty(((MAFollowFeedComponent) aObserverS403S0200000_48.l0).d)) {
            MAFollowFeedComponent mAFollowFeedComponent = (MAFollowFeedComponent) aObserverS403S0200000_48.l0;
            String strLIZJ = C2208721BPv.LIZJ(((AbstractC21633419ej) mAFollowFeedComponent.c.getValue()).il1(iIntValue));
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getPreviousPage(...)");
            mAFollowFeedComponent.d = strLIZJ;
        }
        C20192613sv c20192613sv = (C20192613sv) aObserverS403S0200000_48.l1;
        String value = ((MAFollowFeedComponent) aObserverS403S0200000_48.l0).d;
        c20192613sv.getClass();
        Intrinsics.checkNotNullParameter(value, "value");
        c20192613sv.a = value;
        MAFollowFeedComponent mAFollowFeedComponent2 = (MAFollowFeedComponent) aObserverS403S0200000_48.l0;
        String strLIZJ2 = C2208721BPv.LIZJ(((AbstractC21633419ej) mAFollowFeedComponent2.c.getValue()).il1(iIntValue));
        Intrinsics.checkNotNullExpressionValue(strLIZJ2, "getPreviousPage(...)");
        mAFollowFeedComponent2.d = strLIZJ2;
        C20192613sv c20192613sv2 = (C20192613sv) aObserverS403S0200000_48.l1;
        String value2 = ((MAFollowFeedComponent) aObserverS403S0200000_48.l0).d;
        c20192613sv2.getClass();
        Intrinsics.checkNotNullParameter(value2, "value");
        c20192613sv2.b = value2;
    }

    public AObserverS403S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
