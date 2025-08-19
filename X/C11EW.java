package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.viewpager.AbsPagerAdapter;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11EW, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11EW extends AbsPagerAdapter {
    public final List<C11EY> a;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return ((ArrayList) this.a).size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11EW(Context context, LayoutInflater inflater) {
        super(context, inflater);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.a = new ArrayList();
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        C19510011Ep c19510011Ep;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (view == null) {
            view = View.inflate(this.mContext, R.layout.__res_0x7f0d2b27, null);
            Intrinsics.checkNotNull(view);
            c19510011Ep = new C19510011Ep(view);
            view.setTag(c19510011Ep);
        } else {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.tab.util.TaskPagerAdapter.TaskViewHolder");
            c19510011Ep = (C19510011Ep) tag;
        }
        C11EY config = (C11EY) ((ArrayList) this.a).get(i);
        c19510011Ep.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        View view2 = c19510011Ep.LIZ;
        Context context = view2.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view2.setBackground(C10N3.LIZ(context));
        if (C2259911DQs.LJ(config.LIZJ.getIconUrl())) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c19510011Ep.LIZ, R.id.icon);
            if (imageView != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(config.LIZJ.getIconUrl()));
                lightenImageRequestBuilderLoad.callerId("zhaohang.zoro");
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
            }
        } else {
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c19510011Ep.LIZ, R.id.icon);
            if (imageView2 != null) {
                imageView2.setImageResource(config.LIZIZ);
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c19510011Ep.LIZ, R.id.dm);
        if (textView != null) {
            textView.setText(config.LIZJ.getMainTitle());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c19510011Ep.LIZ, R.id.uvg);
        if (textView2 != null) {
            textView2.setText(config.LIZJ.getSubTitle());
        }
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c19510011Ep.LIZ, R.id.b_0);
        if (textView3 != null) {
            textView3.setText(config.LIZJ.getButtonText());
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c19510011Ep.LIZ, R.id.b_0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, config.LIZLLL);
        }
        if (Intrinsics.areEqual(config.LIZ, "publish") && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c19510011Ep.LIZ, R.id.ksl)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, config.LIZLLL);
        }
        Intrinsics.checkNotNull(view);
        return view;
    }
}
