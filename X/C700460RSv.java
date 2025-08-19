package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RSv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700460RSv implements IFetchEffectChannelListener {
    public final /* synthetic */ C0RT1 LIZ;

    public C700460RSv(C0RT1 c0rt1) {
        this.LIZ = c0rt1;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
    public final void onFail(ExceptionResult exceptionResult) {
        Exception exception;
        MutableLiveData<LiveDataWrapper<EffectChannelResponse>> mutableLiveData = this.LIZ.LIZ;
        if (mutableLiveData != null) {
            if (exceptionResult != null) {
                exception = exceptionResult.getException();
            } else {
                exception = null;
            }
            mutableLiveData.setValue(LiveDataWrapper.LIZIZ(exception));
        }
        ToolsLogUtil.d(C423330Gc4.LIZIZ, "duetLayout", "network data obtain fail");
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(EffectChannelResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        MutableLiveData<LiveDataWrapper<EffectChannelResponse>> mutableLiveData = this.LIZ.LIZ;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(LiveDataWrapper.LJ(response));
        }
        if (this.LIZ.LIZ != null) {
            ToolsLogUtil.d(C423330Gc4.LIZIZ, "duetLayout", "use network data");
        }
    }
}
