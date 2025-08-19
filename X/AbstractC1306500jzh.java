package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1306500jzh extends FrameLayout {
    public final String a;
    public boolean b;
    public boolean c;
    public TextView d;
    public ImageView e;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public abstract void LIZLLL();

    public abstract void LJ();

    public abstract void LJFF();

    public abstract void LJI();

    public abstract void LJII();

    public final ImageView getMTabRefresh() {
        return this.e;
    }

    public final TextView getMTabTitle() {
        return this.d;
    }

    public final ImageView getRefreshTab() {
        return this.e;
    }

    public final String getTabType() {
        return this.a;
    }

    public final void setMTabRefresh(ImageView imageView) {
        this.e = imageView;
    }

    public final void setMTabTitle(TextView textView) {
        this.d = textView;
    }

    public final void setRefreshing(boolean z) {
        this.b = z;
    }

    public final void setTabSelected(boolean z) {
        this.c = z;
    }

    public final void setTextColor(int i) {
        TextView textView = this.d;
        if (textView != null) {
            textView.setTextColor(i);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.ho.bot16.tab.MainTab", "com_ss_android_ugc_aweme_teen_homepage_bottomview_tab_MainTab_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1306500jzh(Context context, String tabType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        this.a = tabType;
        setClipChildren(false);
    }
}
