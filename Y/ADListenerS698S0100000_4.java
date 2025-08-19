package Y;

import X.AnonymousClass1463;
import X.C1093670eSQ;
import X.C1351460lAD;
import X.C2145808Mb;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.album.als.search.AlbumSearchEntranceComponent;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.VoipBottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment;
import com.ss.android.ugc.aweme.longvideo.vm.LongVideoFeedItemFragmentVM;
import com.ss.android.ugc.aweme.longvideoplus.highlights.HighlightListDialogFragment;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.aicreation.LoadingController;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes45.dex */
public class ADListenerS698S0100000_4 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        switch (this.$t) {
            case 0:
                onDismiss$0(this, dialogInterface);
                break;
            case 1:
                onDismiss$1(this, dialogInterface);
                break;
            case 2:
                onDismiss$2(this, dialogInterface);
                break;
            case 3:
                onDismiss$3(this, dialogInterface);
                break;
            case 4:
                onDismiss$4(this, dialogInterface);
                break;
            case 5:
                onDismiss$5(this, dialogInterface);
                break;
            case 6:
                onDismiss$6(this, dialogInterface);
                break;
            case 7:
                onDismiss$7(this, dialogInterface);
                break;
            case 8:
                onDismiss$8(this, dialogInterface);
                break;
            case 9:
                onDismiss$9(this, dialogInterface);
                break;
            case 10:
                onDismiss$10(this, dialogInterface);
                break;
            case 11:
                onDismiss$11(this, dialogInterface);
                break;
            case 12:
                onDismiss$12(this, dialogInterface);
                break;
        }
    }

    public static final void onDismiss$0(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        ((Function0) aDListenerS698S0100000_4.l0).invoke();
    }

    public static final void onDismiss$3(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        ((FragmentActivity) aDListenerS698S0100000_4.l0).finish();
    }

    public ADListenerS698S0100000_4(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$12(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        CoroutineScopeKt.cancel$default(((LoadingController) aDListenerS698S0100000_4.l0).LIZIZ, null, 1, null);
    }

    public static final void onDismiss$4(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        ((VoipBottomSheetDialog) aDListenerS698S0100000_4.l0).source.trySetResult(0);
    }

    public static final void onDismiss$6(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        C2145808Mb.LIZ(((VideoItemParams) aDListenerS698S0100000_4.l0).feedItemFragment).g = false;
    }

    public static final void onDismiss$8(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        C2145808Mb.LIZ(((VideoItemParams) aDListenerS698S0100000_4.l0).feedItemFragment).g = false;
    }

    public static final void onDismiss$1(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        Job job = ((AlbumSearchEntranceComponent) aDListenerS698S0100000_4.l0).d.element;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    public static final void onDismiss$11(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        if (!((Activity) aDListenerS698S0100000_4.l0).isFinishing()) {
            ((Activity) aDListenerS698S0100000_4.l0).finish();
        }
    }

    public static final void onDismiss$5(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        final GroupCreateBottomSheetFragment groupCreateBottomSheetFragment = (GroupCreateBottomSheetFragment) aDListenerS698S0100000_4.l0;
        groupCreateBottomSheetFragment.H.postDelayed(new Runnable() { // from class: X.07qe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity activity = groupCreateBottomSheetFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }, 200L);
    }

    public static final void onDismiss$7(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        ALog.i("lv_feed_share_tag", "dismiss detail panel.");
        C2145808Mb.LIZ(((VideoItemParams) aDListenerS698S0100000_4.l0).feedItemFragment).g = false;
    }

    public static final void onDismiss$2(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        int i;
        C1093670eSQ c1093670eSQ = (C1093670eSQ) aDListenerS698S0100000_4.l0;
        c1093670eSQ.getClass();
        CrashlyticsWrapper.log(4, "DislikeAwemeEvent", "AwemeShare post Event from onDismiss");
        Activity activity = c1093670eSQ.a;
        if (activity != null) {
            if (activity instanceof IMainActivity) {
                i = 1;
            } else if (activity instanceof AnonymousClass1463) {
                i = 2;
            } else {
                i = -1;
            }
            EventBusWrapper.post(new C1351460lAD(false, i, 5, activity.hashCode()));
        }
    }

    public static final void onDismiss$9(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        ((LongVideoFeedItemFragmentVM) aDListenerS698S0100000_4.l0).g = false;
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            ((LongVideoFeedItemFragmentVM) aDListenerS698S0100000_4.l0).Yk1().setValue(Boolean.TRUE);
        }
        ALog.i("lv_feed_share_tag", "dismiss resolution dialog.");
    }

    public static final void onDismiss$10(ADListenerS698S0100000_4 aDListenerS698S0100000_4, DialogInterface dialogInterface) {
        Dialog dialog;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        HighlightListDialogFragment highlightListDialogFragment = (HighlightListDialogFragment) aDListenerS698S0100000_4.l0;
        if (highlightListDialogFragment.needScale) {
            if (highlightListDialogFragment.ignoreExeExitAnimOnce) {
                highlightListDialogFragment.ignoreExeExitAnimOnce = false;
                return;
            }
            if (!highlightListDialogFragment.needShowCommentWhenDismiss && (dialog = highlightListDialogFragment.getDialog()) != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "alpha", 1.0f, 0.97f);
                objectAnimatorOfFloat.setDuration(150L);
                objectAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4((HighlightListDialogFragment) aDListenerS698S0100000_4.l0, 129));
                objectAnimatorOfFloat.start();
            }
        }
    }
}
