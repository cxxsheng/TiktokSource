package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecorder;
import com.bytedance.alligator.tools.now.camera.shoot.NowCameraController;
import com.bytedance.alligator.tools.now.camera.shoot.NowFramePlaceholderController;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.utils.NowCameraPageLeakCheck;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTab;
import com.ss.android.ugc.aweme.closefriends.api.model.NotesMomentTabChangedEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStageKt;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w61, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771700w61 implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final NowShootViewModel b;
    public final NowCameraController c;
    public final NowPublishViewModel d;
    public final Function0<Boolean> e;
    public final Function1<Boolean, Boolean> f;
    public int g;
    public NowCameraStageViewModel h;
    public boolean i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        NowCameraRecorder nowCameraRecorder = this.c.b;
        if (nowCameraRecorder != null && nowCameraRecorder.LJIJ()) {
            return;
        }
        C1771850w6G.LJII("NowCameraLifeManager onStop -> closeCamera");
        this.c.LIZIZ();
        this.i = true;
    }

    public final boolean LIZ() {
        MomentPageStage momentPageStage;
        NowCameraStageViewModel nowCameraStageViewModel = this.h;
        if (nowCameraStageViewModel != null && (momentPageStage = nowCameraStageViewModel.d) != null && MomentPageStageKt.isCameraStage(momentPageStage) && !this.e.invoke().booleanValue() && SystemPermissionUtils.LIZLLL()) {
            return true;
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NowCameraLifeManager onDestroy ");
        sb.append(this.a.getLifecycle().getCurrentState());
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        NowCameraPageLeakCheck.LIZLLL.clear();
        this.a.getLifecycle().removeObserver(this);
        this.c.destroy();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (LIZ()) {
            C1771850w6G.LJII("NowCameraLifeManager onPause -> closeCameraAndLoadFrame");
            this.c.LJI();
            return;
        }
        C1771850w6G.LJII("NowCameraLifeManager onPause -> closeCamera");
        NowFramePlaceholderController nowFramePlaceholderController = this.c.a;
        nowFramePlaceholderController.getClass();
        C1771850w6G.LJII("recycleHolderFrameBitmap");
        nowFramePlaceholderController.LIZJ(null);
        nowFramePlaceholderController.LIZLLL();
        this.c.LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        boolean z;
        MomentPageStage momentPageStage;
        NowCameraController nowCameraController;
        NowCameraRecorder nowCameraRecorder;
        MutableLiveData mutableLiveData;
        NotesMomentTabChangedEvent notesMomentTabChangedEvent;
        int i = this.g + 1;
        this.g = i;
        if (i > 1) {
            z = true;
        } else {
            z = false;
        }
        NotesMomentTab curTab = null;
        if ((z || this.i) && LIZ()) {
            C1771850w6G.LJII("NowCameraLifeManager onResume -> auto open");
            this.c.LIZ(0L, 0L, false, true);
            this.b.il1(false);
        } else {
            C1771850w6G.LJII("NowCameraLifeManager onResume -> disposeLoadFrame");
            NowCameraController nowCameraController2 = this.c;
            Disposable disposable = nowCameraController2.e;
            if (disposable != null) {
                disposable.dispose();
            }
            nowCameraController2.e = null;
        }
        this.i = false;
        NowCameraStageViewModel nowCameraStageViewModel = this.h;
        if (nowCameraStageViewModel != null && (momentPageStage = nowCameraStageViewModel.d) != null) {
            int i2 = C1771750w66.LIZ[momentPageStage.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    NowCameraStageViewModel nowCameraStageViewModel2 = this.h;
                    if (nowCameraStageViewModel2 != null && (mutableLiveData = nowCameraStageViewModel2.k) != null && (notesMomentTabChangedEvent = (NotesMomentTabChangedEvent) mutableLiveData.getValue()) != null) {
                        curTab = notesMomentTabChangedEvent.getCurTab();
                    }
                    if (curTab == NotesMomentTab.AUDIO && (nowCameraController = this.b.x) != null && (nowCameraRecorder = nowCameraController.b) != null) {
                        nowCameraRecorder.LJJIIJ(AFLambdaS333S0000000_35.get$arr$(24));
                        return;
                    }
                    return;
                }
                return;
            }
            NowCameraStageViewModel nowCameraStageViewModel3 = this.h;
            if (nowCameraStageViewModel3 == null) {
                return;
            }
            nowCameraStageViewModel3.bl1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1771700w61(LifecycleOwner lifecycleOwner, NowShootViewModel shootViewModel, NowCameraController cameraController, NowPublishViewModel nowPublishViewModel, Function0<Boolean> isAutoLifeDisableBlock, Function1<? super Boolean, Boolean> openCameraInterceptor) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(shootViewModel, "shootViewModel");
        Intrinsics.checkNotNullParameter(cameraController, "cameraController");
        Intrinsics.checkNotNullParameter(isAutoLifeDisableBlock, "isAutoLifeDisableBlock");
        Intrinsics.checkNotNullParameter(openCameraInterceptor, "openCameraInterceptor");
        this.a = lifecycleOwner;
        this.b = shootViewModel;
        this.c = cameraController;
        this.d = nowPublishViewModel;
        this.e = isAutoLifeDisableBlock;
        this.f = openCameraInterceptor;
    }
}
