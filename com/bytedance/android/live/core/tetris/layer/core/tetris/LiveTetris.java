package com.bytedance.android.live.core.tetris.layer.core.tetris;

import X.C06LG;
import X.C06LJ;
import X.C06LK;
import X.C06LL;
import X.C06LP;
import X.C1634230sWI;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class LiveTetris extends Tetris {
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public boolean recyclable() {
        return false;
    }

    public final void LJJJ(Element<?> element) {
        Intrinsics.checkNotNullParameter(element, "element");
        LJJIIZI(element);
        if (element instanceof WidgetElement) {
            WidgetElement widgetElement = (WidgetElement) element;
            widgetElement.l.unload(widgetElement.LJIIJJI());
            C06LG c06lg = widgetElement.d;
            if (c06lg != null) {
                c06lg.LIZJ(widgetElement, widgetElement.LJIIJJI());
                return;
            }
            return;
        }
        if (!(element instanceof C06LJ)) {
            return;
        }
        ((C06LJ) element).LJIIL();
    }

    public final <T> void LJJJI(Class<T> eventClass, Function1<? super T, Unit> func) {
        Intrinsics.checkNotNullParameter(eventClass, "eventClass");
        Intrinsics.checkNotNullParameter(func, "func");
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(eventClass).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3((Function1) func, 34));
    }

    public final WidgetElement LJJIL(ViewGroup elementView, Class widgetClass, boolean z, boolean z2, Object[] objArr) {
        Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
        Intrinsics.checkNotNullParameter(elementView, "elementView");
        C06LL c06ll = new C06LL(z, z2, widgetClass);
        if (objArr != null) {
            c06ll.LIZJ(objArr);
        }
        Element elementLJJIIJZLJL = LJJIIJZLJL(c06ll, elementView);
        Intrinsics.checkNotNull(elementLJJIIJZLJL, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement");
        return (WidgetElement) elementLJJIIJZLJL;
    }

    public final WidgetElement attachWidgetInstance(Widget widget, ViewGroup elementView, boolean z, Object[] objArr, boolean z2) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(elementView, "elementView");
        C06LP c06lp = new C06LP(z, z2, widget);
        if (objArr != null) {
            c06lp.LIZJ(objArr);
        }
        Element elementLJJIIJZLJL = LJJIIJZLJL(c06lp, elementView);
        Intrinsics.checkNotNull(elementLJJIIJZLJL, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.element.widget.WidgetElement");
        return (WidgetElement) elementLJJIIJZLJL;
    }

    public static Element attachWidget$default(LiveTetris liveTetris, final Class widgetClass, Object[] objArr, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
            }
            liveTetris.getClass();
            Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
            return liveTetris.LJJIIJ(new C06LK() { // from class: X.066x
                @Override // X.C06LK
                public final /* synthetic */ Object[] getArgs() {
                    return null;
                }

                @Override // X.C06LK
                public final boolean isHighPriorityAsyncLoad() {
                    return false;
                }

                @Override // X.C06LK
                public final boolean isServiceWidget() {
                    return true;
                }

                @Override // X.C06LK
                public final boolean loadAsync() {
                    return false;
                }

                @Override // X.C06LK
                public final /* synthetic */ boolean needBuildContainer() {
                    return true;
                }

                @Override // X.C06LK
                public final ViewGroup widgetContainer(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return null;
                }

                @Override // X.C06LK
                public final /* synthetic */ InterfaceC15965066u widgetFactory() {
                    return null;
                }

                @Override // X.C06LK
                public final Class<? extends Widget> LIZIZ() {
                    return widgetClass;
                }
            });
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachWidget");
    }

    public static /* synthetic */ WidgetElement attachWidgetInstance$default(LiveTetris liveTetris, Widget widget, ViewGroup viewGroup, boolean z, Object[] objArr, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                z = true;
            }
            if ((i & 8) != 0) {
                objArr = null;
            }
            if ((i & 16) != 0) {
                z2 = false;
            }
            return liveTetris.attachWidgetInstance(widget, viewGroup, z, objArr, z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachWidgetInstance");
    }
}
