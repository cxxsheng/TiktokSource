package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.068d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16000068d extends Element<View> {
    public final InterfaceC16001068e l;

    /* renamed from: m, reason: collision with root package name */
    public View f1196m;

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void LJIIJ() {
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final View LJIIIIZZ() {
        View view = this.f1196m;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            return null;
        }
        return view;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final InterfaceC1631406Kf LJIIIZ() {
        View view = this.f1196m;
        Object obj = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
            view = null;
        }
        if (!(view instanceof InterfaceC1631406Kf)) {
            return null;
        }
        View view2 = this.f1196m;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("view");
        } else {
            obj = view2;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.core.tetris.layer.core.event.ElementEventResolver");
        return (InterfaceC1631406Kf) obj;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final void onViewCreated(View view) {
        if (view != null) {
            this.f1196m = view;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C16000068d(LayerContext layerContext, InterfaceC16001068e viewElementAttribute) {
        super(layerContext);
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        Intrinsics.checkNotNullParameter(viewElementAttribute, "viewElementAttribute");
        this.l = viewElementAttribute;
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.element.Element
    public final View LIZLLL(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = this.l.getView(context);
        if (view != null) {
            return view;
        }
        this.l.getLayoutId();
        Integer num = 0;
        if (num.intValue() == 0 && 0 == 0) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), num.intValue(), viewGroup, false);
    }
}
