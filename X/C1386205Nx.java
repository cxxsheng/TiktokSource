package X;

import Y.ACListenerS16S0200000_2;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LppAdaptLargeFontModeExp;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1386205Nx extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;

    public C1386205Nx(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.b = landscapeFeedItem;
            getQuery().find(R.id.m94).image(R.drawable.__res_0x7f084422);
            TextView textView = (TextView) getQuery().find(R.id._2m3_res_0x7f0aba1a).viewNullable();
            if (textView != null) {
                textView.setText("不感兴趣");
            }
            if (textView != null) {
                textView.setTypeface(Typeface.create("sans-serif", 0));
                textView.setTextSize(1, 14.0f);
            }
            LppAdaptLargeFontModeExp.LIZ.getClass();
            if (LppAdaptLargeFontModeExp.LIZIZ() > 1.0f && textView != null) {
                textView.setTextSize(0, textView.getTextSize() * 1.15f);
            }
            View view = getQuery().view();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 752));
        }
    }
}
