package X;

import Y.ACallableS399S0100000_12;
import bolts.Task;
import com.google.common.util.concurrent.FutureCallback;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.setting.ui.ChatControlSettingActivity;

/* renamed from: X.0LM3, reason: invalid class name */
/* loaded from: classes5.dex */
public class C0LM3 implements FutureCallback<BaseResponse> {
    public final /* synthetic */ ChatControlSettingActivity LIZ;

    @Override // com.google.common.util.concurrent.FutureCallback
    public final /* bridge */ /* synthetic */ void onSuccess(BaseResponse baseResponse) {
    }

    public C0LM3(ChatControlSettingActivity chatControlSettingActivity) {
        this.LIZ = chatControlSettingActivity;
    }

    @Override // com.google.common.util.concurrent.FutureCallback
    public final void onFailure(Throwable th) {
        Task.call(new ACallableS399S0100000_12(this, 36), Task.UI_THREAD_EXECUTOR);
    }
}
