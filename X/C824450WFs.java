package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WFs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824450WFs extends LinearLayout {
    public C10CJ a;
    public C10CJ b;
    public String c;
    public String d;
    public ArrayList<String> e;
    public Boolean f;
    public final ArrayList<C347180DcX> g;
    public C347180DcX h;
    public Function2<? super String, ? super String, Unit> i;
    public int j;
    public boolean k;

    public final String getSelectValue() {
        CharSequence text;
        String string;
        C347180DcX c347180DcX = this.h;
        if (c347180DcX == null || (text = c347180DcX.getText()) == null || (string = text.toString()) == null) {
            return "";
        }
        return string;
    }

    public final void setPaddingStartAndEnd(int i) {
        this.j = i;
        getLayoutParams();
        setPadding(this.j, getPaddingTop(), this.j, getPaddingBottom());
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.com.sec4.gen6.fi.cus5.PadChannelFilterItem", "com_ss_android_ugc_aweme_pad_impl_channel_common_section_genre_filter_custom_view_PadChannelFilterItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C824450WFs(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C10CJ c10cj = C10CJ.LJIILJJIL;
        this.a = c10cj;
        this.b = c10cj;
        this.d = "";
        this.f = Boolean.FALSE;
        this.g = new ArrayList<>();
        int iDp2px = UnitUtils.dp2px(4.0d);
        this.j = UnitUtils.dp2px(16.0d);
        this.k = true;
        setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = iDp2px;
        layoutParams.bottomMargin = iDp2px;
        setPadding(this.j, getPaddingTop(), this.j, getPaddingBottom());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }
}
