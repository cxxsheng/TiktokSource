package com.bytedance.android.live.revlink.impl.pk.ui;

import X.AnonymousClass1768;
import X.C0XNL;
import X.C14OD;
import X.C20901916k2;
import X.C20903816kL;
import X.InterfaceC20876616fx;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class PkRandomView extends ConstraintLayout {
    public static final /* synthetic */ int j = 0;
    public Map<Integer, View> a;
    public InterfaceC20876616fx b;
    public final View c;
    public final C20903816kL d;
    public final String e;
    public final String f;
    public final String g;
    public AnimatorSet h;
    public boolean i;

    public final InterfaceC20876616fx getListener() {
        InterfaceC20876616fx interfaceC20876616fx = this.b;
        if (interfaceC20876616fx != null) {
            return interfaceC20876616fx;
        }
        Intrinsics.throwUninitializedPropertyAccessException("listener");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet animatorSet = this.h;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void setListener(InterfaceC20876616fx interfaceC20876616fx) {
        Intrinsics.checkNotNullParameter(interfaceC20876616fx, "<set-?>");
        this.b = interfaceC20876616fx;
    }

    public final void setRandomBtnTxt(String txt) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(txt, "txt");
        View view = this.c;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cow);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (textView != null) {
            textView.setText(txt);
        }
    }

    public final View D1(int i) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.PkRandomView", "com_bytedance_android_live_revlink_impl_pk_ui_PkRandomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PkRandomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3d06, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.c = viewInflate;
        this.d = C20901916k2.LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        String str = C14OD.LIZ;
        sb.append(str);
        sb.append("/obj/live-android/pk_random_new_bg.png");
        this.e = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(str);
        sb2.append("/obj/live-android/pk_random_guest_avatar.webp");
        this.f = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append(str);
        sb3.append("/obj/live-android/pk_random_btn_anim.webp");
        this.g = StringBuilderCache.release(sb3);
        Preference preference = AnonymousClass1768.LJJI;
        KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
        preference.setValue(null, kPropertyArr[23], Integer.valueOf(((Number) preference.getValue(null, kPropertyArr[23])).intValue() + 1));
    }
}
