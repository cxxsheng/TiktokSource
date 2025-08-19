package X;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lvideo.theater.recommend.RecommendVideoVH;
import com.ss.ugc.aweme.AlbumInfoStruct;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.09ER, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09ER {
    public static final void LIZIZ(RecommendVideoVH recommendVideoVH, long j) {
        Intrinsics.checkNotNullParameter(recommendVideoVH, "<this>");
        View view = recommendVideoVH.itemView;
        if (C1695730u7U.LJJIJIIJI(recommendVideoVH.k)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6z).setBackground(ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f084400));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6z);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6p);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            if (j >= 0) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6p);
                if (textView != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("试看");
                    sb.append(C0QY6.LIZ((int) j));
                    textView.setText(StringBuilderCache.release(sb));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ndb);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2zr_res_0x7f0abc1a);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
                    return;
                }
                return;
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6p);
            if (textView2 != null) {
                textView2.setText("试看结束");
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ndb);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2zr_res_0x7f0abc1a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 == null) {
                return;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ndb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2zr_res_0x7f0abc1a);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6p);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(8);
    }

    public static final void LIZ(RecommendVideoVH recommendVideoVH, AlbumInfoStruct albumInfo, Aweme aweme) {
        float f;
        String strValueOf;
        String str;
        Integer num;
        Intrinsics.checkNotNullParameter(recommendVideoVH, "<this>");
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        View view = recommendVideoVH.itemView;
        ViewExtensionsKt.makeGone(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rvl));
        C23613096y.LIZIZ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n6z), albumInfo, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), false, 8);
        String str2 = albumInfo.score;
        if (str2 != null) {
            f = Float.parseFloat(str2);
        } else {
            f = 0.0f;
        }
        if (f > 8.0f) {
            ViewExtensionsKt.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wxg));
            ViewExtensionsKt.makeGone(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sru));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wxg)).getPaint().setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wxg)).getLineHeight(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F1CF9B"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFEED3"), Shader.TileMode.CLAMP));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wxg)).setText(albumInfo.score);
        } else {
            ViewExtensionsKt.makeGone(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wxg));
            ViewExtensionsKt.LJIIIIZZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sru));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sru);
            if (albumInfo.seqsCount > 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((char) 20840);
                sb.append(albumInfo.seqsCount);
                List<Integer> list = albumInfo.typeList;
                if (list != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && num.intValue() == 4) {
                    str = "期";
                } else {
                    str = "集";
                }
                sb.append(str);
                strValueOf = StringBuilderCache.release(sb);
            } else {
                strValueOf = String.valueOf(C0QY6.LIZ(((int) albumInfo.duration) * 1000));
            }
            textView.setText(strValueOf);
        }
        LIZIZ(recommendVideoVH, recommendVideoVH.i2());
    }
}
