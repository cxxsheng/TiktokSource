package X;

import Y.ACListenerS6S0500000_24;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.util.CommentDisplayHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.hotsearch.comment.intent.HotSearchCommentParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d7Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042290d7Y {
    public final View LIZ;
    public final Function0<HashMap<String, String>> LIZIZ;
    public ImageView LIZJ;
    public TextView LIZLLL;
    public View LJ;
    public InterfaceC1052130dNQ LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C1042290d7Y(View itemView, Function0<? extends HashMap<String, String>> getMobEvent) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(getMobEvent, "getMobEvent");
        this.LIZ = itemView;
        this.LIZIZ = getMobEvent;
        this.LIZJ = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kt__res_0x7f0a499a);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kt_);
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kt__res_0x7f0a4998);
    }

    public final void LIZ(long j, boolean z, boolean z2) {
        TextView textView;
        final ImageView imageView;
        int i;
        if (this.LIZJ != null && (textView = this.LIZLLL) != null) {
            textView.setText(CommentDisplayHelper.getDisplayCount(Long.valueOf(j)));
            TextView textView2 = this.LIZLLL;
            if (textView2 != null) {
                if (j == 0) {
                    i = 8;
                } else {
                    i = 0;
                }
                textView2.setVisibility(i);
            }
            TextView textView3 = this.LIZLLL;
            if (textView3 != null) {
                textView3.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(12.0f, UGCMonitor.EVENT_COMMENT));
            }
            Context context = this.LIZ.getContext();
            ImageView imageView2 = this.LIZJ;
            if (imageView2 != null) {
                imageView2.setSelected(z);
            }
            ImageView imageView3 = this.LIZJ;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
            }
            if (z2 && (imageView = this.LIZJ) != null) {
                imageView.animate().scaleX(0.8f).scaleY(0.8f).setDuration(80L).withEndAction(new Runnable() { // from class: X.03pi
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80L).start();
                    }
                }).start();
            }
            if (z) {
                ImageView imageView4 = this.LIZJ;
                if (imageView4 != null) {
                    Intrinsics.checkNotNull(context);
                    imageView4.setImageDrawable(CommentColorUtil.tintDrawable(context, R.drawable.__res_0x7f082cfb, R.color.__res_0x7f060156, CommentColorMode.MODE_LIGHT_OR_DARK));
                }
                TextView textView4 = this.LIZLLL;
                if (textView4 != null) {
                    textView4.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060156));
                    return;
                }
                return;
            }
            ImageView imageView5 = this.LIZJ;
            if (imageView5 != null) {
                Intrinsics.checkNotNull(context);
                imageView5.setImageDrawable(CommentColorUtil.tintDrawable(context, R.drawable.__res_0x7f082d01, R.color.__res_0x7f0600f3, CommentColorMode.MODE_LIGHT_OR_DARK));
            }
            TextView textView5 = this.LIZLLL;
            if (textView5 == null) {
                return;
            }
            textView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        }
    }

    public final void LIZIZ(int i, Comment comment, Aweme aweme, HotSearchCommentParam hotSearchCommentParam) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        LIZ(comment.getDiggCount(), comment.isUserDigged(), false);
        View view = this.LJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS6S0500000_24(view, this, hotSearchCommentParam, aweme, comment, i, 2));
        }
    }
}
