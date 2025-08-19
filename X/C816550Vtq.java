package X;

import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.settings.UseDetailTimePagesSetting;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Vtq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816550Vtq {
    public static void LIZ(View view) {
        C816560Vtr c816560VtrLJIIIIZZ;
        C816620Vtx c816620Vtx;
        Intrinsics.checkNotNullParameter(view, "view");
        C21620319cc c21620319cc = C21620319cc.LIZIZ;
        if (c21620319cc.LIZJ().LJIJ() != null) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bvm);
            textView.setTextSize(1, r1.LIZ);
            Intrinsics.checkNotNull(textView);
            LayoutParamsExtKt.LIZIZ(textView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r1.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return;
        }
        if (!FeedMainModuleLargeFontAdaption.LIZ() || (c816560VtrLJIIIIZZ = c21620319cc.dataService().LJIIIIZZ()) == null || (c816620Vtx = c816560VtrLJIIIIZZ.LIZ) == null) {
            return;
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bvm);
        textView2.setTextSize(1, c816620Vtx.LIZ);
        Intrinsics.checkNotNull(textView2);
        LayoutParamsExtKt.LIZIZ(textView2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c816620Vtx.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }

    public static int LIZIZ(QModel qModel) {
        boolean z = qModel instanceof VideoItemParams;
        VideoItemParams videoItemParams = null;
        if (z) {
            videoItemParams = (VideoItemParams) qModel;
        }
        if (videoItemParams == null) {
            return 8;
        }
        VideoItemParams videoItemParams2 = (VideoItemParams) qModel;
        if (C21621719cq.LJIIZILJ(videoItemParams2)) {
            return 8;
        }
        UseDetailTimePagesSetting useDetailTimePagesSetting = UseDetailTimePagesSetting.LIZ;
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        useDetailTimePagesSetting.getClass();
        if (UseDetailTimePagesSetting.LIZ(eventType)) {
            return 0;
        }
        if (C8244033v.LIZ() && !C19452010wl.LIZIZ.LIZLLL().LJ() && z && videoItemParams2 != null) {
            C8339037m.LIZ(videoItemParams2);
        }
        return 8;
    }
}
