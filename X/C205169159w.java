package X;

import Y.ATListenerS646S0100000_41;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;

/* renamed from: X.159w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C205169159w extends RecyclerView.ViewHolder {
    public final TextView a;
    public final ImageView b;
    public final TextView c;
    public final C0XN4 d;

    public C205169159w(View view) {
        super(view);
        view.setPadding(0, 0, 0, UnitUtils.dp2px(20.0d));
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._9l_res_0x7f0a05e4);
        this.b = imageView;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._9p_res_0x7f0a05e8);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3hz_res_0x7f0abf97);
        this.c = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p_0);
        C0XN4 c0xn4 = new C0XN4(view.getContext(), 0);
        this.d = c0xn4;
        c0xn4.setTargetView(textView);
        SkinResourceManager skinResourceManager = SkinResourceManager.INSTANCE;
        int dotColor = skinResourceManager.getDotColor(view.getContext(), R.color.__res_0x7f0600fd);
        c0xn4.setTextColor(skinResourceManager.getBadgeTextColor(view.getContext(), R.color.BGPrimary));
        c0xn4.LJJ(35, dotColor);
        c0xn4.setBadgeGravity(17);
        if (imageView != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS646S0100000_41(imageView, 0));
        }
    }
}
