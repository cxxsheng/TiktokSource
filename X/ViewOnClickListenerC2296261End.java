package X;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xelement.picker.view.WheelView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.1End, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class ViewOnClickListenerC2296261End extends AbstractC2296211EnY implements View.OnClickListener {
    public C2296271Ene j;
    public final C2296311Eni k;

    @Override // X.AbstractC2296211EnY
    public final C2296161EnT LJFF() {
        return this.k;
    }

    @Override // X.AbstractC2296211EnY
    public final void LJ() {
        this.k.getClass();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIIIIZZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC2296261End.class.getName());
            LJIIIIZZ(this, view);
        }
    }

    public ViewOnClickListenerC2296261End(C2296311Eni c2296311Eni) throws Resources.NotFoundException {
        String str;
        String str2;
        int i;
        int i2;
        super(c2296311Eni.LIZJ);
        this.k = c2296311Eni;
        Context context = c2296311Eni.LIZJ;
        Dialog dialog = this.e;
        if (dialog != null) {
            LJFF().getClass();
            dialog.setCancelable(true);
        }
        LIZLLL();
        LIZJ();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d239d, this.b);
        TextView textView = (TextView) LIZIZ(R.id._2qm_res_0x7f0abaaa);
        View viewLIZIZ = LIZIZ(R.id.xm__res_0x7f0a9a8b);
        TextView textView2 = (TextView) LIZIZ(R.id.b_i_res_0x7f0a12b0);
        TextView textView3 = (TextView) LIZIZ(R.id.b96);
        textView2.setTag("submit");
        textView3.setTag("cancel");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        Map<String, String> mapLocalize = c2296311Eni.LJIIZILJ.localize();
        if (TextUtils.isEmpty(null)) {
            str = mapLocalize.get("confirm");
        } else {
            str = null;
        }
        textView2.setText(str);
        textView3.setText(TextUtils.isEmpty(null) ? mapLocalize.get("cancel") : null);
        if (TextUtils.isEmpty(c2296311Eni.LIZLLL)) {
            str2 = "";
        } else {
            str2 = c2296311Eni.LIZLLL;
        }
        textView.setText(str2);
        textView2.setTextColor(c2296311Eni.LJ);
        textView3.setTextColor(c2296311Eni.LJFF);
        textView.setTextColor(c2296311Eni.LJI);
        viewLIZIZ.setBackgroundColor(-657931);
        float f = 17;
        textView2.setTextSize(f);
        textView3.setTextSize(f);
        textView.setTextSize(c2296311Eni.LJII);
        View viewLIZIZ2 = LIZIZ(R.id.fo_);
        viewLIZIZ2.setBackgroundColor(-1);
        this.j = new C2296271Ene(viewLIZIZ2, c2296311Eni.LJIIL, c2296311Eni.LJIIZILJ);
        if (c2296311Eni.LJIILL == null) {
            Calendar calendar = Calendar.getInstance();
            c2296311Eni.LJIILL = calendar;
            calendar.set(1900, 0, 1);
        }
        if (c2296311Eni.LJIILLIIL == null) {
            Calendar calendar2 = Calendar.getInstance();
            c2296311Eni.LJIILLIIL = calendar2;
            calendar2.set(2100, 11, 31);
        }
        if (c2296311Eni.LJIILL.get(1) < 1900 || c2296311Eni.LJIILL.get(1) > 2100) {
            c2296311Eni.LJIILL.set(1900, 0, 1);
        }
        if (c2296311Eni.LJIILLIIL.get(1) < 1900 || c2296311Eni.LJIILLIIL.get(1) > 2100) {
            c2296311Eni.LJIILLIIL.set(2100, 11, 31);
        }
        C2296271Ene c2296271Ene = this.j;
        Calendar calendar3 = c2296311Eni.LJIILL;
        Calendar calendar4 = c2296311Eni.LJIILLIIL;
        c2296271Ene.getClass();
        if (calendar3 == null) {
            if (calendar4 != null) {
                int i3 = calendar4.get(1);
                int i4 = calendar4.get(2) + 1;
                int i5 = calendar4.get(5);
                int i6 = c2296271Ene.LJ;
                if (i3 > i6) {
                    c2296271Ene.LJFF = i3;
                    c2296271Ene.LJII = i4;
                    c2296271Ene.LJIIIZ = i5;
                } else if (i3 == i6) {
                    int i7 = c2296271Ene.LJI;
                    if (i4 > i7) {
                        c2296271Ene.LJFF = i3;
                        c2296271Ene.LJII = i4;
                        c2296271Ene.LJIIIZ = i5;
                    } else if (i4 == i7 && i5 > c2296271Ene.LJIIIIZZ) {
                        c2296271Ene.LJFF = i3;
                        c2296271Ene.LJII = i4;
                        c2296271Ene.LJIIIZ = i5;
                    }
                }
            }
        } else if (calendar4 == null) {
            int i8 = calendar3.get(1);
            int i9 = calendar3.get(2) + 1;
            int i10 = calendar3.get(5);
            int i11 = c2296271Ene.LJFF;
            if (i8 < i11) {
                c2296271Ene.LJI = i9;
                c2296271Ene.LJIIIIZZ = i10;
                c2296271Ene.LJ = i8;
            } else if (i8 == i11) {
                int i12 = c2296271Ene.LJII;
                if (i9 < i12) {
                    c2296271Ene.LJI = i9;
                    c2296271Ene.LJIIIIZZ = i10;
                    c2296271Ene.LJ = i8;
                } else if (i9 == i12 && i10 < c2296271Ene.LJIIIZ) {
                    c2296271Ene.LJI = i9;
                    c2296271Ene.LJIIIIZZ = i10;
                    c2296271Ene.LJ = i8;
                }
            }
        } else {
            c2296271Ene.LJ = calendar3.get(1);
            c2296271Ene.LJFF = calendar4.get(1);
            c2296271Ene.LJI = calendar3.get(2) + 1;
            c2296271Ene.LJII = calendar4.get(2) + 1;
            c2296271Ene.LJIIIIZZ = calendar3.get(5);
            c2296271Ene.LJIIIZ = calendar4.get(5);
        }
        if (c2296311Eni.LJIILL != null && c2296311Eni.LJIILLIIL != null) {
            if (c2296311Eni.LJIILJJIL == null) {
                c2296311Eni.LJIILJJIL = Calendar.getInstance();
            }
            if (c2296311Eni.LJIILJJIL.getTimeInMillis() < c2296311Eni.LJIILL.getTimeInMillis()) {
                c2296311Eni.LJIILJJIL.setTimeInMillis(c2296311Eni.LJIILL.getTimeInMillis());
            }
            if (c2296311Eni.LJIILJJIL.getTimeInMillis() > c2296311Eni.LJIILLIIL.getTimeInMillis()) {
                c2296311Eni.LJIILJJIL.setTimeInMillis(c2296311Eni.LJIILLIIL.getTimeInMillis());
            }
            int i13 = c2296311Eni.LJIILJJIL.get(1);
            int i14 = c2296311Eni.LJIILJJIL.get(2) + 1;
            int i15 = c2296311Eni.LJIILJJIL.get(5);
            C2296271Ene c2296271Ene2 = this.j;
            c2296271Ene2.LJIIJ = i13;
            c2296271Ene2.LJIIJJI = i14;
            c2296271Ene2.LJIIL = i15;
            c2296271Ene2.LIZIZ.setAdapter(new C20524415Ct(c2296271Ene2.LJ, c2296271Ene2.LJFF));
            c2296271Ene2.LIZIZ.setCurrentIndex(i13 - c2296271Ene2.LJ);
            int i16 = c2296271Ene2.LJ;
            int i17 = c2296271Ene2.LJFF;
            if (i16 == i17) {
                i = c2296271Ene2.LJI;
                i2 = c2296271Ene2.LJII;
            } else {
                if (i13 == i16) {
                    i = c2296271Ene2.LJI;
                } else if (i13 == i17) {
                    i2 = c2296271Ene2.LJII;
                    i = 1;
                } else {
                    i = 1;
                }
                i2 = 12;
            }
            c2296271Ene2.LIZJ.setAdapter(new C20524415Ct(i, i2));
            c2296271Ene2.LIZJ.setCurrentIndex(i14 - i);
            c2296271Ene2.LIZJ(i13, i14, i15, true);
            this.j.getClass();
            C2296271Ene c2296271Ene3 = this.j;
            c2296271Ene3.LIZIZ.setTextXOffset(0);
            c2296271Ene3.LIZJ.setTextXOffset(0);
            c2296271Ene3.LIZLLL.setTextXOffset(0);
            C2296271Ene c2296271Ene4 = this.j;
            int i18 = c2296311Eni.LJIIJ;
            c2296271Ene4.LIZLLL.setItemsVisibleCount(i18);
            c2296271Ene4.LIZJ.setItemsVisibleCount(i18);
            c2296271Ene4.LIZIZ.setItemsVisibleCount(i18);
            C2296271Ene c2296271Ene5 = this.j;
            c2296271Ene5.LIZLLL.setAlphaGradient(false);
            c2296271Ene5.LIZJ.setAlphaGradient(false);
            c2296271Ene5.LIZIZ.setAlphaGradient(false);
            LJI();
            C2296271Ene c2296271Ene6 = this.j;
            c2296271Ene6.LIZIZ.setCyclic(false);
            c2296271Ene6.LIZJ.setCyclic(false);
            c2296271Ene6.LIZLLL.setCyclic(false);
            C2296271Ene c2296271Ene7 = this.j;
            c2296271Ene7.LIZLLL.setDividerColor(-2763307);
            c2296271Ene7.LIZJ.setDividerColor(-2763307);
            c2296271Ene7.LIZIZ.setDividerColor(-2763307);
            C2296271Ene c2296271Ene8 = this.j;
            WheelView.DividerType dividerType = c2296311Eni.LJIIIZ;
            c2296271Ene8.LIZLLL.setDividerType(dividerType);
            c2296271Ene8.LIZJ.setDividerType(dividerType);
            c2296271Ene8.LIZIZ.setDividerType(dividerType);
            C2296271Ene c2296271Ene9 = this.j;
            c2296271Ene9.LIZLLL.setLineSpacingMultiplier(1.6f);
            c2296271Ene9.LIZJ.setLineSpacingMultiplier(1.6f);
            c2296271Ene9.LIZIZ.setLineSpacingMultiplier(1.6f);
            C2296271Ene c2296271Ene10 = this.j;
            c2296271Ene10.LIZLLL.setTextColorOut(-5723992);
            c2296271Ene10.LIZJ.setTextColorOut(-5723992);
            c2296271Ene10.LIZIZ.setTextColorOut(-5723992);
            C2296271Ene c2296271Ene11 = this.j;
            c2296271Ene11.LIZLLL.setTextColorCenter(-14013910);
            c2296271Ene11.LIZJ.setTextColorCenter(-14013910);
            c2296271Ene11.LIZIZ.setTextColorCenter(-14013910);
            C2296271Ene c2296271Ene12 = this.j;
            c2296271Ene12.LIZLLL.g = false;
            c2296271Ene12.LIZJ.g = false;
            c2296271Ene12.LIZIZ.g = false;
            return;
        }
        throw new IllegalStateException("you should call setRangDate() first");
    }

    public static void LJIIIIZZ(ViewOnClickListenerC2296261End viewOnClickListenerC2296261End, View view) {
        String str;
        viewOnClickListenerC2296261End.getClass();
        String str2 = (String) view.getTag();
        if (str2.equals("submit")) {
            InterfaceC2296361Enn interfaceC2296361Enn = viewOnClickListenerC2296261End.k.LJIIJJI;
            if (interfaceC2296361Enn != null) {
                C2296271Ene c2296271Ene = viewOnClickListenerC2296261End.j;
                c2296271Ene.getClass();
                Calendar calendar = Calendar.getInstance();
                calendar.set(c2296271Ene.LJIIJ, c2296271Ene.LJIIJJI - 1, c2296271Ene.LJIIL);
                String str3 = viewOnClickListenerC2296261End.k.LJIJ;
                if (str3 == null) {
                    str3 = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                }
                int i = calendar.get(1);
                int i2 = calendar.get(2) + 1;
                int i3 = calendar.get(5);
                boolean[] zArr = viewOnClickListenerC2296261End.k.LJIIL;
                if (zArr.length != 3 || zArr[2]) {
                    str = String.format(Locale.getDefault(), "%04d%s%02d%s%02d", Integer.valueOf(i), str3, Integer.valueOf(i2), str3, Integer.valueOf(i3));
                } else if (zArr[1]) {
                    str = String.format(Locale.getDefault(), "%04d%s%02d", Integer.valueOf(i), str3, Integer.valueOf(i2));
                } else {
                    str = String.format(Locale.getDefault(), "%04d", Integer.valueOf(i));
                }
                interfaceC2296361Enn.LIZ(viewOnClickListenerC2296261End.f, str);
            }
            viewOnClickListenerC2296261End.g = true;
        } else if (str2.equals("cancel")) {
            InterfaceC2296201EnX interfaceC2296201EnX = viewOnClickListenerC2296261End.k.LIZ;
            if (interfaceC2296201EnX != null) {
                interfaceC2296201EnX.onCancel();
            }
            viewOnClickListenerC2296261End.g = true;
        }
        viewOnClickListenerC2296261End.LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC2296261End.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic.v.DatePickerView", "com_bytedance_ies_xelement_picker_view_DatePickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
