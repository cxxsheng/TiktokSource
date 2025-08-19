package X;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xelement.picker.LynxPickerView;
import com.bytedance.ies.xelement.picker.view.WheelView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.1EnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class ViewOnClickListenerC2296151EnS extends AbstractC2296211EnY implements View.OnClickListener {
    public C2237571CbA j;
    public final C2296171EnU k;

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
            OperateMonitor.onClick(view, ViewOnClickListenerC2296151EnS.class.getName());
            LJIIIIZZ(this, view);
        }
    }

    public ViewOnClickListenerC2296151EnS(C2296171EnU c2296171EnU) throws Resources.NotFoundException {
        String str;
        String str2;
        String str3;
        super(c2296171EnU.LIZJ);
        this.k = c2296171EnU;
        Context context = c2296171EnU.LIZJ;
        Dialog dialog = this.e;
        if (dialog != null) {
            LJFF().getClass();
            dialog.setCancelable(true);
        }
        LIZLLL();
        LIZJ();
        LayoutInflater.from(context).inflate(c2296171EnU.LIZIZ, this.b);
        TextView textView = (TextView) LIZIZ(R.id._2qm_res_0x7f0abaaa);
        View viewLIZIZ = LIZIZ(R.id.xm__res_0x7f0a9a8b);
        TextView textView2 = (TextView) LIZIZ(R.id.b_i_res_0x7f0a12b0);
        TextView textView3 = (TextView) LIZIZ(R.id.b96);
        textView2.setTag("submit");
        textView3.setTag("cancel");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, this);
        Map<String, String> mapLocalize = c2296171EnU.LJIILL.localize();
        if (TextUtils.isEmpty(null)) {
            str = mapLocalize.get("confirm");
        } else {
            str = null;
        }
        textView2.setText(str);
        if (TextUtils.isEmpty(null)) {
            str2 = mapLocalize.get("cancel");
        } else {
            str2 = null;
        }
        textView3.setText(str2);
        if (TextUtils.isEmpty(c2296171EnU.LIZLLL)) {
            str3 = "";
        } else {
            str3 = c2296171EnU.LIZLLL;
        }
        textView.setText(str3);
        textView2.setTextColor(c2296171EnU.LJ);
        textView3.setTextColor(c2296171EnU.LJFF);
        textView.setTextColor(c2296171EnU.LJI);
        viewLIZIZ.setBackgroundColor(-657931);
        float f = 17;
        textView2.setTextSize(f);
        textView3.setTextSize(f);
        textView.setTextSize(c2296171EnU.LJII);
        View viewLIZIZ2 = LIZIZ(R.id.tb2);
        viewLIZIZ2.setBackgroundColor(-1);
        final C2237571CbA c2237571CbA = new C2237571CbA(viewLIZIZ2);
        this.j = c2237571CbA;
        c2237571CbA.LJFF = c2296171EnU;
        InterfaceC2237581CbB interfaceC2237581CbB = c2296171EnU.LJIIJJI;
        if (interfaceC2237581CbB != null) {
            c2237571CbA.LJ = interfaceC2237581CbB;
        }
        List<List<String>> list = c2296171EnU.LJIILIIL;
        if (list == null) {
            c2237571CbA.LIZJ = null;
            ((ArrayList) c2237571CbA.LIZIZ).clear();
            View view = c2237571CbA.LIZ;
            if (view instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
            }
        } else {
            List<List<String>> list2 = c2237571CbA.LIZJ;
            if (list2 == null) {
                c2237571CbA.LIZJ = new ArrayList();
            } else {
                ((ArrayList) list2).clear();
            }
            ((ArrayList) c2237571CbA.LIZJ).addAll(list);
            final int i = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) list;
                if (i < arrayList.size()) {
                    final List list3 = (List) arrayList.get(i);
                    if (list3 == null) {
                        throw new IllegalArgumentException("items can not be null");
                    }
                    while (((ArrayList) c2237571CbA.LIZIZ).size() <= i) {
                        WheelView wheelView = new WheelView(c2237571CbA.LIZ.getContext(), null);
                        wheelView.setLocalizeAdapter(c2237571CbA.LJFF.LJIILL);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -1);
                        layoutParams.weight = 1.0f;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(wheelView, layoutParams);
                        wheelView.setOnItemSelectedListener(new InterfaceC2295001Elb() { // from class: X.1EnV
                            @Override // X.InterfaceC2295001Elb
                            public final void onItemSelected(int i2) {
                                ((ArrayList) c2237571CbA.LIZLLL).set(i, Integer.valueOf(i2));
                                ArrayList arrayList2 = new ArrayList(c2237571CbA.LIZLLL);
                                InterfaceC2237581CbB interfaceC2237581CbB2 = c2237571CbA.LJ;
                                if (interfaceC2237581CbB2 != null) {
                                    LynxPickerView.m541showMultiSelectorPicker$lambda24(((C2296191EnW) interfaceC2237581CbB2).LIZ, arrayList2, i, Integer.valueOf(i2));
                                }
                            }
                        });
                        View view2 = c2237571CbA.LIZ;
                        if (view2 instanceof ViewGroup) {
                            ((ViewGroup) view2).addView(wheelView);
                        }
                        ((ArrayList) c2237571CbA.LIZIZ).add(wheelView);
                    }
                    ((WheelView) ((ArrayList) c2237571CbA.LIZIZ).get(i)).setAdapter(new InterfaceC2294981ElZ<String>(list3) { // from class: X.15Cr
                        public final List<String> LIZ;

                        @Override // X.InterfaceC2294981ElZ
                        public final int LIZ() {
                            return this.LIZ.size();
                        }

                        {
                            this.LIZ = list3;
                        }

                        @Override // X.InterfaceC2294981ElZ
                        public final String getItem(int i2) {
                            if (i2 >= 0 && i2 < this.LIZ.size()) {
                                return this.LIZ.get(i2);
                            }
                            return "";
                        }
                    });
                    i++;
                } else if (((ArrayList) c2237571CbA.LIZLLL).size() != ((ArrayList) c2237571CbA.LIZJ).size()) {
                    c2237571CbA.LIZ(null);
                }
            }
        }
        C2237571CbA c2237571CbA2 = this.j;
        this.k.getClass();
        Iterator it = ((ArrayList) c2237571CbA2.LIZIZ).iterator();
        while (it.hasNext()) {
            ((WheelView) it.next()).setTextSize(18);
        }
        C2237571CbA c2237571CbA3 = this.j;
        int i2 = this.k.LJIIJ;
        Iterator it2 = ((ArrayList) c2237571CbA3.LIZIZ).iterator();
        while (it2.hasNext()) {
            ((WheelView) it2.next()).setItemsVisibleCount(i2);
        }
        C2237571CbA c2237571CbA4 = this.j;
        this.k.getClass();
        Iterator it3 = ((ArrayList) c2237571CbA4.LIZIZ).iterator();
        while (it3.hasNext()) {
            ((WheelView) it3.next()).setAlphaGradient(false);
        }
        C2237571CbA c2237571CbA5 = this.j;
        this.k.getClass();
        Iterator it4 = ((ArrayList) c2237571CbA5.LIZIZ).iterator();
        while (it4.hasNext()) {
            ((WheelView) it4.next()).setLabel(null);
        }
        C2237571CbA c2237571CbA6 = this.j;
        this.k.getClass();
        Iterator it5 = ((ArrayList) c2237571CbA6.LIZIZ).iterator();
        while (it5.hasNext()) {
            it5.next();
        }
        this.k.getClass();
        this.k.getClass();
        C2237571CbA c2237571CbA7 = this.j;
        this.k.getClass();
        Iterator it6 = ((ArrayList) c2237571CbA7.LIZIZ).iterator();
        while (it6.hasNext()) {
            ((WheelView) it6.next()).setCyclic(false);
        }
        C2237571CbA c2237571CbA8 = this.j;
        Typeface typeface = this.k.LJIIIIZZ;
        Iterator it7 = ((ArrayList) c2237571CbA8.LIZIZ).iterator();
        while (it7.hasNext()) {
            ((WheelView) it7.next()).setTypeface(typeface);
        }
        this.k.getClass();
        LJI();
        C2237571CbA c2237571CbA9 = this.j;
        this.k.getClass();
        Iterator it8 = ((ArrayList) c2237571CbA9.LIZIZ).iterator();
        while (it8.hasNext()) {
            ((WheelView) it8.next()).setDividerColor(-2763307);
        }
        C2237571CbA c2237571CbA10 = this.j;
        WheelView.DividerType dividerType = this.k.LJIIIZ;
        Iterator it9 = ((ArrayList) c2237571CbA10.LIZIZ).iterator();
        while (it9.hasNext()) {
            ((WheelView) it9.next()).setDividerType(dividerType);
        }
        C2237571CbA c2237571CbA11 = this.j;
        this.k.getClass();
        Iterator it10 = ((ArrayList) c2237571CbA11.LIZIZ).iterator();
        while (it10.hasNext()) {
            ((WheelView) it10.next()).setLineSpacingMultiplier(1.6f);
        }
        C2237571CbA c2237571CbA12 = this.j;
        this.k.getClass();
        Iterator it11 = ((ArrayList) c2237571CbA12.LIZIZ).iterator();
        while (it11.hasNext()) {
            ((WheelView) it11.next()).setTextColorOut(-5723992);
        }
        C2237571CbA c2237571CbA13 = this.j;
        this.k.getClass();
        Iterator it12 = ((ArrayList) c2237571CbA13.LIZIZ).iterator();
        while (it12.hasNext()) {
            ((WheelView) it12.next()).setTextColorCenter(-14013910);
        }
        C2237571CbA c2237571CbA14 = this.j;
        this.k.getClass();
        Iterator it13 = ((ArrayList) c2237571CbA14.LIZIZ).iterator();
        while (it13.hasNext()) {
            ((WheelView) it13.next()).g = false;
        }
        List<Integer> list4 = this.k.LJIILJJIL;
        C2237571CbA c2237571CbA15 = this.j;
        if (c2237571CbA15 != null) {
            c2237571CbA15.LIZ(list4);
        }
    }

    public static void LJIIIIZZ(ViewOnClickListenerC2296151EnS viewOnClickListenerC2296151EnS, View view) {
        viewOnClickListenerC2296151EnS.getClass();
        String str = (String) view.getTag();
        if (str.equals("submit")) {
            if (viewOnClickListenerC2296151EnS.k.LJIIL != null) {
                C2237571CbA c2237571CbA = viewOnClickListenerC2296151EnS.j;
                c2237571CbA.getClass();
                viewOnClickListenerC2296151EnS.k.LJIIL.LIZ(new ArrayList(c2237571CbA.LIZLLL));
            }
            viewOnClickListenerC2296151EnS.g = true;
        } else if (str.equals("cancel")) {
            InterfaceC2296201EnX interfaceC2296201EnX = viewOnClickListenerC2296151EnS.k.LIZ;
            if (interfaceC2296201EnX != null) {
                interfaceC2296201EnX.onCancel();
            }
            viewOnClickListenerC2296151EnS.g = true;
        }
        viewOnClickListenerC2296151EnS.LIZ();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC2296151EnS.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xe.pic.v.SelectorPickerView", "com_bytedance_ies_xelement_picker_view_SelectorPickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
