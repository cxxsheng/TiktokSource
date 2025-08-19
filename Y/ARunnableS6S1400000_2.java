package Y;

import X.C1420305aQ;
import X.C1420405aR;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes23.dex */
public class ARunnableS6S1400000_2 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS6S1400000_2 aRunnableS6S1400000_2) {
        C1420305aQ c1420305aQ = (C1420305aQ) aRunnableS6S1400000_2.l1;
        FrameLayout frameLayout = (FrameLayout) aRunnableS6S1400000_2.l2;
        View view = (View) aRunnableS6S1400000_2.l3;
        String str = aRunnableS6S1400000_2.s0;
        View view2 = (View) aRunnableS6S1400000_2.l4;
        c1420305aQ.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
        if (!TextUtils.isEmpty(str)) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1___res_0x7f0ab79c);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bl9);
            textView.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(c1420305aQ, 4543));
            c1420305aQ.LJ.getClass();
            if (frameLayout.indexOfChild(view2) == -1) {
                frameLayout.addView(view2);
            }
        }
    }

    public static final void run$1(ARunnableS6S1400000_2 aRunnableS6S1400000_2) {
        C1420405aR c1420405aR = (C1420405aR) aRunnableS6S1400000_2.l1;
        FrameLayout frameLayout = (FrameLayout) aRunnableS6S1400000_2.l2;
        View view = (View) aRunnableS6S1400000_2.l3;
        String str = aRunnableS6S1400000_2.s0;
        View view2 = (View) aRunnableS6S1400000_2.l4;
        c1420405aR.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, view);
        if (!TextUtils.isEmpty(str)) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1___res_0x7f0ab79c);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bl9);
            textView.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(c1420405aR, 4646));
            c1420405aR.LJ.getClass();
            if (frameLayout.indexOfChild(view2) == -1) {
                frameLayout.addView(view2);
            }
        }
    }

    public ARunnableS6S1400000_2(Object obj, Object obj2, Object obj3, String str, Object obj4, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.l3 = obj3;
        this.s0 = str;
        this.l4 = obj4;
    }
}
