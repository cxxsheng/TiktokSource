package X;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import butterknife.internal.DebouncingOnClickListener;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.ss.alog.middleware.ALogService;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.ALambdaS302S0300000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kSx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324640kSx {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FrameLayout frameLayout) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.bqb);
        if (textView == null) {
            return;
        }
        if (ToolUtils.isInstalledApp(frameLayout.getContext(), "com.ss.android.article.news")) {
            textView.setText("打开今日头条查看更多");
        } else {
            textView.setText("下载今日头条查看更多");
        }
    }

    public static void LIZIZ(Boolean bool, FrameLayout frameLayout, CoordinatorLayout coordinatorLayout, BulletContainerView bulletContainerView, JSONObject jSONObject) throws Throwable {
        if (frameLayout != null && coordinatorLayout != null && bool != null && !Intrinsics.areEqual(bool, Boolean.FALSE)) {
            ALogService.LIZLLL("FeedHalfScreenDiversionHelper", "[onContentViewLoadFinish]");
            final ALambdaS302S0300000_28 aLambdaS302S0300000_28 = new ALambdaS302S0300000_28(frameLayout, bulletContainerView, jSONObject, 2);
            frameLayout.setBackgroundResource(R.drawable.__res_0x7f0812e6);
            CoordinatorLayout.LayoutParams layoutParams = new CoordinatorLayout.LayoutParams(-1, (int) UIUtils.dip2Px(frameLayout.getContext(), 70.0f));
            layoutParams.gravity = 80;
            frameLayout.setPadding((int) UIUtils.dip2Px(frameLayout.getContext(), 12.0f), (int) UIUtils.dip2Px(frameLayout.getContext(), 12.0f), (int) UIUtils.dip2Px(frameLayout.getContext(), 12.0f), (int) UIUtils.dip2Px(frameLayout.getContext(), 14.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d084a, null, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new DebouncingOnClickListener() { // from class: X.0kSy
                @Override // butterknife.internal.DebouncingOnClickListener
                public final void doClick(View view) {
                    aLambdaS302S0300000_28.invoke();
                }
            });
            frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(-1, (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), 44.0f)));
            coordinatorLayout.addView(frameLayout);
            LIZ(frameLayout);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("toutiao_daoliu_button_show", jSONObject, "com.ss.android.ugc.aweme.feed.quick.helper.FeedHalfScreenDiversionHelper", "com.ss.android.ugc.aweme.feed.quick.helper.FeedHalfScreenDiversionHelper", "onContentViewLoadFinish", "(Ljava/lang/Boolean;Landroid/widget/FrameLayout;Landroid/view/ViewGroup;Lcom/bytedance/ies/bullet/ui/common/BulletContainerView;Lorg/json/JSONObject;)V", "0");
        }
    }
}
