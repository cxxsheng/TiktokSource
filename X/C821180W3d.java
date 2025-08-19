package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;

/* renamed from: X.0W3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C821180W3d extends C2244551CmQ<C821300W3p, InterfaceC821190W3e> {
    public final ArrayList<Long> a = new ArrayList<>(1);

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC821190W3e) k).LC();
        }
        if (this.a.size() > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.a.remove(0).longValue());
            eventMapBuilderNewBuilder.appendParam("is_success", ProfileManager.VERSION);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("address_list_load_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.presenter.UploadContactsPresenter", "com.ss.android.ugc.aweme.contact.presenter.UploadContactsPresenter", "onSuccess", "()V", "0");
        }
        C19343610fH.LIZIZ.getMonitorService().LIZIZ(1, 2, null);
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("action", "response return");
        eventJsonBuilderNewBuilder.addValuePair(Scene.SCENE_SERVICE, "address_book_list");
        eventJsonBuilderNewBuilder.addValuePair("response", "success to upload");
        ALog.i("contact_list_upload", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
    }

    @Override // X.C2244551CmQ
    public final boolean sendRequest(Object... objArr) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("action", "start to upload");
        eventJsonBuilderNewBuilder.addValuePair(Scene.SCENE_SERVICE, "address_book_list");
        ALog.i("contact_list_upload", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
        return super.sendRequest(objArr);
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        int errorCode;
        K k = this.mView;
        if (k != 0) {
            ((InterfaceC821190W3e) k).t0();
        }
        if (this.a.size() > 0) {
            if (exc instanceof ApiServerException) {
                errorCode = ((ApiException) exc).getErrorCode();
            } else {
                errorCode = 0;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.a.remove(0).longValue());
            eventMapBuilderNewBuilder.appendParam("is_success", "0");
            eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, errorCode);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("address_list_load_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.contact.presenter.UploadContactsPresenter", "com.ss.android.ugc.aweme.contact.presenter.UploadContactsPresenter", "onFailed", "(Ljava/lang/Exception;)V", "0");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail to upload. message: ");
        sb.append(exc.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        C19343610fH.LIZIZ.getMonitorService().LIZIZ(2, 2, strRelease);
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("action", "response return");
        eventJsonBuilderNewBuilder.addValuePair(Scene.SCENE_SERVICE, "address_book_list");
        eventJsonBuilderNewBuilder.addValuePair("response", strRelease);
        ALog.e("contact_list_upload", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(eventJsonBuilderNewBuilder.build()));
    }
}
