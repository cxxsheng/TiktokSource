package com.bytedance.android.gamecp.business.gamedetail.component.intro;

import X.C183P;
import X.C19545111Sc;
import X.C19617511iM;
import X.C19626811jr;
import X.C19668911qe;
import X.C19681511sg;
import X.C19687111ta;
import X.C19687211tb;
import X.C19687311tc;
import X.C826930WPg;
import X.C826960WPj;
import X.C962170b2K;
import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.base.model.VideoRotation;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.intro.GameIntroMediaAdapter;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.ui.ExpandableTextView;
import com.bytedance.android.gamecp.common.ui.FlowLayout;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class GameDetailIntroItemWidget extends BaseGameDetailWidget<C19668911qe> {
    public final Lazy A;
    public final C826960WPj B;
    public final Lazy C;
    public FrameLayout D;
    public final GameIntroMediaAdapter n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public VideoRotation f5437t;
    public final List<C19687311tc> u;
    public boolean v;
    public final C826930WPg w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13fd;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final ConstraintLayout Jh() {
        Object value = this.r.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final ConstraintLayout Kh() {
        Object value = this.s.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final FlowLayout Lh() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FlowLayout) value;
    }

    public final ExpandableTextView Mh() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExpandableTextView) value;
    }

    public final RecyclerView Nh() {
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final RecyclerView Oh() {
        Object value = this.q.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        C19687211tb c19687211tb = this.n.e;
        if (c19687211tb != null && c19687211tb.c) {
            c19687211tb.c = false;
            UIUtils.setViewVisibility(c19687211tb.b, 0);
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        C19687211tb c19687211tb = this.n.e;
        if (c19687211tb != null && c19687211tb.d && !c19687211tb.c) {
            c19687211tb.c = true;
            UIUtils.setViewVisibility(c19687211tb.b, 8);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        GameIntroMediaAdapter gameIntroMediaAdapter = this.n;
        C19687211tb c19687211tb = gameIntroMediaAdapter.e;
        if (c19687211tb != null) {
            c19687211tb.d = false;
            c19687211tb.c = false;
        }
        gameIntroMediaAdapter.e = null;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        Oh().setAdapter(this.n);
        RecyclerView recyclerViewOh = Oh();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.context);
        linearLayoutManager.setOrientation(0);
        recyclerViewOh.setLayoutManager(linearLayoutManager);
        Oh().setTag("HorizontalListView");
        Mh().setNeedFoldedAfterUnFolded(false);
        Object value = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((RecyclerView) value).setAdapter(this.w);
        Object value2 = this.x.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(this.context);
        linearLayoutManager2.setOrientation(0);
        ((RecyclerView) value2).setLayoutManager(linearLayoutManager2);
        Nh().setAdapter(this.B);
        RecyclerView recyclerViewNh = Nh();
        LinearLayoutManager linearLayoutManager3 = new LinearLayoutManager(this.context);
        linearLayoutManager3.setOrientation(0);
        recyclerViewNh.setLayoutManager(linearLayoutManager3);
        this.D = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jrg);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        View contentView = this.contentView;
        Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
        GamecpTracker.LJIIZILJ(contentView, "tab_game_detail", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11te
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 0;
            }
        }, false, 48);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Qh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19668911qe props) {
        C19681511sg c19681511sgLJ;
        String strLJIJ;
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        C19687111ta c19687111ta = props.LIZIZ;
        boolean z = props.LIZJ;
        C19626811jr c19626811jr = props.LIZLLL;
        Mh().LJJ("", false, false);
        if (c19626811jr != null && (c19681511sgLJ = c19626811jr.LJ()) != null && (strLJIJ = c19681511sgLJ.LJIJ()) != null && (!StringsKt__StringsKt.isBlank(strLJIJ)) && strLJIJ != null) {
            Mh().setOnExpandClickListener(new ALambdaS313S0300000_39(this, c19687111ta, c19626811jr, 18));
            Mh().LJJ(strLJIJ, false, z);
            if (!z) {
                TimonTransmit.android_view_View_post(Mh(), new Runnable() { // from class: X.11sQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.Mh().getAppendShowAll()) {
                            GameDetailTrackV2.LJII("livesdk_game_promote_user_promote_detail_introduce_more_show", new LinkedHashMap(), null);
                            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                            GamecpTracker.LJIIZILJ(this.a.Mh(), "intro_more", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11sR
                                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                                public final int getAutoReportStrategy() {
                                    return 3;
                                }
                            }, false, 48);
                        }
                    }
                });
            }
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.intro.GameDetailIntroItemWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19668911qe) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 56));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!z) {
            C19687211tb c19687211tb = this.n.e;
            if (c19687211tb != null && c19687211tb.c) {
                c19687211tb.c = false;
                UIUtils.setViewVisibility(c19687211tb.b, 0);
                return;
            }
            return;
        }
        C19687211tb c19687211tb2 = this.n.e;
        if (c19687211tb2 == null || !c19687211tb2.d || c19687211tb2.c) {
            return;
        }
        c19687211tb2.c = true;
        UIUtils.setViewVisibility(c19687211tb2.b, 8);
    }

    public final void Rh(C19626811jr c19626811jr, C19687111ta c19687111ta) {
        String strLJIJJLI;
        C19681511sg c19681511sgLJ;
        if (c19626811jr != null && (c19681511sgLJ = c19626811jr.LJ()) != null) {
            strLJIJJLI = c19681511sgLJ.LJIJJLI();
        } else {
            strLJIJJLI = null;
        }
        if (C19545111Sc.LIZIZ(strLJIJJLI)) {
            Oh().setVisibility(8);
        } else {
            Oh().setVisibility(0);
            Sh(c19687111ta, c19626811jr);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDetailIntroItemWidget(C962170b2K gameDeveloperStyle, Function1<? super RecyclerViewItemWidget<C19668911qe>, ? extends Object> function1) {
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(gameDeveloperStyle, "gameDeveloperStyle");
        boolean z = C183P.LJFF(C19617511iM.class) instanceof C19617511iM;
        this.n = new GameIntroMediaAdapter();
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 93));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 92));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 96));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 89));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 91));
        this.u = new ArrayList();
        new Rect();
        this.w = new C826930WPg();
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 94));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 90));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 98));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 97));
        this.B = new C826960WPj();
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 95));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Sh(X.C19687111ta r20, X.C19626811jr r21) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.intro.GameDetailIntroItemWidget.Sh(X.11ta, X.11jr):void");
    }
}
