package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1BnL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219641BnL extends FrameLayout {
    public final List<View> a;
    public int b;
    public C2219651BnM c;

    public final void LIZIZ() {
        int i = this.b;
        if (i == -1) {
            return;
        }
        View viewLIZ = LIZ(i);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(4);
        }
        setVisibility(4);
        this.b = -1;
    }

    public final View LIZ(int i) {
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            return (View) ((ArrayList) this.a).get(i);
        }
        return null;
    }

    public void setEmptyViewMessage(String str) {
        View view = (View) ((ArrayList) this.a).get(1);
        if (view instanceof TextView) {
            ((TextView) view).setText(str);
        }
    }

    public void setErrorViewMessage(String str) {
        View view = (View) ((ArrayList) this.a).get(2);
        if (view instanceof TextView) {
            ((TextView) view).setText(str);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vis6.ui.sta12.DefaultStatusView", "com_ss_android_ugc_aweme_visionsearch_ui_status_DefaultStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setStatus(int i) {
        View viewLIZ;
        int i2 = this.b;
        if (i2 == i) {
            return;
        }
        if (i2 >= 0 && (viewLIZ = LIZ(i2)) != null) {
            viewLIZ.setVisibility(4);
        }
        if (i >= 0) {
            setVisibility(0);
            View viewLIZ2 = LIZ(i);
            if (viewLIZ2 != null) {
                viewLIZ2.setVisibility(0);
            }
        } else {
            setVisibility(4);
        }
        this.b = i;
    }

    public C2219641BnL(Context context) {
        super(context);
        ArrayList arrayList = new ArrayList(5);
        this.a = arrayList;
        this.b = -1;
        if (this.c == null) {
            Context context2 = getContext();
            C2219651BnM c2219651BnM = new C2219651BnM(context2);
            DmtLoadingLayout loadingView = c2219651BnM.LIZ.getLoadingView(context2);
            c2219651BnM.LIZIZ = loadingView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(loadingView, new FrameLayout.LayoutParams(-1, -1));
            c2219651BnM.LIZ.getErrorView(context2);
            TextView textView = new TextView(context2);
            textView.setText("加载失败");
            c2219651BnM.LIZLLL = textView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-1, -1));
            c2219651BnM.LIZ.LIZ(context2);
            TextView textView2 = new TextView(context2);
            textView2.setText("没有更多了");
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            textView2.setGravity(17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
            c2219651BnM.LIZJ = textView2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new FrameLayout.LayoutParams(-1, -1));
            this.c = c2219651BnM;
        }
        arrayList.clear();
        arrayList.add(this.c.LIZIZ);
        arrayList.add(this.c.LIZJ);
        arrayList.add(this.c.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        for (int i = 0; i < ((ArrayList) this.a).size(); i++) {
            View view = (View) ((ArrayList) this.a).get(i);
            if (view != null) {
                view.setVisibility(4);
                addView(view);
            }
        }
    }
}
