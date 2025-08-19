package X;

import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.dux.tools.SimpleColorFilter;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.bean.ImageInfo;
import com.bytedance.ies.ugc.aweme.classroom.course.audio.AudioFullScreenTitlePresenter$subscribeLessonSwitch$1$2;
import com.bytedance.ies.ugc.aweme.classroom.course.video.play.PlayingLayersUIModule;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0Wtx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842100Wtx extends AbstractC843410Ww4 implements OnTitleBarClickListener, InterfaceC2362161HRz {
    @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
    public final void onEndBtnClick(View view) {
    }

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C842180Wu5.LJIILL(this, this);
    }

    public final DuxTextView v0() {
        return (DuxTextView) getQuery().find(R.id.a9c).viewNullable();
    }

    @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
    public final void onBackClick(View view) {
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ != null) {
            interfaceC843780WwfLIZIZ.LJII(true);
        }
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        String strLIZ;
        String strLIZ2;
        String studyExpireTimeCopywriterPlans;
        long expireTime;
        String title;
        TextView textView;
        List<ImageInfo> squareCover;
        List<ImageInfo> squareCoverBlur;
        ImageView backBtn;
        InterfaceC843780Wwf interfaceC843780WwfLIZIZ = C842180Wu5.LIZIZ(this);
        if (interfaceC843780WwfLIZIZ != null) {
            interfaceC843780WwfLIZIZ.LJIILIIL(this);
        }
        DuxTextTitleBar duxTextTitleBar = (DuxTextTitleBar) getQuery().find(R.id.a8_).viewNullable();
        if (duxTextTitleBar != null) {
            duxTextTitleBar.setOnTitleBarClickListener(this);
        }
        DuxTextTitleBar duxTextTitleBar2 = (DuxTextTitleBar) getQuery().find(R.id.a8_).viewNullable();
        if (duxTextTitleBar2 != null && (backBtn = duxTextTitleBar2.getBackBtn()) != null) {
            backBtn.setColorFilter(new SimpleColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(backBtn.getContext(), R.color.ConstTextInverse)));
        }
        Course course = m0().hl1().getCourse();
        if (course != null && (squareCoverBlur = course.getSquareCoverBlur()) != null) {
            strLIZ = C409020Fu5.LIZ(squareCoverBlur);
        } else {
            strLIZ = null;
        }
        Course course2 = m0().hl1().getCourse();
        if (course2 != null && (squareCover = course2.getSquareCover()) != null) {
            strLIZ2 = C409020Fu5.LIZ(squareCover);
        } else {
            strLIZ2 = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZ);
        lightenImageRequestBuilderLoad.into((SmartImageView) getQuery().find(R.id.a7_).viewNullable());
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load((Object) strLIZ2);
        lightenImageRequestBuilderLoad2.into((SmartImageView) getQuery().find(R.id.a8__res_0x7f0a0c1f).viewNullable());
        lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad2.display();
        LessonState lessonStateE0 = e0();
        if (lessonStateE0 != null && (title = lessonStateE0.getTitle()) != null && (textView = (TextView) getQuery().find(R.id.a9b).viewNullable()) != null) {
            textView.setText(title);
        }
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.audio.AudioFullScreenTitlePresenter$subscribeLessonSwitch$1$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new AudioFullScreenTitlePresenter$subscribeLessonSwitch$1$2(this, null), 60);
        Course course3 = m0().hl1().getCourse();
        if (course3 != null && (studyExpireTimeCopywriterPlans = course3.getStudyExpireTimeCopywriterPlans()) != null && studyExpireTimeCopywriterPlans.length() != 0) {
            DuxTextView duxTextViewV0 = v0();
            if (duxTextViewV0 != null) {
                duxTextViewV0.setText(studyExpireTimeCopywriterPlans);
            }
            Course course4 = m0().hl1().getCourse();
            if (course4 != null) {
                expireTime = course4.getExpireTime() * 1000;
            } else {
                expireTime = 0;
            }
            long jCurrentTimeMillis = expireTime - System.currentTimeMillis();
            if (jCurrentTimeMillis <= 0) {
                DuxTextView duxTextViewV02 = v0();
                if (duxTextViewV02 != null) {
                    duxTextViewV02.setTextColor(-119723);
                }
                DuxTextView duxTextViewV03 = v0();
                if (duxTextViewV03 != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    gradientDrawable.setColor(268315733);
                    duxTextViewV03.setBackground(gradientDrawable);
                }
            } else if (jCurrentTimeMillis <= 604800000) {
                DuxTextView duxTextViewV04 = v0();
                if (duxTextViewV04 != null) {
                    duxTextViewV04.setTextColor(-340459);
                }
                DuxTextView duxTextViewV05 = v0();
                if (duxTextViewV05 != null) {
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setCornerRadius(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    gradientDrawable2.setColor(536530453);
                    duxTextViewV05.setBackground(gradientDrawable2);
                }
            } else {
                DuxTextView duxTextViewV06 = v0();
                if (duxTextViewV06 != null) {
                    duxTextViewV06.setTextColor(-2130706433);
                }
                DuxTextView duxTextViewV07 = v0();
                if (duxTextViewV07 != null) {
                    GradientDrawable gradientDrawable3 = new GradientDrawable();
                    gradientDrawable3.setCornerRadius(TypedValue.applyDimension(1, 2.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    gradientDrawable3.setColor(234881023);
                    duxTextViewV07.setBackground(gradientDrawable3);
                }
            }
            DuxTextView duxTextViewV08 = v0();
            if (duxTextViewV08 != null) {
                duxTextViewV08.setVisibility(0);
                return;
            }
            return;
        }
        DuxTextView duxTextViewV09 = v0();
        if (duxTextViewV09 == null) {
            return;
        }
        duxTextViewV09.setVisibility(8);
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
        if (!z) {
            getQContext().getUiManager().setVisibility(PlayingLayersUIModule.class, 0);
        }
    }
}
