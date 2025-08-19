package Y;

import X.C20849516ba;
import X.C2217751BkI;
import X.C2218291BlA;
import X.C2222151BrO;
import X.C2227381Bzp;
import X.RunnableC2217791BkM;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressChooseDialog;
import com.ss.android.ugc.aweme.miniapp_impl.address.CityListResponse;
import com.ss.android.ugc.aweme.search.model.TranscodingResponse;
import java.util.ArrayList;

/* loaded from: classes43.dex */
public class AContinuationS691S0100000_47 implements Continuation {
    public final int $t;
    public Object l0;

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

    public AContinuationS691S0100000_47(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$1(AContinuationS691S0100000_47 aContinuationS691S0100000_47, Task task) {
        ((C2222151BrO) aContinuationS691S0100000_47.l0).LJ();
        return null;
    }

    public static final Object then$3(AContinuationS691S0100000_47 aContinuationS691S0100000_47, Task task) {
        C20849516ba c20849516ba = ((C2227381Bzp) aContinuationS691S0100000_47.l0).b;
        AddressChooseDialog addressChooseDialog = c20849516ba.h;
        if (addressChooseDialog != null) {
            addressChooseDialog.updateCities(c20849516ba.getActivity(), (ArrayList) ((CityListResponse) task.getResult()).LJJLIIIJLJLI());
            return null;
        }
        return null;
    }

    public static final Object then$2(AContinuationS691S0100000_47 aContinuationS691S0100000_47, Task task) {
        C20849516ba c20849516ba = ((C2227381Bzp) aContinuationS691S0100000_47.l0).b;
        c20849516ba.h.updateCities(c20849516ba.getActivity(), (ArrayList) ((CityListResponse) task.getResult()).LJJLIIIJLJLI());
        C20849516ba c20849516ba2 = ((C2227381Bzp) aContinuationS691S0100000_47.l0).b;
        c20849516ba2.h.setAddress(c20849516ba2.e, c20849516ba2.f, c20849516ba2.g);
        return null;
    }

    public static final Object then$0(AContinuationS691S0100000_47 aContinuationS691S0100000_47, Task task) {
        Object result;
        TranscodingResponse transcodingResponse;
        C2218291BlA c2218291BlA = C2218291BlA.LIZ;
        String str = ((RunnableC2217791BkM) aContinuationS691S0100000_47.l0).a;
        c2218291BlA.getClass();
        C2218291BlA.LJJ(1, str, "network_request", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request WebTranscode response: ");
        if (task != null) {
            result = task.getResult();
        } else {
            result = null;
        }
        sb.append(result);
        ALog.d("NovelPreTranscodeHelper", StringBuilderCache.release(sb));
        if (task.isCompleted() && (transcodingResponse = (TranscodingResponse) task.getResult()) != null && transcodingResponse.getCode() == 1000) {
            ((RunnableC2217791BkM) aContinuationS691S0100000_47.l0).g = task;
        } else {
            TranscodingResponse transcodingResponse2 = (TranscodingResponse) task.getResult();
            if (transcodingResponse2 != null && transcodingResponse2.getCode() == 1000) {
                C2217751BkI.LIZ(null);
                C2218291BlA.LJIJJ(1, 3, ((RunnableC2217791BkM) aContinuationS691S0100000_47.l0).a, "小说/普通站点transcoding接口请求失败，转码失败");
            } else {
                C2217751BkI.LIZ(null);
                C2218291BlA.LJIJJ(1, 5, ((RunnableC2217791BkM) aContinuationS691S0100000_47.l0).a, "命中黑名单，转码失败");
            }
        }
        ((RunnableC2217791BkM) aContinuationS691S0100000_47.l0).d.countDown();
        return task;
    }
}
