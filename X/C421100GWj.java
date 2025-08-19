package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.tools.view.widget.AVTextView;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GWj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421100GWj extends AVTextView implements Checkable {
    public boolean a;
    public Function2<? super View, ? super Boolean, Unit> b;
    public Function0<Boolean> c;
    public int d;
    public int e;
    public int f;
    public int g;
    public C421110GWk h;
    public int i;

    public final Function0<Boolean> getBeforeCheckedInterceptor() {
        return this.c;
    }

    public final int getCheckedBackgroundTintColor() {
        return this.d;
    }

    public final int getCheckedTextColor() {
        return this.f;
    }

    public final C421110GWk getKeyword() {
        return this.h;
    }

    public final int getLengthLimitation() {
        return this.i;
    }

    public final Function2<View, Boolean, Unit> getOnCheckedChangeListener() {
        return this.b;
    }

    public final int getUncheckedBackgroundTintColor() {
        return this.e;
    }

    public final int getUncheckedTextColor() {
        return this.g;
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.a;
    }

    @Override // android.widget.Checkable
    public final void toggle() {
        setChecked(!this.a);
    }

    public final void LJIJJ() {
        if (this.a) {
            setBackgroundTintList(ColorStateList.valueOf(this.d));
            setTextColor(this.f);
        } else {
            setBackgroundTintList(ColorStateList.valueOf(this.e));
            setTextColor(this.g);
        }
    }

    public final void setBeforeCheckedInterceptor(Function0<Boolean> function0) {
        this.c = function0;
    }

    public final void setOnCheckedChangeListener(Function2<? super View, ? super Boolean, Unit> function2) {
        this.b = function2;
    }

    public /* synthetic */ C421100GWj(Context context) {
        this(context, null, 0);
    }

    public final void setCheckedBackgroundTintColor(int i) {
        this.d = i;
        LJIJJ();
    }

    public final void setCheckedTextColor(int i) {
        this.f = i;
        LJIJJ();
    }

    public final void setUncheckedBackgroundTintColor(int i) {
        this.e = i;
        LJIJJ();
    }

    public final void setUncheckedTextColor(int i) {
        this.g = i;
        LJIJJ();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        Function0<Boolean> function0;
        if (z && (function0 = this.c) != null && function0.invoke().booleanValue()) {
            return;
        }
        this.a = z;
        LJIJJ();
        Function2<? super View, ? super Boolean, Unit> function2 = this.b;
        if (function2 != null) {
            function2.invoke(this, Boolean.valueOf(z));
        }
    }

    public final void setKeyword(C421110GWk c421110GWk) {
        this.h = c421110GWk;
        if (c421110GWk != null) {
            if (c421110GWk.LIZIZ.length() > this.i) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = c421110GWk.LIZIZ.substring(0, this.i - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                setText(StringBuilderCache.release(sb));
                return;
            }
            setText(c421110GWk.LIZIZ);
        }
    }

    public final void setLengthLimitation(int i) {
        this.i = i;
        C421110GWk c421110GWk = this.h;
        if (c421110GWk != null) {
            if (c421110GWk.LIZIZ.length() > this.i) {
                StringBuilder sb = StringBuilderCache.get();
                String strSubstring = c421110GWk.LIZIZ.substring(0, this.i - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                sb.append("...");
                setText(StringBuilderCache.release(sb));
                return;
            }
            setText(c421110GWk.LIZIZ);
        }
    }

    @Override // com.ss.android.ugc.tools.view.widget.AVTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                setAlpha(0.75f);
            } else if (numValueOf.intValue() == 1 || numValueOf.intValue() == 3) {
                setAlpha(1.0f);
            }
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vie3.AICreationKeywordCheckableTextView", "com_ss_android_ugc_aweme_views_AICreationKeywordCheckableTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C421100GWj(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = ViewCompat.MEASURED_STATE_MASK;
        this.g = -1;
        this.i = UserPublishActiveness.INVALID_VALUE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS40S0100000_2(this, 4374));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040333, R.attr.__res_0x7f040339, R.attr.__res_0x7f040ecc, R.attr.__res_0x7f040ecd}, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        setCheckedBackgroundTintColor(typedArrayObtainStyledAttributes.getColor(0, 0));
        setUncheckedBackgroundTintColor(typedArrayObtainStyledAttributes.getColor(2, 0));
        setCheckedTextColor(typedArrayObtainStyledAttributes.getColor(1, ViewCompat.MEASURED_STATE_MASK));
        setUncheckedTextColor(typedArrayObtainStyledAttributes.getColor(3, -1));
        typedArrayObtainStyledAttributes.recycle();
        setBackgroundTintList(ColorStateList.valueOf(this.e));
        setTextColor(this.g);
    }
}
