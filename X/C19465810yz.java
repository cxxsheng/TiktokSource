package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS25S0300000_24;
import Y.ACListenerS37S0200000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateFeedParam;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadDataExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadFeedComponentExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadFeedMobExtension;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateUnreadUIExtension;
import com.ss.android.ugc.aweme.following.special.SpecialFollowSkylightAdapter;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19465810yz extends C19466010z1 {
    public final InterfaceC1301104wI B;
    public final /* synthetic */ SpecialFollowSkylightAdapter C;

    @Override // X.C19466010z1, X.C19465910z0, X.AbstractC19466110z2
    public final String j2() {
        return "homepage_follow";
    }

    @Override // X.C19465910z0
    public final void w2(FollowStatus followStatus) {
        Intrinsics.checkNotNullParameter(followStatus, "followStatus");
    }

    @Override // X.AbstractC19466110z2
    public final String m2() {
        return this.C.B;
    }

    @Override // X.C19466010z1, X.C19465910z0
    public final void v2(User item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.v2(item);
        if (item.specialFollowStatus != 1 && !C1115400f1T.LIZJ()) {
            this.w.setImageResource(R.drawable.__res_0x7f082ecd);
            float f = 4;
            this.w.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.w, new ACListenerS16S0200000_2(this, item, 576));
            return;
        }
        this.w.setImageResource(R.drawable.__res_0x7f082f35);
        this.w.setPadding(0, 0, 0, 0);
        ImageView imageView = this.w;
        Intrinsics.checkNotNullExpressionValue(imageView, "<get-mMoreOptionImageView>(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS37S0200000_24(this.y, this, 44));
    }

    @Override // X.C19466010z1, X.C19465910z0
    public final void A2(int i, User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (user.specialFollowStatus != 1 && !C1115400f1T.LIZJ()) {
            TextView textView = this.u;
            Intrinsics.checkNotNullExpressionValue(textView, "<get-mVariantFollowBtn>(...)");
            C19465910z0.z2(0, R.string.__res_0x7f1131fa, textView);
            ViewGroup.LayoutParams layoutParams = this.u.getLayoutParams();
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.u, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.u, new ACListenerS25S0300000_24(user, this, this.C, 18));
            return;
        }
        C2(i, user);
    }

    @Override // X.C19465910z0
    public final void D2(View view, User user, boolean z, boolean z2) {
        int i;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        Map<Integer, String> map = C19460310y6.LIZ;
        C19460310y6.LJIILLIIL(user, "homepage_follow", this.b, this.C.B);
        EventBusWrapper.post(new Object() { // from class: X.10z8
        });
        DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context);
        detailFeedRouterBuildRoute.dataExtension(RecentUpdateUnreadDataExtension.class, this.C.y.getPayload());
        detailFeedRouterBuildRoute.uiExtension(RecentUpdateUnreadUIExtension.class);
        detailFeedRouterBuildRoute.componentExtension(RecentUpdateUnreadFeedComponentExtension.class);
        detailFeedRouterBuildRoute.mobExtension(RecentUpdateUnreadFeedMobExtension.class);
        RecentUpdateFeedParam recentUpdateFeedParam = new RecentUpdateFeedParam();
        SpecialFollowSkylightAdapter specialFollowSkylightAdapter = this.C;
        if (Intrinsics.areEqual(this.b, "following")) {
            i = 2;
        } else {
            i = 1;
        }
        recentUpdateFeedParam.setFromScene(i);
        recentUpdateFeedParam.setInitialIndex(getAdapterPosition());
        recentUpdateFeedParam.setFrom("following_recent_update");
        HashMap<String, String> extra = recentUpdateFeedParam.extra;
        Intrinsics.checkNotNullExpressionValue(extra, "extra");
        if (specialFollowSkylightAdapter.y.Wl0() == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        extra.put("is_single_user", str);
        HashMap<String, String> extra2 = recentUpdateFeedParam.extra;
        Intrinsics.checkNotNullExpressionValue(extra2, "extra");
        extra2.put("is_special_follow", ProfileManager.VERSION);
        recentUpdateFeedParam.setEnterFrom("homepage_follow");
        recentUpdateFeedParam.setPreviousPage(this.b);
        recentUpdateFeedParam.setUid(specialFollowSkylightAdapter.y.getParam().LIZ);
        recentUpdateFeedParam.setSecUid(specialFollowSkylightAdapter.y.getParam().LIZIZ);
        recentUpdateFeedParam.setIgnoreUnfollowed(z);
        recentUpdateFeedParam.setSkipAllUpdateWatchedAuthor(z2);
        detailFeedRouterBuildRoute.feedParam(recentUpdateFeedParam);
        KeyEventDispatcher.Component component = this.C.x;
        Intrinsics.checkNotNull(component, "null cannot be cast to non-null type com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener");
        detailFeedRouterBuildRoute.listener((IDetailFeedListener) component, this.C.x);
        detailFeedRouterBuildRoute.open();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19465810yz(SpecialFollowSkylightAdapter specialFollowSkylightAdapter, View view, FragmentActivity lifecycle, String previousPage, InterfaceC1301104wI removeListener) {
        super(specialFollowSkylightAdapter, view, lifecycle, previousPage);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(removeListener, "removeListener");
        this.C = specialFollowSkylightAdapter;
        this.B = removeListener;
    }
}
