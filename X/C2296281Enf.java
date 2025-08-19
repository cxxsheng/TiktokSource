package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.picker.view.WheelView;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;

/* renamed from: X.1Enf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2296281Enf {
    public final View LIZ;
    public final WheelView LIZIZ;
    public final WheelView LIZJ;
    public final WheelView LIZLLL;
    public Calendar LJ;
    public Calendar LJFF;
    public Calendar LJI;

    public final void LIZ(Calendar calendar) {
        int i;
        int i2;
        int i3;
        if (calendar.getTimeInMillis() < this.LJ.getTimeInMillis()) {
            Calendar calendar2 = this.LJ;
            calendar = Calendar.getInstance();
            calendar.setTimeInMillis(calendar2.getTimeInMillis());
        } else if (calendar.getTimeInMillis() > this.LJFF.getTimeInMillis()) {
            Calendar calendar3 = this.LJFF;
            calendar = Calendar.getInstance();
            calendar.setTimeInMillis(calendar3.getTimeInMillis());
        }
        int i4 = calendar.get(11);
        int i5 = calendar.get(12);
        int i6 = calendar.get(13);
        int i7 = this.LJ.get(11);
        int i8 = this.LJ.get(12);
        int i9 = this.LJ.get(13);
        int i10 = this.LJFF.get(11);
        int i11 = this.LJFF.get(12);
        int i12 = this.LJFF.get(13);
        if (i7 == i10) {
            this.LIZIZ.setAdapter(new C20524415Ct(i7, i10));
            i3 = i4 - i7;
            this.LIZJ.setAdapter(new C20524415Ct(i8, i11));
            i2 = i5 - i8;
            if (i8 == i11) {
                this.LIZLLL.setAdapter(new C20524415Ct(i9, i12));
            } else if (i5 == i8) {
                this.LIZLLL.setAdapter(new C20524415Ct(i9, 59));
            } else if (i5 == i11) {
                this.LIZLLL.setAdapter(new C20524415Ct(0, i12));
            } else {
                this.LIZLLL.setAdapter(new C20524415Ct(0, 59));
            }
            i6 -= i9;
        } else {
            if (i7 < i10) {
                this.LIZIZ.setAdapter(new C20524415Ct(i7, i10));
                i = i4 - i7;
            } else {
                this.LIZIZ.setAdapter(new C20524315Cs(i7, i10));
                i = i4 - i7;
                if (i < 0) {
                    i += 24;
                }
            }
            if (i4 == i7) {
                this.LIZJ.setAdapter(new C20524415Ct(i8, 59));
                int i13 = i5 - i8;
                if (i5 == i8) {
                    this.LIZLLL.setAdapter(new C20524415Ct(i9, 59));
                    i6 -= i9;
                } else {
                    this.LIZLLL.setAdapter(new C20524415Ct(0, 59));
                }
                i5 = i13;
            } else if (i4 == i10) {
                this.LIZJ.setAdapter(new C20524415Ct(0, i11));
                if (i5 == i11) {
                    this.LIZLLL.setAdapter(new C20524415Ct(0, i12));
                } else {
                    this.LIZLLL.setAdapter(new C20524415Ct(0, 59));
                }
            } else {
                this.LIZJ.setAdapter(new C20524415Ct(0, 59));
                this.LIZLLL.setAdapter(new C20524415Ct(0, 59));
            }
            i2 = i5;
            i3 = i;
        }
        this.LJI = calendar;
        this.LIZIZ.setCurrentIndex(i3);
        this.LIZJ.setCurrentIndex(i2);
        this.LIZLLL.setCurrentIndex(i6);
    }

    public C2296281Enf(View view, boolean[] zArr, LocalizeAdapter localizeAdapter) {
        int i;
        int i2;
        Calendar calendar = Calendar.getInstance();
        calendar.set(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 1, 0, 0, 0);
        this.LJ = calendar;
        Calendar calendar2 = Calendar.getInstance();
        calendar2.set(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 1, 23, 59, 59);
        this.LJFF = calendar2;
        Calendar calendar3 = Calendar.getInstance();
        calendar3.set(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 1);
        this.LJI = calendar3;
        this.LIZ = view;
        WheelView wheelView = (WheelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h4b);
        this.LIZIZ = wheelView;
        WheelView wheelView2 = (WheelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ru2);
        this.LIZJ = wheelView2;
        WheelView wheelView3 = (WheelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s8t);
        this.LIZLLL = wheelView3;
        wheelView.setLocalizeAdapter(localizeAdapter);
        wheelView2.setLocalizeAdapter(localizeAdapter);
        wheelView3.setLocalizeAdapter(localizeAdapter);
        wheelView.setGravity(17);
        wheelView2.setGravity(17);
        wheelView3.setGravity(17);
        if (zArr.length == 3) {
            if (zArr[0]) {
                i = 0;
            } else {
                i = 8;
            }
            wheelView.setVisibility(i);
            if (zArr[1]) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            wheelView2.setVisibility(i2);
            wheelView3.setVisibility(zArr[2] ? 0 : 8);
            float f = 18;
            wheelView.setTextSize(f);
            wheelView2.setTextSize(f);
            wheelView3.setTextSize(f);
            return;
        }
        throw new IllegalArgumentException("type[] length is not 3");
    }
}
