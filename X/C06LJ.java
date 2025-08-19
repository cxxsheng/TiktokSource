package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06LJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06LJ extends C06LM<Widget> {
    public final RecyclableWidgetManager l;

    /* renamed from: m, reason: collision with root package name */
    public final C06LK f1202m;
    public Widget n;

    @Override // X.C06LM, com.bytedance.android.live.core.tetris.layer.core.element.Element, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final Lifecycle LJI() {
        return this.l.getLifecycle();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final Object LJIIIIZZ() {
        Widget widget = this.n;
        if (widget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
            return null;
        }
        return widget;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final InterfaceC1631406Kf LJIIIZ() {
        Widget widget = this.n;
        Object obj = null;
        if (widget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
            widget = null;
        }
        if (!(widget instanceof InterfaceC1631406Kf)) {
            return null;
        }
        Widget widget2 = this.n;
        if (widget2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
        } else {
            obj = widget2;
        }
        return (InterfaceC1631406Kf) obj;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void LJIIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("element onDetachedFromLayer descriptor ");
        sb.append(this.f1202m.getClass().getCanonicalName());
        sb.append(" -> ");
        Widget widget = this.n;
        if (widget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
            widget = null;
        }
        sb.append(widget.getClass().getCanonicalName());
        ALogger.i("【widget】", StringBuilderCache.release(sb));
        LJIIL();
    }

    public final void LJIIL() {
        RecyclableWidgetManager recyclableWidgetManager = this.l;
        Widget widget = this.n;
        Widget widget2 = null;
        if (widget == null) {
            Intrinsics.throwUninitializedPropertyAccessException("widget");
            widget = null;
        }
        recyclableWidgetManager.unload(widget);
        C06LG c06lg = this.d;
        if (c06lg != null) {
            Widget widget3 = this.n;
            if (widget3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widget");
            } else {
                widget2 = widget3;
            }
            c06lg.LIZJ(this, widget2);
        }
    }

    @Override // X.C06LM
    public final void LJIIJJI() {
        Class<? extends Widget> clsLIZIZ;
        Widget widgetNewInstance;
        InterfaceC15965066u<? extends LayerContext> interfaceC15965066uWidgetFactory = this.f1202m.widgetFactory();
        Widget widget = null;
        if (((interfaceC15965066uWidgetFactory instanceof InterfaceC15965066u) && interfaceC15965066uWidgetFactory != null && (widgetNewInstance = interfaceC15965066uWidgetFactory.LIZ(this.a)) != null) || ((clsLIZIZ = this.f1202m.LIZIZ()) != null && (widgetNewInstance = clsLIZIZ.newInstance()) != null)) {
            this.n = widgetNewInstance;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("element onAttachToLayer descriptor ");
            sb.append(this.f1202m.getClass().getCanonicalName());
            sb.append(" -> ");
            Widget widget2 = this.n;
            if (widget2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widget");
                widget2 = null;
            }
            sb.append(widget2.getClass().getCanonicalName());
            ALogger.i("【widget】", StringBuilderCache.release(sb));
            C06LG c06lg = this.d;
            if (c06lg != null) {
                Widget widget3 = this.n;
                if (widget3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("widget");
                    widget3 = null;
                }
                c06lg.LJ(this, widget3);
            }
            C06LG c06lg2 = this.d;
            if (c06lg2 != null) {
                Widget widget4 = this.n;
                if (widget4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("widget");
                    widget4 = null;
                }
                c06lg2.LIZLLL(this, widget4);
            }
            RecyclableWidgetManager recyclableWidgetManager = this.l;
            Widget widget5 = this.n;
            if (widget5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("widget");
            } else {
                widget = widget5;
            }
            recyclableWidgetManager.load(widget);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create widget error, element type is ");
        sb2.append(this.e);
        throw new NullPointerException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C06LJ(RecyclableWidgetManager widgetManager, C06LK widgetAttribute, LayerContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        Intrinsics.checkNotNullParameter(widgetAttribute, "widgetAttribute");
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = widgetManager;
        this.f1202m = widgetAttribute;
    }
}
