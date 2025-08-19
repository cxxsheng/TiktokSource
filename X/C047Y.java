package X;

import android.content.Context;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.window.shop.widget.SortBarView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.047Y, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C047Y extends LinearLayout {
    public static final /* synthetic */ int g = 0;
    public final long a;
    public final String b;
    public final TextView c;
    public final C047W d;
    public boolean e;
    public final /* synthetic */ SortBarView f;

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
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.SortBarView$SortItem", "com_bytedance_android_window_shop_widget_SortBarView$SortItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z, boolean z2) {
        if (!z) {
            this.c.setTypeface(Typeface.DEFAULT);
            this.c.setTextColor(this.f.c);
            this.e = false;
            C048J.LIZJ(this.c, 400);
            C047W c047w = this.d;
            if (c047w != null) {
                c047w.LIZIZ(c047w.getAscending(), true);
                return;
            }
            return;
        }
        C048J.LIZJ(this.c, 400);
        this.c.setTextColor(this.f.b);
        if (this.e) {
            C047W c047w2 = this.d;
            if (c047w2 != null) {
                SortBarView sortBarView = this.f;
                c047w2.LIZIZ(true ^ c047w2.a, false);
                if (z2) {
                    Iterator<C047Z> it = sortBarView.a.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ.invoke(Long.valueOf(this.a), Boolean.valueOf(c047w2.getAscending()), this.b);
                    }
                }
            }
        } else {
            C047W c047w3 = this.d;
            if (c047w3 != null) {
                SortBarView sortBarView2 = this.f;
                c047w3.LIZIZ(c047w3.getAscending(), false);
                if (z2) {
                    Iterator<C047Z> it2 = sortBarView2.a.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZIZ.invoke(Long.valueOf(this.a), Boolean.valueOf(c047w3.getAscending()), this.b);
                    }
                }
            } else if (z2) {
                Iterator<C047Z> it3 = this.f.a.iterator();
                while (it3.hasNext()) {
                    it3.next().LIZIZ.invoke(Long.valueOf(this.a), null, this.b);
                }
            }
        }
        this.e = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C047Y(SortBarView sortBarView, long j, String title, boolean z, boolean z2, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = sortBarView;
        this.a = j;
        this.b = title;
        setGravity(17);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        setPadding(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(3), C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setOrientation(0);
        TextView textView = new TextView(context);
        textView.setText(title);
        textView.setTextSize(1, 14.0f);
        this.c = textView;
        addView(textView, new LinearLayout.LayoutParams(-2, -2));
        if (z) {
            C047W c047w = new C047W(context, z2);
            this.d = c047w;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(C357840Dtj.LIZIZ(7), -2);
            layoutParams2.setMargins(C357840Dtj.LIZIZ(6), C357840Dtj.LIZIZ(Double.valueOf(0.5d)), 0, 0);
            addView(c047w, layoutParams2);
        }
    }
}
