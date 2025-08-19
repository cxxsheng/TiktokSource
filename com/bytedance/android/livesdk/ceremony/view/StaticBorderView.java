package com.bytedance.android.livesdk.ceremony.view;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.widget.EdgeTransparentView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StaticBorderView extends FrameLayout {
    public Map<Integer, View> a;
    public Disposable b;
    public Disposable c;
    public boolean d;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.b;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void setShow(boolean z) {
        this.d = z;
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.cer7.v.StaticBorderView", "com_bytedance_android_livesdk_ceremony_view_StaticBorderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StaticBorderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d38ca, this);
        setAlpha(0.0f);
        EdgeTransparentView edgeTransparentView = (EdgeTransparentView) LIZ(R.id._0w7_res_0x7f0aaf1d);
        if (edgeTransparentView != null) {
            edgeTransparentView.LIZ(C1621630sBy.LIZJ(100.0f), 12);
        }
        EdgeTransparentView edgeTransparentView2 = (EdgeTransparentView) LIZ(R.id.onk);
        if (edgeTransparentView2 != null) {
            edgeTransparentView2.LIZ(C1621630sBy.LIZJ(100.0f), 3);
        }
        EdgeTransparentView edgeTransparentView3 = (EdgeTransparentView) LIZ(R.id.v_o_res_0x7f0a9195);
        if (edgeTransparentView3 != null) {
            edgeTransparentView3.LIZ(C1621630sBy.LIZJ(100.0f), 3);
        }
        EdgeTransparentView edgeTransparentView4 = (EdgeTransparentView) LIZ(R.id.b5o);
        if (edgeTransparentView4 != null) {
            edgeTransparentView4.LIZ(C1621630sBy.LIZJ(100.0f), 12);
        }
        EdgeTransparentView edgeTransparentView5 = (EdgeTransparentView) LIZ(R.id._0w7_res_0x7f0aaf1d);
        if (edgeTransparentView5 != null) {
            edgeTransparentView5.j = new int[]{-1, -1, 0};
            edgeTransparentView5.k = new float[]{0.0f, 0.5f, 1.0f};
        }
        EdgeTransparentView edgeTransparentView6 = (EdgeTransparentView) LIZ(R.id.onk);
        if (edgeTransparentView6 != null) {
            edgeTransparentView6.j = new int[]{-1, -1, 0};
            edgeTransparentView6.k = new float[]{0.0f, 0.5f, 1.0f};
        }
        EdgeTransparentView edgeTransparentView7 = (EdgeTransparentView) LIZ(R.id.v_o_res_0x7f0a9195);
        if (edgeTransparentView7 != null) {
            edgeTransparentView7.j = new int[]{-1, -1, 0};
            edgeTransparentView7.k = new float[]{0.0f, 0.5f, 1.0f};
        }
        EdgeTransparentView edgeTransparentView8 = (EdgeTransparentView) LIZ(R.id.b5o);
        if (edgeTransparentView8 != null) {
            edgeTransparentView8.j = new int[]{-1, -1, 0};
            edgeTransparentView8.k = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
