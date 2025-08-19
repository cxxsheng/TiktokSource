package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344950DXm extends AppCompatTextView implements InterfaceC611180NrN {
    public final C344920DXj a;
    public final Function3<C611000Nr5, Integer, Integer, Unit> b;
    public final int c;
    public final int d;
    public boolean e;

    /* renamed from: getCategory, reason: merged with bridge method [inline-methods] */
    public C344920DXj m10getCategory() {
        return this.a;
    }

    public boolean getLastChosen() {
        return this.e;
    }

    @Override // X.InterfaceC611180NrN
    public final void LIZIZ() {
        setTextColor(this.c);
        C048J.LIZJ(this, Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
    }

    @Override // X.InterfaceC611180NrN
    public final void LJ() {
        setTextColor(this.d);
        C048J.LIZJ(this, 400);
    }

    public void setLastChosen(boolean z) {
        this.e = z;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.cat.TextCategoryView", "com_bytedance_android_window_shop_widget_category_TextCategoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C344950DXm(C344920DXj category, Context context, C344960DXn config) {
        int iIntValue;
        int iIntValue2;
        super(context);
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = category;
        this.b = null;
        Integer num = m10getCategory().LIZLLL;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -15329245;
        }
        this.c = iIntValue;
        Integer num2 = m10getCategory().LJ;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = -1726605277;
        }
        this.d = iIntValue2;
        setGravity(17);
        Resources resources = context.getResources();
        Integer num3 = config.LIZIZ;
        if (num3 != null) {
            setBackgroundDrawable(resources.getDrawable(num3.intValue()));
        }
        setText(m10getCategory().LIZIZ);
        setTextSize(1, config.LIZ);
        setTypeface(Typeface.defaultFromStyle(1));
    }
}
