package X;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.ImageInfo;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import com.bytedance.ies.ugc.aweme.classroom.model.LiveLessonStatus;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.utils.OpenAppUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0WwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843630WwQ extends AbstractC843400Ww3<C843660WwT> {
    public final String r;
    public final String s;

    public C843630WwQ() {
        super(C843660WwT.class);
        this.r = "player_anim/classroom_live_lesson_living_anim.json";
        this.s = "com.bytedance.ep.android";
    }

    @Override // X.AbstractC843400Ww3
    public final void u0() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new View.OnClickListener() { // from class: X.04fQ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1196504fQ.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1196504fQ viewOnClickListenerC1196504fQ, View view) {
                String simpleName;
                viewOnClickListenerC1196504fQ.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1196504fQ.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.completed.l.LiveLessonPlayingPresenter$initView$1", "com_bytedance_ies_ugc_aweme_classroom_course_video_completed_live_LiveLessonPlayingPresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // X.AbstractC843400Ww3
    public final void s0(QModel qModel) {
        CharSequence completeLayerTips;
        LiveLessonStatus status;
        double dDoubleValue;
        Double dValueOf;
        boolean z;
        LiveLessonStatus status2;
        List<ImageInfo> squareCoverBlur;
        C843660WwT c843660WwT = (C843660WwT) qModel;
        if (c843660WwT != null) {
            LessonStatus lessonStatusLIZIZ = c843660WwT.LIZIZ();
            final String liveRoomSchema = null;
            if (lessonStatusLIZIZ != null && (status2 = lessonStatusLIZIZ.getStatus()) != null && status2 != LiveLessonStatus.UNKNOWN) {
                SmartImageView smartImageView = (SmartImageView) getQuery().find(R.id.o7r).view();
                Course course = m0().hl1().getCourse();
                if (course != null) {
                    squareCoverBlur = course.getSquareCoverBlur();
                } else {
                    squareCoverBlur = null;
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C843810Wwi.LIZ(squareCoverBlur));
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
            LessonStatus lessonStatusLIZIZ2 = c843660WwT.LIZIZ();
            int i = -1;
            boolean z2 = false;
            if (lessonStatusLIZIZ2 != null) {
                if (lessonStatusLIZIZ2 == LessonStatus.LIVE_LIVING) {
                    z = true;
                } else {
                    z = false;
                }
                LottieAnimationView lottieAnimationView = (LottieAnimationView) getQuery().find(R.id.m34).view();
                if (!Intrinsics.areEqual(lottieAnimationView.getAnimationName(), this.r)) {
                    if (lottieAnimationView.isAnimating()) {
                        lottieAnimationView.cancelAnimation();
                    }
                    lottieAnimationView.setRepeatCount(-1);
                    lottieAnimationView.setRepeatMode(1);
                    lottieAnimationView.setAnimation(this.r);
                }
                if (z) {
                    if (!lottieAnimationView.isAnimating()) {
                        lottieAnimationView.playAnimation();
                    }
                } else if (lottieAnimationView.isAnimating()) {
                    lottieAnimationView.cancelAnimation();
                }
                C829390WYs.LIZIZ(lottieAnimationView, z);
            }
            LessonStatus lessonStatusLIZIZ3 = c843660WwT.LIZIZ();
            TextView textView = (TextView) getQuery().find(R.id.o7s).view();
            String strRelease = "";
            if (lessonStatusLIZIZ3 == null || (completeLayerTips = lessonStatusLIZIZ3.getCompleteLayerTips()) == null) {
                completeLayerTips = "";
            }
            textView.setText(completeLayerTips);
            LessonStatus lessonStatusLIZIZ4 = c843660WwT.LIZIZ();
            if (lessonStatusLIZIZ4 != null) {
                status = lessonStatusLIZIZ4.getStatus();
            } else {
                status = null;
            }
            LessonState lessonState = c843660WwT.a;
            if (lessonState != null && (dValueOf = Double.valueOf(lessonState.getTimeInfo())) != null) {
                dDoubleValue = dValueOf.doubleValue();
            } else {
                dDoubleValue = 0.0d;
            }
            long j = (long) (dDoubleValue * 1000);
            if (status != LiveLessonStatus.UNKNOWN && status != LiveLessonStatus.HAS_PLAYBACK) {
                TextView textView2 = (TextView) getQuery().find(R.id.mv__res_0x7f0a56ae).view();
                if (status != null) {
                    i = C843650WwS.LIZ[status.ordinal()];
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                strRelease = getQContext().context().getString(R.string.__res_0x7f111471);
                                Intrinsics.checkNotNull(strRelease);
                            }
                        } else {
                            strRelease = getQContext().context().getString(R.string.__res_0x7f111434);
                            Intrinsics.checkNotNull(strRelease);
                        }
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(getQContext().context().getString(R.string.__res_0x7f111435));
                        String str = new SimpleDateFormat("yyyy.MM.dd HH:mm", Locale.CHINA).format(new Date(j));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        sb.append(str);
                        sb.append('\n');
                        sb.append(getQContext().context().getString(R.string.__res_0x7f111472));
                        strRelease = StringBuilderCache.release(sb);
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(getQContext().context().getString(R.string.__res_0x7f111436));
                    String str2 = new SimpleDateFormat("yyyy.MM.dd HH:mm", Locale.CHINA).format(new Date(j));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    sb2.append(str2);
                    strRelease = StringBuilderCache.release(sb2);
                }
                textView2.setText(strRelease);
            }
            LessonStatus lessonStatusLIZIZ5 = c843660WwT.LIZIZ();
            LessonState lessonState2 = c843660WwT.a;
            if (lessonState2 != null) {
                liveRoomSchema = lessonState2.getLiveRoomSchema();
            }
            View view = getQuery().find(R.id.nv3).view();
            if (lessonStatusLIZIZ5 == LessonStatus.LIVE_LIVING) {
                z2 = true;
            }
            C829390WYs.LIZIZ(view, z2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.0WwR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC843640WwR.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC843640WwR viewOnClickListenerC843640WwR, View view2) {
                    String simpleName;
                    C843630WwQ c843630WwQ = viewOnClickListenerC843640WwR.a;
                    if (C439970H6y.LIZ(c843630WwQ.getQContext().context(), c843630WwQ.s)) {
                        String str3 = liveRoomSchema;
                        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                            OpenAppUtils.tryOpenByUrl(liveRoomSchema);
                        } else {
                            OpenAppUtils.tryOpenByPackage(viewOnClickListenerC843640WwR.a.s);
                        }
                    } else {
                        OpenAppUtils.tryOpenMarket(viewOnClickListenerC843640WwR.a.getQContext().context(), viewOnClickListenerC843640WwR.a.s);
                    }
                    C843630WwQ c843630WwQ2 = viewOnClickListenerC843640WwR.a;
                    c843630WwQ2.v0(c843630WwQ2.m0().hl1().getOrientationType(), "click");
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(viewOnClickListenerC843640WwR.toString());
                            sb3.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.completed.l.LiveLessonPlayingPresenter$setupJumpLogic$1$1", "com_bytedance_ies_ugc_aweme_classroom_course_video_completed_live_LiveLessonPlayingPresenter$setupJumpLogic$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            v0(m0().hl1().getOrientationType(), "show");
        }
    }

    public final void v0(OrientationType orientationType, String eventType) {
        String str;
        String str2;
        LessonState lessonStateE0 = e0();
        if (lessonStateE0 == null) {
            return;
        }
        LiveLessonStatus status = lessonStateE0.getLessonStatus().getStatus();
        if (lessonStateE0.getLessonStatus().getLessonType() == LessonType.LiveLesson && status != LiveLessonStatus.UNKNOWN && status != LiveLessonStatus.HAS_PLAYBACK) {
            if (orientationType.getInFullScreen()) {
                str = "course_play";
            } else {
                str = "course_play_detail_page";
            }
            int i = C843650WwS.LIZ[status.ordinal()];
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str2 = "no_begin";
                    } else {
                        str2 = "to_replay";
                    }
                } else {
                    str2 = "no_replay";
                }
            } else {
                str2 = "ing";
            }
            HashMap<String, String> commonParams = o0().Zk1();
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(commonParams, "commonParams");
            C842870WvC c842870WvC = new C842870WvC();
            InterfaceC842860WvB.LIZ.getClass();
            c842870WvC.LIZLLL("page_name", str, C842850WvA.LIZIZ);
            InterfaceC842860WvB.LIZ.getClass();
            c842870WvC.LIZLLL("live_type", str2, C842850WvA.LIZIZ);
            InterfaceC842860WvB.LIZ.getClass();
            c842870WvC.LIZLLL("event_type", eventType, C842850WvA.LIZIZ);
            c842870WvC.LJ(commonParams);
            C843850Wwm.LIZ("ep_live_message", c842870WvC.LIZ);
        }
    }
}
