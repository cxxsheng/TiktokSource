package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.HotspotAnchorStruct;
import kotlin.jvm.internal.ALambdaS41S1400000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xg0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C858930Xg0 {
    public static void LIZ(Context context, Aweme aweme, ViewGroup rootView, View.OnClickListener clickListener, String str) throws Throwable {
        String str2;
        FragmentActivity fragmentActivity;
        HotspotAnchorStruct hotspotAnchorStruct;
        HotspotAnchorStruct hotspotAnchorStruct2;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d15cf, rootView, true);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ktw);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ktv);
            String str3 = null;
            if (aweme != null && (hotspotAnchorStruct2 = aweme.hotspotCommentEntrance) != null) {
                str2 = hotspotAnchorStruct2.hint;
            } else {
                str2 = null;
            }
            textView.setText(str2);
            if (aweme != null && (hotspotAnchorStruct = aweme.hotspotCommentEntrance) != null) {
                str3 = hotspotAnchorStruct.text;
            }
            textView2.setText(str3);
            ALambdaS41S1400000_20 aLambdaS41S1400000_20 = new ALambdaS41S1400000_20(clickListener, textView, aweme, context, str, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(textView2, aLambdaS41S1400000_20, 599));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS16S0200000_2(textView2, aLambdaS41S1400000_20, 600));
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                CommentService.LIZ.getClass();
                if (CommentServiceImpl.LLLL().LJJIJIL(fragmentActivity)) {
                    textView.setTextColor(C847820X7p.LIZJ(R.color.TextSecondary, context));
                    textView2.setTextColor(C847820X7p.LIZJ(R.color.__res_0x7f0601f2, context));
                } else {
                    textView.setTextColor(C847820X7p.LIZ(R.color.TextSecondary, context));
                    textView2.setTextColor(C847820X7p.LIZ(R.color.__res_0x7f0601f2, context));
                }
            }
        }
    }
}
