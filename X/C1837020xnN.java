package X;

import android.app.Dialog;
import android.util.Log;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.sdk.relations.IMTeenModeDialogFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xnN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837020xnN implements ByteXGenericLifecycleObserver {
    public C1837030xnO a;
    public IMTeenModeDialogFragment b;
    public final FragmentManager c;
    public final Lifecycle d;
    public boolean e;
    public boolean f;
    public boolean g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0xnO] */
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        this.f = true;
        this.g = false;
        this.a = new InterfaceC2252341Cyz() { // from class: X.0xnO
            @Override // X.InterfaceC2252341Cyz
            public final void onReceiveServerStatus(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("teenModeOn = ");
                sb.append(z);
                IMLog.LIZ(StringBuilderCache.release(sb));
                C1837020xnN c1837020xnN = this.LIZ;
                FragmentManager fragmentManager = c1837020xnN.c;
                if (fragmentManager != null) {
                    c1837020xnN.LIZ(fragmentManager, z);
                }
            }

            @Override // X.InterfaceC2252341Cyz
            public final void onTeenModeStatusChange(boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("teenModeOn = ");
                sb.append(z);
                IMLog.LIZ(StringBuilderCache.release(sb));
                C1837020xnN c1837020xnN = this.LIZ;
                FragmentManager fragmentManager = c1837020xnN.c;
                if (fragmentManager != null) {
                    c1837020xnN.LIZ(fragmentManager, z);
                }
            }
        };
        InterfaceC1838080xp5 securityCompliance = PlatformAbility.LIZIZ.getSecurityCompliance();
        C1837030xnO c1837030xnO = this.a;
        Intrinsics.checkNotNull(c1837030xnO, "null cannot be cast to non-null type com.aweme.im.platform.host.business.security.wrapper.ITeenModeStatusListenerProxy");
        securityCompliance.LJ(c1837030xnO, true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.g = true;
        this.f = false;
        Lifecycle lifecycle = this.d;
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
        C1837030xnO c1837030xnO = this.a;
        if (c1837030xnO != null) {
            PlatformAbility.LIZIZ.getSecurityCompliance().LJII(c1837030xnO);
        }
    }

    public C1837020xnN(FragmentManager fragmentManager, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.c = fragmentManager;
        this.d = lifecycle;
        lifecycle.addObserver(this);
    }

    public final void LIZ(FragmentManager fragmentManager, boolean z) {
        Dialog dialog;
        IMTeenModeDialogFragment iMTeenModeDialogFragment;
        Dialog dialog2;
        if (z) {
            IMLog.LIZ("isCreate = " + this.f + " isDestroy = " + this.g + " isShowing = " + this.e);
            if (!this.f && this.g && !this.e) {
                this.e = true;
                if (this.b == null) {
                    this.b = new IMTeenModeDialogFragment();
                }
                try {
                    IMTeenModeDialogFragment iMTeenModeDialogFragment2 = this.b;
                    if (iMTeenModeDialogFragment2 != null && iMTeenModeDialogFragment2.getDialog() != null) {
                        IMTeenModeDialogFragment iMTeenModeDialogFragment3 = this.b;
                        if (iMTeenModeDialogFragment3 != null && (dialog = iMTeenModeDialogFragment3.getDialog()) != null && !dialog.isShowing() && (iMTeenModeDialogFragment = this.b) != null && (dialog2 = iMTeenModeDialogFragment.getDialog()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog2);
                        }
                    } else {
                        IMTeenModeDialogFragment iMTeenModeDialogFragment4 = this.b;
                        if (iMTeenModeDialogFragment4 != null) {
                            iMTeenModeDialogFragment4.show(fragmentManager, "TeenModeDialogFragment");
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.rel.imt", "ateemod1v", "java/lang/Exception", ProfileManager.VERSION);
                    String stackTraceString = Log.getStackTraceString(e);
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    IMLog.LIZJ(stackTraceString);
                }
                this.e = false;
                return;
            }
            return;
        }
        try {
            IMTeenModeDialogFragment iMTeenModeDialogFragment5 = this.b;
            if (iMTeenModeDialogFragment5 != null) {
                iMTeenModeDialogFragment5.dismissAllowingStateLoss();
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.rel.imt", "remteemod1v", "java/lang/Exception", ProfileManager.VERSION);
            String stackTraceString2 = Log.getStackTraceString(e2);
            Intrinsics.checkNotNullExpressionValue(stackTraceString2, "getStackTraceString(...)");
            IMLog.LIZJ(stackTraceString2);
        }
    }
}
