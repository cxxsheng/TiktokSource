package X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.poi.anchor.category.event.EventHelper;
import com.ss.android.ugc.aweme.poi.anchor.category.flavor.CategoryFeedAnchor;
import com.ss.android.ugc.aweme.poi.anchor.common.ui.MinorTag;
import com.ss.android.ugc.aweme.poi.anchor.utils.PoiAnchorLargeFontUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.169s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207713169s implements AnonymousClass1689<C16A6> {
    public final ViewGroup a;
    public final C207708169n b;
    public final EventHelper c;
    public final LinearLayout d;
    public final RemoteImageView e;
    public final DmtTextView f;
    public final DmtTextView g;
    public final DmtTextView h;
    public final LinearLayout i;
    public final C16AK j;
    public final AnonymousClass1697 k;

    @Override // X.AnonymousClass1689
    public final void reset() {
        this.j.LJFF();
        LIZ();
        this.h.setVisibility(8);
        this.i.setVisibility(8);
    }

    @Override // X.AnonymousClass1689
    public final void LIZIZ(AnonymousClass1688 anonymousClass1688) {
        boolean z;
        boolean z2;
        String strRelease;
        Resources resources;
        int i;
        boolean z3;
        boolean z4;
        C16A6 state = (C16A6) anonymousClass1688;
        Intrinsics.checkNotNullParameter(state, "state");
        if (!C16B0.LJFF(this.c.LIZLLL) && !C16B0.LJ(this.c.LIZLLL)) {
            z = false;
        } else {
            z = true;
        }
        QUIModuleBusinessScene qUIModuleBusinessScene = this.b.a;
        QUIModuleBusinessScene qUIModuleBusinessScene2 = QUIModuleBusinessScene.FEED_LAYER_MASK;
        if (qUIModuleBusinessScene == qUIModuleBusinessScene2) {
            z2 = true;
        } else {
            z2 = false;
        }
        C16AK c16ak = this.j;
        if (c16ak instanceof C16AL) {
            c16ak.i = z;
            c16ak.k = z2;
            if (qUIModuleBusinessScene == QUIModuleBusinessScene.FEED_PLAYER_CTRL) {
                z4 = true;
            } else {
                z4 = false;
            }
            c16ak.j = z4;
        }
        if (z) {
            c16ak.LIZIZ(C16AJ.LIZ(state.LIZ, C20772216Ab.LJ, 47));
        } else if (z2) {
            c16ak.LIZIZ(C16AJ.LIZ(state.LIZ, C16AZ.LJ, 47));
        } else {
            c16ak.LIZIZ(state.LIZ);
        }
        C16AK c16ak2 = this.j;
        if (c16ak2 instanceof C16AL) {
            if (state.LIZLLL && !TextUtils.isEmpty(state.LIZJ) && !z) {
                z3 = true;
            } else {
                z3 = false;
            }
            c16ak2.LIZLLL(z3, state.LIZ);
        }
        if (state.LIZLLL && !TextUtils.isEmpty(state.LIZJ) && !C16B0.LJFF(this.c.LIZLLL) && !C16B0.LJ(this.c.LIZLLL)) {
            C1013310cMo c1013310cMo = state.LIZ.LJFF;
            if (c1013310cMo != null) {
                if (c1013310cMo.LJ() == 2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((char) 183);
                    sb.append(state.LIZJ);
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = state.LIZJ;
                }
                C1214150hak.LJI(this.h, UnitUtils.sp2px(4.0d));
                DmtTextView dmtTextView = this.h;
                if (this.b.a == qUIModuleBusinessScene2) {
                    resources = this.a.getResources();
                    i = R.color.TextPrimary;
                } else {
                    resources = this.a.getResources();
                    i = R.color.__res_0x7f060096;
                }
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, i));
                this.h.setText(strRelease);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((char) 183);
                sb2.append(state.LIZJ);
                this.h.setText(StringBuilderCache.release(sb2));
            }
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        LIZIZ(state.LIZIZ);
        if (PoiAnchorLargeFontUtil.LIZ()) {
            this.h.setTextSize(0, DuxUnitExtensionKt.dp2px(14));
            this.f.setTextSize(0, DuxUnitExtensionKt.dp2px(16));
            this.g.setTextSize(0, DuxUnitExtensionKt.dp2px(16));
            ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
            layoutParams.height = DimensUtilKt.getDp(23);
            layoutParams.width = DimensUtilKt.getDp(23);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams);
            ViewGroup.LayoutParams layoutParams2 = this.d.getLayoutParams();
            layoutParams2.height = DimensUtilKt.getDp(35);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.d, layoutParams2);
            ViewGroup.LayoutParams layoutParams3 = this.i.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.topMargin = DimensUtilKt.getDp(-7);
            marginLayoutParams.leftMargin = DimensUtilKt.getDp(29);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.i, marginLayoutParams);
        }
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.1697] */
    public C207713169s(ViewGroup origin, CategoryFeedAnchor anchor, C207708169n vm, EventHelper et) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(et, "et");
        this.a = origin;
        this.b = vm;
        this.c = et;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t5__res_0x7f0a8427), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.m9u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.pzr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id._3p9_res_0x7f0ac0eb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id._3p__res_0x7f0ac0ed);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(origin, R.id.t3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.i = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        origin.getContext();
        this.j = new C16AK(origin);
        this.k = new AbstractC207701169g(anchor, vm, et) { // from class: X.1697
            @Override // X.AbstractC207701169g
            public final void LIZJ() {
            }

            @Override // X.AbstractC207701169g
            public final void LJII(List<MinorTag> tags) {
                Intrinsics.checkNotNullParameter(tags, "tags");
            }

            @Override // X.AbstractC207701169g
            public final ViewGroup LJIIIZ() {
                return this.j.i;
            }

            @Override // X.AbstractC207701169g
            public final void LJFF(int i) {
                EventHelper eventHelper = this.j.c;
                JSONObject jSONObjectLIZJ = eventHelper.LIZJ();
                C207708169n c207708169n = eventHelper.LJI;
                eventHelper.LIZ(c207708169n.d, c207708169n.e, new C168Y("", jSONObjectLIZJ));
                C1002310c54.LIZLLL("show_poi_tag", jSONObjectLIZJ);
            }
        };
    }
}
