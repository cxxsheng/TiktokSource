package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.presenter;

import X.AbstractC1901107Py;
import X.C07QD;
import X.C07QK;
import X.C1726206if;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS191S0100000_3;
import Y.AUListenerS37S0110000_3;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class SendDanmuMsgPresenter extends AbstractC1901107Py {
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public View f6299m;
    public String n;
    public boolean o;
    public final Interpolator p;
    public int q;
    public int r;
    public int s;

    @Override // X.AbstractC1901107Py
    public final List<String> LJIIL() {
        return CollectionsKt__CollectionsKt.mutableListOf("danmuInput", "vsDanmuInputLength");
    }

    public SendDanmuMsgPresenter() {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.p = interpolatorCreate;
        this.r = 50;
    }

    @Override // X.AbstractC1901107Py, androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
        onChanged((KVData) obj);
    }

    @Override // X.AbstractC1901107Py
    /* renamed from: LJIILJJIL */
    public final void onChanged(KVData kVData) {
        int iIntValue;
        if (kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -1891227055) {
                if (iHashCode == 840681844 && key.equals("vsDanmuInputLength")) {
                    Integer num = (Integer) kVData.getData();
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    this.s = iIntValue;
                    return;
                }
                return;
            }
            if (!key.equals("danmuInput")) {
                return;
            }
            this.n = (String) kVData.getData();
            LJIILL(true);
        }
    }

    @Override // X.AbstractC1901107Py
    public final void LJI(C07QK view) {
        String str;
        int iIntValue;
        BehaviorSubject<Boolean> behaviorSubject;
        InterfaceC918970Zue interfaceC918970Zue;
        Integer num;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJI(view);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIIIZZ(), R.id.bko);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIIIZZ(), R.id.hi7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f6299m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        DataCenter dataCenter = this.b;
        View view2 = null;
        if (dataCenter != null) {
            str = (String) dataCenter.get("VSInputInitText");
        } else {
            str = null;
        }
        this.n = str;
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null && (num = (Integer) dataCenter2.get("VSDanmuInputMaxInputLength")) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 50;
        }
        this.r = iIntValue;
        View view3 = this.l;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSend");
            view3 = null;
        }
        TimonTransmit.android_view_View_post(view3, new Runnable() { // from class: X.07Px
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view4 = this.a.l;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("btnSend");
                    view4 = null;
                }
                ViewGroup.LayoutParams layoutParams = view4.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.a.q = marginLayoutParams.width + marginLayoutParams.rightMargin + marginLayoutParams.leftMargin;
            }
        });
        View view4 = this.l;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSend");
        } else {
            view2 = view4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, C1726206if.LIZ(new ALambdaS887S0100000_3(this, 314)));
        C07QD c07qd = this.j;
        if (c07qd != null && (behaviorSubject = c07qd.LIZIZ) != null && (interfaceC918970Zue = (InterfaceC918970Zue) behaviorSubject.as(LJ())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 315), 168));
        }
        LJIILL(false);
    }

    public final void LJIILL(boolean z) {
        ValueAnimator duration;
        ObjectAnimator duration2;
        String str = this.n;
        final boolean z2 = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z2 = true;
        }
        View view = null;
        if (z) {
            if (z2 != this.o) {
                if (z2) {
                    duration = ValueAnimator.ofInt(0, 1).setDuration(250L);
                    Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                    View view2 = this.l;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSend");
                    } else {
                        view = view2;
                    }
                    duration2 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(250L);
                    Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                    duration.addUpdateListener(new AUListenerS191S0100000_3(this, 19));
                } else {
                    duration = ValueAnimator.ofInt(0, 1).setDuration(250L);
                    Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
                    View view3 = this.l;
                    if (view3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("btnSend");
                    } else {
                        view = view3;
                    }
                    duration2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(250L);
                    Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
                    duration.addUpdateListener(new AUListenerS191S0100000_3(this, 20));
                }
                duration2.addUpdateListener(new AUListenerS37S0110000_3(this, z2, 1));
                duration.setInterpolator(this.p);
                duration2.start();
                duration.start();
                this.o = z2;
                return;
            }
            return;
        }
        View view4 = this.l;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnSend");
        } else {
            view = view4;
        }
        UtilityKotlinExtentionsKt.LJIIJ(view, z2);
        TimonTransmit.android_view_View_post(LJIIJ(), new Runnable() { // from class: X.07Pw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                ViewGroup.LayoutParams layoutParams = this.a.LJIIJ().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                if (z2) {
                    i = this.a.q;
                } else {
                    i = 0;
                }
                layoutParams2.rightMargin = i;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a.LJIIJ(), layoutParams2);
                this.a.LJIIJ().requestLayout();
            }
        });
        this.o = z2;
    }
}
