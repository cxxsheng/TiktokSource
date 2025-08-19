package com.bytedance.android.livesdk.ktvimpl.realtimechorus;

import X.C0PSI;
import X.C0XNL;
import X.C311420C2n;
import X.C648770PQa;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class RTChorusLogView extends ConstraintLayout {
    public RecyclerView a;
    public final C0PSI b;
    public TextView c;
    public TextView d;
    public final CompositeDisposable e;

    public final void D1() {
        String str;
        C311420C2n.c.getClass();
        int iLIZIZ = C648770PQa.LIZIZ();
        int iLIZLLL = C648770PQa.LIZLLL();
        if (iLIZIZ != 1) {
            if (iLIZIZ != 2) {
                if (iLIZIZ != 3) {
                    if (iLIZIZ != 4) {
                        str = "未知";
                    } else {
                        str = "观众";
                    }
                } else {
                    str = "嘉宾";
                }
            } else if (iLIZLLL != 1) {
                if (iLIZLLL != 2) {
                    if (iLIZLLL != 3 && iLIZLLL != 4) {
                        str = "未知副唱";
                    } else {
                        str = "非连线副唱";
                    }
                } else {
                    str = "静默副唱";
                }
            } else {
                str = "非静默副唱";
            }
        } else {
            str = "主唱";
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.rea5.RTChorusLogView", "com_bytedance_android_livesdk_ktvimpl_realtimechorus_RTChorusLogView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RTChorusLogView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RTChorusLogView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        C0PSI c0psi = new C0PSI();
        this.b = c0psi;
        this.e = new CompositeDisposable();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4098, this);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dlc);
        this.a = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dlb);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rf3);
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            recyclerView.setAdapter(c0psi);
        }
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
    }
}
