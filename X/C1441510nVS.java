package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nVS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1441510nVS implements WidgetManager.IWidgetConfigHandler {
    public final PreviewWidgetContext LIZ;
    public final Fragment LIZIZ;
    public final String LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.sdk.widgets.WidgetManager.IWidgetConfigHandler
    public final void onDestroy(Widget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget instanceof IPreviewWidget) {
            IPreviewWidget iPreviewWidget = (IPreviewWidget) widget;
            iPreviewWidget.nc(null);
            iPreviewWidget.ic(null);
            String str = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy:clear context for ");
            sb.append(iPreviewWidget.LLIZ());
            ALogger.d(str, StringBuilderCache.release(sb));
            return;
        }
        String str2 = this.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onDestroy:error when clear context for ");
        sb2.append(widget);
        ALogger.e(str2, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.sdk.widgets.WidgetManager.IWidgetConfigHandler
    public final void onLoad(Widget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget instanceof IPreviewWidget) {
            IPreviewWidget iPreviewWidget = (IPreviewWidget) widget;
            iPreviewWidget.nc(this.LIZ);
            iPreviewWidget.ic(this.LIZIZ);
            String str = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoad:inject context for ");
            sb.append(iPreviewWidget.LLIZ());
            ALogger.d(str, StringBuilderCache.release(sb));
            return;
        }
        String str2 = this.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onLoad:error when inject context for ");
        sb2.append(widget);
        ALogger.e(str2, StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.sdk.widgets.WidgetManager.IWidgetConfigHandler
    public final void onUnload(Widget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (widget instanceof IPreviewWidget) {
            IPreviewWidget iPreviewWidget = (IPreviewWidget) widget;
            iPreviewWidget.nc(null);
            iPreviewWidget.ic(null);
            String str = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUnload:clear context for ");
            sb.append(iPreviewWidget.LLIZ());
            ALogger.d(str, StringBuilderCache.release(sb));
            return;
        }
        String str2 = this.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onUnload:error when clear context for ");
        sb2.append(widget);
        ALogger.e(str2, StringBuilderCache.release(sb2));
    }

    public C1441510nVS(PreviewWidgetContext dataContext, Fragment fragment) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.LIZ = dataContext;
        this.LIZIZ = fragment;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewWidgetContextInjector");
        sb.append(hashCode());
        String strRelease = StringBuilderCache.release(sb);
        this.LIZJ = strRelease;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create PreviewWidgetContextInjector instance for dataContext[");
        sb2.append(dataContext.hashCode());
        sb2.append(']');
        ALogger.w(strRelease, StringBuilderCache.release(sb2));
    }
}
