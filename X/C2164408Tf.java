package X;

import Y.ACListenerS3S0400000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Tf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2164408Tf {
    public final View LIZ;
    public final Function2<String, HashMap<String, String>, Unit> LIZIZ;
    public TextView LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public Comment LJFF;
    public String LJI;
    public String LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C2164408Tf(View itemView, Function2<? super String, ? super HashMap<String, String>, Unit> function2) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = function2;
        this.LIZJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kui);
        this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kub);
        this.LJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kud);
        TextView textView = this.LIZJ;
        if (textView != null) {
            textView.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(13.0f, UGCMonitor.EVENT_COMMENT));
            textView.setPadding(textView.getPaddingStart(), 0, textView.getPaddingEnd(), textView.getPaddingBottom());
        }
        TextView textView2 = this.LIZLLL;
        if (textView2 != null) {
            textView2.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(13.0f, UGCMonitor.EVENT_COMMENT));
        }
        TextView textView3 = this.LJ;
        if (textView3 != null) {
            textView3.setTextSize(1, LargeFontModeService.LIZ().getSpecialDipSize(13.0f, UGCMonitor.EVENT_COMMENT));
        }
        C1065250dia.LIZIZ(44, 26, this.LJ);
    }

    public final void LIZ(Comment comment, Boolean bool, Aweme aweme) {
        ConstraintLayout.LayoutParams layoutParams;
        int i;
        CharSequence text;
        String string;
        User user;
        this.LJFF = comment;
        TextView textView = this.LIZJ;
        if (textView != null) {
            Context context = this.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNullParameter(comment, "<this>");
            String strLIZ = C207520162h.LIZ(comment.getCreateTime() * 1000, context);
            Intrinsics.checkNotNullExpressionValue(strLIZ, "formatCommentCreateTimeDesc(...)");
            textView.setText(strLIZ);
        }
        TextView textView2 = this.LIZLLL;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (textView2 != null) {
            Comment comment2 = this.LJFF;
            TextView textView3 = this.LIZJ;
            if (textView3 != null) {
                text = textView3.getText();
            } else {
                text = null;
            }
            String strRelease = "";
            boolean z = !Intrinsics.areEqual(text, "");
            if (comment2 != null) {
                string = comment2.getIpLabel();
                user = comment2.getUser();
            } else {
                string = null;
                user = null;
            }
            if (!C10W6.LJIL(user) || (string != null && string.length() != 0)) {
                StringBuilder sb = StringBuilderCache.get();
                if (z) {
                    strRelease = "·";
                }
                sb.append(strRelease);
                if (string == null || string.length() == 0) {
                    string = this.LIZ.getContext().getString(R.string.__res_0x7f1139ef);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                sb.append(string);
                strRelease = StringBuilderCache.release(sb);
            }
            textView2.setText(strRelease);
        }
        TextView textView4 = this.LIZJ;
        if (textView4 != null) {
            layoutParams2 = textView4.getLayoutParams();
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                i = R.id.kua;
            } else {
                i = R.id.kt9;
            }
            layoutParams.topToBottom = i;
        }
        Comment comment3 = this.LJFF;
        if (comment3 == null) {
            return;
        }
        HashMap map = new HashMap();
        String str = this.LJI;
        if (str != null) {
            map.put("search_params", str);
        }
        String str2 = this.LJII;
        if (str2 != null) {
            map.put("hotspot_params", str2);
        }
        TextView textView5 = this.LJ;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS3S0400000_4(textView5, comment3, aweme, map, 4));
        }
        TextView textView6 = this.LIZJ;
        if (textView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new ACListenerS3S0400000_4(textView6, comment3, aweme, map, 5));
        }
        TextView textView7 = this.LIZLLL;
        if (textView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView7, new ACListenerS3S0400000_4(textView7, comment3, aweme, map, 6));
        }
    }
}
