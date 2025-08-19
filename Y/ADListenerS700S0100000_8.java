package Y;

import X.C0FP5;
import X.C0FUV;
import X.C395160FUp;
import android.content.DialogInterface;
import android.text.Editable;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.DialogType;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditActionsPresenter;
import com.bytedance.ies.ugc.aweme.classroom.note.NoteEditTitlePresenter;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.base.ui.MaxHeightScrollView;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.panel.CommonSubscribePanel;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.panel.CommonSubscribeSuccessPanel;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.panel.landscape.CommonSubscribeLandscapePanel;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ActiveSelectBottomSheetFragment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.reduce.ReduceRecommendBottomSheetFragment;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes54.dex */
public class ADListenerS700S0100000_8 implements DialogInterface.OnDismissListener {
    public final int $t;
    public Object l0;

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) throws JSONException {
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
        }
    }

    public ADListenerS700S0100000_8(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onDismiss$0(ADListenerS700S0100000_8 aDListenerS700S0100000_8, DialogInterface dialogInterface) {
        ((NoteEditActionsPresenter) aDListenerS700S0100000_8.l0).x0().ml1(DialogType.NONE);
    }

    public static final void onDismiss$1(ADListenerS700S0100000_8 aDListenerS700S0100000_8, DialogInterface dialogInterface) {
        ((NoteEditTitlePresenter) aDListenerS700S0100000_8.l0).x0().ml1(DialogType.NONE);
    }

    public static final void onDismiss$5(ADListenerS700S0100000_8 aDListenerS700S0100000_8, DialogInterface dialogInterface) {
        GroupCreateBottomSheetFragment groupCreateBottomSheetFragment = (GroupCreateBottomSheetFragment) aDListenerS700S0100000_8.l0;
        groupCreateBottomSheetFragment.v = null;
        groupCreateBottomSheetFragment.x = null;
        groupCreateBottomSheetFragment.E = null;
        groupCreateBottomSheetFragment.D = false;
    }

    public static final void onDismiss$6(ADListenerS700S0100000_8 aDListenerS700S0100000_8, DialogInterface dialogInterface) {
        final ActiveSelectBottomSheetFragment activeSelectBottomSheetFragment = (ActiveSelectBottomSheetFragment) aDListenerS700S0100000_8.l0;
        activeSelectBottomSheetFragment.u.postDelayed(new Runnable() { // from class: X.0Fbe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity activity = activeSelectBottomSheetFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }, 200L);
    }

    public static final void onDismiss$7(ADListenerS700S0100000_8 aDListenerS700S0100000_8, DialogInterface dialogInterface) {
        final ReduceRecommendBottomSheetFragment reduceRecommendBottomSheetFragment = (ReduceRecommendBottomSheetFragment) aDListenerS700S0100000_8.l0;
        reduceRecommendBottomSheetFragment.w.postDelayed(new Runnable() { // from class: X.0FbX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity activity = reduceRecommendBottomSheetFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }, 200L);
    }

    public static final void onDismiss$2(ADListenerS700S0100000_8 aDListenerS700S0100000_8, DialogInterface dialogInterface) throws JSONException {
        String str;
        Integer numValueOf;
        C0FUV c0fuv = ((CommonSubscribePanel) aDListenerS700S0100000_8.l0).panelParams;
        C0FUV c0fuv2 = null;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        if (c0fuv.LJII) {
            C0FUV c0fuv3 = ((CommonSubscribePanel) aDListenerS700S0100000_8.l0).panelParams;
            if (c0fuv3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                c0fuv3 = null;
            }
            CommonSubscribePanelTask commonSubscribePanelTask = c0fuv3.LIZJ;
            if (commonSubscribePanelTask != null) {
                commonSubscribePanelTask.LIZ(-2004, "面板关闭");
            }
        }
        ((CommonSubscribePanel) aDListenerS700S0100000_8.l0).mobMsgNoticePopClick();
        C0FUV c0fuv4 = ((CommonSubscribePanel) aDListenerS700S0100000_8.l0).panelParams;
        if (c0fuv4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv4 = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask2 = c0fuv4.LIZJ;
        if (commonSubscribePanelTask2 != null) {
            str = commonSubscribePanelTask2.LIZ;
        } else {
            str = null;
        }
        C0FUV c0fuv5 = ((CommonSubscribePanel) aDListenerS700S0100000_8.l0).panelParams;
        if (c0fuv5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv5 = null;
        }
        SubscribePop subscribePop = c0fuv5.LIZ;
        if (subscribePop != null) {
            numValueOf = Integer.valueOf(subscribePop.getPopType());
        } else {
            numValueOf = null;
        }
        C0FUV c0fuv6 = ((CommonSubscribePanel) aDListenerS700S0100000_8.l0).panelParams;
        if (c0fuv6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
        } else {
            c0fuv2 = c0fuv6;
        }
        C395160FUp.LIZIZ(numValueOf, str, c0fuv2.LJFF);
    }

    public static final void onDismiss$3(ADListenerS700S0100000_8 aDListenerS700S0100000_8, DialogInterface dialogInterface) throws JSONException {
        String str;
        C0FUV c0fuv = ((CommonSubscribeSuccessPanel) aDListenerS700S0100000_8.l0).panelParams;
        Integer numValueOf = null;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask = c0fuv.LIZJ;
        if (commonSubscribePanelTask != null) {
            commonSubscribePanelTask.LIZ(null, null);
        }
        C0FUV c0fuv2 = ((CommonSubscribeSuccessPanel) aDListenerS700S0100000_8.l0).panelParams;
        if (c0fuv2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv2 = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask2 = c0fuv2.LIZJ;
        if (commonSubscribePanelTask2 != null) {
            str = commonSubscribePanelTask2.LIZ;
        } else {
            str = null;
        }
        C0FUV c0fuv3 = ((CommonSubscribeSuccessPanel) aDListenerS700S0100000_8.l0).panelParams;
        if (c0fuv3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv3 = null;
        }
        SubscribePop subscribePop = c0fuv3.LIZ;
        if (subscribePop != null) {
            numValueOf = Integer.valueOf(subscribePop.getPopType());
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pop_id", str);
        jSONObject.put("pop_type", numValueOf);
        C395160FUp.LIZ("subscribe_result_pop_close", jSONObject);
    }

    public static final void onDismiss$4(ADListenerS700S0100000_8 aDListenerS700S0100000_8, DialogInterface dialogInterface) throws JSONException {
        String str;
        Integer numValueOf;
        C0FUV c0fuv = ((CommonSubscribeLandscapePanel) aDListenerS700S0100000_8.l0).panelParams;
        C0FUV c0fuv2 = null;
        if (c0fuv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv = null;
        }
        if (c0fuv.LJII) {
            C0FUV c0fuv3 = ((CommonSubscribeLandscapePanel) aDListenerS700S0100000_8.l0).panelParams;
            if (c0fuv3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("panelParams");
                c0fuv3 = null;
            }
            CommonSubscribePanelTask commonSubscribePanelTask = c0fuv3.LIZJ;
            if (commonSubscribePanelTask != null) {
                commonSubscribePanelTask.LIZ(-2004, "面板关闭");
            }
        }
        ((CommonSubscribeLandscapePanel) aDListenerS700S0100000_8.l0).mobMsgNoticePopClick();
        C0FUV c0fuv4 = ((CommonSubscribeLandscapePanel) aDListenerS700S0100000_8.l0).panelParams;
        if (c0fuv4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv4 = null;
        }
        CommonSubscribePanelTask commonSubscribePanelTask2 = c0fuv4.LIZJ;
        if (commonSubscribePanelTask2 != null) {
            str = commonSubscribePanelTask2.LIZ;
        } else {
            str = null;
        }
        C0FUV c0fuv5 = ((CommonSubscribeLandscapePanel) aDListenerS700S0100000_8.l0).panelParams;
        if (c0fuv5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
            c0fuv5 = null;
        }
        SubscribePop subscribePop = c0fuv5.LIZ;
        if (subscribePop != null) {
            numValueOf = Integer.valueOf(subscribePop.getPopType());
        } else {
            numValueOf = null;
        }
        C0FUV c0fuv6 = ((CommonSubscribeLandscapePanel) aDListenerS700S0100000_8.l0).panelParams;
        if (c0fuv6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelParams");
        } else {
            c0fuv2 = c0fuv6;
        }
        C395160FUp.LIZIZ(numValueOf, str, c0fuv2.LJFF);
    }

    public static final void onDismiss$8(ADListenerS700S0100000_8 aDListenerS700S0100000_8, DialogInterface dialogInterface) {
        Editable text;
        ViewTreeObserver viewTreeObserver;
        RelationLog.i("Social_Friends_MateApplyReplyDialog", "onDismiss");
        C0FP5 c0fp5 = (C0FP5) aDListenerS700S0100000_8.l0;
        c0fp5.getClass();
        RelationLog.i("Social_Friends_MateApplyReplyInputBodyController", "removeListeners");
        MaxHeightScrollView maxHeightScrollView = c0fp5.LJ;
        if (maxHeightScrollView != null && (viewTreeObserver = maxHeightScrollView.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver, c0fp5.LJIIJ);
        }
        EditText editText = ((C0FP5) aDListenerS700S0100000_8.l0).LIZJ;
        if (editText != null && (text = editText.getText()) != null) {
            text.clear();
        }
        DuxTextView duxTextView = ((C0FP5) aDListenerS700S0100000_8.l0).LJFF;
        if (duxTextView != null) {
            duxTextView.setText("");
        }
    }
}
