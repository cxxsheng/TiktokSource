package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductAuthorEntriesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductShopEntryStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.ui.base.widget.icon.IconImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338720D9n extends LinearLayout {
    public final TextView a;

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.WindowEntryInfoView", "com_bytedance_android_shopping_feed_widget_WindowEntryInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C338720D9n(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        setGravity(16);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, C357840Dtj.LIZIZ(16));
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(11.0f);
        ECColorUtils.INSTANCE.getClass();
        Integer numLIZIZ = ECColorUtils.LIZIZ("#bf161823");
        if (numLIZIZ != null) {
            textView.setTextColor(numLIZIZ.intValue());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(-2, -2));
        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.rightMargin = C357840Dtj.LIZIZ(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams);
        }
        IconImageView iconImageView = new IconImageView(context, null, 0);
        iconImageView.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0819d4));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12));
        layoutParams3.setMargins(C357840Dtj.LIZIZ(4), C357840Dtj.LIZIZ(Double.valueOf(0.5d)), 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(iconImageView, layoutParams3);
        TextView textView2 = new TextView(context);
        textView2.setText("进入橱窗");
        textView2.setTextSize(11.0f);
        Integer numLIZIZ2 = ECColorUtils.LIZIZ("#bf161823");
        if (numLIZIZ2 != null) {
            textView2.setTextColor(numLIZIZ2.intValue());
        }
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.setMargins(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams4);
        addView(textView);
        addView(textView2);
        addView(iconImageView);
    }

    public final void LIZ(final PromotionProductStruct promotion, final C0DE8 anchorInflowFeedItem) {
        String authorName;
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        TextView textView = this.a;
        StringBuilder sb = StringBuilderCache.get();
        PromotionProductAuthorEntriesStruct entryInfo = promotion.getEntryInfo();
        if (entryInfo != null) {
            authorName = entryInfo.getAuthorName();
        } else {
            authorName = null;
        }
        sb.append(authorName);
        sb.append("推荐");
        textView.setText(StringBuilderCache.release(sb));
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = getContext();
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJJJL(anchorInflowFeedItem, context, null, "product_flow_under_title", "window");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0D9o
            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                String navLink;
                PromotionProductShopEntryStruct shopEntry;
                Intrinsics.checkNotNullParameter(v, "v");
                ECRouterService eCRouterService = ECRouterService.INSTANCE;
                Context context2 = this.g.getContext();
                PromotionProductAuthorEntriesStruct entryInfo2 = promotion.getEntryInfo();
                if (entryInfo2 != null && (shopEntry = entryInfo2.getShopEntry()) != null) {
                    navLink = shopEntry.getNavLink();
                } else {
                    navLink = null;
                }
                eCRouterService.openSchema(context2, navLink);
                FeedProductEventTracker feedProductEventTracker2 = FeedProductEventTracker.LIZ;
                C0DE8 c0de8 = anchorInflowFeedItem;
                Context context3 = this.g.getContext();
                feedProductEventTracker2.getClass();
                FeedProductEventTracker.LJJJJJL(c0de8, context3, null, "product_flow_under_title", null, null, "window", null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, "bind_product_flow_card", 1);
            }
        });
    }
}
