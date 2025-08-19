package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.07IB, reason: invalid class name */
/* loaded from: classes34.dex */
public class C07IB {
    public final Context LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;

    public C07IB(Context context) {
        if (context != null) {
            this.LIZ = context;
            return;
        }
        throw new IllegalArgumentException("LoadingStatusView.Builder:Context can not be null");
    }

    public final void LIZIZ(int i) {
        View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d22ae, (ViewGroup) null);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.height = i;
        layoutParams.width = i;
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, layoutParams);
        this.LIZIZ = viewInflate;
    }

    public static C07IB LIZ(Context context) {
        C07IB c07ib = new C07IB(context);
        TextView textView = (TextView) LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d22af, (ViewGroup) null);
        textView.setText(R.string.__res_0x7f115412);
        c07ib.LIZJ = textView;
        TextView textView2 = (TextView) LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d22a5, (ViewGroup) null);
        textView2.setText(R.string.__res_0x7f115414);
        c07ib.LIZIZ = textView2;
        TextView textView3 = (TextView) LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d22a5, (ViewGroup) null);
        textView3.setText(R.string.__res_0x7f115413);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, null);
        c07ib.LIZLLL = textView3;
        return c07ib;
    }
}
