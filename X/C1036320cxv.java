package X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.CommentConfigStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1036320cxv {
    public final View LIZ;
    public final CommentConfigStruct LIZIZ;
    public final Context LIZJ;
    public final FragmentActivity LIZLLL;
    public final VideoCommentPageParam LJ;
    public final Aweme LJFF;
    public final CommentColorMode LJI;

    public final void LIZIZ() {
        ImageView imageView;
        if (this.LIZJ == null) {
            return;
        }
        View view = this.LIZ;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_o_res_0x7f0a9212);
        } else {
            imageView = null;
        }
        if (C1041280d5v.LJFF(this.LJI)) {
            LJ(imageView, R.color.__res_0x7f060198, ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.drawable.__res_0x7f0808a2, null), this.LIZJ);
        } else if (C1041280d5v.LJ(this.LJI)) {
            LJ(imageView, R.color.TextReverse3, ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.drawable.__res_0x7f0808a3, null), this.LIZJ);
        } else {
            if (!C1041280d5v.LIZLLL(this.LJI)) {
                return;
            }
            LJ(imageView, R.color.__res_0x7f060097, ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.drawable.__res_0x7f0808a4, null), this.LIZJ);
        }
    }

    public final void LIZLLL() {
        SmartImageView smartImageView;
        if (this.LIZJ == null) {
            return;
        }
        View view = this.LIZ;
        if (view != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_q_res_0x7f0a9214);
        } else {
            smartImageView = null;
        }
        if (C1041280d5v.LJFF(this.LJI)) {
            LJFF(smartImageView, R.color.__res_0x7f060198, ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.drawable.__res_0x7f0808a5, null), this.LIZJ);
        } else if (C1041280d5v.LJ(this.LJI)) {
            LJFF(smartImageView, R.color.TextReverse3, ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.drawable.__res_0x7f0808a6, null), this.LIZJ);
        } else {
            if (!C1041280d5v.LIZLLL(this.LJI)) {
                return;
            }
            LJFF(smartImageView, R.color.__res_0x7f060097, ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.drawable.__res_0x7f0808a7, null), this.LIZJ);
        }
    }

    public final void LIZ() {
        TextView textView;
        View view;
        if (this.LIZJ == null) {
            return;
        }
        View view2 = this.LIZ;
        String strLJFF = null;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v_r_res_0x7f0a9215);
        } else {
            textView = null;
        }
        if (C1041280d5v.LJFF(this.LJI)) {
            View view3 = this.LIZ;
            if (view3 != null) {
                view3.setBackground(ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.color.__res_0x7f060004, null));
            }
        } else if (C1041280d5v.LJ(this.LJI)) {
            View view4 = this.LIZ;
            if (view4 != null) {
                view4.setBackground(ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.color.ConstTextInverse, null));
            }
        } else if (C1041280d5v.LIZLLL(this.LJI) && (view = this.LIZ) != null) {
            view.setBackground(ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.color.__res_0x7f06011b, null));
        }
        if (textView != null) {
            textView.setTextSize(1, C1038500d1R.LIZIZ(13.0f));
            CommentConfigStruct commentConfigStruct = this.LIZIZ;
            if (commentConfigStruct != null) {
                strLJFF = commentConfigStruct.LJFF();
            }
            textView.setText(strLJFF);
        }
    }

    public final void LIZJ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TextView textView;
        if (this.LIZJ == null) {
            return;
        }
        View view = this.LIZ;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_m_res_0x7f0a9210);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view2 = this.LIZ;
        if (view2 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v_r_res_0x7f0a9215);
        } else {
            textView = null;
        }
        if (C1041280d5v.LJFF(this.LJI)) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.color.__res_0x7f06001d, null));
            }
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), R.color.TextPrimary));
                return;
            }
            return;
        }
        if (C1041280d5v.LJ(this.LJI)) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.color.__res_0x7f060167, null));
            }
            if (textView == null) {
                return;
            }
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), R.color.TextReverse));
            return;
        }
        if (!C1041280d5v.LIZLLL(this.LJI)) {
            return;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ResourcesCompat.getDrawable(this.LIZJ.getResources(), R.color.__res_0x7f060091, null));
        }
        if (textView == null) {
            return;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LIZJ.getResources(), R.color.__res_0x7f060095));
    }

    public static void LJ(ImageView imageView, int i, Drawable drawable, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (imageView != null && drawable != null) {
            drawable.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i), PorterDuff.Mode.SRC_ATOP);
            imageView.setImageDrawable(drawable);
        }
    }

    public static void LJFF(SmartImageView smartImageView, int i, Drawable drawable, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (smartImageView != null && drawable != null) {
            drawable.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), i), PorterDuff.Mode.SRC_ATOP);
            smartImageView.setImageDrawable(drawable);
        }
    }

    public C1036320cxv(View view, CommentConfigStruct commentConfigStruct, FragmentActivity fragmentActivity, FragmentActivity activity, VideoCommentPageParam videoCommentPageParam, Aweme aweme) {
        CommentColorMode commentColorModeYk1;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = view;
        this.LIZIZ = commentConfigStruct;
        this.LIZJ = fragmentActivity;
        this.LIZLLL = activity;
        this.LJ = videoCommentPageParam;
        this.LJFF = aweme;
        CommentColorViewModel commentColorViewModelLIZIZ = C1041280d5v.LIZIZ(activity);
        this.LJI = (commentColorViewModelLIZIZ == null || (commentColorModeYk1 = commentColorViewModelLIZIZ.Yk1()) == null) ? CommentColorMode.MODE_LIGHT : commentColorModeYk1;
    }
}
