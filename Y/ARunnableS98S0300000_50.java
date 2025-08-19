package Y;

import X.C1GBK;
import X.C2332371GBk;
import android.view.ViewGroup;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.bridge.channel.WebViewPort;
import com.bytedance.pia.core.metrics.PvEventType;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.larus.business.markdown.api.widget.IMarkdownWidgetCallback;
import com.larus.business.markdown.impl.widget.MarkdownMultiWidgetHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ARunnableS98S0300000_50 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS98S0300000_50 aRunnableS98S0300000_50) {
        C2332371GBk c2332371GBk = (C2332371GBk) aRunnableS98S0300000_50.l0;
        PvEventType pvEventType = (PvEventType) aRunnableS98S0300000_50.l1;
        Object obj = aRunnableS98S0300000_50.l2;
        ((HashMap) c2332371GBk.LJ).put(pvEventType.getValue(), obj);
    }

    public static final void run$0(ARunnableS98S0300000_50 aRunnableS98S0300000_50) {
        Function0 beforeUiRunnable = (Function0) aRunnableS98S0300000_50.l0;
        IMarkdownWidgetCallback callback = (IMarkdownWidgetCallback) aRunnableS98S0300000_50.l1;
        ViewGroup currentParentViewGroup = (ViewGroup) aRunnableS98S0300000_50.l2;
        MarkdownMultiWidgetHelper markdownMultiWidgetHelper = MarkdownMultiWidgetHelper.INSTANCE;
        Intrinsics.checkNotNullParameter(beforeUiRunnable, "$beforeUiRunnable");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(currentParentViewGroup, "$currentParentViewGroup");
        beforeUiRunnable.invoke();
        callback.handle(currentParentViewGroup);
    }

    public static final void run$1(ARunnableS98S0300000_50 aRunnableS98S0300000_50) {
        Function0 beforeUiRunnable = (Function0) aRunnableS98S0300000_50.l0;
        List callbackList = (List) aRunnableS98S0300000_50.l1;
        ViewGroup currentParentViewGroup = (ViewGroup) aRunnableS98S0300000_50.l2;
        Intrinsics.checkNotNullParameter(beforeUiRunnable, "$beforeUiRunnable");
        Intrinsics.checkNotNullParameter(callbackList, "$callbackList");
        Intrinsics.checkNotNullParameter(currentParentViewGroup, "$currentParentViewGroup");
        beforeUiRunnable.invoke();
        Iterator it = callbackList.iterator();
        while (it.hasNext()) {
            ((IMarkdownWidgetCallback) it.next()).handle(currentParentViewGroup);
        }
    }

    public static final void run$2(ARunnableS98S0300000_50 aRunnableS98S0300000_50) {
        WebViewPort webViewPort = (WebViewPort) aRunnableS98S0300000_50.l0;
        Boolean bool = (Boolean) aRunnableS98S0300000_50.l1;
        JsonObject jsonObject = (JsonObject) aRunnableS98S0300000_50.l2;
        webViewPort.getClass();
        if (!bool.booleanValue()) {
            try {
                if (jsonObject.has("data") && jsonObject.get("data").isJsonObject()) {
                    jsonObject.addProperty("data", jsonObject.get("data").getAsJsonObject().toString());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.pi.co.br.cha1.web40", "lambda$remoteReady$3", "java/lang/Throwable", ProfileManager.VERSION);
                C1GBK.LIZJ("[Bridge] handle local message error:", th);
            }
        }
        String string = jsonObject.toString();
        C1GBK.LJFF(string);
        WebMessagePort webMessagePort = webViewPort.LIZJ;
        if (webMessagePort != null) {
            webMessagePort.postMessage(new WebMessage(string));
        } else {
            ThreadUtil.LIZIZ(new ARunnableS56S1100000_50(webViewPort, string, 2));
        }
    }

    public ARunnableS98S0300000_50(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
