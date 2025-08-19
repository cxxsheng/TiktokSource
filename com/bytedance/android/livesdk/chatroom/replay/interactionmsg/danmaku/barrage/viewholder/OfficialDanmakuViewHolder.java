package com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.viewholder;

import X.C07SS;
import X.C07SV;
import X.C07TB;
import X.C1360105Dw;
import X.C1607110roY;
import X.C1669806Yz;
import X.C1907207Sh;
import X.C1908107Sq;
import X.C1908407St;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.view.VSGifDanmuTextView;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.utils.ReplayDanmakuUtilsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.config.ReplayBarrageSettingFont;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class OfficialDanmakuViewHolder {
    public final View LIZ;
    public final C07SS LIZIZ;
    public final C07SV LIZJ;
    public final C1607110roY LIZLLL;
    public final View LJ;
    public final ImageView LJFF;
    public final C1908407St LJI;

    public OfficialDanmakuViewHolder(View itemView, C07SS message, C07SV danmakuSettingConfig, C1607110roY barrageConfig, DataCenter dataCenter) {
        IBaseUser userInfo;
        int i;
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(danmakuSettingConfig, "danmakuSettingConfig");
        Intrinsics.checkNotNullParameter(barrageConfig, "barrageConfig");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = itemView;
        this.LIZIZ = message;
        this.LIZJ = danmakuSettingConfig;
        this.LIZLLL = barrageConfig;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z0x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJFF = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._13c_res_0x7f0ab65f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        VSGifDanmuTextView vSGifDanmuTextView = (VSGifDanmuTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        vSGifDanmuTextView.setTextSize(danmakuSettingConfig.LIZ.LJFF);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            int i4 = danmakuSettingConfig.LIZ.LJ;
            layoutParams.height = i4;
            layoutParams.width = i4;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
        }
        String idStr = DataCenterExtensionsKt.LIZ(dataCenter).idStr;
        Intrinsics.checkNotNullExpressionValue(idStr, "idStr");
        CharSequence charSequenceLIZIZ = ReplayDanmakuUtilsKt.LIZIZ(message, danmakuSettingConfig);
        if (message.LIZIZ()) {
            IBaseUser userInfo2 = message.getUserInfo();
            String nickName = (userInfo2 == null || (nickName = userInfo2.getNickName()) == null) ? "" : nickName;
            ReplayBarrageSettingFont replayBarrageSettingFont = danmakuSettingConfig.LIZJ;
            if (replayBarrageSettingFont != ReplayBarrageSettingFont.VS_PORTRAIT && replayBarrageSettingFont != ReplayBarrageSettingFont.VS_PORTRAIT_SMALL && replayBarrageSettingFont != ReplayBarrageSettingFont.VS_PORTRAIT_MID && replayBarrageSettingFont != ReplayBarrageSettingFont.VS_PORTRAIT_BIG && replayBarrageSettingFont != ReplayBarrageSettingFont.VS_PORTRAIT_LARGE) {
                i = 12;
                i2 = 6;
                i3 = 5;
            } else {
                i = 8;
                i2 = 4;
                i3 = 3;
            }
            if (nickName.length() >= i) {
                nickName = nickName.subSequence(0, i2) + "..." + nickName.subSequence(nickName.length() - i3, nickName.length());
            }
            Intrinsics.checkNotNull(nickName);
            charSequenceLIZIZ = new SpannableStringBuilder(nickName).append((CharSequence) ": ").append(charSequenceLIZIZ);
        }
        vSGifDanmuTextView.LIZLLL(danmakuSettingConfig, idStr, charSequenceLIZIZ);
        List<String> listLIZJ = message.LIZJ();
        listLIZJ = listLIZJ == null ? CollectionsKt__CollectionsKt.emptyList() : listLIZJ;
        int iLIZ = ReplayDanmakuUtilsKt.LIZ(message, danmakuSettingConfig);
        if (ReplayDanmakuUtilsKt.LIZLLL(message)) {
            vSGifDanmuTextView.setGradientColors(listLIZJ);
        } else {
            vSGifDanmuTextView.setTextSingleColor(iLIZ);
        }
        C1908107Sq c1908107SqLIZ = C1907207Sh.LIZ(message, danmakuSettingConfig);
        float f = c1908107SqLIZ.LIZ;
        int i5 = c1908107SqLIZ.LIZIZ;
        vSGifDanmuTextView.f = f;
        vSGifDanmuTextView.g = i5;
        vSGifDanmuTextView.LIZ();
        float f2 = c1908107SqLIZ.LIZ;
        vSGifDanmuTextView.setShadowLayer(new C07TB(f2, f2, f2, c1908107SqLIZ.LIZJ));
        C1669806Yz.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, danmakuSettingConfig.LIZ.LJI);
        String strLJ = message.LJ();
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(strLJ);
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(60.0f);
            gradientDrawable.setColors(new int[]{ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 178), ColorUtils.setAlphaComponent(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, 0)});
            gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.bar.vie.off24", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C1908407St c1908407St = new C1908407St(this.LIZ, this.LIZLLL, this.LIZJ, this.LIZIZ.getChatContent(), this.LIZIZ);
        this.LJI = c1908407St;
        c1908407St.LJ = true;
        IImageModel iImageModelLJIIIIZZ = this.LIZIZ.LJIIIIZZ();
        if (iImageModelLJIIIIZZ != null || ((userInfo = this.LIZIZ.getUserInfo()) != null && (iImageModelLJIIIIZZ = userInfo.getAvatarThumb()) != null)) {
            C1360105Dw.LIZ().LIZJ(iImageModelLJIIIIZZ, new ALambdaS887S0100000_3(this, 307));
        }
    }
}
