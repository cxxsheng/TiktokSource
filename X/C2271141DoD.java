package X;

import android.content.Context;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.adapter.api.controller.IECStartLivePreviewController;
import com.bytedance.android.ec.adapter.api.state.ECUserState;
import com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewControllerExtend;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DoD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271141DoD extends AbstractC2271081Do7<IECStartLivePreviewController, InterfaceC1447630nfK> {
    public static final C2271141DoD LIZIZ = new C2271141DoD();

    @Override // X.AbstractC2271081Do7
    public final InterfaceC1447630nfK LIZJ(IECStartLivePreviewController iECStartLivePreviewController) {
        final IECStartLivePreviewController source = iECStartLivePreviewController;
        Intrinsics.checkNotNullParameter(source, "source");
        final AFLambdaS347S0000000_49 aFLambdaS347S0000000_49 = AFLambdaS347S0000000_49.get$arr$(9);
        return new IStartLivePreviewControllerExtend(source, aFLambdaS347S0000000_49) { // from class: X.1Gj4
            public final IECStartLivePreviewController LIZ;
            public final Function0<Unit> LIZIZ;

            @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewControllerExtend
            public final boolean onRecycler() {
                C2271111DoA.LIZ();
                return true;
            }

            @Override // X.InterfaceC1447630nfK
            public final void onCreate() {
                IStartLivePreviewControllerExtend.DefaultImpls.onCreate(this);
                this.LIZ.onCreate();
            }

            @Override // X.InterfaceC1447630nfK
            public final void onDestroy() {
                IStartLivePreviewControllerExtend.DefaultImpls.onDestroy(this);
                this.LIZ.onDestroy();
            }

            @Override // X.InterfaceC1447630nfK
            public final void onDestroyView() {
                IStartLivePreviewControllerExtend.DefaultImpls.onDestroyView(this);
                this.LIZ.onDestroyView();
            }

            @Override // X.InterfaceC1447630nfK
            public final void onStart() {
                IStartLivePreviewControllerExtend.DefaultImpls.onStart(this);
                this.LIZ.onStart();
            }

            @Override // X.InterfaceC1447630nfK
            public final void onStop() {
                IStartLivePreviewControllerExtend.DefaultImpls.onStop(this);
                this.LIZ.onStop();
            }

            @Override // X.InterfaceC1447630nfK
            public final void onViewCreated() {
                IStartLivePreviewControllerExtend.DefaultImpls.onViewCreated(this);
                this.LIZ.onViewCreated();
            }

            @Override // X.InterfaceC1447630nfK
            public final void LIZ(C2344331Giy handler) {
                Intrinsics.checkNotNullParameter(handler, "handler");
                this.LIZ.onViewHandlerAttached(C2344061GiX.LIZIZ.LIZ(handler));
            }

            @Override // X.InterfaceC1447630nfK
            public final void LIZIZ(UserState userState) {
                Intrinsics.checkNotNullParameter(userState, "userState");
                this.LIZ.onUserInfoChanged(new ECUserState(null, null, userState.getUid(), userState.getSecUid(), "", "", userState.isLoginFunc(), userState.getReportParams(), userState.getExtra()));
            }

            @Override // X.InterfaceC1447630nfK
            public final void onContextAttached(Context context) {
                ComponentActivity componentActivity;
                final Lifecycle lifecycle;
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZ.onContextAttached(context);
                final Function0<Unit> removeConvertCallback = this.LIZIZ;
                Intrinsics.checkNotNullParameter(removeConvertCallback, "removeConvertCallback");
                if ((context instanceof FragmentActivity) && (componentActivity = (ComponentActivity) context) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
                    lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.094c
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_DESTROY) {
                                onDestroy();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                        public final void onDestroy() {
                            removeConvertCallback.invoke();
                            lifecycle.removeObserver(this);
                        }
                    });
                }
            }

            {
                Intrinsics.checkNotNullParameter(source, "realController");
                Intrinsics.checkNotNullParameter(aFLambdaS347S0000000_49, "removeConvertCallback");
                this.LIZ = source;
                this.LIZIZ = aFLambdaS347S0000000_49;
            }
        };
    }
}
