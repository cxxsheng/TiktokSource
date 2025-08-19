package X;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.decoupling.service.PadBaseAbilityServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19299410Vp {
    public final LifecycleOwner LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final User LIZLLL;
    public final InterfaceC19299710Vs LJ;
    public DuxPopover LJFF;
    public C19299810Vt LJI;
    public final C19299510Vq LJII;
    public final boolean LJIIIIZZ;
    public final Lazy LJIIIZ;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:53:0x014c. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0154 A[PHI: r0
      0x0154: PHI (r0v188 int) = 
      (r0v61 int)
      (r0v64 int)
      (r0v68 int)
      (r0v73 int)
      (r0v77 int)
      (r0v86 int)
      (r0v90 int)
      (r0v94 int)
      (r0v109 int)
      (r0v189 int)
     binds: [B:164:0x0434, B:161:0x0422, B:158:0x0412, B:155:0x03fb, B:152:0x03e9, B:146:0x03be, B:143:0x03ac, B:140:0x039a, B:131:0x034b, B:56:0x0152] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 1518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19299410Vp.LIZ():void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(View view) {
        DuxPopover duxPopover;
        if (view == null || (duxPopover = this.LJFF) == null) {
            return;
        }
        PopoverHelper.LIZ.showPopoverSmartly(duxPopover, view, 80, true, 0.0f, 0, 0, false);
        if (this.LJIIIIZZ) {
            C19299610Vr c19299610Vr = (C19299610Vr) this.LJIIIZ.getValue();
            DuxPopover duxPopover2 = this.LJFF;
            c19299610Vr.getClass();
            c19299610Vr.LIZ = new WeakReference<>(duxPopover2);
            CopyOnWriteArrayList<InterfaceC1303110juE> copyOnWriteArrayList = C1303140juH.LIZ;
            Object configChangedListener = this.LJIIIZ.getValue();
            Intrinsics.checkNotNullParameter(configChangedListener, "configChangedListener");
            C1303140juH.LIZ.add(configChangedListener);
        }
    }

    public C19299410Vp(Context mContext, LifecycleOwner owner, boolean z, boolean z2) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = owner;
        this.LIZIZ = z;
        this.LIZJ = z2;
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        Intrinsics.checkNotNull(owner, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        Fragment fragment = (Fragment) owner;
        InterfaceC19299710Vs profileMoreItemViewModel = c19512111Fk.getProfileMoreItemViewModel(fragment);
        this.LJ = profileMoreItemViewModel;
        this.LJII = new C19299510Vq(this);
        User user = profileMoreItemViewModel.getUser();
        this.LIZLLL = user;
        if (z2) {
            if (user != null) {
                LIZ();
            }
        } else {
            profileMoreItemViewModel.lR().observe(owner, new C03GI(new ALambdaS922S0100000_38(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE)));
        }
        if ((owner instanceof Fragment) && fragment != null && (activity = fragment.getActivity()) != null) {
            activity.registerComponentCallbacks(new ComponentCallbacks() { // from class: X.0WQK
                @Override // android.content.ComponentCallbacks
                public final void onLowMemory() {
                }

                @Override // android.content.ComponentCallbacks
                public final void onConfigurationChanged(Configuration newConfig) {
                    Fragment fragment2;
                    FragmentActivity activity2;
                    Fragment fragment3;
                    FragmentActivity activity3;
                    Fragment fragment4;
                    Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                    if (PadBaseAbilityServiceImpl.LIZJ().isFold()) {
                        try {
                            try {
                                DuxPopover duxPopover = this.a.LJFF;
                                if (duxPopover != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                                }
                                LifecycleOwner lifecycleOwner = this.a.LIZ;
                                if (!(lifecycleOwner instanceof Fragment) || (fragment4 = (Fragment) lifecycleOwner) == null || (activity3 = fragment4.getActivity()) == null) {
                                    return;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.po.MoreOptionPopupWindow$2", "ocon22cha1", "java/lang/Exception", ProfileManager.VERSION);
                                LifecycleOwner lifecycleOwner2 = this.a.LIZ;
                                if (!(lifecycleOwner2 instanceof Fragment) || (fragment3 = (Fragment) lifecycleOwner2) == null || (activity3 = fragment3.getActivity()) == null) {
                                    return;
                                }
                            }
                            activity3.unregisterComponentCallbacks(this);
                        } catch (Throwable th) {
                            LifecycleOwner lifecycleOwner3 = this.a.LIZ;
                            if ((lifecycleOwner3 instanceof Fragment) && (fragment2 = (Fragment) lifecycleOwner3) != null && (activity2 = fragment2.getActivity()) != null) {
                                activity2.unregisterComponentCallbacks(this);
                            }
                            throw th;
                        }
                    }
                }
            });
        }
        this.LJIIIIZZ = PadBaseAbilityServiceImpl.LIZJ().isPad();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(339));
    }
}
