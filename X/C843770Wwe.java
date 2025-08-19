package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelLazy;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.mob.CourseCommonLogPresenter$observerCourseInfoChange$1$3;
import com.bytedance.ies.ugc.aweme.classroom.mob.CourseCommonLogPresenter$observerLessonSwitch$1$2;
import com.bytedance.ies.ugc.aweme.classroom.outline.OutlineOperationViewModel;
import com.bytedance.ies.ugc.aweme.classroom.player.EPVideoView;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0Wwe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843770Wwe extends AbstractC843410Ww4 implements LifecycleEventObserver, InterfaceC2362161HRz, C1HS4 {

    /* renamed from: m, reason: collision with root package name */
    public boolean f2413m;
    public Long o;
    public String q;
    public boolean n = true;
    public final ViewModelLazy p = new ViewModelLazy(Reflection.getOrCreateKotlinClass(OutlineOperationViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, CameraPositionSearchWaitTime.DEFAULT), AFLambdaS318S0000000_20.get$arr$(82), 0);

    @Override // X.C1HS4
    public final void LJZL(EPVideoView ePVideoView, String str, boolean z) {
    }

    @Override // X.C1HS4
    public final void LLLZZ(EPVideoView ePVideoView, String str, boolean z) {
    }

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    public final String v0() {
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null && videoStateInquirer.isFullScreen()) {
            return "course_play";
        }
        return "course_play_detail_page";
    }

    public final String getEnterFrom() {
        InterfaceC842820Wv7 videoStateInquirer;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ != null && (videoStateInquirer = interfaceC843780WwfLIZIZ.getVideoStateInquirer()) != null && videoStateInquirer.isFullScreen()) {
            return "course_play_detail_page";
        }
        return o0().Zk1().get("enter_from");
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ;
        super.onUnBind();
        C842180Wu5.LJIILL(this, this);
        x0(null, null);
        QPresenterKt.getActivity(this).getLifecycle().removeObserver(this);
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        if ((fragmentActivityActivity instanceof FragmentActivity) && fragmentActivityActivity != null && (interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this)) != null) {
            Lifecycle lifecycle = fragmentActivityActivity.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            interfaceC843780WwfLIZIZ.LJI(lifecycle, this);
        }
    }

    @Override // X.C1HS4
    public final void LLJL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void LLZLLLL(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void l(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ;
        this.q = o0().Zk1().get("enter_from");
        C842180Wu5.LJIILJJIL(this, this);
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        if ((fragmentActivityActivity instanceof FragmentActivity) && fragmentActivityActivity != null && (interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this)) != null) {
            Lifecycle lifecycle = fragmentActivityActivity.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            interfaceC843780WwfLIZIZ.LIZJ(lifecycle, this);
        }
        QPresenterKt.getActivity(this).getLifecycle().addObserver(this);
        AbstractC374180Eez.cl1(m0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.mob.CourseCommonLogPresenter$observerCourseInfoChange$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).getCourse();
            }
        }, new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.mob.CourseCommonLogPresenter$observerCourseInfoChange$1$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).getEpStudentUidStr();
            }
        }, false, new CourseCommonLogPresenter$observerCourseInfoChange$1$3(this, null), 124);
        AbstractC374180Eez.dl1(m0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.mob.CourseCommonLogPresenter$observerLessonSwitch$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassroomPageState) obj).getCurrentLesson();
            }
        }, false, false, null, new CourseCommonLogPresenter$observerLessonSwitch$1$2(this, null), 62);
    }

    @Override // X.C1HS4
    public final void LLLLLLJ(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void LLLZLL(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.C1HS4
    public final void w(LifecycleOwner owner, InterfaceC843780Wwf interfaceC843780Wwf) {
        Intrinsics.checkNotNullParameter(owner, "owner");
    }

    @Override // X.C1HS4
    public final void LLLLLLLLL(EPVideoView ePVideoView, boolean z) {
        if (z) {
            x0(null, null);
            C843710WwY.bl1(o0(), null, null, null, "backstage", 47);
        } else {
            w0(null, null);
            C843710WwY.bl1(o0(), null, null, null, "forestage", 47);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C277430AnK.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                x0(null, null);
                return;
            }
            return;
        }
        w0(null, null);
    }

    public final void w0(String pageName, String str) {
        if (this.f2413m && this.o == null) {
            this.o = Long.valueOf(System.currentTimeMillis());
            HashMap<String, String> commonParams = o0().Zk1();
            if (pageName == null) {
                pageName = v0();
            }
            if (str == null) {
                str = getEnterFrom();
            }
            Intrinsics.checkNotNullParameter(commonParams, "commonParams");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            C842870WvC c842870WvC = new C842870WvC();
            c842870WvC.LJ(commonParams);
            InterfaceC842860WvB.LIZ.getClass();
            c842870WvC.LIZLLL("page_name", pageName, C842850WvA.LIZIZ);
            if (str != null) {
                InterfaceC842860WvB.LIZ.getClass();
                c842870WvC.LIZLLL("enter_from", str, C842850WvA.LIZIZ);
            }
            C843850Wwm.LIZ("ep_enter_page", c842870WvC.LIZ);
        }
    }

    public final void x0(String pageName, String str) {
        if (this.f2413m) {
            Long l = this.o;
            if (l != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
                if (pageName == null) {
                    pageName = v0();
                }
                HashMap<String, String> commonParams = o0().Zk1();
                if (str == null) {
                    str = getEnterFrom();
                }
                Intrinsics.checkNotNullParameter(pageName, "pageName");
                Intrinsics.checkNotNullParameter(commonParams, "commonParams");
                C842870WvC c842870WvC = new C842870WvC();
                c842870WvC.LJ(commonParams);
                String strValueOf = String.valueOf(jCurrentTimeMillis);
                InterfaceC842860WvB.LIZ.getClass();
                c842870WvC.LIZLLL("stay_time", strValueOf, C842850WvA.LIZIZ);
                InterfaceC842860WvB.LIZ.getClass();
                c842870WvC.LIZLLL("page_name", pageName, C842850WvA.LIZIZ);
                if (str != null) {
                    InterfaceC842860WvB.LIZ.getClass();
                    c842870WvC.LIZLLL("enter_from", str, C842850WvA.LIZIZ);
                }
                C843850Wwm.LIZ("ep_leave_page", c842870WvC.LIZ);
            }
            this.o = null;
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 interfaceC842820Wv7, String str, FirstFrameEvent firstFrameEvent) {
        C844740WyD.LIZIZ(interfaceC842820Wv7, firstFrameEvent);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (z) {
            x0("course_play_detail_page", this.q);
            w0("course_play", "course_play_detail_page");
        } else {
            x0("course_play", "course_play_detail_page");
            w0("course_play_detail_page", this.q);
        }
        C843710WwY c843710WwYO0 = o0();
        C843590WwM c843590WwM = OrientationType.Companion;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        c843590WwM.getClass();
        C843710WwY.bl1(c843710WwYO0, null, null, C843590WwM.LIZ(interfaceC843780WwfLIZIZ), null, 55);
    }
}
