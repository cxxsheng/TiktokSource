package Y;

import X.C1865690yXc;
import X.C1918950zvW;
import X.C21643019gH;
import X.C2247821Crh;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuideObserver;
import com.ss.android.ugc.aweme.im.feedguide.mob.MobTriggerMode;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.DynamicAreaInfoResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public class AContinuationS323S0200000_48 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS323S0200000_48 aContinuationS323S0200000_48, Task task) {
        IMLog iMLog = IMLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" persist renderFirstFrame ");
        sb.append(((Ref.BooleanRef) aContinuationS323S0200000_48.l0).element);
        C21643019gH.LIZIZ(iMLog, StringBuilderCache.release(sb));
        if (((Ref.BooleanRef) aContinuationS323S0200000_48.l0).element) {
            ((FeedImShareGuideObserver) aContinuationS323S0200000_48.l1).LIZJ.invoke("persist", MobTriggerMode.PERSIST);
            return null;
        }
        return null;
    }

    public static final Object then$1(AContinuationS323S0200000_48 aContinuationS323S0200000_48, Task task) {
        String strLIZJ;
        DmtTextView dmtTextView;
        C1918950zvW c1918950zvWLJJLJ;
        ViewGroup.LayoutParams layoutParams;
        if (task.isCompleted() && ((Boolean) task.getResult()).booleanValue()) {
            C2247821Crh c2247821Crh = (C2247821Crh) aContinuationS323S0200000_48.l0;
            c2247821Crh.LJIILIIL = true;
            DmtTextView dmtTextView2 = c2247821Crh.LJ;
            if (dmtTextView2 != null && (layoutParams = dmtTextView2.getLayoutParams()) != null && (layoutParams instanceof LinearLayout.LayoutParams)) {
                AhaUtil.Companion.getClass();
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(C1865690yXc.LIZ(2.0f), 0, C1865690yXc.LIZ(2.0f), 0);
            }
            View view = c2247821Crh.LJIIJJI;
            if (view != null) {
                view.setVisibility(0);
            }
            C2247821Crh c2247821Crh2 = (C2247821Crh) aContinuationS323S0200000_48.l0;
            DynamicAreaInfoResponse dynamicAreaInfoResponse = (DynamicAreaInfoResponse) aContinuationS323S0200000_48.l1;
            if (dynamicAreaInfoResponse != null && (c1918950zvWLJJLJ = dynamicAreaInfoResponse.LJJLJ()) != null) {
                strLIZJ = c1918950zvWLJJLJ.LIZJ();
            } else {
                strLIZJ = null;
            }
            c2247821Crh2.getClass();
            if (!TextUtils.isEmpty(strLIZJ) && (dmtTextView = c2247821Crh2.LJ) != null) {
                dmtTextView.setText(strLIZJ);
            }
        } else {
            if (task.isFaulted()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("the error is ");
                sb.append(task.getError());
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }
            C2247821Crh c2247821Crh3 = (C2247821Crh) aContinuationS323S0200000_48.l0;
            c2247821Crh3.LJIILIIL = false;
            c2247821Crh3.LJIJ();
        }
        ((C2247821Crh) aContinuationS323S0200000_48.l0).LJIILLIIL();
        return Unit.INSTANCE;
    }

    public AContinuationS323S0200000_48(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
