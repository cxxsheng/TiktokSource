package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IJ1, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJ1 {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ long LIZIZ;

    public final void LIZ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DirectCleanState$3_onCleanComplete");
        transmitHandler.post(new Runnable() { // from class: X.07py
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f111c4c).show();
            }
        });
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "3d_touch");
        eventMapBuilderNewBuilder.appendParam("storage_available_external_size", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("app_storage_size_baseline", C20649115kM.LIZ() / 50);
        eventMapBuilderNewBuilder.appendParam("app_storage_size", this.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("app_storage_size_finish", DeviceInfo.LJFF(AppContextManager.INSTANCE.getApplicationContext()) / 52428800);
        eventMapBuilderNewBuilder.appendParam("baseline_time", C20649115kM.LIZIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("clean_app", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.DirectCleanState", "com.ss.android.ugc.aweme.feed.utils.DirectCleanState$3", "onCleanComplete", "(ZD)V", "0");
    }

    public C0IJ1(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
