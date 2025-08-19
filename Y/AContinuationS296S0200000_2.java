package Y;

import X.C106W;
import X.C1433305cW;
import X.C1506205oH;
import X.C580650MjE;
import X.C849740XEz;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.fragment.DownloadingFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AContinuationS296S0200000_2 implements Continuation {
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
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            default:
                return null;
        }
    }

    public static final Object then$2(AContinuationS296S0200000_2 aContinuationS296S0200000_2, Task task) {
        Intrinsics.checkNotNull(task);
        ((Function1) aContinuationS296S0200000_2.l0).invoke(((C580650MjE) aContinuationS296S0200000_2.l1).LIZ);
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS296S0200000_2 aContinuationS296S0200000_2, Task task) {
        Function2 function2 = (Function2) aContinuationS296S0200000_2.l0;
        List<C1433305cW> list = ((C580650MjE) aContinuationS296S0200000_2.l1).LIZ;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        function2.invoke(list, result);
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS296S0200000_2 aContinuationS296S0200000_2, Task task) {
        DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
        Object result = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        downLoadUtils.getClass();
        long jLJIIJJI = DownLoadUtils.LJIIJJI((List) result);
        Context context = (Context) aContinuationS296S0200000_2.l0;
        Object result2 = task.getResult();
        Intrinsics.checkNotNullExpressionValue(result2, "getResult(...)");
        DownLoadUtils.LJIIJ(downLoadUtils, context, (List) result2, jLJIIJJI, new ALambdaS527S0200000_2((DownloadingFragment) aContinuationS296S0200000_2.l1, (DownloadingFragment) task, (Task<List<Aweme>>) 35));
        return Unit.INSTANCE;
    }

    public static final Object then$0(AContinuationS296S0200000_2 aContinuationS296S0200000_2, Task task) {
        List<?> list;
        if (((BaseResponse) task.getResult()).status_code == 0) {
            C849740XEz c849740XEz = ((C1506205oH) aContinuationS296S0200000_2.l0).g;
            if (c849740XEz != null && (list = c849740XEz.a) != null) {
                list.clear();
            }
            C849740XEz c849740XEz2 = ((C1506205oH) aContinuationS296S0200000_2.l0).g;
            if (c849740XEz2 != null) {
                c849740XEz2.notifyDataSetChanged();
            }
            C106W c106w = (C106W) aContinuationS296S0200000_2.l1;
            if (c106w != null) {
                c106w.g0();
            }
            ((C1506205oH) aContinuationS296S0200000_2.l0).uV(false);
            FragmentActivity activity = ((C1506205oH) aContinuationS296S0200000_2.l0).getActivity();
            if (activity != null) {
                activity.onBackPressed();
            }
        }
        return Unit.INSTANCE;
    }

    public AContinuationS296S0200000_2(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
