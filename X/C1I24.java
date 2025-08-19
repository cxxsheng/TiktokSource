package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ezpermission.core.result.ResultWrapper;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: X.1I24, reason: invalid class name */
/* loaded from: classes49.dex */
public interface C1I24 {
    Activity getActivity();

    Context getContext();

    C2380871I1y getPermissionRequest();

    C1I26 getPermissionState();

    ResultWrapper getResultWrapper();

    boolean getSkip();

    boolean isRetryFromExplainAfter();

    Object retryFromExplainAfter(Continuation<? super Unit> continuation);

    void setPermissionState(C1I26 c1i26);

    void setResultWrapper(ResultWrapper resultWrapper);

    void setSkip(boolean z);
}
