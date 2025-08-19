package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.IContainer;
import com.bytedance.webx.IManager;
import com.bytedance.webx.WebXEnv;
import com.bytedance.webx.context.IContextItem;
import com.bytedance.webx.core.IExtendableControl;
import com.bytedance.webx.core.webview.WebViewContainer;
import java.util.LinkedHashSet;
import org.json.JSONException;

/* renamed from: X.0W90, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0W90 implements IExtendableControl, IManager, IContextItem {
    public WebXEnv a;
    public final C0W8L b = new C0W8L();

    @Override // com.bytedance.webx.core.IExtendableControl
    public final C0W92 getExtendableContext() {
        C0W8L c0w8l = this.b;
        if (c0w8l == null) {
            return null;
        }
        return c0w8l.LIZ;
    }

    @Override // com.bytedance.webx.core.IExtendableControl
    public final void init(WebXEnv webXEnv) {
        this.a = webXEnv;
        this.b.LIZ = new C0W92(this.a, this);
    }

    public final void LIZ(WebViewContainer webViewContainer) throws JSONException {
        if (webViewContainer.getExtendableContext() != null) {
            return;
        }
        webViewContainer.init(this.a);
        C0W8O c0w8o = new C0W8O();
        C1545750qDa c1545750qDa = new C1545750qDa();
        c0w8o.init(this.a);
        webViewContainer.setExtendableWebViewClient(c0w8o);
        c1545750qDa.init(this.a);
        webViewContainer.setExtendableWebViewClient(c1545750qDa);
        LinkedHashSet<Class<? extends AbstractC822500W8f>> linkedHashSet = new LinkedHashSet<>();
        linkedHashSet.add(C822590W8o.class);
        linkedHashSet.addAll(this.a.LIZJ);
        webViewContainer.getExtendableContext().LIZIZ(linkedHashSet);
        webViewContainer.getExtendableContext().getClass();
    }

    public <T extends IContainer> T createContainer(Context context, Class<T> cls) {
        return (T) LIZIZ(context, cls);
    }

    public <T extends IContainer> T LIZIZ(Context context, Class<T> cls) throws JSONException {
        WebViewContainer webViewContainer;
        if (cls == null) {
            webViewContainer = new WebViewContainer(context);
        } else {
            try {
                webViewContainer = (WebViewContainer) cls.getConstructor(Context.class).newInstance(context);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.webx.co.we.inn1.WebviewManagerInner", "newContainer", "java/lang/Throwable", ProfileManager.VERSION);
                throw new RuntimeException(th);
            }
        }
        LIZ(webViewContainer);
        return webViewContainer;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.webx.core.webview.WebViewContainer createContainer(android.content.Context r8, com.bytedance.webx.ContainerConfig r9) throws org.json.JSONException {
        /*
            r7 = this;
            r3 = 0
            if (r9 == 0) goto L50
            com.bytedance.webx.IContainer r6 = r9.LIZJ
            boolean r0 = r6 instanceof com.bytedance.webx.core.webview.WebViewContainer
            if (r0 == 0) goto L4e
            com.bytedance.webx.core.webview.WebViewContainer r6 = (com.bytedance.webx.core.webview.WebViewContainer) r6
        Lb:
            java.util.HashMap<java.lang.Class<? extends X.0W8f>, com.bytedance.webx.WebXEnv$IExtensionCreateListener> r2 = r9.LIZIZ
            java.util.Set<java.lang.Class<? extends X.0W8f>> r1 = r9.LIZ
            if (r6 == 0) goto L52
            r7.LIZ(r6)
        L14:
            X.0W92 r0 = r6.getExtendableContext()
            r0.LJ = r2
            X.0W92 r5 = r6.getExtendableContext()
            r5.getClass()
            if (r1 == 0) goto L79
            java.util.Iterator r4 = r1.iterator()
        L27:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r2 = r4.next()
            java.lang.Class r2 = (java.lang.Class) r2
            java.util.HashMap<java.lang.Class, java.lang.ref.WeakReference<com.bytedance.webx.context.IContextItem>> r0 = r5.LIZLLL
            boolean r0 = r0.containsKey(r2)
            if (r0 != 0) goto L27
            java.lang.Object r1 = X.C0W98.LIZIZ(r2)
            X.0W8f r1 = (X.AbstractC822500W8f) r1
            if (r1 == 0) goto L59
            r5.LIZJ(r2, r1)
            r1.LIZJ()
            boolean r0 = r1.d
            r1.e = r0
            goto L27
        L4e:
            r6 = r3
            goto Lb
        L50:
            r1 = r3
            r2 = r3
        L52:
            com.bytedance.webx.IContainer r6 = r7.LIZIZ(r8, r3)
            com.bytedance.webx.core.webview.WebViewContainer r6 = (com.bytedance.webx.core.webview.WebViewContainer) r6
            goto L14
        L59:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "extension init fail: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Throwable r0 = new java.lang.Throwable
            r0.<init>(r1)
            java.lang.String r0 = "ExtendableContext"
            X.C0H2Q.LIZ(r0)
            X.0W9A r0 = com.bytedance.webx.WebXEnv.LJII
            r0.getClass()
            throw r3
        L79:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0W90.createContainer(android.content.Context, com.bytedance.webx.ContainerConfig):com.bytedance.webx.core.webview.WebViewContainer");
    }
}
