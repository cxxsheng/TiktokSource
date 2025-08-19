package X;

import Y.ACListenerS36S0300000_38;
import Y.ACListenerS50S0200000_38;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.recommenduser.single.RecUserSingleCardViewModel;
import com.ss.android.ugc.aweme.follow.view.SmartRoundCornerImageView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.views.roundcorner.RoundCornerFrameLayout;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10i1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19360610i1 extends AbstractC19360510i0 {
    public final boolean f;
    public final Function1<View, Boolean> g;
    public final float h;
    public final float i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3946m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public EventMapBuilder s;

    @Override // X.AbstractC19360510i0
    public final void j2() {
    }

    public final SmartRoundCornerImageView k2() {
        return (SmartRoundCornerImageView) this.j.getValue();
    }

    public final LinearLayout l2() {
        return (LinearLayout) this.q.getValue();
    }

    @Override // X.AbstractC19360510i0
    public final void i2(C439301ga data) {
        User userLIZIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        C439301ga c439301ga = this.d;
        if (c439301ga != null && (userLIZIZ = c439301ga.LIZIZ()) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
            eventMapBuilderNewBuilder.appendParam("previous_page", "");
            eventMapBuilderNewBuilder.appendParam("rec_uid", userLIZIZ.getUid());
            eventMapBuilderNewBuilder.appendParam("impr_order", this.a.d);
            eventMapBuilderNewBuilder.appendParam("req_id", userLIZIZ.getRequestId());
            eventMapBuilderNewBuilder.appendParam("rec_reason", ((AppCompatTextView) this.n.getValue()).getText().toString());
            eventMapBuilderNewBuilder.appendParam("rec_user_fans_num", String.valueOf(userLIZIZ.getFollowerCount()));
            eventMapBuilderNewBuilder.appendParam("module_name", "single_image");
            this.s = eventMapBuilderNewBuilder;
        }
        EventMapBuilder eventMapBuilder = this.s;
        if (eventMapBuilder != null) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("rec_user_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserCardMobHelper", "com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserCardMobHelper", "mobCardShow", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.10i3] */
    @Override // X.AbstractC19360510i0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(X.C439301ga r14) {
        /*
            Method dump skipped, instructions count: 680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19360610i1.h2(X.01ga):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19360610i1(RecUserSingleCardViewModel singleViewModel, Fragment fragment, Fragment fragment2, View itemView) {
        super(singleViewModel, fragment, fragment2, itemView);
        Intrinsics.checkNotNullParameter(singleViewModel, "singleViewModel");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.f = true;
        this.g = null;
        this.h = 0.394f;
        this.i = 0.444f;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(itemView, 435));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(itemView, 259));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(itemView, 258));
        this.f3946m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 340));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 341));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 339));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 338));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 342));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(itemView, 248));
        this.r = lazy;
        int iDp2px = UnitUtils.dp2px(8.0d);
        int i = 0;
        for (Object obj : (List) lazy.getValue()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            RoundCornerFrameLayout roundCornerFrameLayout = (RoundCornerFrameLayout) obj;
            if (i != 0) {
                if (i == 2) {
                    roundCornerFrameLayout.LIZ(0, 0, iDp2px, iDp2px);
                }
            } else {
                roundCornerFrameLayout.LIZ(iDp2px, iDp2px, 0, 0);
            }
            i = i2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS36S0300000_38(this, itemView, singleViewModel, 3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.k.getValue(), new ACListenerS50S0200000_38(this, singleViewModel, 7));
    }
}
