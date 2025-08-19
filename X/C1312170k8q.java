package X;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.provider.Settings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312170k8q extends ContentObserver {
    public Integer LIZ;
    public final ContentResolver LIZIZ;
    public AsyncContext _async_context;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1312170k8q(TransmitHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZIZ = UiExtKt.LJI().getContentResolver();
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            super.onChange(z);
            try {
                this.LIZ = Integer.valueOf(Settings.System.getInt(this.LIZIZ, "accelerometer_rotation"));
            } catch (Settings.SettingNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ba.ut.dev17", "com_ss_android_ugc_aweme_teen_base_utils_DeviceRotationSettingObserver_fork_by_transmit_onChange", "android/provider/Settings$SettingNotFoundException", ProfileManager.VERSION);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }
}
