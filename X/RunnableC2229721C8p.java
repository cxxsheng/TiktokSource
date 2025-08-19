package X;

import android.content.Context;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.InputStream;
import java.util.LinkedHashMap;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1C8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class RunnableC2229721C8p implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ AbsTemplateProvider.Callback b;
    public final /* synthetic */ String c;

    public RunnableC2229721C8p(C2229731C8q c2229731C8q, Context context, AbsTemplateProvider.Callback callback, String str) {
        this.a = context;
        this.b = callback;
        this.c = str;
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.Throwable] */
    @Override // java.lang.Runnable
    public final void run() {
        final byte[] bytes;
        if (this.a != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = null;
            try {
                BdpResponse bdpResponse = ((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).get(this.a, this.c, new LinkedHashMap(), BdpRequest.FromSource.empty, null);
                if (bdpResponse != null) {
                    InputStream body = bdpResponse.getBody();
                    if (body != null && (bytes = ByteStreamsKt.readBytes(body)) != null) {
                        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.1C8u
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AbsTemplateProvider.Callback callback = this.a.b;
                                if (callback != null) {
                                    callback.onSuccess(bytes);
                                }
                            }
                        });
                        return;
                    } else {
                        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.1C8v
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AbsTemplateProvider.Callback callback = this.a.b;
                                if (callback != null) {
                                    callback.onFailed("byteArray is null");
                                }
                            }
                        });
                        return;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ap.one1.ini.ly.OneCardLynxInitConfigServiceImpl$DefaultLynxTemplateProvider$loadTemplate$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                objectRef.element = th;
            }
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: X.1C8s
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    String message;
                    AbsTemplateProvider.Callback callback = this.a.b;
                    if (callback != null) {
                        Throwable th2 = (Throwable) objectRef.element;
                        if (th2 == null || (message = th2.getMessage()) == null) {
                            message = "Request fail";
                        }
                        callback.onFailed(message);
                    }
                }
            });
            return;
        }
        AbsTemplateProvider.Callback callback = this.b;
        if (callback != null) {
            callback.onFailed("Context null");
        }
    }
}
