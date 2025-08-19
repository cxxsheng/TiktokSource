package X;

import android.view.View;
import android.widget.TextView;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mask.ui.MultiSegmentMaskView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14AW, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C14AW {
    public static void LJFF(MultiSegmentMaskView multiSegmentMaskView) {
        if (multiSegmentMaskView != null) {
            multiSegmentMaskView.setTag(R.id.erx, Boolean.TRUE);
        }
    }

    public static void LIZ(MultiSegmentMaskView maskView) {
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        if (maskView.getVisibility() == 0) {
            maskView.setTag(R.id.erw, 0);
            maskView.setVisibility(8);
        }
    }

    public static boolean LIZIZ(MultiSegmentMaskView multiSegmentMaskView) {
        if (multiSegmentMaskView != null) {
            return Intrinsics.areEqual(multiSegmentMaskView.getTag(R.id.erx), Boolean.TRUE);
        }
        return false;
    }

    public static void LJI(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.desc);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView)) {
            LJII((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            LJII((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
    }

    public static void LJII(TextView textView) {
        if (textView == null || textView.getShadowRadius() <= 0.0f) {
            return;
        }
        textView.setTag(R.id.er4, new C1758180vkD(textView.getShadowRadius(), textView.getShadowDx(), textView.getShadowDy(), textView.getShadowColor()));
        textView.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
    }

    public static void LJIIIIZZ(MultiSegmentMaskView maskView) {
        Intrinsics.checkNotNullParameter(maskView, "maskView");
        Object tag = maskView.getTag(R.id.erw);
        if (tag != null && maskView.getVisibility() == 8 && Intrinsics.areEqual(tag, (Object) 0)) {
            maskView.setVisibility(0);
            maskView.setTag(R.id.erw, null);
        }
    }

    public static void LJIIIZ(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.desc);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView)) {
            LJIIJ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            LJIIJ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
    }

    public static void LJIIJ(TextView textView) {
        C1758180vkD c1758180vkD;
        if (textView == null || textView.getShadowRadius() > 0.0f) {
            return;
        }
        Object tag = textView.getTag(R.id.er4);
        if ((tag instanceof C1758180vkD) && (c1758180vkD = (C1758180vkD) tag) != null) {
            textView.setShadowLayer(c1758180vkD.LIZ, c1758180vkD.LIZIZ, c1758180vkD.LIZJ, c1758180vkD.LIZLLL);
            textView.setTag(R.id.er4, null);
        }
    }

    public static boolean LIZLLL(FeedItemFragmentVM feedItemVM) {
        Integer second;
        boolean zBooleanValue;
        int iIntValue;
        Intrinsics.checkNotNullParameter(feedItemVM, "feedItemVM");
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notSelected :selected = ");
        sb.append(feedItemVM.b.getValue());
        sb.append(",SCROLL_STATE = ");
        Pair<Integer, Integer> value = feedItemVM.N5.getValue();
        if (value != null) {
            second = value.getSecond();
        } else {
            second = null;
        }
        sb.append(second);
        log.d("VideoMaskHider", StringBuilderCache.release(sb));
        Boolean value2 = feedItemVM.b.getValue();
        if (value2 != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Pair<Integer, Integer> value3 = feedItemVM.N5.getValue();
        if (value3 != null) {
            iIntValue = value3.getSecond().intValue();
        } else {
            iIntValue = 0;
        }
        if (zBooleanValue || iIntValue != 0) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(View view, View view2) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int[] iArr = new int[2];
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nv7)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
            int[] iArr2 = new int[2];
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr2);
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("leftAreaCheck : authorLayout = ");
                sb.append(iArr[1]);
                sb.append(",videoLocation = ");
                sb.append(iArr2[1]);
                sb.append(",videoView height = ");
                sb.append(view2.getMeasuredHeight());
                log.d("VideoMaskHider", StringBuilderCache.release(sb));
                if (iArr[1] > iArr2[1] + view2.getMeasuredHeight()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static boolean LJ(Aweme aweme, MultiSegmentMaskView multiSegmentMaskView, View view) {
        if (multiSegmentMaskView == null) {
            return false;
        }
        boolean zLIZIZ = LIZIZ(multiSegmentMaskView);
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDescCollapse : isHide = ");
        sb.append(zLIZIZ);
        sb.append(",des = ");
        sb.append(aweme.getDesc());
        log.d("VideoMaskHider", StringBuilderCache.release(sb));
        if (zLIZIZ) {
            LIZ(multiSegmentMaskView);
            LJI(view);
        }
        return zLIZIZ;
    }
}
