package X;

import X.C19670911qy;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.sve_core.PureWidget;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.11qx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19670811qx extends PureWidget<C19670911qy> {
    public final Window c;
    public final boolean d;

    @Override // com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
    }

    public C19670811qx(Window window) {
        super(null);
        this.c = window;
        this.d = !C0WPS.LIZ();
    }

    @Override // X.InterfaceC19672311rC
    public final void J4(InterfaceC673990QPa interfaceC673990QPa) {
        C19670911qy props = (C19670911qy) interfaceC673990QPa;
        Intrinsics.checkNotNullParameter(props, "props");
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.page.root.StatusBarWidgetV3$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((C19670911qy) obj).LIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 103));
    }
}
