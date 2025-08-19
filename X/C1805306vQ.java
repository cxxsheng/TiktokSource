package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06vQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1805306vQ implements InterfaceC1712106gO, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1712106gO
    public final void LJII() {
        RxBus.LIZJ().LIZ(new C1805406vR());
    }

    @Override // X.InterfaceC1712106gO
    public final boolean LJFF(boolean z) {
        return ToolbarDynamicConfig.useNewLoad(z);
    }

    @Override // X.InterfaceC1712106gO
    public final boolean LIZLLL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return C079D.LIZ(name);
    }

    @Override // X.InterfaceC1712106gO
    public final void LJIIJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1806106vY.LIZ.LIZIZ(name);
    }

    @Override // X.InterfaceC1712106gO
    public final void LJIIJJI(List<String> allButtonKey) {
        Intrinsics.checkNotNullParameter(allButtonKey, "allButtonKey");
        C1806106vY.LIZ.LJ(allButtonKey);
    }

    @Override // X.InterfaceC1712106gO
    public final boolean LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C1805706vU c1805706vULIZ = C1805606vT.LIZ(name, C1806106vY.LIZ.LIZIZ);
        if (c1805706vULIZ != null && c1805706vULIZ.LIZJ < c1805706vULIZ.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1712106gO
    public final ToolbarBubble M4(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        return new ToolbarBubble(context, view);
    }

    @Override // X.InterfaceC1712106gO
    public final C1806206vZ LJIIIIZZ(ExtendedToolbarButton extendedToolbarButton, List iconUrl) {
        Intrinsics.checkNotNullParameter(extendedToolbarButton, "extendedToolbarButton");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        C1806206vZ c1806206vZ = new C1806206vZ(extendedToolbarButton);
        c1806206vZ.g = "活动";
        c1806206vZ.d = iconUrl;
        c1806206vZ.b = true;
        c1806206vZ.j = 1;
        return c1806206vZ;
    }

    @Override // X.InterfaceC1712106gO
    public final void LIZ(LifecycleOwner lifecycleOwner, final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1715706gy.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new Consumer() { // from class: X.01kf
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                obj.getClass();
                callback.invoke();
            }
        });
    }

    @Override // X.InterfaceC1712106gO
    public final void LJIIIZ(LifecycleOwner lifecycleOwner, Function3<? super Uri, ? super Integer, ? super DialogInterface.OnDismissListener, Unit> callback) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1713406gb.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(new AConsumerS91S0100000_3(callback, 447));
    }

    @Override // X.InterfaceC1712106gO
    public final C1863207Bj LIZIZ(int i, int i2, Context context, List buttonList, Function1 onClickListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(buttonList, "buttonList");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        return new C1863207Bj(context, buttonList, i, i2, new ALambdaS887S0100000_3(onClickListener, (Function1<? super C1906107Rw, Unit>) 687));
    }
}
