package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Veh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807160Veh {
    public static int LIZ(QModel qModel, QUIModuleBusinessScene mUiModuleBusinessScene) {
        String aid;
        VideoItemParams videoItemParams;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        if (!C21625319dQ.LIZJ(qModel, mUiModuleBusinessScene, true)) {
            return 8;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[anchor v2 isShow return visible][Presenter],aid=");
        Integer numValueOf = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" @");
        if (qModel != null) {
            numValueOf = Integer.valueOf(System.identityHashCode(qModel));
        }
        sb.append(numValueOf);
        sb.append('}');
        C21641219fz.LIZ(StringBuilderCache.release(sb));
        return 0;
    }

    public static View LIZIZ(Context context, int i, ViewGroup viewGroup, boolean z) throws Throwable {
        int iIntValue;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewGroup, false);
        if (z) {
            Integer numLJIILIIL = C21620319cc.LIZIZ.LIZJ().LJIILIIL();
            if (numLJIILIIL != null) {
                iIntValue = numLJIILIIL.intValue();
            } else {
                iIntValue = 6;
            }
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, iIntValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = iRoundToInt;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
