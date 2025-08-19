package X;

import Y.ACListenerS19S0101000_52;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1I3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2381201I3f extends BaseAdapter {
    public final Context a;
    public final InterfaceC2381211I3g c;
    public final List<Integer> b = new ArrayList();
    public int d = 0;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // android.widget.Adapter
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final Integer getItem(int i) {
        return (Integer) ((ArrayList) this.b).get(i);
    }

    public final void LIZIZ(int i) {
        if (!((ArrayList) this.b).contains(Integer.valueOf(i))) {
            ((ArrayList) this.b).add(Integer.valueOf(i));
            notifyDataSetChanged();
        }
    }

    public C2381201I3f(Context context, C2381221I3h c2381221I3h) {
        this.a = context;
        this.c = c2381221I3h;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d1e6a, (ViewGroup) null);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cu4);
        String str = C2381231I3i.LJII(getItem(i).intValue()).get("data_performance_title");
        if (textView != null && !TextUtils.isEmpty(str)) {
            textView.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS19S0101000_52(this, i, 2));
        }
        return view;
    }
}
