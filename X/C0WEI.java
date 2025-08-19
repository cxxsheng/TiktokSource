package X;

import Y.ACListenerS57S0100000_20;
import Y.ADListenerS708S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WEI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WEI extends FrameLayout {
    public Map<Integer, View> a;
    public final C0WEJ b;
    public final List<C834840WiF> c;
    public final List<Integer> d;
    public final Dialog e;
    public boolean f;

    public final void LIZIZ() {
        this.e.setCancelable(true);
        Window window = this.e.getWindow();
        if (window == null) {
            return;
        }
        window.setWindowAnimations(R.style.__res_0x7f120cc2);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        window.setAttributes(attributes);
        window.setGravity(80);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this.e, new ADListenerS708S0100000_20(this, 9));
        setMinimumWidth(10000);
        this.e.setContentView(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.e);
    }

    public final List<Integer> getSelectedIndex() {
        ((ArrayList) this.d).clear();
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            C834840WiF c834840WiF = (C834840WiF) it.next();
            ((ArrayList) this.d).add(Integer.valueOf(c834840WiF.getCurrentSelectedValue()));
        }
        return this.d;
    }

    public final View LIZ(int i) {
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

    public final void LIZJ(List<Integer> list) {
        int iIntValue;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            if (list.size() > i) {
                iIntValue = list.get(i).intValue();
            } else {
                iIntValue = 0;
            }
            ((C834840WiF) ((ArrayList) this.c).get(i)).setSelectedValue(iIntValue);
        }
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.b.a.uic.pic.PickerView", "com_bytedance_android_uicomponent_picker_PickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WEI(Context context, C0WEJ options) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        this.a = new LinkedHashMap();
        this.b = options;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new ArrayList();
        this.e = new Dialog(context, R.style.__res_0x7f120cb6);
        if (options.LJFF) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d43f9, this, true);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d43f8, this, true);
        }
        TextView textView = (TextView) LIZ(R.id.tct);
        CharSequence text = options.LIZIZ;
        if (text == null) {
            text = context.getResources().getText(R.string.__res_0x7f11b484);
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        }
        textView.setText(text);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.tct), new ACListenerS57S0100000_20(this, 197));
        TextView textView2 = (TextView) LIZ(R.id.tcu);
        CharSequence text2 = options.LIZJ;
        if (text2 == null) {
            text2 = context.getResources().getText(R.string.__res_0x7f11b485);
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        }
        textView2.setText(text2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.tcu), new ACListenerS57S0100000_20(this, 198));
        ((TextView) LIZ(R.id.tcw)).setText(options.LIZ);
        List<? extends List<? extends CharSequence>> list = options.LJ;
        if (list != null && !list.isEmpty()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) LIZ(R.id.tcs));
            arrayList.clear();
            int size = list.size();
            for (final int i = 0; i < size && !list.get(i).isEmpty(); i++) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                this.b.getClass();
                C834840WiF c834840WiF = new C834840WiF(context2, this.b.LJFF);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
                layoutParams.weight = 1.0f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c834840WiF, layoutParams);
                c834840WiF.setOnChangeListener(new C0WEK(i) { // from class: X.0WEH
                    @Override // X.C0WEK
                    public final void onChange(int i2) {
                        C0WEI c0wei = this.LIZ;
                        C0WEG c0weg = c0wei.b.LIZLLL;
                        if (c0weg != null) {
                            c0weg.LIZLLL(c0wei.getSelectedIndex());
                        }
                    }
                });
                c834840WiF.LIZJ(list.get(i), 0);
                ((ViewGroup) LIZ(R.id.tcs)).addView(c834840WiF);
                ((ArrayList) this.c).add(c834840WiF);
            }
        }
    }
}
