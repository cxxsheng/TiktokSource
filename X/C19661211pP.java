package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.11pP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19661211pP {
    public final Context LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;

    public C19661211pP(Context context) {
        if (context != null) {
            this.LIZ = context;
            return;
        }
        throw new IllegalArgumentException("LoadingStatusView.Builder:Context can not be null");
    }

    public final void LIZIZ(int i) {
        View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d1452, (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.height = i;
        layoutParams.width = i;
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
        this.LIZIZ = viewInflate;
    }

    public static C19661211pP LIZ(Context context) {
        C19661211pP c19661211pP = new C19661211pP(context);
        TextView textView = (TextView) LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1453, (ViewGroup) null);
        textView.setText(R.string.__res_0x7f11359c);
        c19661211pP.LIZJ = textView;
        TextView textView2 = (TextView) LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d144c, (ViewGroup) null);
        textView2.setText(R.string.__res_0x7f11359e);
        c19661211pP.LIZIZ = textView2;
        TextView textView3 = (TextView) LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d144c, (ViewGroup) null);
        textView3.setText(R.string.__res_0x7f11359d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, null);
        c19661211pP.LIZLLL = textView3;
        return c19661211pP;
    }
}
