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

/* renamed from: X.1Enc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class ViewOnClickListenerC2296251Enc extends AbstractC2296211EnY implements View.OnClickListener {
    public C2296281Enf j;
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
            OperateMonitor.onClick(view, ViewOnClickListenerC2296251Enc.class.getName());
            LJIIIIZZ(this, view);
        }
    }

    public ViewOnClickListenerC2296251Enc(C2296311Eni c2296311Eni) throws Resources.NotFoundException {
        String str;
        String str2;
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
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d239f, this.b);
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
        View viewLIZIZ2 = LIZIZ(R.id._1m9_res_0x7f0ab3d4);
        viewLIZIZ2.setBackgroundColor(-1);
        final C2296281Enf c2296281Enf = new C2296281Enf(viewLIZIZ2, c2296311Eni.LJIILIIL, c2296311Eni.LJIIZILJ);
        this.j = c2296281Enf;
        Calendar calendar = c2296311Eni.LJIILL;
        Calendar calendar2 = c2296311Eni.LJIILLIIL;
        calendar = calendar == null ? Calendar.getInstance() : calendar;
        calendar2 = calendar2 == null ? Calendar.getInstance() : calendar2;
        calendar.set(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 1);
        calendar2.set(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 1);
        if (calendar.getTimeInMillis() > calendar2.getTimeInMillis()) {
            calendar2.add(5, 1);
        }
        c2296281Enf.LIZIZ.setAdapter(new C20524315Cs(calendar.get(11), calendar2.get(11)));
        c2296281Enf.LIZJ.setAdapter(new C20524415Ct(0, 59));
        c2296281Enf.LIZLLL.setAdapter(new C20524415Ct(0, 59));
        c2296281Enf.LJ = calendar;
        c2296281Enf.LJFF = calendar2;
        c2296281Enf.LIZIZ.setOnItemSelectedListener(new InterfaceC2295001Elb() { // from class: X.1Enj
            @Override // X.InterfaceC2295001Elb
            public final void onItemSelected(int i) {
                Calendar calendar3 = c2296281Enf.LJI;
                calendar3.set(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 1);
                int currentItem = c2296281Enf.LJ.get(11) + c2296281Enf.LIZIZ.getCurrentItem();
                if (currentItem >= 24) {
                    calendar3.set(11, currentItem - 24);
                    calendar3.add(5, 1);
                } else {
                    calendar3.set(11, currentItem);
                }
                c2296281Enf.LIZ(calendar3);
                c2296281Enf.getClass();
            }
        });
        c2296281Enf.LIZJ.setOnItemSelectedListener(new InterfaceC2295001Elb() { // from class: X.1Enk
            @Override // X.InterfaceC2295001Elb
            public final void onItemSelected(int i) {
                Calendar calendar3 = c2296281Enf.LJI;
                int i2 = calendar3.get(11);
                int i3 = c2296281Enf.LJ.get(11);
                int i4 = c2296281Enf.LJ.get(12);
                if (i3 == i2) {
                    calendar3.set(12, i4 + c2296281Enf.LIZJ.getCurrentItem());
                } else {
                    calendar3.set(12, c2296281Enf.LIZJ.getCurrentItem());
                }
                c2296281Enf.LIZ(calendar3);
                c2296281Enf.getClass();
            }
        });
        c2296281Enf.LIZLLL.setOnItemSelectedListener(new InterfaceC2295001Elb() { // from class: X.1Enl
            @Override // X.InterfaceC2295001Elb
            public final void onItemSelected(int i) {
                Calendar calendar3 = c2296281Enf.LJI;
                int i2 = calendar3.get(11);
                int i3 = calendar3.get(12);
                int i4 = c2296281Enf.LJ.get(11);
                int i5 = c2296281Enf.LJ.get(12);
                int i6 = c2296281Enf.LJ.get(13);
                if (i4 == i2 && i3 == i5) {
                    calendar3.set(13, i6 + c2296281Enf.LIZLLL.getCurrentItem());
                } else {
                    calendar3.set(13, c2296281Enf.LIZLLL.getCurrentItem());
                }
                c2296281Enf.LIZ(calendar3);
                c2296281Enf.getClass();
            }
        });
        Calendar calendar3 = c2296311Eni.LJIILJJIL;
        C2296281Enf c2296281Enf2 = this.j;
        if (c2296281Enf2.LJ != null && c2296281Enf2.LJFF != null) {
            calendar3 = calendar3 == null ? Calendar.getInstance() : calendar3;
            calendar3.set(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 1);
            c2296281Enf2.LIZ(calendar3);
        }
        this.j.getClass();
        C2296281Enf c2296281Enf3 = this.j;
        c2296281Enf3.LIZIZ.setTextXOffset(0);
        c2296281Enf3.LIZJ.setTextXOffset(0);
        c2296281Enf3.LIZLLL.setTextXOffset(0);
        C2296281Enf c2296281Enf4 = this.j;
        int i = c2296311Eni.LJIIJ;
        c2296281Enf4.LIZIZ.setItemsVisibleCount(i);
        c2296281Enf4.LIZJ.setItemsVisibleCount(i);
        c2296281Enf4.LIZLLL.setItemsVisibleCount(i);
        C2296281Enf c2296281Enf5 = this.j;
        c2296281Enf5.LIZIZ.setAlphaGradient(false);
        c2296281Enf5.LIZJ.setAlphaGradient(false);
        c2296281Enf5.LIZLLL.setAlphaGradient(false);
        LJI();
        C2296281Enf c2296281Enf6 = this.j;
        c2296281Enf6.LIZIZ.setCyclic(false);
        c2296281Enf6.LIZJ.setCyclic(false);
        c2296281Enf6.LIZLLL.setCyclic(false);
        C2296281Enf c2296281Enf7 = this.j;
        c2296281Enf7.LIZIZ.setDividerColor(-2763307);
        c2296281Enf7.LIZJ.setDividerColor(-2763307);
        c2296281Enf7.LIZLLL.setDividerColor(-2763307);
        C2296281Enf c2296281Enf8 = this.j;
        WheelView.DividerType dividerType = c2296311Eni.LJIIIZ;
        c2296281Enf8.LIZIZ.setDividerType(dividerType);
        c2296281Enf8.LIZJ.setDividerType(dividerType);
        c2296281Enf8.LIZLLL.setDividerType(dividerType);
        C2296281Enf c2296281Enf9 = this.j;
        c2296281Enf9.LIZIZ.setLineSpacingMultiplier(1.6f);
        c2296281Enf9.LIZJ.setLineSpacingMultiplier(1.6f);
        c2296281Enf9.LIZLLL.setLineSpacingMultiplier(1.6f);
        C2296281Enf c2296281Enf10 = this.j;
        c2296281Enf10.LIZIZ.setTextColorOut(-5723992);
        c2296281Enf10.LIZJ.setTextColorOut(-5723992);
        c2296281Enf10.LIZLLL.setTextColorOut(-5723992);
        C2296281Enf c2296281Enf11 = this.j;
        c2296281Enf11.LIZIZ.setTextColorCenter(-14013910);
        c2296281Enf11.LIZJ.setTextColorCenter(-14013910);
        c2296281Enf11.LIZLLL.setTextColorCenter(-14013910);
        C2296281Enf c2296281Enf12 = this.j;
        c2296281Enf12.LIZIZ.g = false;
        c2296281Enf12.LIZJ.g = false;
        c2296281Enf12.LIZLLL.g = false;
    }

    public static void LJIIIIZZ(ViewOnClickListenerC2296251Enc viewOnClickListenerC2296251Enc, View view) {
        String str;
        viewOnClickListenerC2296251Enc.getClass();
        String str2 = (String) view.getTag();
        if (str2.equals("submit")) {
            C2296311Eni c2296311Eni = viewOnClickListenerC2296251Enc.k;
            InterfaceC2296361Enn interfaceC2296361Enn = c2296311Eni.LJIIJJI;
            if (interfaceC2296361Enn != null) {
                String str3 = c2296311Eni.LJIJ;
                if (str3 == null) {
                    str3 = Constants.COLON_SEPARATOR;
                }
                boolean[] zArr = c2296311Eni.LJIILIIL;
                Calendar calendar = viewOnClickListenerC2296251Enc.j.LJI;
                int i = calendar.get(11);
                int i2 = calendar.get(12);
                int i3 = calendar.get(13);
                if (zArr == null || zArr.length != 3 || zArr[2]) {
                    str = String.format(Locale.getDefault(), "%02d%s%02d%s%02d", Integer.valueOf(i), str3, Integer.valueOf(i2), str3, Integer.valueOf(i3));
                } else if (zArr[1]) {
                    str = String.format(Locale.getDefault(), "%02d%s%02d", Integer.valueOf(i), str3, Integer.valueOf(i2));
                } else {
                    str = String.format(Locale.getDefault(), "%02d", Integer.valueOf(i));
                }
                interfaceC2296361Enn.LIZ(viewOnClickListenerC2296251Enc.f, str);
            }
            viewOnClickListenerC2296251Enc.g = true;
        } else if (str2.equals("cancel")) {
            InterfaceC2296201EnX interfaceC2296201EnX = viewOnClickListenerC2296251Enc.k.LIZ;
            if (interfaceC2296201EnX != null) {
                interfaceC2296201EnX.onCancel();
            }
            viewOnClickListenerC2296251Enc.g = true;
        }
        viewOnClickListenerC2296251Enc.LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC2296251Enc.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic.v.TimePickerView", "com_bytedance_ies_xelement_picker_view_TimePickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
