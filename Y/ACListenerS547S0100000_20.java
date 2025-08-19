package Y;

import X.C0UYW;
import X.C844120WxD;
import X.InterfaceC828610WVs;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment;
import com.bytedance.ies.ugc.aweme.classroom.course.video.topbar.feedback.ClassroomFeedbackViewModel;
import com.bytedance.ies.ugc.aweme.classroom.vm.ClassroomPageState;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentRecordBtnModule2;
import com.ss.android.ugc.aweme.live.LiveMediaRecordActivity;
import com.ss.android.ugc.aweme.utils.FactoryPermissionUtils;
import java.util.Map;

/* loaded from: classes14.dex */
public class ACListenerS547S0100000_20 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS547S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS547S0100000_20 aCListenerS547S0100000_20, DialogInterface dialogInterface, int i) {
        ((Activity) ((Context) aCListenerS547S0100000_20.l0)).finish();
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS547S0100000_20 aCListenerS547S0100000_20, DialogInterface dialogInterface, int i) {
        DialogInterface.OnCancelListener onCancelListener = (DialogInterface.OnCancelListener) aCListenerS547S0100000_20.l0;
        dialogInterface.dismiss();
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialogInterface);
        }
    }

    public static final void onClick$2(ACListenerS547S0100000_20 aCListenerS547S0100000_20, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC828610WVs interfaceC828610WVs = (InterfaceC828610WVs) aCListenerS547S0100000_20.l0;
        if (interfaceC828610WVs != null) {
            interfaceC828610WVs.LIZ(i);
        }
    }

    public static final void onClick$3(ACListenerS547S0100000_20 aCListenerS547S0100000_20, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        InterfaceC828610WVs interfaceC828610WVs = (InterfaceC828610WVs) aCListenerS547S0100000_20.l0;
        if (interfaceC828610WVs != null) {
            interfaceC828610WVs.LIZ(i);
        }
    }

    public static final void onClick$6(ACListenerS547S0100000_20 aCListenerS547S0100000_20, DialogInterface dialogInterface, int i) {
        C844120WxD.LJIIIZ((Map) aCListenerS547S0100000_20.l0, false, true);
    }

    public static final void onClick$7(ACListenerS547S0100000_20 aCListenerS547S0100000_20, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity(((AudioCommentRecordBtnModule2) aCListenerS547S0100000_20.l0).e.b);
    }

    public static final void onClick$8(ACListenerS547S0100000_20 aCListenerS547S0100000_20, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((LiveMediaRecordActivity) aCListenerS547S0100000_20.l0).finish();
    }

    public static final void onClick$9(ACListenerS547S0100000_20 aCListenerS547S0100000_20, DialogInterface dialogInterface, int i) {
        FactoryPermissionUtils.openSettingActivity((Activity) aCListenerS547S0100000_20.l0);
        ((Activity) aCListenerS547S0100000_20.l0).finish();
    }

    public static final void onClick$4(ACListenerS547S0100000_20 aCListenerS547S0100000_20, DialogInterface dialogInterface, int i) {
        C844120WxD.LJII("click", "cancel", ((AbsCourseContainerFragment) aCListenerS547S0100000_20.l0).getRootViewModel().Zk1());
        FragmentActivity activity = ((AbsCourseContainerFragment) aCListenerS547S0100000_20.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onClick$5(ACListenerS547S0100000_20 aCListenerS547S0100000_20, DialogInterface dialogInterface, int i) {
        Long lValueOf;
        String str = ((C0UYW) ((BaseStateViewModel) ((AbsCourseContainerFragment) aCListenerS547S0100000_20.l0).f.getValue()).hl1()).LIZIZ;
        if (str.length() == 0) {
            ClassroomFeedbackViewModel classroomFeedbackViewModel = (ClassroomFeedbackViewModel) ((AbsCourseContainerFragment) aCListenerS547S0100000_20.l0).f.getValue();
            Course course = ((ClassroomPageState) ((BaseStateViewModel) ((AbsCourseContainerFragment) aCListenerS547S0100000_20.l0).e.getValue()).hl1()).getCourse();
            if (course != null) {
                lValueOf = Long.valueOf(course.getCourseId());
            } else {
                lValueOf = null;
            }
            classroomFeedbackViewModel.jl1(lValueOf);
            Context context = ((AbsCourseContainerFragment) aCListenerS547S0100000_20.l0).getContext();
            if (context == null) {
                return;
            }
            DuxToast.showText(context, R.string.__res_0x7f11145f);
            return;
        }
        SmartRouter.buildRoute(((AbsCourseContainerFragment) aCListenerS547S0100000_20.l0).getContext(), str).open();
        C844120WxD.LJII("click", "oncall", ((AbsCourseContainerFragment) aCListenerS547S0100000_20.l0).getRootViewModel().Zk1());
        FragmentActivity activity = ((AbsCourseContainerFragment) aCListenerS547S0100000_20.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
