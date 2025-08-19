package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.shopping.new_cart.container.CartSliceCustomWidgetAdapterComponent;
import com.bytedance.android.shopping.new_cart.viewmodel.CartViewModel;
import com.bytedance.android.shopping.new_cart.widgets.nest.CartLinkedScrollViewV2;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0DyI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360670DyI implements InterfaceC360710DyM {
    public final C360930Dyi LIZ;
    public final RecyclerView LIZIZ;
    public final View LIZJ;
    public final InterfaceC360640DyF LIZLLL;
    public final int LJ;
    public final CartViewModel LJFF;
    public C360690DyK LJI;
    public final Lazy LJII;

    public final void LIZIZ() {
        View view;
        C360690DyK c360690DyK = this.LJI;
        if (c360690DyK != null && (view = c360690DyK.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), c360690DyK.LJFF);
        }
    }

    public final void LIZJ() {
        View view;
        C360690DyK c360690DyK = this.LJI;
        if (c360690DyK != null && (view = c360690DyK.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), c360690DyK.LJFF);
        }
    }

    @Override // X.InterfaceC360710DyM
    public final void onKeyboardHide() {
        this.LIZJ.setVisibility(0);
        InterfaceC360640DyF interfaceC360640DyF = this.LIZLLL;
        if (interfaceC360640DyF != null) {
            interfaceC360640DyF.LIZLLL();
        }
        if (ECSettingKeys.INSTANCE.getCART_LIST_REFRESH_BY_KEYBOARD()) {
            TimonTransmit.android_view_View_post(this.LIZIZ, new Runnable() { // from class: X.0DxU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponent = (CartSliceCustomWidgetAdapterComponent) this.a.LJII.getValue();
                    if (cartSliceCustomWidgetAdapterComponent != null && cartSliceCustomWidgetAdapterComponent.LJ) {
                        C358740DvB c358740DvB = this.a.LJFF.a;
                        if (c358740DvB != null) {
                            c358740DvB.LIZ(Boolean.FALSE);
                        }
                        CartSliceCustomWidgetAdapterComponent cartSliceCustomWidgetAdapterComponent2 = (CartSliceCustomWidgetAdapterComponent) this.a.LJII.getValue();
                        if (cartSliceCustomWidgetAdapterComponent2 != null) {
                            cartSliceCustomWidgetAdapterComponent2.LJ = false;
                        }
                        this.a.LIZ.LIZIZ.LIZ.invoke().LJIJJLI(null, Strategy.Adjust.INSTANCE, null, null);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC360710DyM
    public final void onKeyboardShow() {
        this.LIZJ.setVisibility(8);
        C360400Dxr.LIZ.LIZLLL(new Runnable() { // from class: X.0DyH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object next;
                InterfaceC360640DyF interfaceC360640DyF = this.a.LIZLLL;
                if (interfaceC360640DyF != null) {
                    interfaceC360640DyF.LIZIZ();
                }
                Iterator<T> it = ViewKt.getChildren(this.a.LIZIZ).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((View) next).hasFocus()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                View view = (View) next;
                if (view != null) {
                    C360670DyI c360670DyI = this.a;
                    c360670DyI.LIZIZ.scrollToPosition(c360670DyI.LIZIZ.getChildAdapterPosition(view));
                }
            }
        }, "onKeyboardShow");
    }

    public final void LIZ(final View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        C360400Dxr.LIZ.LIZLLL(new Runnable() { // from class: X.0DyJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C360690DyK c360690DyK;
                C360670DyI c360670DyI = this.a;
                try {
                    c360690DyK = new C360690DyK(rootView, c360670DyI, Boolean.TRUE, c360670DyI.LJ);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.new7.man.KeyboardHandler", "assistActivity", "java/lang/Throwable", ProfileManager.VERSION);
                    c360690DyK = null;
                }
                c360670DyI.LJI = c360690DyK;
            }
        }, "bindWidget");
    }

    public C360670DyI(C360930Dyi objectContainer, RecyclerView bodyWidget, View footerWidget, CartLinkedScrollViewV2 cartLinkedScrollViewV2, int i, int i2) {
        CartViewModel cartVM;
        i = (i2 & 16) != 0 ? 0 : i;
        if ((i2 & 32) != 0) {
            cartVM = objectContainer.LIZ;
        } else {
            cartVM = null;
        }
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        Intrinsics.checkNotNullParameter(bodyWidget, "bodyWidget");
        Intrinsics.checkNotNullParameter(footerWidget, "footerWidget");
        Intrinsics.checkNotNullParameter(cartVM, "cartVM");
        this.LIZ = objectContainer;
        this.LIZIZ = bodyWidget;
        this.LIZJ = footerWidget;
        this.LIZLLL = cartLinkedScrollViewV2;
        this.LJ = i;
        this.LJFF = cartVM;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, OpenOptimizeTakePhotoMaxW.OPTION_W));
    }
}
