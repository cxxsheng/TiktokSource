package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15zZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20743415zZ extends ConstraintLayout {
    public PoiFeedCollectViewModel a;

    public abstract void D1();

    public abstract C20745915zy E1();

    public abstract void I1();

    public abstract void L1(boolean z, PoiCollectResponse poiCollectResponse);

    public abstract void P1();

    public abstract String getAwemeId();

    public abstract CheckableImageView getCollectImageView();

    public abstract DmtTextView getCollectTextView();

    public abstract int getLayoutId();

    public void setBackground(boolean z) {
    }

    public void setCollectImage(boolean z) {
    }

    public final PoiFeedCollectViewModel getCollectViewModel() {
        return this.a;
    }

    public final void H1() {
        D1();
        I1();
        P1();
    }

    public final void setCollectViewModel(PoiFeedCollectViewModel poiFeedCollectViewModel) {
        this.a = poiFeedCollectViewModel;
    }

    public final void setAccessibility(final boolean z) {
        C0HHR.LJ(this, new C0T9N() { // from class: X.0m1P
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat info) {
                int i;
                Intrinsics.checkNotNullParameter(info, "info");
                info.setClassName(Button.class.getName());
                if (z) {
                    i = R.string.__res_0x7f116909;
                } else {
                    i = R.string.__res_0x7f11690a;
                }
                info.setContentDescription(ResUtilKt.getString(i));
            }
        });
    }

    public final void setCollectUi(boolean z) {
        setCollectImage(z);
        setCollectTxt(z);
        setBackground(z);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.col.v.PoiCollectViewWidget", "com_ss_android_ugc_aweme_poi_collect_view_PoiCollectViewWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setCollectTxt(boolean z) {
        if (z) {
            int color = ResourcesCompat.getColor(getResources(), R.color.TextReverse, null);
            DmtTextView collectTextView = getCollectTextView();
            if (collectTextView != null) {
                collectTextView.setTextColor(color);
                return;
            }
            return;
        }
        DmtTextView collectTextView2 = getCollectTextView();
        if (collectTextView2 == null) {
            return;
        }
        collectTextView2.setTextColor(ResUtilKt.getColor(R.color.ConstTextInverse));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC20743415zZ(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC20743415zZ(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), getLayoutId(), this, true);
    }
}
