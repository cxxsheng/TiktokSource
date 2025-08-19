package Y;

import X.C0XNL;
import X.C1035300cwH;
import X.C1037020cz3;
import X.C1051990dNC;
import X.C1076440e0d;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.commercialize.coupon.model.WalletCouponInfo;
import com.ss.android.ugc.aweme.commercialize.coupon.views.CouponDetailActivity;
import com.ss.android.ugc.aweme.crossplatform.SkinHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public class ACListenerS14S0201000_24 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS14S0201000_24 aCListenerS14S0201000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS14S0201000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0201000_24.class.getName());
            LIZ$0(aCListenerS14S0201000_24, view);
        }
    }

    public static final void onClick$1(ACListenerS14S0201000_24 aCListenerS14S0201000_24, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS14S0201000_24, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS14S0201000_24.class.getName());
            LIZ$1(aCListenerS14S0201000_24, view);
        }
    }

    public static void LIZ$0(ACListenerS14S0201000_24 aCListenerS14S0201000_24, View view) {
        ImageView imageView;
        BravoCommengLongPanelConfig bravoLongPanelConfig;
        aCListenerS14S0201000_24.getClass();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jr__res_0x7f0a42ab);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        Comment comment = (Comment) aCListenerS14S0201000_24.l0;
        int i = aCListenerS14S0201000_24.i2;
        String simpleName = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ImageView) {
            imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            imageView = null;
        }
        VideoCommentPageParam videoCommentPageParam = ((C1035300cwH) ((C1037020cz3) aCListenerS14S0201000_24.l1).a.bl1()).LIZJ;
        if (videoCommentPageParam != null) {
            bravoLongPanelConfig = videoCommentPageParam.getBravoLongPanelConfig();
        } else {
            bravoLongPanelConfig = null;
        }
        C1051990dNC.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, comment, i, imageView, bravoLongPanelConfig);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS14S0201000_24.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.he.CommentHeaderImagesModule$showImage$2", "com_ss_android_ugc_aweme_comment_ui_header_CommentHeaderImagesModule$showImage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ$1(ACListenerS14S0201000_24 aCListenerS14S0201000_24, View view) {
        T t2;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        ILive live;
        String str;
        String str2;
        String str3 = "card_bag";
        if (((WalletCouponInfo) ((Ref.ObjectRef) aCListenerS14S0201000_24.l0).element).getSource() != 2) {
            Activity activity = (Activity) view.getContext();
            int couponTemplateId = ((WalletCouponInfo) ((Ref.ObjectRef) aCListenerS14S0201000_24.l0).element).getCouponTemplateId();
            String couponId = ((WalletCouponInfo) ((Ref.ObjectRef) aCListenerS14S0201000_24.l0).element).getCouponId();
            int i = aCListenerS14S0201000_24.i2;
            Intent intent = new Intent(activity, (Class<?>) CouponDetailActivity.class);
            intent.putExtra("coupon_id", String.valueOf(couponTemplateId));
            intent.putExtra("code_id", couponId);
            intent.putExtra("coupon_list_position", i);
            intent.putExtra("previous_page", "card_bag");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 0);
        } else if ((view.getContext() instanceof Activity) && (t2 = ((Ref.ObjectRef) aCListenerS14S0201000_24.l0).element) != 0 && !TextUtils.isEmpty(((WalletCouponInfo) t2).getDetailUrl()) && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null) {
            Context context = view.getContext();
            C1076440e0d c1076440e0d = (C1076440e0d) aCListenerS14S0201000_24.l1;
            String detailUrl = ((WalletCouponInfo) ((Ref.ObjectRef) aCListenerS14S0201000_24.l0).element).getDetailUrl();
            if (detailUrl == null) {
                detailUrl = "";
            }
            c1076440e0d.getClass();
            StringBuilder sb = new StringBuilder(detailUrl);
            sb.append("%26");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("previous_page%3D");
            if (!c1076440e0d.b) {
                str3 = "invalid_card_bag";
            }
            sb2.append(str3);
            sb.append(StringBuilderCache.release(sb2));
            sb.append("%26");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("theme%3D");
            String str4 = "black";
            if (SkinHelper.isBlack()) {
                str = "black";
            } else {
                str = "white";
            }
            sb3.append(str);
            sb.append(StringBuilderCache.release(sb3));
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
            if (!SkinHelper.isBlack()) {
                str4 = "white";
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("status_bar_color", str4);
            if (SkinHelper.isBlack()) {
                str2 = "#F8F8F8";
            } else {
                str2 = "#161823";
            }
            Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("web_bg_color", str2).build();
            Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            live.handleSchema(context, uriBuild);
        }
        C1076440e0d c1076440e0d2 = (C1076440e0d) aCListenerS14S0201000_24.l1;
        WalletCouponInfo walletCouponInfo = (WalletCouponInfo) ((Ref.ObjectRef) aCListenerS14S0201000_24.l0).element;
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c1076440e0d2.onEvent(walletCouponInfo, context2, "click_coupon");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS14S0201000_24.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.cou.ada.CouponMainAdapter$onBindCouponInfoView$1", "com_ss_android_ugc_aweme_commercialize_coupon_adapter_CouponMainAdapter$onBindCouponInfoView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS14S0201000_24(Object obj, int i, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i2 = i;
        this.l1 = obj2;
    }
}
