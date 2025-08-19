package X;

import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.AbsLessonListPresenter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListPresenterParams;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wyl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845080Wyl extends AbsLessonListPresenter implements InterfaceC2362161HRz {
    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // X.C843420Ww5, com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C842180Wu5.LJIILL(this, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C845080Wyl(LessonListPresenterParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.AbsLessonListPresenter, X.C843420Ww5, X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        super.s0(qModel);
        if (z0() != LessonListSourceType.ONLY_CATEGORY) {
            C842180Wu5.LJIILJJIL(this, this);
        }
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer videoStateInquirer, String str, EPPlayerState currentState, EPPlayerState targetState) {
        LessonVideoPlayState lessonVideoPlayStateLIZJ;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(targetState, "targetState");
        C844740WyD.LIZ(videoStateInquirer, currentState, targetState);
        LessonState lessonStateE0 = e0();
        HashMap map = new HashMap();
        try {
            InterfaceC847830X7q<InterfaceC844280WxT> data = v0().getData();
            if (lessonStateE0 != null) {
                if (Intrinsics.areEqual(p0(), Boolean.TRUE)) {
                    lessonVideoPlayStateLIZJ = C845110Wyo.LIZJ(targetState);
                    if (lessonVideoPlayStateLIZJ == LessonVideoPlayState.NOT_PLAYED) {
                        lessonVideoPlayStateLIZJ = LessonVideoPlayState.PAUSE;
                    }
                } else {
                    lessonVideoPlayStateLIZJ = C845110Wyo.LIZJ(targetState);
                }
                for (IndexedValue indexedValue : CollectionsKt___CollectionsKt.withIndex(data.getData())) {
                    int index = indexedValue.getIndex();
                    InterfaceC844280WxT interfaceC844280WxT = (InterfaceC844280WxT) indexedValue.getValue();
                    if (Intrinsics.areEqual(interfaceC844280WxT.getUniqueId(), lessonStateE0.getUniqueId()) && (interfaceC844280WxT instanceof LessonState) && ((LessonState) interfaceC844280WxT).getPlayState() != lessonVideoPlayStateLIZJ) {
                        map.put(Integer.valueOf(index), lessonStateE0.copy(lessonStateE0.uniqueId, lessonStateE0.courseId, lessonStateE0.title, lessonStateE0.timeInfo, lessonStateE0.sequence, lessonStateE0.studyStatus, lessonVideoPlayStateLIZJ, lessonStateE0.parentCategory, lessonStateE0.video, lessonStateE0.history, lessonStateE0.teacherInfo, lessonStateE0.lessonStatus, lessonStateE0.trial, lessonStateE0.unitId, lessonStateE0.noteInfo, lessonStateE0.liveRoomSchema, lessonStateE0.lessonType));
                    }
                    if (!Intrinsics.areEqual(interfaceC844280WxT.getUniqueId(), lessonStateE0.getUniqueId()) && (interfaceC844280WxT instanceof LessonState)) {
                        LessonVideoPlayState playState = ((LessonState) interfaceC844280WxT).getPlayState();
                        LessonVideoPlayState lessonVideoPlayState = LessonVideoPlayState.NOT_PLAYED;
                        if (playState != lessonVideoPlayState) {
                            LessonState lessonState = (LessonState) interfaceC844280WxT;
                            map.put(Integer.valueOf(index), lessonState.copy(lessonState.uniqueId, lessonState.courseId, lessonState.title, lessonState.timeInfo, lessonState.sequence, lessonState.studyStatus, lessonVideoPlayState, lessonState.parentCategory, lessonState.video, lessonState.history, lessonState.teacherInfo, lessonState.lessonStatus, lessonState.trial, lessonState.unitId, lessonState.noteInfo, lessonState.liveRoomSchema, lessonState.lessonType));
                        }
                    }
                }
            } else {
                for (IndexedValue indexedValue2 : CollectionsKt___CollectionsKt.withIndex(data.getData())) {
                    int index2 = indexedValue2.getIndex();
                    InterfaceC844280WxT interfaceC844280WxT2 = (InterfaceC844280WxT) indexedValue2.getValue();
                    if (interfaceC844280WxT2 instanceof LessonState) {
                        LessonVideoPlayState playState2 = ((LessonState) interfaceC844280WxT2).getPlayState();
                        LessonVideoPlayState lessonVideoPlayState2 = LessonVideoPlayState.NOT_PLAYED;
                        if (playState2 != lessonVideoPlayState2) {
                            LessonState lessonState2 = (LessonState) interfaceC844280WxT2;
                            map.put(Integer.valueOf(index2), lessonState2.copy(lessonState2.uniqueId, lessonState2.courseId, lessonState2.title, lessonState2.timeInfo, lessonState2.sequence, lessonState2.studyStatus, lessonVideoPlayState2, lessonState2.parentCategory, lessonState2.video, lessonState2.history, lessonState2.teacherInfo, lessonState2.lessonStatus, lessonState2.trial, lessonState2.unitId, lessonState2.noteInfo, lessonState2.liveRoomSchema, lessonState2.lessonType));
                        }
                    }
                }
            }
            if (!map.isEmpty()) {
                for (Map.Entry entry : map.entrySet()) {
                    data.LIZLLL(((Number) entry.getKey()).intValue(), entry.getValue());
                }
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.les.pre68.lis.les1", "uplsta1", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C844080Wx9.LIZJ("Classroom", e);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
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
}
