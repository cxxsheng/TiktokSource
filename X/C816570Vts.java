package X;

import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.settings.NearbyFeedVideoExpiration;
import com.ss.android.ugc.aweme.feed.settings.UseDetailTimePagesSetting;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Vts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816570Vts {
    public static void LIZ(View view) {
        int i;
        C816560Vtr c816560VtrLJIIIIZZ;
        C816620Vtx c816620Vtx;
        Intrinsics.checkNotNullParameter(view, "view");
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        C816660Vu1 c816660Vu1LJIILLIIL = c21620319cc.LIZJ().LJIILLIIL();
        if (c816660Vu1LJIILLIIL != null) {
            i = c816660Vu1LJIILLIIL.LIZ;
        } else {
            i = 0;
        }
        if (i > 0) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2zg_res_0x7f0abc0f)).setTextSize(1, i);
            return;
        }
        if (!FeedMainModuleLargeFontAdaption.LIZ() || (c816560VtrLJIIIIZZ = c21620319cc.dataService().LJIIIIZZ()) == null || (c816620Vtx = c816560VtrLJIIIIZZ.LIZIZ) == null) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2zg_res_0x7f0abc0f);
        textView.setTextSize(1, c816620Vtx.LIZ);
        Intrinsics.checkNotNull(textView);
        LayoutParamsExtKt.LIZIZ(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c816620Vtx.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static int LIZIZ(QModel qModel) {
        VideoItemParams videoItemParams;
        if (qModel instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) qModel;
        } else {
            videoItemParams = null;
        }
        if (videoItemParams == null) {
            return 8;
        }
        UseDetailTimePagesSetting useDetailTimePagesSetting = UseDetailTimePagesSetting.LIZ;
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        useDetailTimePagesSetting.getClass();
        if (UseDetailTimePagesSetting.LIZ(eventType) || Intrinsics.areEqual("homepage_pad_kids", videoItemParams.getEventType())) {
            return 8;
        }
        if (Intrinsics.areEqual("homepage_fresh", videoItemParams.getEventType())) {
            Aweme aweme = videoItemParams.getAweme();
            Intrinsics.checkNotNullExpressionValue(aweme, "getAweme(...)");
            if (((Number) NearbyFeedVideoExpiration.LIZ.getValue()).intValue() != -1 && (System.currentTimeMillis() / 1000) - aweme.getCreateTime() > ((Number) r2.getValue()).intValue() * 60 * 60 * 24) {
                return 8;
            }
        }
        if (PlayletServiceProvider.INSTANCE.getPlayletHelper().LJIJJLI(videoItemParams.getEventType())) {
            return 8;
        }
        ILongVideoPlusService.LIZ.getClass();
        if (ILongVideoPlusService.Companion.LIZ().LJJ(videoItemParams.getAweme())) {
            return 8;
        }
        return 0;
    }
}
