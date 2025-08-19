package com.bytedance.android.live.core.tetris.layer.core.tetris;

import X.C06LK;
import X.C1661306Vs;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class LivePriorityTetris<T extends LayerContext> extends PriorityTetris<T> {
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.priority.PriorityTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public static Element LJJJJJ(LivePriorityTetris livePriorityTetris, final LiveRecyclableWidget widget, C1661306Vs priorityItemInfo, final boolean z) {
        livePriorityTetris.getClass();
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(priorityItemInfo, "priorityItemInfo");
        return livePriorityTetris.LJJIL(new C06LK() { // from class: X.06Vr
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return null;
            }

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
            public final boolean loadAsync() {
                return z;
            }

            @Override // X.C06LK
            public final InterfaceC15965066u<? extends LayerContext> widgetFactory() {
                final Widget widget2 = widget;
                return new InterfaceC15965066u<LayerContext>() { // from class: X.06Vt
                    @Override // X.InterfaceC15965066u
                    public final Widget LIZ(LayerContext layerContext) {
                        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                        return widget2;
                    }
                };
            }
        }, priorityItemInfo);
    }

    public static Element LJJJJJL(LivePriorityTetris livePriorityTetris, final Class widgetClass, C1661306Vs priorityItemInfo, final boolean z, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        livePriorityTetris.getClass();
        Intrinsics.checkNotNullParameter(widgetClass, "widgetClass");
        Intrinsics.checkNotNullParameter(priorityItemInfo, "priorityItemInfo");
        return livePriorityTetris.LJJIL(new C06LK() { // from class: X.068B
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

            @Override // X.C06LK
            public final boolean loadAsync() {
                return z;
            }
        }, priorityItemInfo);
    }
}
