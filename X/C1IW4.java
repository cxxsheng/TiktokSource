package X;

import android.content.Context;
import com.bytedance.android.ec.host.api.download.IDownloadListener;
import com.bytedance.android.ec.host.api.download.IECDownloadAppService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.download.api.AdDownloadServiceProvider;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadService;
import com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1IW4, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IW4 implements IECDownloadAppService, JsDownloadListener {
    public IJsAppDownloadManager a;
    public IDownloadListener b;

    @Override // com.ss.android.ugc.aweme.ad.download.api.JsDownloadListener
    public final void sendJsMsg(String str, JSONObject jSONObject) {
        IDownloadListener iDownloadListener = this.b;
        if (iDownloadListener != null) {
            iDownloadListener.sendJsMsg(str, jSONObject);
        }
    }

    @Override // com.bytedance.android.ec.host.api.download.IECDownloadAppService
    public final void cancelDownloadApp(Context context, JSONObject param, IDownloadListener listener) {
        IJsAppDownloadManager iJsAppDownloadManagerCreateBridgeDownloadHandler;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a == null) {
            IAdDownloadService impl = AdDownloadServiceProvider.getIMPL();
            if (impl != null) {
                iJsAppDownloadManagerCreateBridgeDownloadHandler = impl.createBridgeDownloadHandler(context, this);
            } else {
                iJsAppDownloadManagerCreateBridgeDownloadHandler = null;
            }
            this.a = iJsAppDownloadManagerCreateBridgeDownloadHandler;
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.a;
        if (iJsAppDownloadManager != null) {
            try {
                iJsAppDownloadManager.cancelDownload(param);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.app5.ecd", "can1dowapp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.download.IECDownloadAppService
    public final void downloadApp(Context context, JSONObject param, IDownloadListener listener) {
        IJsAppDownloadManager iJsAppDownloadManagerCreateBridgeDownloadHandler;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
        if (this.a == null) {
            IAdDownloadService impl = AdDownloadServiceProvider.getIMPL();
            if (impl != null) {
                iJsAppDownloadManagerCreateBridgeDownloadHandler = impl.createBridgeDownloadHandler(context, this);
            } else {
                iJsAppDownloadManagerCreateBridgeDownloadHandler = null;
            }
            this.a = iJsAppDownloadManagerCreateBridgeDownloadHandler;
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.a;
        if (iJsAppDownloadManager != null) {
            try {
                iJsAppDownloadManager.download(context, param);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.app5.ecd", "dowapp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.download.IECDownloadAppService
    public final void subscribeApp(Context context, JSONObject param, IDownloadListener listener) {
        IJsAppDownloadManager iJsAppDownloadManagerCreateBridgeDownloadHandler;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
        if (this.a == null) {
            IAdDownloadService impl = AdDownloadServiceProvider.getIMPL();
            if (impl != null) {
                iJsAppDownloadManagerCreateBridgeDownloadHandler = impl.createBridgeDownloadHandler(context, this);
            } else {
                iJsAppDownloadManagerCreateBridgeDownloadHandler = null;
            }
            this.a = iJsAppDownloadManagerCreateBridgeDownloadHandler;
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.a;
        if (iJsAppDownloadManager != null) {
            try {
                iJsAppDownloadManager.subscribe(context, param);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.app5.ecd", "sub1app", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.download.IECDownloadAppService
    public final void unsubscribeApp(Context context, JSONObject param, IDownloadListener listener) {
        IJsAppDownloadManager iJsAppDownloadManagerCreateBridgeDownloadHandler;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
        if (this.a == null) {
            IAdDownloadService impl = AdDownloadServiceProvider.getIMPL();
            if (impl != null) {
                iJsAppDownloadManagerCreateBridgeDownloadHandler = impl.createBridgeDownloadHandler(context, this);
            } else {
                iJsAppDownloadManagerCreateBridgeDownloadHandler = null;
            }
            this.a = iJsAppDownloadManagerCreateBridgeDownloadHandler;
        }
        IJsAppDownloadManager iJsAppDownloadManager = this.a;
        if (iJsAppDownloadManager != null) {
            try {
                iJsAppDownloadManager.unSubscribe(param);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.app5.ecd", "uns2app", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
