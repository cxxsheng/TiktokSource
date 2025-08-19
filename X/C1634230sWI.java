package X;

import Y.ACallableS419S0100000_32;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.rxutils.autodispose.OutsideScopeException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.internal.util.ExceptionHelper;

/* renamed from: X.0sWI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634230sWI {
    public static C1631380sRh LIZIZ(InterfaceC1634260sWL interfaceC1634260sWL) {
        Completable completableDefer = Completable.defer(new ACallableS419S0100000_32(interfaceC1634260sWL, 1));
        C1630230sPq.LIZ(completableDefer, "scope == null");
        return new C1631380sRh(completableDefer, null);
    }

    public static C1631380sRh LIZJ(final View view) {
        if (view == null) {
            return LIZIZ(new C1634240sWJ());
        }
        return LIZIZ(new InterfaceC1634260sWL(view) { // from class: X.0sWK
            public final View LIZ;

            @Override // X.InterfaceC1634260sWL
            public final CompletableSource LIZ() {
                final View view2 = this.LIZ;
                return new CompletableSource(view2) { // from class: X.0sWX
                    public final View a;

                    {
                        this.a = view2;
                    }

                    @Override // io.reactivex.CompletableSource
                    public final void subscribe(InterfaceC1629260sOH interfaceC1629260sOH) {
                        ViewOnAttachStateChangeListenerC1634420sWb viewOnAttachStateChangeListenerC1634420sWb = new ViewOnAttachStateChangeListenerC1634420sWb(this.a, interfaceC1629260sOH);
                        interfaceC1629260sOH.onSubscribe(viewOnAttachStateChangeListenerC1634420sWb);
                        try {
                            if (!C1634480sWh.LIZ.getAsBoolean()) {
                                interfaceC1629260sOH.onError(new IllegalStateException("Views can only be bound to on the main thread!"));
                                return;
                            }
                            if (!this.a.isAttachedToWindow() && this.a.getWindowToken() == null) {
                                interfaceC1629260sOH.onError(new OutsideScopeException("View is not attached!"));
                                return;
                            }
                            this.a.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1634420sWb);
                            if (viewOnAttachStateChangeListenerC1634420sWb.isDisposed()) {
                                this.a.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC1634420sWb);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.rx.aut8.a.aut21", "ochmaith", "java/lang/Exception", ProfileManager.VERSION);
                            throw ExceptionHelper.wrapOrThrow(e);
                        }
                    }
                };
            }

            {
                this.LIZ = view;
            }
        });
    }

    public static C1631380sRh LIZLLL(Fragment fragment) {
        if (fragment == null) {
            return LIZIZ(new C1634240sWJ());
        }
        return LIZIZ(C1634400sWZ.LIZIZ(fragment.getLifecycle(), Lifecycle.Event.ON_DESTROY));
    }

    public static C1631380sRh LJ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return LIZIZ(new C1634240sWJ());
        }
        return LIZIZ(C1634400sWZ.LIZIZ(fragmentActivity.getLifecycle(), Lifecycle.Event.ON_DESTROY));
    }

    public static C1631380sRh LJFF(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner == null) {
            return LIZIZ(new C1634240sWJ());
        }
        return LIZIZ(C1634400sWZ.LIZIZ(lifecycleOwner.getLifecycle(), Lifecycle.Event.ON_DESTROY));
    }

    public static C1631380sRh LIZ(C1634400sWZ c1634400sWZ, C945080aal c945080aal) {
        Completable completableDefer = Completable.defer(new ACallableS419S0100000_32(c1634400sWZ, 2));
        C1630230sPq.LIZ(completableDefer, "scope == null");
        return new C1631380sRh(completableDefer, c945080aal);
    }
}
