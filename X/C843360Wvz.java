package X;

import Y.ACListenerS33S0200000_20;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.tools.constant.LessonType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar.FullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonOperationState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.utils.VideoSizeUtil;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0Wvz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843360Wvz extends AbstractC843410Ww4 {
    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        View view = getQuery().find(R.id.bkx).view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS33S0200000_20(this, view, 15));
        LessonState lessonStateE0 = e0();
        if (lessonStateE0 != null) {
            v0(lessonStateE0);
        }
        AbstractC374180Eez.dl1(i0(), c0(), new PropertyReference1Impl() { // from class: com.bytedance.ies.ugc.aweme.classroom.course.video.bottombar.FullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((LessonOperationState) obj).getSwitchLesson();
            }
        }, false, false, null, new FullscreenButtonPresenter$updateBtnIconOnLessonSwitch$2$2(this, null), 62);
    }

    public final void v0(LessonState lessonState) {
        if (PadUtils.LIZJ() || lessonState.getLessonType() == LessonType.AudioLesson) {
            return;
        }
        Lazy lazy = VideoSizeUtil.LIZ;
        boolean zLIZJ = VideoSizeUtil.LIZJ(lessonState.getVideo());
        Query queryFind = getQuery().find(R.id.bkx);
        if (zLIZJ) {
            queryFind.image(R.drawable.__res_0x7f08103a);
        } else {
            queryFind.image(R.drawable.__res_0x7f081039);
        }
    }
}
