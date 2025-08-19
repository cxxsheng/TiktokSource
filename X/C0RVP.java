package X;

import android.os.Bundle;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;

/* renamed from: X.0RVP, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RVP {
    void onDownloading(Effect effect, Bundle bundle);

    void onFailed(Effect effect, ExceptionResult exceptionResult, Bundle bundle);

    void onProgress(Effect effect, int i, Bundle bundle);

    void onSuccess(Effect effect, Bundle bundle);
}
