package X;

import Y.AObjectS183S0100000_48;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.other.msgpull.MomentPullExtendHeaderController;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1CmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244611CmW implements ByteXGenericLifecycleObserver {
    public C2244581CmT b;
    public boolean c;
    public C1866670yZC d;
    public Job h;
    public final MomentPullExtendHeaderController a = new MomentPullExtendHeaderController();
    public final CoroutineScope e = CoroutineScopeKt.MainScope();
    public String f = "";
    public final AObjectS183S0100000_48 g = new AObjectS183S0100000_48(this, 16);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C2244581CmT c2244581CmT = this.b;
        if (c2244581CmT != null) {
            c2244581CmT.LJIILJJIL = false;
        }
    }

    public final InterfaceC20638115ia LIZIZ() {
        C1866670yZC c1866670yZC = this.d;
        if (c1866670yZC != null) {
            return c1866670yZC.LIZIZ;
        }
        return null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Job job = this.h;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.h = null;
        C1866670yZC c1866670yZC = this.d;
        if (c1866670yZC != null && (lifecycleOwner = c1866670yZC.LIZ) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        C2244581CmT c2244581CmT = this.a.f;
        if (c2244581CmT != null) {
            EventBusWrapper.unregister(c2244581CmT);
        }
        EventBusWrapper.unregister(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        C2244581CmT c2244581CmT;
        InterfaceC20638115ia interfaceC20638115iaLIZIZ;
        Job job = this.h;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            this.h = null;
        }
        InterfaceC20638115ia interfaceC20638115iaLIZIZ2 = LIZIZ();
        if (interfaceC20638115iaLIZIZ2 != null && interfaceC20638115iaLIZIZ2.LIZIZ() && (interfaceC20638115iaLIZIZ = LIZIZ()) != null) {
            interfaceC20638115iaLIZIZ.LIZLLL();
        }
        C2244581CmT c2244581CmT2 = this.b;
        if (c2244581CmT2 != null) {
            c2244581CmT2.LJIILJJIL = true;
        }
        if ((Intrinsics.areEqual(this.f, "NOTIFICATION") || this.f.length() == 0) && (c2244581CmT = this.b) != null) {
            c2244581CmT.LIZIZ();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendsActionEvent(C1407020mbp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i != 0) {
            if (i == 1) {
                C939510aRm.LIZ("moment_pull", "onCloseFriendsActionEvent open");
                LIZJ(true);
                return;
            }
            return;
        }
        C939510aRm.LIZ("moment_pull", "onCloseFriendsActionEvent close");
        LIZJ(false);
    }

    public final void LIZ(C1866670yZC config) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.c) {
            return;
        }
        boolean z = true;
        this.c = true;
        this.d = config;
        MomentPullExtendHeaderController momentPullExtendHeaderController = this.a;
        momentPullExtendHeaderController.a = config;
        momentPullExtendHeaderController.g = config.LJ;
        ViewStub viewStub = config.LIZJ;
        if (viewStub != null) {
            viewStub.setLayoutResource(R.layout.__res_0x7f0d10ac);
        }
        if (!C194921117s.LIZIZ.LJIIJ() || PadCommonServiceImpl.LIZJ().isPad()) {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bind momentEnable=");
        sb.append(z);
        C939510aRm.LIZ("moment_pull", StringBuilderCache.release(sb));
        LIZJ(z);
        LifecycleOwner lifecycleOwner = config.LIZ;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        InterfaceC20638115ia interfaceC20638115iaLIZIZ = LIZIZ();
        if (interfaceC20638115iaLIZIZ != null) {
            interfaceC20638115iaLIZIZ.setHeaderController(this.a);
        }
        EventBusWrapper.register(this);
    }

    public final void LIZJ(boolean z) {
        boolean z2;
        ViewStub viewStub;
        View viewInflate;
        Function0<Boolean> function0LIZ;
        C2244581CmT c2244581CmT;
        InterfaceC2244621CmX interfaceC2244621CmX;
        InterfaceC2244621CmX interfaceC2244621CmX2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch pull enable=");
        sb.append(z);
        sb.append(" isPullEnable=");
        sb.append(false);
        sb.append(" isEntranceEnable=");
        sb.append(z);
        C939510aRm.LIZ("moment_pull", StringBuilderCache.release(sb));
        InterfaceC20638115ia interfaceC20638115iaLIZIZ = LIZIZ();
        if (interfaceC20638115iaLIZIZ != null) {
            interfaceC20638115iaLIZIZ.setPullExtendEnabled(false);
        }
        C1866670yZC c1866670yZC = this.d;
        if (c1866670yZC != null && (interfaceC2244621CmX2 = c1866670yZC.LJ) != null && interfaceC2244621CmX2.LIZJ(!z)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            C2244581CmT c2244581CmT2 = this.b;
            if (c2244581CmT2 == null) {
                C1866670yZC c1866670yZC2 = this.d;
                if (c1866670yZC2 != null && (viewStub = c1866670yZC2.LIZJ) != null && (viewInflate = viewStub.inflate()) != null) {
                    C2244581CmT c2244581CmT3 = new C2244581CmT(viewInflate);
                    this.b = c2244581CmT3;
                    C1866670yZC c1866670yZC3 = this.d;
                    if (c1866670yZC3 != null && (interfaceC2244621CmX = c1866670yZC3.LJ) != null) {
                        function0LIZ = interfaceC2244621CmX.LIZ();
                    } else {
                        function0LIZ = null;
                    }
                    c2244581CmT3.LJIIJJI = function0LIZ;
                    if (C2244591CmU.LIZIZ.momentPullTitleWidgetCanClick() && (c2244581CmT = this.b) != null) {
                        ALambdaS879S0100000_48 aLambdaS879S0100000_48 = new ALambdaS879S0100000_48(this, 72);
                        ALambdaS573S0200000_48 aLambdaS573S0200000_48 = new ALambdaS573S0200000_48(this, viewInflate, 8);
                        View rlPullContainer = c2244581CmT.LIZIZ;
                        Intrinsics.checkNotNullExpressionValue(rlPullContainer, "rlPullContainer");
                        ViewExtensionFunctionsKt.onDebounceClick(500L, rlPullContainer, new ALambdaS920S0100000_36(aLambdaS573S0200000_48, (Function0<Unit>) 86));
                        View view = (View) c2244581CmT.LJFF.getValue();
                        Intrinsics.checkNotNullExpressionValue(view, "<get-guideView>(...)");
                        ViewExtensionFunctionsKt.onDebounceClick(500L, view, new ALambdaS520S0200000_48(c2244581CmT, (C2244581CmT) aLambdaS879S0100000_48, (Function0<Unit>) 13));
                    }
                    C2244581CmT c2244581CmT4 = this.b;
                    if (c2244581CmT4 != null) {
                        C2244581CmT.LIZ(c2244581CmT4, 0);
                    }
                    this.a.f = this.b;
                    FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(viewInflate.getContext());
                    if (fragmentActivityTryAsFragmentActivity != null) {
                        AbstractC21647719h2.w.getClass();
                        C565630M0g.LIZ(fragmentActivityTryAsFragmentActivity).ql1(fragmentActivityTryAsFragmentActivity, this.g);
                    }
                }
                C1866670yZC c1866670yZC4 = this.d;
                if (c1866670yZC4 != null) {
                    c1866670yZC4.LIZJ = null;
                }
            } else {
                ViewExtentionKt.LIZIZ(c2244581CmT2.LIZ, true);
            }
            C2244581CmT c2244581CmT5 = this.b;
            if (c2244581CmT5 != null) {
                c2244581CmT5.LJIIJ = z2;
                if (z2) {
                    View view2 = c2244581CmT5.LIZIZ;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    View view3 = c2244581CmT5.LIZJ;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2244581CmT5.LIZIZ, null);
                    return;
                }
                View view4 = c2244581CmT5.LIZIZ;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                c2244581CmT5.LIZIZ.setAlpha(1.0f);
                View view5 = c2244581CmT5.LIZJ;
                if (view5 == null) {
                    return;
                }
                view5.setVisibility(0);
                return;
            }
            return;
        }
        C2244581CmT c2244581CmT6 = this.b;
        if (c2244581CmT6 == null) {
            return;
        }
        ViewExtentionKt.LIZIZ(c2244581CmT6.LIZ, false);
    }
}
