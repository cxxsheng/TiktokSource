package com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance;

import X.C0WPS;
import X.C19626811jr;
import X.C19635911lK;
import X.C19638211lh;
import X.C19642811mR;
import X.C19650911nk;
import X.C19686611tV;
import X.C1EWE;
import X.C646030PFm;
import X.C826900WPd;
import X.InterfaceC19606011gV;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.fragment.app.DialogFragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.AudienceGamePromoteDialogV2;
import com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.ui.CornerHoleHSImageView;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class TeamPlayEntranceLayerWidget extends BaseGameDetailWidget<C19642811mR> {
    public final int A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final boolean n;
    public float o;
    public float p;
    public final boolean q;
    public View r;
    public CornerHoleHSImageView s;

    /* renamed from: t, reason: collision with root package name */
    public HSImageView f5470t;
    public TextView u;
    public TextView v;
    public Button w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13f0;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        ConstraintHelper constraintHelper;
        ConstraintHelper constraintHelper2;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        Drawable background;
        super.onMount();
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvu);
        this.s = (CornerHoleHSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvv);
        this.f5470t = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvw);
        this.u = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvy);
        this.v = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvx);
        this.w = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jvp);
        if (this.q) {
            TextView textView = this.u;
            if (textView != null) {
                textView.setTextColor(((C19686611tV) this.y.getValue()).LIZIZ);
            }
            View view = this.r;
            Drawable drawableMutate2 = null;
            if (view != null && (background = view.getBackground()) != null) {
                drawableMutate = background.mutate();
            } else {
                drawableMutate = null;
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable2.setColor(((C19686611tV) this.x.getValue()).LIZIZ);
                gradientDrawable2.setStroke(this.A, ((C19686611tV) this.z.getValue()).LIZIZ);
            }
            Button button = this.w;
            if (button != null) {
                button.setTextColor(((C19686611tV) this.C.getValue()).LIZIZ);
                Drawable background2 = button.getBackground();
                if (background2 != null) {
                    drawableMutate2 = background2.mutate();
                }
                if ((drawableMutate2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate2) != null) {
                    gradientDrawable.setColor(((C19686611tV) this.B.getValue()).LIZIZ);
                }
            }
            TextView textView2 = this.v;
            if (textView2 != null) {
                textView2.setTextColor(((C19686611tV) this.D.getValue()).LIZIZ);
            }
        }
        View view2 = this.r;
        if (view2 != null && (constraintHelper2 = (ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jvq)) != null) {
            constraintHelper2.setReferencedIds(new int[]{R.id.jvp, R.id.jvx});
        }
        View view3 = this.r;
        if (view3 != null && (constraintHelper = (ConstraintHelper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.jvr)) != null) {
            constraintHelper.setReferencedIds(new int[]{R.id.jvw, R.id.jvv});
        }
    }

    public static Map Jh(C19642811mR c19642811mR) {
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("start_type", "teamplay");
        String str = c19642811mR.LJIIIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        pairArr[1] = TuplesKt.to("if_need_apply", str);
        String str3 = c19642811mR.LJIIJ;
        if (str3 == null) {
            str3 = "";
        }
        pairArr[2] = TuplesKt.to("team_condition", str3);
        String str4 = c19642811mR.LJIIJJI;
        if (str4 != null) {
            str2 = str4;
        }
        pairArr[3] = TuplesKt.to("btn_status", str2);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void Lh(String str) {
        String string;
        Long roomId;
        sendIntent(new C19635911lK(str));
        GamePromoteDetailDialogManager.LIZ.getClass();
        Iterator<WeakReference<? extends DialogFragment>> it = GamePromoteDetailDialogManager.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            DialogFragment dialogFragment = it.next().get();
            if (dialogFragment instanceof AudienceGamePromoteDialogV2) {
                ((AudienceGamePromoteDialogV2) dialogFragment).setIsInPreviewExp(0);
            }
        }
        Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
        if (roomLIZJ == null || (roomId = roomLIZJ.getRoomId()) == null || (string = roomId.toString()) == null) {
            string = "";
        }
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.showInteractionAndEnterRoom(string);
        }
        GamePromoteDetailDialogManager.LIZ.getClass();
        GamePromoteDetailDialogManager.LIZIZ(true);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Kh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void J4(C19642811mR props) {
        boolean z;
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19642811mR) obj).LJII);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 233));
        View view = this.contentView;
        if (view != null && view.getVisibility() == 8) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C1EWE.LIZIZ(6, "InteractiveLayerWidget", "visibility is gone, just return update.");
            return;
        }
        Button button = this.w;
        if (button != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(button, "start_type_btn", Jh(props), new TrackRegisterStrategy() { // from class: X.11sU
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 5;
                }
            }, false, 48);
            if (props.LJIIL && button.getVisibility() == 0) {
                C1EWE.LIZIZ(4, "InteractiveLayerWidget", "needRepeatExposureTrack ->>> ");
                GamecpTracker.LIZ.LJIIL(button, GPTrackAction.SHOW, Jh(props), new HashMap(), false, 0.0f);
            }
        }
        View view2 = this.r;
        if (view2 != null) {
            GamecpTracker gamecpTracker2 = GamecpTracker.LIZ;
            GamecpTracker.LJIIZILJ(view2, "start_type_btn", Jh(props), null, false, 56);
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((C19642811mR) obj).LJIIIIZZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 234));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19642811mR) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 235));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerWidget$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19642811mR) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS921S0100000_37(this, 38));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerWidget$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19642811mR) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS921S0100000_37(this, 36));
        TextView textView = this.v;
        if (textView != null) {
            textView.setText(props.LJFF);
        }
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerWidget$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19642811mR) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS921S0100000_37(this, 37));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerWidget$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19642811mR) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 93));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public TeamPlayEntranceLayerWidget(C19626811jr c19626811jr, Function1<? super RecyclerViewItemWidget<C19642811mR>, ? extends Object> function1) {
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        super(null, function1, null, 4);
        this.n = !C0WPS.LIZ();
        this.o = -1.0f;
        this.p = -1.0f;
        this.q = (c19626811jr == null || (c19638211lhLIZJ = c19626811jr.LIZJ()) == null || (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) == null || !c19650911nkLIZIZ.LJ()) ? false : true;
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(112));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(117));
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(113));
        this.A = C826900WPd.LIZIZ(2.0f);
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(114));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(115));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(116));
    }
}
