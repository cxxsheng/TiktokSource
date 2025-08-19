package com.bytedance.android.live.broadcast.view.datapicker;

import X.C0X40;
import X.C0X45;
import X.C0X46;
import X.C0XNL;
import X.C846870X3y;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.view.datapicker.DatePicker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class DatePicker extends ConstraintLayout implements C0X40 {
    public static final /* synthetic */ int i = 0;
    public NonRecurrNumberPicker a;
    public NonRecurrNumberPicker b;
    public NonRecurrNumberPicker c;
    public View d;
    public Calendar e;
    public Calendar f;
    public Calendar g;
    public C0X46 h;

    public int getDayOfMonth() {
        return this.e.get(5);
    }

    public int getYear() {
        return this.e.get(1);
    }

    public int getMonth() {
        return this.e.get(2) + 1;
    }

    public void setStartYear(int i2) {
        this.a.LJFF(i2);
    }

    @Override // android.view.View
    public void setSoundEffectsEnabled(boolean z) {
        super.setSoundEffectsEnabled(z);
        this.a.setSoundEffectsEnabled(z);
        this.b.setSoundEffectsEnabled(z);
        this.c.setSoundEffectsEnabled(z);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.v.datapicker.DatePicker", "com_bytedance_android_live_broadcast_view_datapicker_DatePicker_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setLowerBoundDate(Calendar calendar) {
        this.g = calendar;
        if (calendar != null) {
            this.a.LJFF(calendar.get(1));
            if (this.e.get(1) == this.g.get(1)) {
                this.b.LJFF(this.g.get(2) + 1);
                if (this.e.get(2) == this.g.get(2)) {
                    this.c.LJFF(this.g.get(5));
                }
            }
        }
    }

    public void setUpperBoundDate(Calendar calendar) {
        this.f = calendar;
        if (calendar != null) {
            this.a.LJ(calendar.get(1));
            if (this.e.get(1) == this.f.get(1)) {
                this.b.LJ(this.f.get(2) + 1);
                if (this.e.get(2) == this.f.get(2)) {
                    this.c.LJ(this.f.get(5));
                }
            }
        }
    }

    public static void D1(NonRecurrNumberPicker nonRecurrNumberPicker, String str) {
        if (nonRecurrNumberPicker != null && !TextUtils.isEmpty(str)) {
            if (Build.VERSION.SDK_INT >= 30) {
                nonRecurrNumberPicker.setAccessibilityPaneTitle(str);
            } else {
                nonRecurrNumberPicker.announceForAccessibility(str);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i2, int i3) throws Resources.NotFoundException, NumberFormatException {
        super.onMeasure(i2, i3);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.d.getLayoutParams();
        marginLayoutParams.height = (int) this.a.A.height();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, marginLayoutParams);
    }

    public DatePicker(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate((LayoutInflater) context.getSystemService("layout_inflater"), R.layout.__res_0x7f0d3eea, this, true);
        this.a = (NonRecurrNumberPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2iq_res_0x7f0ab96a);
        this.b = (NonRecurrNumberPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o7__res_0x7f0a652b);
        this.c = (NonRecurrNumberPicker) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ef3);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.byu);
        NonRecurrNumberPicker nonRecurrNumberPicker = this.a;
        nonRecurrNumberPicker.P = this;
        NonRecurrNumberPicker nonRecurrNumberPicker2 = this.b;
        nonRecurrNumberPicker2.P = this;
        NonRecurrNumberPicker nonRecurrNumberPicker3 = this.c;
        nonRecurrNumberPicker3.P = this;
        nonRecurrNumberPicker.c = 1;
        nonRecurrNumberPicker2.c = 2;
        nonRecurrNumberPicker3.c = 5;
        if (!getResources().getConfiguration().locale.getCountry().equals("CN") && !getResources().getConfiguration().locale.getCountry().equals("TW")) {
            String[] stringArray = getResources().getStringArray(R.array.__res_0x7f03002b);
            NonRecurrNumberPicker nonRecurrNumberPicker4 = this.b;
            nonRecurrNumberPicker4.T = stringArray;
            nonRecurrNumberPicker4.LJI();
            nonRecurrNumberPicker4.invalidate();
        }
        Calendar calendar = Calendar.getInstance();
        this.e = calendar;
        Date time = calendar.getTime();
        if (this.e == null) {
            this.e = Calendar.getInstance();
        }
        this.e.setTime(time);
        this.a.LIZLLL(this.e.get(1));
        if (this.e.get(1) == Calendar.getInstance().get(1)) {
            this.b.LJ(Calendar.getInstance().get(2) + 1);
        } else {
            this.b.LJ(this.e.getActualMaximum(2) + 1);
        }
        this.b.LIZLLL(this.e.get(2) + 1);
        this.c.LJ(this.e.getActualMaximum(5));
        this.c.LIZLLL(this.e.get(5));
        NonRecurrNumberPicker nonRecurrNumberPicker5 = this.a;
        final C0X45 c0x45 = new C0X45() { // from class: X.0X41
            @Override // X.C0X45
            public final void LIZ(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                DatePicker datePicker = this.LIZ;
                datePicker.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(datePicker.a.q);
                sb.append("年，单指双击并按住后上下拖动切换数值");
                accessibilityNodeInfoCompat.setContentDescription(StringBuilderCache.release(sb));
            }
        };
        if (nonRecurrNumberPicker5 != null) {
            ViewCompat.setAccessibilityDelegate(nonRecurrNumberPicker5, new AccessibilityDelegateCompat() { // from class: X.0X44
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    C0X45 c0x452 = c0x45;
                    if (c0x452 != null) {
                        c0x452.LIZ(info);
                    }
                }
            });
        }
        NonRecurrNumberPicker nonRecurrNumberPicker6 = this.b;
        final C0X45 c0x452 = new C0X45() { // from class: X.0X42
            @Override // X.C0X45
            public final void LIZ(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                DatePicker datePicker = this.LIZ;
                datePicker.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(datePicker.b.q);
                sb.append("月，单指双击并按住后上下拖动切换数值");
                accessibilityNodeInfoCompat.setContentDescription(StringBuilderCache.release(sb));
            }
        };
        if (nonRecurrNumberPicker6 != null) {
            ViewCompat.setAccessibilityDelegate(nonRecurrNumberPicker6, new AccessibilityDelegateCompat() { // from class: X.0X44
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    C0X45 c0x4522 = c0x452;
                    if (c0x4522 != null) {
                        c0x4522.LIZ(info);
                    }
                }
            });
        }
        NonRecurrNumberPicker nonRecurrNumberPicker7 = this.c;
        final C0X45 c0x453 = new C0X45() { // from class: X.0X43
            @Override // X.C0X45
            public final void LIZ(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                DatePicker datePicker = this.LIZ;
                datePicker.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(datePicker.c.q);
                sb.append("日，单指双击并按住后上下拖动切换数值");
                accessibilityNodeInfoCompat.setContentDescription(StringBuilderCache.release(sb));
            }
        };
        if (nonRecurrNumberPicker7 != null) {
            ViewCompat.setAccessibilityDelegate(nonRecurrNumberPicker7, new AccessibilityDelegateCompat() { // from class: X.0X44
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    C0X45 c0x4522 = c0x453;
                    if (c0x4522 != null) {
                        c0x4522.LIZ(info);
                    }
                }
            });
        }
    }

    public final void E1(C846870X3y c846870X3y, int i2) {
        int i3;
        int i4;
        if (c846870X3y == this.a) {
            int i5 = this.e.get(5);
            int i6 = this.e.get(2);
            Calendar calendar = this.g;
            if (calendar != null && i2 == calendar.get(1)) {
                if (i6 < this.g.get(2)) {
                    i6 = this.g.get(2);
                }
                this.b.LJFF(this.g.get(2) + 1);
            } else {
                this.b.LJFF(this.e.getActualMinimum(2) + 1);
            }
            Calendar calendar2 = this.f;
            if (calendar2 != null && i2 == calendar2.get(1)) {
                if (i6 > this.f.get(2)) {
                    i6 = this.f.get(2);
                }
                this.b.LJ(this.f.get(2) + 1);
            } else {
                this.b.LJ(this.e.getActualMaximum(2) + 1);
            }
            this.e.set(i2, i6, 1);
            int actualMaximum = this.e.getActualMaximum(5);
            Calendar calendar3 = this.g;
            if (calendar3 != null && i2 == calendar3.get(1) && i6 == this.g.get(2)) {
                i4 = this.g.get(5);
            } else {
                i4 = 1;
            }
            if (i5 < i4) {
                i5 = i4;
            }
            this.c.LJFF(i4);
            Calendar calendar4 = this.f;
            if (calendar4 != null && i2 == calendar4.get(1) && i6 == this.f.get(2)) {
                actualMaximum = this.f.get(5);
            }
            if (i5 > actualMaximum) {
                i5 = actualMaximum;
            }
            this.e.set(5, i5);
            this.c.LJ(actualMaximum);
            NonRecurrNumberPicker nonRecurrNumberPicker = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append("年");
            D1(nonRecurrNumberPicker, StringBuilderCache.release(sb));
        } else if (c846870X3y == this.b) {
            int i7 = this.e.get(5);
            Calendar calendar5 = this.e;
            int i8 = i2 - 1;
            calendar5.set(calendar5.get(1), i8, 1);
            int actualMaximum2 = this.e.getActualMaximum(5);
            if (this.g != null && this.e.get(1) == this.g.get(1) && i8 == this.g.get(2)) {
                i3 = this.g.get(5);
            } else {
                i3 = 1;
            }
            if (i7 < i3) {
                i7 = i3;
            }
            this.c.LJFF(i3);
            if (this.f != null && this.e.get(1) == this.f.get(1) && i8 == this.f.get(2)) {
                actualMaximum2 = this.f.get(5);
            }
            if (i7 > actualMaximum2) {
                i7 = actualMaximum2;
            }
            this.e.set(5, i7);
            this.c.LJ(actualMaximum2);
            NonRecurrNumberPicker nonRecurrNumberPicker2 = this.b;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i2);
            sb2.append("月");
            D1(nonRecurrNumberPicker2, StringBuilderCache.release(sb2));
        } else if (c846870X3y == this.c) {
            this.e.set(5, i2);
            NonRecurrNumberPicker nonRecurrNumberPicker3 = this.c;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i2);
            sb3.append("日");
            D1(nonRecurrNumberPicker3, StringBuilderCache.release(sb3));
        }
        C0X46 c0x46 = this.h;
        if (c0x46 != null) {
            c0x46.LIZ(getYear(), getMonth(), getDayOfMonth());
        }
    }
}
