package X;

import android.app.Activity;
import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedVoipShareServiceImpl;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.147H, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147H implements InterfaceC1668290tPE {
    public static final C147H LIZ = new C147H();

    public static int LIZ(int i) {
        switch (i) {
            case 4:
                return 6;
            case 5:
                return 7;
            case 6:
                return 4;
            case 7:
                return 5;
            case 8:
                return 9;
            case 9:
                return 8;
            default:
                return 0;
        }
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLLF(int i) {
        return i == 4 || i == 5 || i == 8 || i == 10;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLLFF(int i) {
        return i == 9 || i == 8;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLLFFI(int i) {
        return i == 6 || i == 7 || i == 4 || i == 5 || i == 10;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLLIIII(int i) {
        return i == 7 || i == 5;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLLIIIIL(int i) {
        return i == 6 || i == 7 || i == 9;
    }

    @Override // X.InterfaceC1668290tPE
    public final IPlayerManager LLJZ() {
        return C1681600tkh.LIZ;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLLILZJ() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            return anonymousClass1478.LJJIFFI();
        }
        return false;
    }

    @Override // X.InterfaceC1668290tPE
    public final float LLLILZLLLI() {
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        IPlayerManager iPlayerManager = C1681600tkh.LIZ;
        if (iPlayerManager != null && (iSimPlayerLLIIJLIL = iPlayerManager.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
            return videoInfoProvider.getSpeed();
        }
        return 1.0f;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLJLLIL(int i) {
        if (!LLLIIIIL(i) && !LLLF(i)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1668290tPE
    public final void LLJLILLLLZIIL(InterfaceC1093990eSw interfaceC1093990eSw) {
        InterfaceC202564147r interfaceC202564147r;
        ActivityResultCaller activityResultCallerLJIJ = FeedVoipShareServiceImpl.LIZ.LJIJ();
        if ((activityResultCallerLJIJ instanceof InterfaceC202564147r) && (interfaceC202564147r = (InterfaceC202564147r) activityResultCallerLJIJ) != null) {
            interfaceC202564147r.LLJLILLLLZIIL(interfaceC1093990eSw);
        }
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLJLL(Activity activity) {
        if (activity == null || !(activity instanceof FragmentActivity)) {
            return false;
        }
        C1300030jpG.d.getClass();
        int i = C1300020jpF.LIZ((FragmentActivity) activity).b;
        if (i == 10) {
            return false;
        }
        return LLLF(i);
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLJLLL(Activity activity) {
        if (activity != null && (activity instanceof FragmentActivity)) {
            C1300030jpG.d.getClass();
            return LLLFF(C1300020jpF.LIZ((FragmentActivity) activity).b);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1668290tPE
    public final boolean LLJZIJLIL(Fragment fragment) {
        if ((fragment instanceof InterfaceC202564147r) && LLLFFI(((InterfaceC202564147r) fragment).n3())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLL(Activity activity) {
        if (activity != null && (activity instanceof FragmentActivity)) {
            C1300030jpG.d.getClass();
            return LLLIIIIL(C1300020jpF.LIZ((FragmentActivity) activity).b);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1668290tPE
    public final boolean LLLFZ(Fragment fragment) {
        if (fragment instanceof InterfaceC202564147r) {
            InterfaceC202564147r interfaceC202564147r = (InterfaceC202564147r) fragment;
            if (LLLFF(interfaceC202564147r.n3()) && LLLIIIIL(interfaceC202564147r.n3())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLLII(Activity activity) {
        if (activity != null && (activity instanceof FragmentActivity)) {
            C1300030jpG.d.getClass();
            Integer num = C1300020jpF.LIZ((FragmentActivity) activity).c;
            if (num != null && num.intValue() == 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1668290tPE
    public final boolean LLLIIL(Fragment fragment) {
        if ((fragment instanceof InterfaceC202564147r) && LLJLLIL(((InterfaceC202564147r) fragment).n3())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1668290tPE
    public final boolean LLLIL(Fragment fragment) {
        if ((fragment instanceof InterfaceC202564147r) && LLLF(((InterfaceC202564147r) fragment).n3())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1668290tPE
    public final boolean LLLILZ(Fragment fragment) {
        if ((fragment instanceof InterfaceC202564147r) && LLLFF(((InterfaceC202564147r) fragment).n3())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLLIIIL(boolean z) {
        String string;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        if (!AnonymousClass1477.x && z) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            Activity currentActivity = appMonitor.getCurrentActivity();
            Activity currentActivity2 = appMonitor.getCurrentActivity();
            if (currentActivity2 != null) {
                string = currentActivity2.getString(R.string.__res_0x7f11340b);
            } else {
                string = null;
            }
            DmtToast.makeNeutralToast(currentActivity, string).show();
        }
        return AnonymousClass1477.x;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLLIILIL(Activity activity) {
        if (activity == null || !(activity instanceof FragmentActivity)) {
            return false;
        }
        C1300030jpG.d.getClass();
        C1300030jpG c1300030jpGLIZ = C1300020jpF.LIZ((FragmentActivity) activity);
        int i = c1300030jpGLIZ.b;
        if (i == 10) {
            return false;
        }
        if (!LLLIIIIL(i) && !LLLF(c1300030jpGLIZ.b)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1668290tPE
    public final boolean LLLIZZ(Context context) {
        Activity activity;
        WindowManager windowManager;
        Display defaultDisplay;
        Integer numValueOf;
        boolean z = context instanceof Activity;
        Activity activity2 = null;
        if (z) {
            activity2 = (Activity) context;
        }
        if (!LLLIILIL(activity2) || !z || (activity = (Activity) context) == null || (windowManager = activity.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null || (numValueOf = Integer.valueOf(defaultDisplay.getRotation())) == null) {
            return false;
        }
        if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1668290tPE
    public final InterfaceC1666610tMW LLLI(final Fragment fragment, boolean z) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (z) {
            return new InterfaceC1666610tMW(fragment) { // from class: X.0tPF
                public final Fragment LIZ;

                @Override // X.InterfaceC1666610tMW
                public final boolean o3() {
                    return true;
                }

                @Override // X.InterfaceC1666610tMW
                public final boolean q3() {
                    return true;
                }

                @Override // X.InterfaceC1666610tMW
                public final int n3() {
                    ActivityResultCaller activityResultCaller = this.LIZ;
                    if (activityResultCaller instanceof InterfaceC202564147r) {
                        return ((InterfaceC202564147r) activityResultCaller).n3();
                    }
                    return 0;
                }

                @Override // X.InterfaceC1666610tMW
                public final boolean p3() {
                    return C14BS.LIZIZ.LJII().LLLF(n3());
                }

                @Override // X.InterfaceC1666610tMW
                public final boolean r3() {
                    return C14BS.LIZIZ.LJII().LLLIIIIL(n3());
                }

                {
                    Intrinsics.checkNotNullParameter(fragment, "fragment");
                    this.LIZ = fragment;
                }
            };
        }
        return new InterfaceC1666610tMW() { // from class: X.0UEo
            @Override // X.InterfaceC1666610tMW
            public final int n3() {
                return 0;
            }

            @Override // X.InterfaceC1666610tMW
            public final boolean o3() {
                return false;
            }

            @Override // X.InterfaceC1666610tMW
            public final boolean p3() {
                return false;
            }

            @Override // X.InterfaceC1666610tMW
            public final boolean q3() {
                return false;
            }

            @Override // X.InterfaceC1666610tMW
            public final boolean r3() {
                return false;
            }
        };
    }
}
