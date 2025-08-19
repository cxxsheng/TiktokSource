package X;

import Y.ACListenerS23S0200000_10;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.MiraPluginListActivity;
import com.bytedance.mira.plugin.Plugin;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0HsW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C459010HsW extends BaseAdapter {
    public final /* synthetic */ MiraPluginListActivity a;

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        List<Plugin> list = this.a.a;
        if (list != null) {
            return ((ArrayList) list).size();
        }
        return 0;
    }

    public C459010HsW(MiraPluginListActivity miraPluginListActivity) {
        this.a = miraPluginListActivity;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        List<Plugin> list = this.a.a;
        if (list != null) {
            return ((ArrayList) list).get(i);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d01de, (ViewGroup) null);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tqt);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tqv);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tqu);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tqr);
        Plugin plugin = (Plugin) ((ArrayList) this.a.a).get(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(plugin.a);
        textView.setText(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("");
        sb2.append(plugin.c);
        textView2.setText(StringBuilderCache.release(sb2));
        if (plugin.n == 1) {
            textView3.setText("pending");
            textView3.setTextColor(-7829368);
        } else if (plugin.n == 2) {
            textView3.setText("installing");
            textView3.setTextColor(-16711681);
        } else if (plugin.n == 3) {
            textView3.setText("install_fail");
            textView3.setTextColor(-65536);
        } else if (plugin.n == 4) {
            textView3.setText("installed");
            textView3.setTextColor(-16776961);
        } else if (plugin.n == 5) {
            textView3.setText("resolving");
            textView3.setTextColor(-256);
        } else if (plugin.n == 6) {
            textView3.setText("resolve_fail");
            textView3.setTextColor(-65536);
        } else if (plugin.n == 7) {
            textView3.setText("resolved");
            textView3.setTextColor(-65281);
        } else if (plugin.n == 8) {
            textView3.setText("active");
            textView3.setTextColor(-16711936);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS23S0200000_10(plugin, this, 0));
        return view;
    }
}
