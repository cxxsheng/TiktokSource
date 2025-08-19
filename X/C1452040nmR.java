package X;

import Y.ADListenerS714S0100000_30;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.setting.FloatWindowSetting;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ThenKt;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452040nmR {
    public final String LIZ;
    public final String LIZIZ;

    public C1452040nmR() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_live_permission_msg_image.png");
        this.LIZ = StringBuilderCache.release(sb);
        this.LIZIZ = "/broadcastgame/ttlive_ic_game_live_float_window.png";
    }

    public final LiveDialog LIZ(Context context, DialogInterface.OnClickListener okListener, ADListenerS714S0100000_30 aDListenerS714S0100000_30) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(okListener, "okListener");
        if (Build.MANUFACTURER.equals("OPPO") && Build.VERSION.SDK_INT < 28) {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3979, (ViewGroup) null);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o4r);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o4j);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            textView.setText(R.string.__res_0x7f11a351);
            ImageLoader.LJIIJ((HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new SSettingKey<String>() { // from class: X.0QEU
                {
                    Boolean bool = Boolean.FALSE;
                    OtherwiseKt.otherwise(ThenKt.then(bool, "https://lf1-webcastcdn-tos.huoshanstatic.com/obj/live-android/oppo_permission_guide_hotsoon.png"), OtherwiseKt.otherwise(ThenKt.then(bool, "https://lf1-webcastcdn-tos.toutiaostatic.com/obj/live-android/oppo_permission_guide_toutiao.png"), OtherwiseKt.otherwise(ThenKt.then(bool, "https://lf1-webcastcdn-tos.bdxiguastatic.com/obj/live-android/oppo_permission_guide_xigua.png"), "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/oppo_permission_guide_douyin.png")));
                    OtherwiseKt.otherwise(ThenKt.then(bool, "https://lf1-webcastcdn-tos.huoshanstatic.com/obj/live-android/oppo_permission_guide_hotsoon.png"), OtherwiseKt.otherwise(ThenKt.then(bool, "https://lf1-webcastcdn-tos.toutiaostatic.com/obj/live-android/oppo_permission_guide_toutiao.png"), OtherwiseKt.otherwise(ThenKt.then(bool, "https://lf1-webcastcdn-tos.bdxiguastatic.com/obj/live-android/oppo_permission_guide_xigua.png"), "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/oppo_permission_guide_douyin.png")));
                }
            }.getValue());
            Intrinsics.checkNotNull(viewInflate);
        } else {
            viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3978, (ViewGroup) null);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o4r);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o4n);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o4j);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            HSImageView hSImageView = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o4i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
            textView2.setText(R.string.__res_0x7f11a351);
            textView3.setText(R.string.__res_0x7f11a34f);
            if (((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).isHotsoonR()) {
                simpleDraweeView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f086a27));
            } else {
                simpleDraweeView.setImageResource(R.drawable.__res_0x7f086a26);
            }
            if (FloatWindowSetting.LJ().LIZJ()) {
                OfflineImageUtils.INSTANCE.loadImage(hSImageView, this.LIZIZ);
            } else {
                ImageLoader.LJIIJ(hSImageView, this.LIZ);
            }
            Intrinsics.checkNotNull(viewInflate);
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(context, 4);
        builder.LIZ.LJFF = viewInflate;
        builder.LIZIZ(0, R.string.__res_0x7f11a324, okListener);
        builder.LIZ.LJIIIIZZ = aDListenerS714S0100000_30;
        LiveDialog liveDialogLIZ = builder.LIZ();
        liveDialogLIZ.setCanceledOnTouchOutside(false);
        liveDialogLIZ.setCancelable(false);
        Intrinsics.checkNotNull(liveDialogLIZ);
        return liveDialogLIZ;
    }
}
