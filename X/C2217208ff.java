package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.photodraweeview.IIndicatorView;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2217208ff extends LinearLayout implements IIndicatorView {
    public List<String> a;
    public List<String> b;
    public int c;
    public int d;
    public DmtTextView e;
    public DmtTextView f;

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Ey(TransitionPagerAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i);
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        if (i != 0 && i != 2 && i != 3) {
            return;
        }
        setVisibility(8);
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2217208ff(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d01bd, this);
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Bg(TransitionPagerAdapter<?> adapter) {
        C207609165s c207609165s;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        List<String> list = null;
        if ((adapter instanceof C207609165s) && (c207609165s = (C207609165s) adapter) != null) {
            list = c207609165s.k;
        }
        this.b = list;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gal.com243", "com_ss_android_ugc_aweme_gallery_CommonDecorateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        String str;
        if (this.c <= 0) {
            setVisibility(8);
            return;
        }
        DmtTextView dmtTextView = this.e;
        int size = 0;
        if (dmtTextView != null) {
            String str2 = String.format("%d/%d", Arrays.copyOf(new Object[]{Integer.valueOf(i + 1), Integer.valueOf(this.c)}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            dmtTextView.setText(str2);
        }
        this.d = i;
        int i2 = i % this.c;
        List<String> list = this.a;
        if (list != null) {
            size = list.size();
        }
        if (i2 >= 0 && i2 < size) {
            DmtTextView dmtTextView2 = this.f;
            if (dmtTextView2 != null) {
                List<String> list2 = this.a;
                if (list2 != null) {
                    str = list2.get(i2);
                } else {
                    str = null;
                }
                dmtTextView2.setText(str);
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.f;
        if (dmtTextView3 == null) {
            return;
        }
        dmtTextView3.setText("");
    }

    @Override // com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i, boolean z) {
        OnPageSelectedListener.DefaultImpls.onPageSelected(this, i, z);
    }

    @Override // com.bytedance.photodraweeview.IIndicatorView
    public final void Gp(int i, TransitionPagerAdapter<?> adapter) {
        C207609165s c207609165s;
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        List<String> list = null;
        if ((adapter instanceof C207609165s) && (c207609165s = (C207609165s) adapter) != null) {
            list = c207609165s.k;
        }
        this.b = list;
    }
}
