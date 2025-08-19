package Y;

import X.AbstractC1832870xgg;
import X.C1303204wd;
import X.C394640FSp;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.widget.PreviewSelectTitleWidget;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.base.view.BigEmoticonHolder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.root.group.creategroup.CreateNewGroupInputBottomSheetDialog;
import com.ss.android.ugc.awemepushapi.dynamic.PushDynamicActionInfo;
import com.ss.android.ugc.push.permission_dialog.dynamic.BasePermissionDynamicFragment;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class ATListenerS443S0200000_2 implements View.OnTouchListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS443S0200000_2(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final boolean onTouch$0(ATListenerS443S0200000_2 aTListenerS443S0200000_2, View view, MotionEvent motionEvent) {
        View view2;
        PreviewSelectTitleWidget previewSelectTitleWidget = (PreviewSelectTitleWidget) aTListenerS443S0200000_2.l0;
        Context context = previewSelectTitleWidget.context;
        if (context != null && (view2 = previewSelectTitleWidget.contentView) != null) {
            C1303204wd.LIZ(context, (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1b9_res_0x7f0ab219));
        }
        ((View) aTListenerS443S0200000_2.l1).setFocusable(true);
        ((View) aTListenerS443S0200000_2.l1).setFocusableInTouchMode(true);
        ((View) aTListenerS443S0200000_2.l1).requestFocus();
        return false;
    }

    public static final boolean onTouch$1(ATListenerS443S0200000_2 aTListenerS443S0200000_2, View view, MotionEvent motionEvent) {
        if (((BigEmoticonHolder) aTListenerS443S0200000_2.l0).r2() == null) {
            return false;
        }
        BaseEmoji baseEmoji = ((BigEmoticonHolder) aTListenerS443S0200000_2.l0).c;
        if (baseEmoji == null) {
            CrashlyticsWrapper.catchException(new NullPointerException("baseEmoji null"));
            return false;
        }
        Function2 function2 = (Function2) aTListenerS443S0200000_2.l1;
        Intrinsics.checkNotNull(motionEvent);
        return ((Boolean) function2.invoke(baseEmoji, motionEvent)).booleanValue();
    }

    public static final boolean onTouch$4(ATListenerS443S0200000_2 aTListenerS443S0200000_2, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        return ((BasePermissionDynamicFragment) aTListenerS443S0200000_2.l0).onTouchOutSide(event, !Intrinsics.areEqual(((PushDynamicActionInfo) aTListenerS443S0200000_2.l1).getValue(), "false"));
    }

    public static final boolean onTouch$3(ATListenerS443S0200000_2 aTListenerS443S0200000_2, View view, MotionEvent motionEvent) {
        Object systemService;
        InputMethodManager inputMethodManager;
        View currentFocus;
        FragmentActivity activity = ((CreateNewGroupInputBottomSheetDialog) aTListenerS443S0200000_2.l0).getActivity();
        if (activity != null) {
            systemService = activity.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if (systemService instanceof InputMethodManager) {
            inputMethodManager = (InputMethodManager) systemService;
        } else {
            inputMethodManager = null;
        }
        if (motionEvent.getAction() == 0 && (currentFocus = ((CreateNewGroupInputBottomSheetDialog.InnerDialog) aTListenerS443S0200000_2.l1).getCurrentFocus()) != null && currentFocus.getWindowToken() != null && inputMethodManager != null) {
            View currentFocus2 = ((CreateNewGroupInputBottomSheetDialog.InnerDialog) aTListenerS443S0200000_2.l1).getCurrentFocus();
            Intrinsics.checkNotNull(currentFocus2);
            inputMethodManager.hideSoftInputFromWindow(currentFocus2.getWindowToken(), 2);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS443S0200000_2 aTListenerS443S0200000_2, View view, MotionEvent motionEvent) {
        Context context;
        Activity activity;
        Context context2;
        Activity activity2;
        DmtEditText dmtEditText;
        Activity activity3;
        Window window;
        C394640FSp c394640FSp = ((AbstractC1832870xgg) aTListenerS443S0200000_2.l0).d;
        Context context3 = null;
        if (c394640FSp != null) {
            context = c394640FSp.LIZ;
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity != null && (window = activity.getWindow()) != null && motionEvent != null && motionEvent.getAction() == 0) {
            AbstractC1832870xgg abstractC1832870xgg = (AbstractC1832870xgg) aTListenerS443S0200000_2.l0;
            Runnable runnable = (Runnable) aTListenerS443S0200000_2.l1;
            DmtEditText dmtEditText2 = abstractC1832870xgg.y;
            if (dmtEditText2 != null) {
                TimonTransmit.android_view_View_removeCallbacks(dmtEditText2, runnable);
            }
            abstractC1832870xgg.A.setValue(null);
            abstractC1832870xgg.A.setValue(abstractC1832870xgg.y);
            window.setSoftInputMode(abstractC1832870xgg.s);
        }
        C394640FSp c394640FSp2 = ((AbstractC1832870xgg) aTListenerS443S0200000_2.l0).d;
        if (c394640FSp2 != null) {
            context2 = c394640FSp2.LIZ;
        } else {
            context2 = null;
        }
        if ((context2 instanceof Activity) && (activity3 = (Activity) context2) != null && activity3.getWindow() != null && motionEvent != null && motionEvent.getAction() == 3) {
            ((AbstractC1832870xgg) aTListenerS443S0200000_2.l0).A.setValue(null);
        }
        C394640FSp c394640FSp3 = ((AbstractC1832870xgg) aTListenerS443S0200000_2.l0).d;
        if (c394640FSp3 != null) {
            context3 = c394640FSp3.LIZ;
        }
        if ((context3 instanceof Activity) && (activity2 = (Activity) context3) != null && activity2.getWindow() != null && motionEvent != null && motionEvent.getAction() == 1) {
            AbstractC1832870xgg abstractC1832870xgg2 = (AbstractC1832870xgg) aTListenerS443S0200000_2.l0;
            Runnable runnable2 = (Runnable) aTListenerS443S0200000_2.l1;
            DmtEditText dmtEditText3 = abstractC1832870xgg2.y;
            if (dmtEditText3 != null && !dmtEditText3.hasFocus() && (dmtEditText = abstractC1832870xgg2.y) != null) {
                TimonTransmit.android_view_View_postDelayed(dmtEditText, runnable2, 200L);
            }
        }
        return false;
    }
}
