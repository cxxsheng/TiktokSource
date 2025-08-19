package X;

import Y.ACListenerS19S0101000_52;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.18ke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21415318ke extends BaseAdapter {
    public final Context a;
    public final List<Integer> b = new ArrayList();
    public final InterfaceC21415418kf c;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        return ((ArrayList) this.b).get(i);
    }

    public final void LIZIZ(int i) {
        if (!((ArrayList) this.b).contains(Integer.valueOf(i))) {
            ((ArrayList) this.b).add(Integer.valueOf(i));
        }
        notifyDataSetChanged();
    }

    public C21415318ke(Context context, InterfaceC21415418kf interfaceC21415418kf) {
        this.a = context;
        this.c = interfaceC21415418kf;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d1e6e, (ViewGroup) null);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.htg);
        int iIntValue = ((Integer) ((ArrayList) this.b).get(i)).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS19S0101000_52(this, iIntValue, 1));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.entrance_text);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.htk);
        switch (iIntValue) {
            case 0:
                textView.setText(R.string.__res_0x7f119114);
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08263b));
                break;
            case 1:
                textView.setText(R.string.__res_0x7f11962f);
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08743a));
                break;
            case 2:
                textView.setText(R.string.__res_0x7f11ae85);
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f085316));
                break;
            case 3:
                textView.setText(R.string.__res_0x7f11a632);
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08459c));
                break;
            case 4:
                textView.setText(R.string.__res_0x7f11a9c9);
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f084b7b));
                break;
            case 5:
                textView.setText(R.string.__res_0x7f119000);
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08048e));
                break;
            case 6:
                textView.setText(R.string.__res_0x7f119510);
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f081794));
                break;
            case 7:
                textView.setText(R.string.__res_0x7f11af29);
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0858a7));
                break;
            case 8:
                textView.setText(R.string.__res_0x7f11b184);
                imageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f085ee0));
                break;
        }
        textView.setTextColor(-1);
        if (C2381231I3i.LJFF(iIntValue).isEmpty()) {
            view.setVisibility(8);
        }
        return view;
    }
}
