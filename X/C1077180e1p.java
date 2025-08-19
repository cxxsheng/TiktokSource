package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0e1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077180e1p {
    public static final Spannable LIZIZ(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        CharSequence text = textView.getText();
        if (text instanceof Spannable) {
            return (Spannable) text;
        }
        return null;
    }

    public static final View LIZJ(ViewStub viewStub) {
        View viewInflate = null;
        if (viewStub != null) {
            try {
                viewInflate = viewStub.inflate();
                return viewInflate;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.ut.vis14", "infsaf1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return viewInflate;
    }

    public static final void LIZLLL(View view, boolean z) {
        int i;
        if (view == null) {
            return;
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public static final int LIZ(VideoItemParams videoItemParams, FragmentActivity fragmentActivity) {
        Aweme aweme;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(ScreenUtils.getScreenHeight() * 0.5f);
        if (videoItemParams != null && aweme != null && fragmentActivity != null) {
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            return Math.max(iRoundToInt, commentServiceLLLL.LJIILIIL(fragmentActivity, aweme, new VideoCommentPageParam(aid, videoItemParams.getEventType(), videoItemParams.getPageType(), CommentListScene.VISUAL_SPEECH)));
        }
        return iRoundToInt;
    }

    public static Bitmap LJ(Drawable drawable, int i, int i2, int i3) {
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        String str;
        if ((i3 & 1) != 0) {
            i = drawable.getIntrinsicWidth();
        }
        if ((i3 & 2) != 0) {
            i2 = drawable.getIntrinsicHeight();
        }
        Intrinsics.checkNotNullParameter(drawable, "<this>");
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            if (i == bitmapDrawable.getBitmap().getWidth() && i2 == bitmapDrawable.getBitmap().getHeight()) {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = bitmapDrawable.getBitmap();
                str = "getBitmap(...)";
            } else {
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapDrawable.getBitmap(), i, i2, true);
                str = "createScaledBitmap(...)";
            }
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, str);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
        }
        Rect rect = new Rect(drawable.getBounds());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(RangesKt___RangesKt.coerceAtLeast(i, 1), RangesKt___RangesKt.coerceAtLeast(i2, 1), Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        drawable.setBounds(0, 0, i, i2);
        drawable.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
        drawable.setBounds(rect);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
