package X;

import Y.ACListenerS7S0300000_6;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Snf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736280Snf extends AbstractC288060BAr<C733480Sj9> {
    public final View a;
    public final InterfaceC288020BAn b;
    public final Drawable c;
    public final SmartImageView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C736280Snf(View view, InterfaceC288020BAn interfaceC288020BAn) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = interfaceC288020BAn;
        this.c = C0X0R.LJ(view.getContext().getResources().getDrawable(R.drawable.__res_0x7f0840d4), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.__res_0x7f061c27));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y4g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC288060BAr
    public final void h2(BaseSticker baseSticker, boolean z) {
        C733480Sj9 sticker = (C733480Sj9) baseSticker;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.a.setSelected(z);
        String iconUrl = sticker.L.LIZIZ.getIconUrl();
        String extra = sticker.L.LIZIZ.getExtra();
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.tim8.updated.InfoStickerViewHolder", "isMagnifierSticker", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C740490SuS.LIZIZ, e);
        }
        if (((C2031407qn) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(extra, C2031407qn.class)).LIZIZ() != 2) {
            if (!extra.equals("MagnifierSticker")) {
                if (iconUrl != null && iconUrl.length() > 0) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(iconUrl);
                    lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad.into(this.d);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                    lightenImageRequestBuilderLoad.LJIIZILJ = this.c;
                    lightenImageRequestBuilderLoad.display();
                } else {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new File(sticker.L.LIZIZ.getPath()));
                    lightenImageRequestBuilderLoad2.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad2.into(this.d);
                    lightenImageRequestBuilderLoad2.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.FIT_CENTER);
                    lightenImageRequestBuilderLoad2.LJIIZILJ = this.c;
                    lightenImageRequestBuilderLoad2.display();
                }
            }
            View view = this.a;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS7S0300000_6(view, this, sticker, 58));
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(R.drawable.__res_0x7f0833ae);
        lightenImageRequestBuilderLoad3.into(this.d);
        lightenImageRequestBuilderLoad3.bitmapConfig(Bitmap.Config.ARGB_8888);
        lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.FIT_CENTER);
        lightenImageRequestBuilderLoad3.LJIIZILJ = this.c;
        lightenImageRequestBuilderLoad3.display();
        View view2 = this.a;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS7S0300000_6(view2, this, sticker, 58));
    }
}
