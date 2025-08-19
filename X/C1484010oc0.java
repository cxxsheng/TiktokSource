package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0oc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1484010oc0 {
    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZ(String str) {
        IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
        if (iExternalBrowserService != null) {
            iExternalBrowserService.initAnnie();
        }
        IExternalBrowserService iExternalBrowserService2 = (IExternalBrowserService) ServiceManager.getService(IExternalBrowserService.class);
        if (iExternalBrowserService2 != null) {
            iExternalBrowserService2.initAnnieXCardLiveEnv();
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ((InterfaceC1484020oc1) Annie.LJIIIZ(InterfaceC1484020oc1.class, "webcast")).LJIILL(str, new InterfaceC1483040oaR() { // from class: X.020D
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1483040oaR
            public final void onSuccess(String str2) {
                if (str2 == 0 || str2.length() == 0) {
                    ALog.e("LynxViewPreloadUtil", "annie convert success with null");
                }
                objectRef.element = str2;
            }

            @Override // X.InterfaceC1483040oaR
            public final void onFail(int i, String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("annie convert fail with errorCode: ");
                sb.append(i);
                sb.append(", errorMsg: ");
                sb.append(str2);
                ALog.e("LynxViewPreloadUtil", StringBuilderCache.release(sb));
            }
        });
        String str2 = (String) objectRef.element;
        if (str2 == null) {
            return "";
        }
        return str2;
    }
}
