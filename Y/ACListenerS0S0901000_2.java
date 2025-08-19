package Y;

import X.C05LN;
import X.C0XNL;
import android.text.SpannableString;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes23.dex */
public class ACListenerS0S0901000_2 implements View.OnClickListener {
    public final int $t;
    public int i9;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS0S0901000_2 aCListenerS0S0901000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS0S0901000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0901000_2.class.getName());
            LIZ$0(aCListenerS0S0901000_2, view);
        }
    }

    public static final void onClick$1(ACListenerS0S0901000_2 aCListenerS0S0901000_2, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS0S0901000_2, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS0S0901000_2.class.getName());
            LIZ$1(aCListenerS0S0901000_2, view);
        }
    }

    public static void LIZ$0(ACListenerS0S0901000_2 aCListenerS0S0901000_2, View view) {
        String simpleName;
        ImageView imageView = (ImageView) aCListenerS0S0901000_2.l0;
        View view2 = (View) aCListenerS0S0901000_2.l1;
        Function1 function1 = (Function1) aCListenerS0S0901000_2.l2;
        ViewGroup viewGroup = (ViewGroup) aCListenerS0S0901000_2.l3;
        TextView textView = (TextView) aCListenerS0S0901000_2.l4;
        SpannableString spannableString = (SpannableString) aCListenerS0S0901000_2.l5;
        SpannableString spannableString2 = (SpannableString) aCListenerS0S0901000_2.l6;
        Function3 function3 = (Function3) aCListenerS0S0901000_2.l7;
        C05LN.LIZ(aCListenerS0S0901000_2.i9, spannableString, spannableString2, view2, viewGroup, imageView, textView, (TextView) aCListenerS0S0901000_2.l8, function1, function3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0901000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.PlaylistUtils$setTextForDesc$1$1", "com_ss_android_ugc_aweme_dsp_playlist_PlaylistUtils$setTextForDesc$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS0S0901000_2 aCListenerS0S0901000_2, View view) {
        String simpleName;
        ImageView imageView = (ImageView) aCListenerS0S0901000_2.l0;
        View view2 = (View) aCListenerS0S0901000_2.l1;
        Function1 function1 = (Function1) aCListenerS0S0901000_2.l2;
        ViewGroup viewGroup = (ViewGroup) aCListenerS0S0901000_2.l3;
        TextView textView = (TextView) aCListenerS0S0901000_2.l4;
        SpannableString spannableString = (SpannableString) aCListenerS0S0901000_2.l5;
        SpannableString spannableString2 = (SpannableString) aCListenerS0S0901000_2.l6;
        Function3 function3 = (Function3) aCListenerS0S0901000_2.l7;
        C05LN.LIZ(aCListenerS0S0901000_2.i9, spannableString, spannableString2, view2, viewGroup, imageView, textView, (TextView) aCListenerS0S0901000_2.l8, function1, function3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS0S0901000_2.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.PlaylistUtils$setTextForDesc$1$2", "com_ss_android_ugc_aweme_dsp_playlist_PlaylistUtils$setTextForDesc$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS0S0901000_2(int i, SpannableString spannableString, SpannableString spannableString2, View view, ViewGroup viewGroup, ImageView imageView, TextView textView, TextView textView2, Function1 function1, Function3 function3, int i2) {
        this.$t = i2;
        this.l0 = imageView;
        this.l1 = view;
        this.l2 = function1;
        this.l3 = viewGroup;
        this.l4 = textView;
        this.l5 = spannableString;
        this.l6 = spannableString2;
        this.l7 = function3;
        this.l8 = textView2;
        this.i9 = i;
    }
}
