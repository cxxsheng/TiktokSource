package X;

import Y.ACListenerS36S0200000_23;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.viewpager.AbsPagerAdapter;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.0cM3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1012840cM3 extends AbsPagerAdapter {
    public static int b;
    public static int c;
    public List<C1012850cM4> a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<C1012850cM4> list = this.a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public C1012840cM3(Context context, LayoutInflater layoutInflater) {
        super(context, layoutInflater);
        if (b == 0) {
            int screenWidth = UIUtils.getScreenWidth(context);
            b = screenWidth;
            c = (int) (screenWidth / 4.787d);
        }
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final View getView(int i, View view, ViewGroup viewGroup) throws Throwable {
        C1012860cM5 c1012860cM5;
        if (view == null) {
            view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.mInflater, R.layout.__res_0x7f0d08b5, viewGroup, false);
            c1012860cM5 = new C1012860cM5(view);
            view.setTag(c1012860cM5);
        } else {
            c1012860cM5 = (C1012860cM5) view.getTag();
        }
        if (getCount() > 0) {
            C1012850cM4 c1012850cM4 = this.a.get(i);
            c1012860cM5.getClass();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(c1012850cM4.LIZLLL()));
            lightenImageRequestBuilderLoad.resize(b, c);
            lightenImageRequestBuilderLoad.into(c1012860cM5.LIZJ);
            lightenImageRequestBuilderLoad.display();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1012860cM5.LIZ, new ACListenerS36S0200000_23(c1012860cM5, c1012850cM4, 15));
        }
        return view;
    }
}
