package X;

import Y.ACListenerS51S0200000_39;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.12Ng, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19787312Ng extends BaseAdapter {
    public final DecimalFormat a;
    public final Context b;
    public InterfaceC19787812Nl c;
    public List<C19787612Nj> d;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.d.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return this.d.get(i);
    }

    public C19787312Ng(Context context) {
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        this.a = decimalFormat;
        this.d = new ArrayList();
        this.b = context;
        decimalFormat.setRoundingMode(RoundingMode.HALF_UP);
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        C19787712Nk c19787712Nk;
        if (view == null) {
            view = LayoutInflater.from(this.b).inflate(R.layout.__res_0x7f0d1505, (ViewGroup) null);
            c19787712Nk = new C19787712Nk();
            c19787712Nk.LIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_n_res_0x7f0ab7d3);
            c19787712Nk.LIZIZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1_o_res_0x7f0ab7d4);
            c19787712Nk.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xwy);
            c19787712Nk.LIZLLL = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cgu);
            view.setTag(c19787712Nk);
        } else {
            c19787712Nk = (C19787712Nk) view.getTag();
        }
        C19787612Nj c19787612Nj = this.d.get(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c19787712Nk.LIZLLL, new ACListenerS51S0200000_39(this, c19787612Nj, 15));
        if (c19787612Nj.LJFF == 3) {
            c19787712Nk.LIZJ.setText("failed");
        } else {
            TextView textView = c19787712Nk.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("%");
            sb.append(this.a.format(c19787612Nj.LJ));
            textView.setText(StringBuilderCache.release(sb));
        }
        c19787712Nk.LIZIZ.setText(c19787612Nj.LIZJ);
        c19787712Nk.LIZ.setText(c19787612Nj.LIZ);
        return view;
    }
}
