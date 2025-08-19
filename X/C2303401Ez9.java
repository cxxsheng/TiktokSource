package X;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.depend.OnSettingUpdateCallback;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1Ez9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303401Ez9 implements OnSettingUpdateCallback {
    public final /* synthetic */ Function0 LIZ;

    @Override // com.bytedance.android.btm.api.depend.OnSettingUpdateCallback
    public final void callback() {
        BtmSDK.INSTANCE.getThreadExecutor().submitCPUTask(new Runnable() { // from class: X.1EzA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Setting.LIZ();
                Function0 function0 = this.a.LIZ;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }, true);
    }

    public C2303401Ez9(Function0 function0) {
        this.LIZ = function0;
    }
}
