package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.bridge.music.chart.MusicChartListPanel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04uB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1288004uB extends AbstractC841160WsR {
    public final MusicChartListPanel LJII;
    public TextView LJIIIIZZ;
    public ImageView LJIIIZ;

    @Override // com.bytedance.dux.panel.header.BasicPanelHeader
    public final View LIZLLL() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d243e, null, false);
        this.LJIIIIZZ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2p4_res_0x7f0aba94);
        this.LJIIIZ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m_l);
        TextView textView = this.LJIIIIZZ;
        if (textView != null) {
            Typeface fontSync = DuxFontHelper.INSTANCE.getFontSync(this.LIZ, "DouyinSansBold.otf", "dux_typeface");
            if (fontSync == null) {
                fontSync = Typeface.DEFAULT;
            }
            textView.setTypeface(fontSync);
        }
        ImageView imageView = this.LJIIIZ;
        if (imageView != null) {
            ViewExtensionsKt.expandTouchArea(imageView, MusicChartListPanel.CLOSE_BUTTON_AREA_SIDE);
        }
        ImageView imageView2 = this.LJIIIZ;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS16S0200000_2(imageView2, this, 444));
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1288004uB(Context context, MusicChartListPanel panel) {
        super(context, false, 6, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.LJII = panel;
    }
}
