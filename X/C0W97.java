package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.IContainer;
import com.bytedance.webx.WebX;
import com.bytedance.webx.core.webview.WebviewManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W97, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W97 {
    public static final /* synthetic */ int LIZ = 0;

    public static SSWebView LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            IContainer iContainerCreateContainer = ((WebviewManager) WebX.getContainerManager("webx_webkit", WebviewManager.class)).createContainer(context, (Class<IContainer>) SSWebView.class);
            Intrinsics.checkNotNullExpressionValue(iContainerCreateContainer, "{\n            WebX.getCo…ew::class.java)\n        }");
            return (SSWebView) iContainerCreateContainer;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.web.im.uti.web56", "cwev", "java/lang/Throwable", ProfileManager.VERSION);
            return new SSWebView(context, null, 6, 0);
        }
    }
}
