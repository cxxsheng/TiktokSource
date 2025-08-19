package X;

import android.content.Context;
import com.bytedance.webx.ContainerConfig;
import com.bytedance.webx.IContainer;
import com.bytedance.webx.IManager;
import com.bytedance.webx.core.webview.WebViewContainer;
import com.bytedance.webx.core.webview.WebviewManager;
import com.bytedance.webx.event.EventManager;

/* renamed from: X.0W91, reason: invalid class name */
/* loaded from: classes14.dex */
public abstract class C0W91 extends AbstractC822490W8e<WebviewManager> implements IManager {
    public final <T extends IContainer> T LIZLLL(Context context, Class<T> cls) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "createContainer");
        if (abstractC822490W8eLIZ instanceof C0W91) {
            return (T) ((C0W91) abstractC822490W8eLIZ).LIZLLL(context, cls);
        }
        return (T) LIZ().LIZJ(context, cls);
    }

    public final WebViewContainer LJ(Context context, ContainerConfig containerConfig) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "createContainer");
        if (abstractC822490W8eLIZ instanceof C0W91) {
            return ((C0W91) abstractC822490W8eLIZ).LJ(context, containerConfig);
        }
        return LIZ().LIZLLL(context, containerConfig);
    }

    public final <T extends IContainer> T LJFF(Context context, Class<T> cls) {
        AbstractC822490W8e abstractC822490W8eLIZ = EventManager.LIZ(LIZIZ(), this, "newContainer");
        if (abstractC822490W8eLIZ instanceof C0W91) {
            return (T) ((C0W91) abstractC822490W8eLIZ).LJFF(context, cls);
        }
        return LIZ().LJ(context, cls);
    }
}
