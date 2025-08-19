package X;

import Y.AObjectS177S0100000_40;
import Y.AObjectS92S0200000_40;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.national_task_api.ICommerceNationalTaskService;
import com.ss.android.ugc.aweme.national_task_impl.NationalTaskServiceImpl;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tc.api.video.VideoParam;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import t.TimonTransmit;

/* renamed from: X.14Hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20282814Hv extends Fragment implements ViewModelProvider.Factory, SceneInterface {
    public AObjectS92S0200000_40 c;
    public VideoParam d;
    public C20189313sO e;
    public C20189113sM f;
    public ViewGroup g;
    public C831460Wcn h;
    public AObjectS92S0200000_40 j;
    public AObjectS177S0100000_40 k;
    public final C14I1 l = new C14I1();

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/tc/video/SimpleVideoFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SimpleVideoFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
    }

    public final boolean vV() {
        VideoParam videoParam = this.d;
        if (videoParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParams");
            videoParam = null;
        }
        if (videoParam.LJIILIIL() == 0) {
            return true;
        }
        return false;
    }

    public final boolean wV() {
        VideoParam videoParam = this.d;
        if (videoParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParams");
            videoParam = null;
        }
        if (videoParam.LJIILIIL() == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        List<C399890FfM> listLJ;
        super.onResume();
        VideoParam videoParam = this.d;
        final C20189113sM c20189113sM = null;
        if (videoParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParams");
            videoParam = null;
        }
        C20283014Hx c20283014HxLIZ = videoParam.LIZ();
        if (c20283014HxLIZ != null) {
            listLJ = c20283014HxLIZ.LJ();
        } else {
            listLJ = null;
        }
        if (!CollectionUtils.isEmpty(listLJ) && RomUtils.isHuaweiRom()) {
            C20189113sM c20189113sM2 = this.f;
            if (c20189113sM2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSimplePlayer");
            } else {
                c20189113sM = c20189113sM2;
            }
            if (c20189113sM.d.getVisibility() == 0) {
                c20189113sM.i.LIZJ();
                View view = c20189113sM.d;
                if (view != null) {
                    TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0V47
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c20189113sM.i.LIZ();
                        }
                    }, 500L);
                }
            }
        }
    }

    @Override // androidx.lifecycle.ViewModelProvider.Factory
    public final <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (modelClass.isAssignableFrom(C20189313sO.class)) {
            return new C20189313sO();
        }
        throw new IllegalArgumentException("Not supported view model class");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        VideoParam videoParam;
        super.onCreate(bundle);
        this.e = (C20189313sO) ViewModelProviders.of(this).get(C20189313sO.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            try {
                videoParam = (VideoParam) new Gson().fromJson(arguments.getString("param", ""), VideoParam.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.tc.api.vi.vid207", "cfbun", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (videoParam == null) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.finish();
                }
            } else {
                this.d = videoParam;
            }
        }
        if (getArguments() == null) {
            this.d = new VideoParam(0, "", "", null, null, null, null, null, false, null, null, null, null, null, null, null);
        }
    }

    public final void uV(final boolean z) {
        float f;
        if (getContext() == null) {
            return;
        }
        C831460Wcn c831460Wcn = this.h;
        if (c831460Wcn != null && z) {
            c831460Wcn.LIZIZ();
            xV("commerce_link_show");
        }
        final ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            if (viewGroup.hasTransientState()) {
                viewGroup.animate().cancel();
            }
            ViewPropertyAnimator viewPropertyAnimatorAnimate = viewGroup.animate();
            float f2 = 0.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ViewPropertyAnimator viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(f);
            if (!z) {
                f2 = (int) ((126.0f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
            }
            viewPropertyAnimatorAlpha.translationY(f2).setDuration(300L).withEndAction(new Runnable() { // from class: X.0UZD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (!z) {
                        viewGroup.setVisibility(8);
                    }
                }
            }).start();
        }
    }

    public final void xV(String event) {
        List<C399890FfM> listLJ;
        ICommerceNationalTaskService iCommerceNationalTaskServiceLJJIIJZLJL;
        VideoParam videoParam = this.d;
        VideoParam videoParam2 = null;
        if (videoParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mParams");
            videoParam = null;
        }
        C20283014Hx c20283014HxLIZ = videoParam.LIZ();
        if (c20283014HxLIZ != null) {
            listLJ = c20283014HxLIZ.LJ();
        } else {
            listLJ = null;
        }
        if (!CollectionUtils.isEmpty(listLJ)) {
            VideoParam videoParam3 = this.d;
            if (videoParam3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mParams");
            } else {
                videoParam2 = videoParam3;
            }
            Intrinsics.checkNotNullParameter(event, "event");
            if (videoParam2 != null && videoParam2.LIZ() != null && (iCommerceNationalTaskServiceLJJIIJZLJL = NationalTaskServiceImpl.LJJIIJZLJL()) != null) {
                iCommerceNationalTaskServiceLJJIIJZLJL.LIZIZ(event, C20283114Hy.LIZ(videoParam2));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x017a  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 642
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20282814Hv.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
