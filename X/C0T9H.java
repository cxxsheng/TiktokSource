package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.settings.XiguaSyncVideoDialogMsgSettings;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T9H, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T9H extends RecyclerView.ViewHolder {
    public final BaseShortVideoContext a;
    public final View.OnClickListener b;
    public final CommonItemView c;
    public final View d;
    public final XiguaSyncVideoDialogMsgSettings.VideoOriginContentConfig e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0T9H(View view, BaseShortVideoContext shortVideoContext, View.OnClickListener clickListener) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = shortVideoContext;
        this.b = clickListener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.eco);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (CommonItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.f_b_res_0x7f0a2c68);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        String str = XiguaSyncVideoDialogMsgSettings.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        XiguaSyncVideoDialogMsgSettings.XiguaVideoSyncTipsConfig xiguaVideoSyncTipsConfig = XiguaSyncVideoDialogMsgSettings.LJ;
        XiguaSyncVideoDialogMsgSettings.XiguaVideoSyncTipsConfig xiguaVideoSyncTipsConfig2 = (XiguaSyncVideoDialogMsgSettings.XiguaVideoSyncTipsConfig) settingsManager.getValueSafely("publish_main_video_sync_tips_config", XiguaSyncVideoDialogMsgSettings.XiguaVideoSyncTipsConfig.class, xiguaVideoSyncTipsConfig);
        XiguaSyncVideoDialogMsgSettings.VideoOriginContentConfig videoOrigin = (xiguaVideoSyncTipsConfig2 != null ? xiguaVideoSyncTipsConfig2 : xiguaVideoSyncTipsConfig).getVideoOrigin();
        this.e = videoOrigin == null ? XiguaSyncVideoDialogMsgSettings.LIZLLL : videoOrigin;
    }
}
