package com.bytedance.android.live.core.tetris.layer.core.element.widget;

import X.C06LG;
import X.C06LK;
import X.InterfaceC15965066u;
import X.InterfaceC1631406Kf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.template.IExtraInfo;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class WidgetElement extends Element<Widget> {
    public final RecyclableWidgetManager l;

    /* renamed from: m, reason: collision with root package name */
    public final C06LK f5749m;
    public Widget n;

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final Lifecycle LJI() {
        return this.l.getLifecycle();
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final Widget LJIIIIZZ() {
        return LJIIJJI();
    }

    public final boolean isWidgetInitialized() {
        if (this.n != null) {
            return true;
        }
        return false;
    }

    public final Widget LJIIJJI() {
        Widget widget = this.n;
        if (widget != null) {
            return widget;
        }
        Intrinsics.throwUninitializedPropertyAccessException("widget");
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final InterfaceC1631406Kf LJIIIZ() {
        if (LJIIJJI() instanceof InterfaceC1631406Kf) {
            LifecycleOwner lifecycleOwnerLJIIJJI = LJIIJJI();
            Intrinsics.checkNotNull(lifecycleOwnerLJIIJJI, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.event.ElementEventResolver");
            return (InterfaceC1631406Kf) lifecycleOwnerLJIIJJI;
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void LJIIJ() {
        this.l.unload(LJIIJJI());
        C06LG c06lg = this.d;
        if (c06lg != null) {
            c06lg.LIZJ(this, LJIIJJI());
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void onViewCreated(View view) throws IllegalAccessException, InstantiationException {
        Map<String, String> map;
        IExtraInfo iExtraInfo;
        if (view instanceof ViewGroup) {
            InterfaceC15965066u<? extends LayerContext> interfaceC15965066uWidgetFactory = this.f5749m.widgetFactory();
            Widget widgetLIZ = null;
            if ((interfaceC15965066uWidgetFactory instanceof InterfaceC15965066u) && interfaceC15965066uWidgetFactory != null) {
                widgetLIZ = interfaceC15965066uWidgetFactory.LIZ(this.a);
            }
            if (widgetLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load descriptor ");
                sb.append(this.f5749m.getClass().getCanonicalName());
                sb.append(" -> ");
                sb.append(widgetLIZ.getClass().getCanonicalName());
                ALogger.i("【widget】", StringBuilderCache.release(sb));
            } else {
                Class<? extends Widget> clsLIZIZ = this.f5749m.LIZIZ();
                if (clsLIZIZ != null) {
                    if (LiveRecyclableWidget.class.isAssignableFrom(clsLIZIZ)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("load async descriptor ");
                        sb2.append(this.f5749m.getClass().getCanonicalName());
                        sb2.append(" -> ");
                        sb2.append(clsLIZIZ.getCanonicalName());
                        ALogger.i("【widget】", StringBuilderCache.release(sb2));
                        Object objLIZ = this.l.c.LIZ(clsLIZIZ);
                        Intrinsics.checkNotNullExpressionValue(objLIZ, "provideWidget(...)");
                        widgetLIZ = (Widget) objLIZ;
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("load sync descriptor ");
                        sb3.append(this.f5749m.getClass().getCanonicalName());
                        sb3.append(" -> ");
                        sb3.append(clsLIZIZ.getCanonicalName());
                        ALogger.i("【widget】", StringBuilderCache.release(sb3));
                        Widget widgetNewInstance = clsLIZIZ.newInstance();
                        Intrinsics.checkNotNullExpressionValue(widgetNewInstance, "newInstance(...)");
                        widgetLIZ = widgetNewInstance;
                    }
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("create widget error, element type is ");
                    sb4.append(this.e);
                    throw new NullPointerException(StringBuilderCache.release(sb4));
                }
            }
            Intrinsics.checkNotNullParameter(widgetLIZ, "<set-?>");
            this.n = widgetLIZ;
            C06LG c06lg = this.d;
            if (c06lg != null) {
                c06lg.LJ(this, LJIIJJI());
            }
            C06LG c06lg2 = this.d;
            if (c06lg2 != null) {
                c06lg2.LIZLLL(this, LJIIJJI());
            }
            Widget widgetLJIIJJI = LJIIJJI();
            ViewGroup viewGroup = (ViewGroup) view;
            if (widgetLJIIJJI instanceof LiveRecyclableWidget) {
                boolean zLoadAsync = this.f5749m.loadAsync();
                this.f5749m.isHighPriorityAsyncLoad();
                this.l.FV(viewGroup, (LiveRecyclableWidget) widgetLJIIJJI, zLoadAsync, this.f5749m.getArgs());
            } else {
                this.l.CV(viewGroup, widgetLJIIJJI, this.f5749m.loadAsync(), this.f5749m.isHighPriorityAsyncLoad());
            }
            try {
                if ((LJIIJJI() instanceof IExtraInfo) && (map = this.h) != null) {
                    LifecycleOwner lifecycleOwnerLJIIJJI = LJIIJJI();
                    if ((lifecycleOwnerLJIIJJI instanceof IExtraInfo) && (iExtraInfo = (IExtraInfo) lifecycleOwnerLJIIJJI) != null) {
                        iExtraInfo.setExtraInfo(map);
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.tet.lay1.co.el.w.wid14", "ovcr", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final View LIZLLL(Context context, ViewGroup viewGroup) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup viewGroupWidgetContainer = this.f5749m.widgetContainer(context);
        if (viewGroupWidgetContainer != null) {
            return viewGroupWidgetContainer;
        }
        if (viewGroup != null) {
            Object objNewInstance = viewGroup.getClass().getConstructor(Context.class).newInstance(context);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            return (View) objNewInstance;
        }
        return new FrameLayout(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetElement(RecyclableWidgetManager widgetManager, C06LK widgetAttribute, LayerContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
        Intrinsics.checkNotNullParameter(widgetAttribute, "widgetAttribute");
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = widgetManager;
        this.f5749m = widgetAttribute;
        this.b = widgetAttribute.needBuildContainer();
    }
}
