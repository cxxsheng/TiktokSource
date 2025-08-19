package X;

import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.0KvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537270KvS implements WeakHandler.IHandler {
    public final WeakHandler a;
    public InterfaceC537280KvT b;
    public int c;
    public String d;
    public long e;

    public C537270KvS() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "ProfileCoverPresenter_<init>_mHandler");
        this.a = weakHandler;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        String message2;
        String str;
        String strValueOf;
        String message3;
        if (this.b != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.e);
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "cover");
            Object obj = message.obj;
            if (obj instanceof Exception) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
                int i = this.c;
                if (i < 4 && !(message.obj instanceof ApiServerException)) {
                    int i2 = i + 1;
                    this.c = i2;
                    Worker.postMain(new RunnableC537260KvR(this, this.d), (i2 << 1) * 1000);
                    return;
                }
                HashMap map = new HashMap();
                File file = new File(this.d);
                Exception exc = (Exception) message.obj;
                boolean z = exc instanceof ApiServerException;
                if (z) {
                    message2 = ((ApiServerException) exc).getErrorMsg();
                } else {
                    message2 = exc.getMessage();
                }
                map.put("error_desc", message2);
                String str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                if (z) {
                    str = ((ApiException) exc).getErrorCode() + "";
                } else {
                    str = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                map.put("error_code", str);
                map.put("file_path", this.d);
                map.put("is_file_exist", String.valueOf(file.exists()));
                if (file.exists()) {
                    strValueOf = String.valueOf(file.length());
                } else {
                    strValueOf = "0";
                }
                map.put("file_size", strValueOf);
                C537320KvX.LIZJ(4, map);
                EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
                if (z) {
                    message3 = ((ApiServerException) exc).getErrorMsg();
                } else {
                    message3 = exc.getMessage();
                }
                eventJsonBuilderNewBuilder.addValuePair("errorDesc", message3);
                if (z) {
                    str2 = ((ApiException) exc).getErrorCode() + "";
                }
                eventJsonBuilderNewBuilder.addValuePair("errorCode", str2);
                TerminalMonitor.monitorStatusRate("aweme_avartar_upload_error_rate", 1, eventJsonBuilderNewBuilder.build());
                CrashlyticsWrapper.logException((Throwable) message.obj);
                this.b.LJJIJLIJ((Exception) message.obj);
                eventMapBuilderNewBuilder.appendParam("is_success", Boolean.FALSE);
            } else if (obj instanceof AvatarUri) {
                this.b.LJJIIZI((AvatarUri) obj);
                TerminalMonitor.monitorStatusRate("aweme_avartar_upload_error_rate", 0, null);
                eventMapBuilderNewBuilder.appendParam("is_success", Boolean.TRUE);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_image_upload_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.presenter.ProfileCoverPresenter", "com.ss.android.ugc.aweme.profile.presenter.ProfileCoverPresenter", "handleMsg", "(Landroid/os/Message;)V", "0");
        }
    }
}
